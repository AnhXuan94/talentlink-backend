package com.talentlink.talentlinkbackend.controller;

import com.talentlink.talentlinkbackend.exceptions.BadRequestException;
import com.talentlink.talentlinkbackend.exceptions.CustomAccessDeniedException;
import com.talentlink.talentlinkbackend.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/test")
public class ErrorTestController {

    // Test 404
    @GetMapping("/404")
    public String test404() {
        throw new ResourceNotFoundException("Trang test không tồn tại");
    }

    // Test 403
    @GetMapping("/403")
    public String test403() {
        throw new CustomAccessDeniedException("Bạn không có quyền truy cập trang test này");
    }

    // Test 400
    @GetMapping("/400")
    public String test400() {
        throw new BadRequestException("Dữ liệu gửi lên không hợp lệ");
    }

    // Test 500
    @GetMapping("/500")
    public String test500() {
        throw new RuntimeException("Lỗi hệ thống giả lập");
    }

    // Test flash message thành công
    @GetMapping("/success")
    public String testSuccess(RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("successMessage", "Thao tác thành công!");
        return "redirect:/";
    }

    // Test flash message lỗi
    @GetMapping("/error")
    public String testError(RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("errorMessage", "Có lỗi xảy ra khi thực hiện thao tác!");
        return "redirect:/";
    }
}