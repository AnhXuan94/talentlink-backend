package com.talentlink.talentlinkbackend.controller;

import com.talentlink.talentlinkbackend.dto.ProjectRequest;
import com.talentlink.talentlinkbackend.entity.Profile;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.ProfileRepository;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import com.talentlink.talentlinkbackend.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/me/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;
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
        model.addAttribute("projects", projectService.getProjects(profile.getId()));
        model.addAttribute("projectRequest", new ProjectRequest());
        model.addAttribute("title", "Dự án cá nhân - TalentLink");
        return "me/projects";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("projectRequest") ProjectRequest request,
                       Authentication authentication,
                       RedirectAttributes redirectAttributes) {
        Profile profile = getCurrentProfile(authentication);
        try {
            projectService.saveOrUpdate(request, profile);
            redirectAttributes.addFlashAttribute("successMessage", "Lưu dự án thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/me/projects";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Long id,
                         Authentication authentication,
                         RedirectAttributes redirectAttributes) {
        Profile profile = getCurrentProfile(authentication);
        try {
            projectService.delete(id, profile);
            redirectAttributes.addFlashAttribute("successMessage", "Đã xoá dự án!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/me/projects";
    }
}