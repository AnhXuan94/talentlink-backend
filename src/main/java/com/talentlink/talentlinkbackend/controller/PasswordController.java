package com.talentlink.talentlinkbackend.controller;

import com.talentlink.talentlinkbackend.dto.ChangePasswordRequest;
import com.talentlink.talentlinkbackend.dto.ForgotPasswordRequest;
import com.talentlink.talentlinkbackend.dto.VerifyOtpRequest;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import com.talentlink.talentlinkbackend.service.PasswordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class PasswordController {

    private final PasswordService passwordService;
    private final UserRepository userRepository;

    // ===== ĐỔI MẬT KHẨU =====

    @GetMapping("/me/change-password")
    public String showChangePasswordForm(Model model) {
        if (!model.containsAttribute("changePasswordRequest")) {
            model.addAttribute("changePasswordRequest", new ChangePasswordRequest());
        }
        model.addAttribute("title", "Đổi mật khẩu - TalentLink");
        return "me/change-password";
    }

    @PostMapping("/me/change-password")
    public String processChangePassword(@Valid @ModelAttribute("changePasswordRequest") ChangePasswordRequest request,
                                        BindingResult bindingResult,
                                        Authentication authentication,
                                        RedirectAttributes redirectAttributes) {

        passwordService.validateChangePassword(request, bindingResult);

        if (bindingResult.hasErrors()) {
            return "me/change-password";
        }

        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        boolean success = passwordService.changePassword(user.getId(), request);

        if (!success) {
            bindingResult.rejectValue("oldPassword", "wrong", "Mật khẩu cũ không đúng");
            return "me/change-password";
        }

        redirectAttributes.addFlashAttribute("successMessage", "Đổi mật khẩu thành công! Vui lòng đăng nhập lại.");
        return "redirect:/logout";
    }

    // ===== QUÊN MẬT KHẨU - BƯỚC 1: NHẬP EMAIL =====

    @GetMapping("/forgot-password")
    public String showForgotPasswordForm(Model model) {
        if (!model.containsAttribute("forgotPasswordRequest")) {
            model.addAttribute("forgotPasswordRequest", new ForgotPasswordRequest());
        }
        model.addAttribute("title", "Quên mật khẩu - TalentLink");
        return "auth/forgot-password";
    }

    @PostMapping("/forgot-password")
    public String processForgotPassword(@Valid @ModelAttribute("forgotPasswordRequest") ForgotPasswordRequest request,
                                        BindingResult bindingResult,
                                        RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "auth/forgot-password";
        }

        String otp = passwordService.generateOtp(request.getEmail());

        if (otp == null) {
            // Email không tồn tại - vẫn báo thành công để không lộ thông tin
            redirectAttributes.addFlashAttribute("infoMessage",
                    "Nếu email tồn tại trong hệ thống, mã OTP đã được gửi. Vui lòng kiểm tra log ứng dụng.");
            return "redirect:/forgot-password";
        }

        redirectAttributes.addFlashAttribute("email", request.getEmail());
        redirectAttributes.addFlashAttribute("successMessage",
                "Mã OTP đã được tạo. Vui lòng kiểm tra log ứng dụng (console) để lấy mã.");
        return "redirect:/verify-otp";
    }

    // ===== QUÊN MẬT KHẨU - BƯỚC 2: XÁC THỰC OTP + ĐỔI MK =====

    @GetMapping("/verify-otp")
    public String showVerifyOtpForm(Model model) {
        if (!model.containsAttribute("verifyOtpRequest")) {
            model.addAttribute("verifyOtpRequest", new VerifyOtpRequest());
        }
        model.addAttribute("title", "Xác thực OTP - TalentLink");
        return "auth/verify-otp";
    }

    @PostMapping("/verify-otp")
    public String processVerifyOtp(@Valid @ModelAttribute("verifyOtpRequest") VerifyOtpRequest request,
                                   BindingResult bindingResult,
                                   RedirectAttributes redirectAttributes) {

        int result = passwordService.verifyOtpAndResetPassword(request, bindingResult);

        if (result == -1) {
            return "auth/verify-otp";
        }

        switch (result) {
            case 0:
                redirectAttributes.addFlashAttribute("successMessage",
                        "Đặt lại mật khẩu thành công! Vui lòng đăng nhập.");
                return "redirect:/login";
            case 1:
                bindingResult.rejectValue("otpCode", "wrong", "Mã OTP không đúng");
                return "auth/verify-otp";
            case 2:
                redirectAttributes.addFlashAttribute("errorMessage", "Mã OTP đã hết hạn. Vui lòng yêu cầu mã mới.");
                return "redirect:/forgot-password";
            case 3:
                redirectAttributes.addFlashAttribute("errorMessage", "Bạn đã nhập sai quá 5 lần. Mã OTP đã bị huỷ.");
                return "redirect:/forgot-password";
            case 4:
                bindingResult.rejectValue("otpCode", "used", "Mã OTP đã được sử dụng");
                return "auth/verify-otp";
            default:
                return "auth/verify-otp";
        }
    }
}