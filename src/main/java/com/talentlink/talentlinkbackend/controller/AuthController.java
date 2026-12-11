package com.talentlink.talentlinkbackend.controller;

import com.talentlink.talentlinkbackend.dto.RegisterRequest;
import com.talentlink.talentlinkbackend.service.RegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final RegistrationService registrationService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        if (!model.containsAttribute("registerRequest")) {
            model.addAttribute("registerRequest", new RegisterRequest());
        }
        model.addAttribute("title", "Đăng ký - TalentLink");
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(@Valid @ModelAttribute("registerRequest") RegisterRequest request,
                                  BindingResult bindingResult,
                                  RedirectAttributes redirectAttributes) {

        // Chạy validator tự viết (mật khẩu khớp + email trùng)
        registrationService.validate(request, bindingResult);

        // Nếu có lỗi (từ Bean Validation HOẶC validator tự viết) → quay lại form, giữ dữ liệu
        if (bindingResult.hasErrors()) {
            bindingResult.getAllErrors().forEach(error ->
                    System.out.println("REGISTER ERROR: " + error.getDefaultMessage()));
            return "register";
        }

        // Không lỗi → tạo user + profile
        registrationService.registerStudent(request);

        redirectAttributes.addFlashAttribute("successMessage",
                "Đăng ký thành công! Vui lòng đăng nhập bằng email: " + request.getEmail());
        return "redirect:/login";
    }
}