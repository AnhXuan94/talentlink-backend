package com.talentlink.talentlinkbackend.controller;

import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import com.talentlink.talentlinkbackend.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/me")
@RequiredArgsConstructor
public class ProfileController {

    private final UserRepository userRepository;
    private final ProfileService profileService;

    @GetMapping("/profile")
    public String profile(Model model, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String avatarUrl = profileService.getAvatarUrl(user.getId());
        String initial = profileService.getInitialLetter(user.getId());

        model.addAttribute("user", user);
        model.addAttribute("avatarUrl", avatarUrl);
        model.addAttribute("initial", initial);
        model.addAttribute("title", "Trang cá nhân - TalentLink");
        return "me/profile";
    }

    @PostMapping("/upload-avatar")
    public String uploadAvatar(@RequestParam("avatar") MultipartFile file,
                               Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        try {
            User user = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            profileService.uploadAvatar(user.getId(), file);
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật ảnh đại diện thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/me/profile";
    }

    @PostMapping("/delete-avatar")
    public String deleteAvatar(Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        try {
            User user = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            profileService.deleteAvatar(user.getId());
            redirectAttributes.addFlashAttribute("successMessage", "Đã xóa ảnh đại diện!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/me/profile";

    }
    // Redirect từ URL cũ sang URL mới
    @GetMapping("/student/profile")
    public String redirectOldProfile() {
        return "redirect:/me/profile";
    }
}