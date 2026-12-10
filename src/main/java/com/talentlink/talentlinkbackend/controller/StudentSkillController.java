package com.talentlink.talentlinkbackend.controller;

import com.talentlink.talentlinkbackend.dto.AddSkillRequest;
import com.talentlink.talentlinkbackend.dto.ProfileSkillDTO;
import com.talentlink.talentlinkbackend.entity.Skill;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.ProfileRepository;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import com.talentlink.talentlinkbackend.service.SkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/student/skills")
@RequiredArgsConstructor
public class StudentSkillController {

    private final SkillService skillService;
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;

    // Trang quản lý kỹ năng
    @GetMapping
    public String manageSkills(Model model, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        var profile = profileRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        // Lấy kỹ năng hiện tại theo nhóm
        Map<String, List<ProfileSkillDTO>> skillsByCategory = skillService.getProfileSkillsByCategory(profile.getId());

        // Lấy tất cả kỹ năng theo nhóm (cho dropdown)
        Map<String, List<Skill>> allSkillsByCategory = skillService.getAllSkillsByCategory();

        model.addAttribute("skillsByCategory", skillsByCategory);
        model.addAttribute("allSkillsByCategory", allSkillsByCategory);
        model.addAttribute("profile", profile);
        model.addAttribute("title", "Kỹ năng của tôi - TalentLink");

        return "student/my-skills";
    }

    // API tìm kiếm kỹ năng (cho autocomplete)
    @GetMapping("/search")
    @ResponseBody
    public List<Skill> searchSkills(@RequestParam String keyword) {
        return skillService.searchSkills(keyword);
    }

    // Thêm kỹ năng
    @PostMapping("/add")
    public String addSkill(@ModelAttribute AddSkillRequest request,
                           Authentication authentication,
                           RedirectAttributes redirectAttributes) {
        try {
            User user = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            var profile = profileRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new RuntimeException("Profile not found"));

            skillService.addSkillToProfile(profile.getId(), request);
            redirectAttributes.addFlashAttribute("successMessage", "Thêm kỹ năng thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/student/skills";
    }

    // Cập nhật mức độ
    @PostMapping("/update-level")
    public String updateLevel(@RequestParam Long skillId,
                              @RequestParam Integer level,
                              Authentication authentication,
                              RedirectAttributes redirectAttributes) {
        try {
            User user = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            var profile = profileRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new RuntimeException("Profile not found"));

            skillService.updateSkillLevel(profile.getId(), skillId, level);
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật mức độ thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/student/skills";
    }

    // Xóa kỹ năng
    @PostMapping("/remove")
    public String removeSkill(@RequestParam Long skillId,
                              Authentication authentication,
                              RedirectAttributes redirectAttributes) {
        try {
            User user = userRepository.findByUsername(authentication.getName())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            var profile = profileRepository.findByUserId(user.getId())
                    .orElseThrow(() -> new RuntimeException("Profile not found"));

            skillService.removeSkillFromProfile(profile.getId(), skillId);
            redirectAttributes.addFlashAttribute("successMessage", "Đã xóa kỹ năng!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/student/skills";
    }
}