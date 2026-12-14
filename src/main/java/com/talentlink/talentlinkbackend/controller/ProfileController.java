package com.talentlink.talentlinkbackend.controller;

import com.talentlink.talentlinkbackend.dto.ProfileUpdateRequest;
import com.talentlink.talentlinkbackend.entity.Profile;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.ProfileRepository;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import com.talentlink.talentlinkbackend.service.ProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/me")
@RequiredArgsConstructor
public class ProfileController {

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final ProfileService profileService;

    // ===== TRANG XEM HỒ SƠ =====

    @GetMapping("/profile")
    public String profile(Model model, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String avatarUrl = profileService.getAvatarUrl(user.getId());
        String initial = profileService.getInitialLetter(user.getId());

        Profile profile = profileRepository.findByUserId(user.getId()).orElse(new Profile());

        model.addAttribute("user", user);
        model.addAttribute("profile", profile);
        model.addAttribute("avatarUrl", avatarUrl);
        model.addAttribute("initial", initial);
        model.addAttribute("title", "Trang cá nhân - TalentLink");
        return "me/profile";
    }

    // ===== UPLOAD / DELETE AVATAR =====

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

    // ===== SỬA HỒ SƠ =====

    @GetMapping("/profile/edit")
    public String showEditProfileForm(Model model, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Profile profile = profileRepository.findByUserId(user.getId()).orElse(new Profile());

        ProfileUpdateRequest request = ProfileUpdateRequest.builder()
                .fullName(user.getFullName())
                .dateOfBirth(profile.getDateOfBirth())
                .phone(profile.getPhone())
                .introduction(profile.getIntroduction())
                .desiredPosition(profile.getDesiredPosition())
                .desiredLocation(profile.getDesiredLocation())
                .build();

        model.addAttribute("profileUpdateRequest", request);
        model.addAttribute("title", "Sửa hồ sơ - TalentLink");
        return "me/edit-profile";
    }

    @PostMapping("/profile/edit")
    public String processEditProfile(@Valid @ModelAttribute("profileUpdateRequest") ProfileUpdateRequest request,
                                     BindingResult bindingResult,
                                     Authentication authentication,
                                     RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "me/edit-profile";
        }

        try {
            User user = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            profileService.updateProfile(user.getId(), request);
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật hồ sơ thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/me/profile";
    }
}