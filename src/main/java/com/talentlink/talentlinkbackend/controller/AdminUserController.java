package com.talentlink.talentlinkbackend.controller;

import com.talentlink.talentlinkbackend.dto.PartnerUserRequest;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import com.talentlink.talentlinkbackend.service.AdminUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final AdminUserService adminUserService;
    private final UserRepository userRepository;

    // Trang danh sách users
    @GetMapping
    public String listUsers(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) Boolean isActive,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        Page<User> usersPage = adminUserService.getUsers(keyword, role, isActive, page, size);

        model.addAttribute("usersPage", usersPage);
        model.addAttribute("keyword", keyword);
        model.addAttribute("role", role);
        model.addAttribute("isActive", isActive);
        model.addAttribute("title", "Quản trị tài khoản - TalentLink");

        return "admin/users";
    }

    // Tạo tài khoản đối tác
    @PostMapping("/create-partner")
    public String createPartner(@Valid @ModelAttribute PartnerUserRequest request,
                                BindingResult bindingResult,
                                RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Dữ liệu không hợp lệ");
            return "redirect:/admin/users";
        }

        try {
            adminUserService.createPartnerUser(request);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Tạo tài khoản đối tác thành công: " + request.getUsername());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/admin/users";
    }

    // Khóa/mở khóa tài khoản
    @PostMapping("/toggle-lock")
    public String toggleLock(@RequestParam Long userId,
                             Authentication authentication,
                             RedirectAttributes redirectAttributes) {
        try {
            User currentUser = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            User updatedUser = adminUserService.toggleUserLock(userId, currentUser.getId());

            String status = updatedUser.getIsLocked() ? "khóa" : "mở khóa";
            redirectAttributes.addFlashAttribute("successMessage",
                    "Đã " + status + " tài khoản: " + updatedUser.getUsername());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/admin/users";
    }

    // Vô hiệu hóa/kích hoạt tài khoản
    @PostMapping("/toggle-active")
    public String toggleActive(@RequestParam Long userId,
                               Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        try {
            User currentUser = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            User updatedUser = adminUserService.toggleUserActive(userId, currentUser.getId());

            String status = updatedUser.getIsActive() ? "kích hoạt" : "vô hiệu hóa";
            redirectAttributes.addFlashAttribute("successMessage",
                    "Đã " + status + " tài khoản: " + updatedUser.getUsername());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/admin/users";
    }
}