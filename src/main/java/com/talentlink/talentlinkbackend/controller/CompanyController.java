package com.talentlink.talentlinkbackend.controller;

import com.talentlink.talentlinkbackend.dto.CompanyRequest;
import com.talentlink.talentlinkbackend.entity.Company;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import com.talentlink.talentlinkbackend.service.CompanyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/partner/company")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;
    private final UserRepository userRepository;

    @GetMapping
    public String showCompanyForm(Model model, Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Company company = companyService.getCompanyForPartner(authentication.getName());

        // Tạo DTO từ dữ liệu hiện có
        CompanyRequest request = CompanyRequest.builder()
                .name(company.getName())
                .industry(company.getIndustry())
                .size(company.getSize())
                .address(company.getAddress())
                .website(company.getWebsite())
                .description(company.getDescription())
                .build();

        model.addAttribute("companyRequest", request);
        model.addAttribute("company", company);
        model.addAttribute("title", "Thông tin công ty - TalentLink");
        return "partner/company";
    }

    @PostMapping
    public String updateCompany(@Valid @ModelAttribute("companyRequest") CompanyRequest request,
                                @RequestParam(value = "logo", required = false) MultipartFile logoFile,
                                Authentication authentication,
                                RedirectAttributes redirectAttributes) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        try {
            companyService.updateCompany(request, user, logoFile);
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật thông tin công ty thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/partner/company";
    }
}