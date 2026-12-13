package com.talentlink.talentlinkbackend.controller;

import com.talentlink.talentlinkbackend.dto.EducationRequest;
import com.talentlink.talentlinkbackend.entity.Education;
import com.talentlink.talentlinkbackend.entity.Profile;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.ProfileRepository;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import com.talentlink.talentlinkbackend.service.EducationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/me/educations")
@RequiredArgsConstructor
public class EducationController {

    private final EducationService educationService;
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;

    private Profile getCurrentProfile(Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return profileRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Profile not found"));
    }

    @GetMapping
    public String list(Model model, Authentication authentication) {
        Profile profile = getCurrentProfile(authentication);
        model.addAttribute("educations", educationService.getEducations(profile.getId()));
        model.addAttribute("educationRequest", new EducationRequest());
        model.addAttribute("title", "Học vấn - TalentLink");
        return "me/educations";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("educationRequest") EducationRequest request,
                       Authentication authentication,
                       RedirectAttributes redirectAttributes) {
        Profile profile = getCurrentProfile(authentication);
        try {
            educationService.saveOrUpdate(request, profile);
            redirectAttributes.addFlashAttribute("successMessage", "Lưu học vấn thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/me/educations";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Long id,
                         Authentication authentication,
                         RedirectAttributes redirectAttributes) {
        Profile profile = getCurrentProfile(authentication);
        try {
            educationService.delete(id, profile);
            redirectAttributes.addFlashAttribute("successMessage", "Đã xoá học vấn!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/me/educations";
    }
}