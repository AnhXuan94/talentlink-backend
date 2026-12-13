package com.talentlink.talentlinkbackend.service;

import com.talentlink.talentlinkbackend.dto.ChangePasswordRequest;
import com.talentlink.talentlinkbackend.dto.VerifyOtpRequest;
import com.talentlink.talentlinkbackend.entity.OtpCode;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.OtpCodeRepository;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class PasswordService {

    private static final Logger logger = LoggerFactory.getLogger(PasswordService.class);

    private final UserRepository userRepository;
    private final OtpCodeRepository otpCodeRepository;
    private final PasswordEncoder passwordEncoder;

    // ===== ĐỔI MẬT KHẨU (khi đã đăng nhập) =====

    public void validateChangePassword(ChangePasswordRequest request, BindingResult bindingResult) {
        // Mật khẩu mới khớp với nhập lại
        if (request.getNewPassword() != null
                && !request.getNewPassword().equals(request.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "mismatch",
                    "Mật khẩu mới nhập lại không khớp");
        }
    }

    @Transactional
    public boolean changePassword(Long userId, ChangePasswordRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Kiểm tra mật khẩu cũ đúng
        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            return false;
        }

        // Cập nhật mật khẩu mới
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
        return true;
    }

    // ===== QUÊN MẬT KHẨU (OTP) =====

    /**
     * Sinh OTP 6 số, lưu DB, ghi log.
     */
    @Transactional
    public String generateOtp(String email) {
        // Kiểm tra email có tồn tại
        if (!userRepository.existsByEmail(email.trim().toLowerCase())) {
            return null; // Không báo lỗi cụ thể để tránh lộ thông tin
        }

        // Huỷ OTP cũ chưa dùng của email này
        otpCodeRepository.findLatestByEmail(email.trim().toLowerCase()).ifPresent(otp -> {
            if (!otp.getIsUsed() && !otp.getIsExpired()) {
                otp.setIsExpired(true);
                otpCodeRepository.save(otp);
            }
        });

        // Sinh OTP 6 số
        String code = String.format("%06d", new Random().nextInt(999999));

        OtpCode otp = OtpCode.builder()
                .email(email.trim().toLowerCase())
                .code(code)
                .attemptCount(0)
                .isUsed(false)
                .isExpired(false)
                .build();
        otpCodeRepository.save(otp);

        // Ghi mã ra log (thay cho gửi mail)
        logger.info("===== OTP CODE FOR {} =====", email);
        logger.info("OTP: {}", code);
        logger.info("Expires at: {}", otp.getExpiresAt());
        logger.info("================================");

        return code;
    }

    /**
     * Xác thực OTP + đổi mật khẩu.
     * Trả về: 0 = thành công, 1 = OTP sai, 2 = OTP hết hạn, 3 = quá 5 lần, 4 = OTP đã dùng
     */
    @Transactional
    public int verifyOtpAndResetPassword(VerifyOtpRequest request, BindingResult bindingResult) {
        // Validate mật khẩu mới khớp
        if (request.getNewPassword() != null
                && !request.getNewPassword().equals(request.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "mismatch",
                    "Mật khẩu mới nhập lại không khớp");
            return -1;
        }

        if (bindingResult.hasErrors()) return -1;

        String email = request.getEmail().trim().toLowerCase();

        // Tìm OTP mới nhất chưa dùng
        OtpCode otp = otpCodeRepository.findByEmailAndCodeAndIsUsedFalse(email, request.getOtpCode())
                .orElse(null);

        if (otp == null) {
            // OTP sai → tăng attempt count của OTP mới nhất
            otpCodeRepository.findLatestByEmail(email).ifPresent(latest -> {
                if (!latest.getIsUsed() && !latest.getIsExpired()) {
                    latest.setAttemptCount(latest.getAttemptCount() + 1);
                    // Nếu quá 5 lần → huỷ
                    if (latest.isMaxAttemptsReached()) {
                        latest.setIsExpired(true);
                        logger.warn("OTP for {} expired after 5 failed attempts", email);
                    }
                    otpCodeRepository.save(latest);
                }
            });
            return 1; // OTP sai
        }

        // OTP đúng nhưng hết hạn
        if (otp.isExpired()) {
            return 2;
        }

        // OTP đã dùng
        if (otp.getIsUsed()) {
            return 4;
        }

        // Thành công: đổi mật khẩu
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        // Đánh dấu OTP đã dùng
        otp.setIsUsed(true);
        otpCodeRepository.save(otp);

        logger.info("Password reset successful for email: {}", email);
        return 0;
    }
}