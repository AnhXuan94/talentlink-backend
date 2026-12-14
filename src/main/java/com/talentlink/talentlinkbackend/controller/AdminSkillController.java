package com.talentlink.talentlinkbackend.controller;

import com.talentlink.talentlinkbackend.dto.SkillRequest;
import com.talentlink.talentlinkbackend.entity.Skill;
import com.talentlink.talentlinkbackend.service.AdminSkillService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/skills")
@RequiredArgsConstructor
public class AdminSkillController {

    private final AdminSkillService adminSkillService;

    @GetMapping
    public String list(Model model) {
        if (!model.containsAttribute("skillRequest")) {
            model.addAttribute("skillRequest", new SkillRequest());
        }
        model.addAttribute("skills", adminSkillService.getAllSkills());
        model.addAttribute("title", "Quản trị kỹ năng - TalentLink");
        return "admin/skills";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("skillRequest") SkillRequest request,
                       BindingResult bindingResult,
                       Model model,
                       RedirectAttributes redirectAttributes) {

        adminSkillService.validate(request, bindingResult);

        if (bindingResult.hasErrors()) {
            model.addAttribute("skills", adminSkillService.getAllSkills());
            model.addAttribute("title", "Quản trị kỹ năng - TalentLink");
            return "admin/skills";
        }

        adminSkillService.saveOrUpdate(request);
        redirectAttributes.addFlashAttribute("successMessage", "Lưu kỹ năng thành công!");
        return "redirect:/admin/skills";
    }

    @PostMapping("/toggle-active")
    public String toggleActive(@RequestParam Long id,
                               RedirectAttributes redirectAttributes) {
        try {
            Skill skill = adminSkillService.toggleActive(id);
            String status = skill.getIsActive() ? "hiển thị" : "ẩn";
            redirectAttributes.addFlashAttribute("successMessage",
                    "Đã " + status + " kỹ năng: " + skill.getName());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/skills";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Long id,
                         RedirectAttributes redirectAttributes) {
        try {
            adminSkillService.delete(id);
            redirectAttributes.addFlashAttribute("successMessage", "Đã xoá kỹ năng!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/skills";
    }
}