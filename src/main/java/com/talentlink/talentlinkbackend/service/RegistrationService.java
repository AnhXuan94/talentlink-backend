package com.talentlink.talentlinkbackend.service;

import com.talentlink.talentlinkbackend.dto.RegisterRequest;
import com.talentlink.talentlinkbackend.entity.Profile;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.ProfileRepository;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Validator tự viết: kiểm tra mật khẩu khớp + email/username chưa dùng.
     * Gán lỗi vào đúng field để hiện dưới từng trường.
     */
    public void validate(RegisterRequest request, BindingResult bindingResult) {
        // 1. Mật khẩu khớp với nhập lại
        if (request.getPassword() != null
                && !request.getPassword().equals(request.getConfirmPassword())) {
            bindingResult.rejectValue("confirmPassword", "mismatch",
                    "Mật khẩu nhập lại không khớp");
        }

        // 2. Email chưa được dùng
        if (request.getEmail() != null
                && userRepository.existsByEmail(request.getEmail().trim())) {
            bindingResult.rejectValue("email", "duplicate",
                    "Email này đã được sử dụng");
        }
    }

    /**
     * Tạo user (BCrypt) + hồ sơ trống ở trạng thái Riêng tư.
     */
    @Transactional
    public User registerStudent(RegisterRequest request) {
        // Tạo username tự động từ email (phần trước dấu @)
        String email = request.getEmail().trim().toLowerCase();
        String username = email.substring(0, email.indexOf('@'));
        // Đảm bảo username không trùng
        if (userRepository.existsByUsername(username)) {
            username = username + System.currentTimeMillis() % 1000;
        }

        User user = User.builder()
                .username(username)
                .email(email)
                .password(passwordEncoder.encode(request.getPassword())) // BCrypt
                .fullName(request.getFullName().trim())
                .role("STUDENT")
                .isActive(true)
                .isLocked(false)
                .build();
        user = userRepository.save(user);

        // Tạo hồ sơ trống, trạng thái Riêng tư
        Profile profile = Profile.builder()
                .user(user)
                .privacy("PRIVATE")
                .build();
        profileRepository.save(profile);

        return user;
    }
}