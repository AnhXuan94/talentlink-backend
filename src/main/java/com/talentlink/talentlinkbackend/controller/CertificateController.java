package com.talentlink.talentlinkbackend.controller;

import com.talentlink.talentlinkbackend.dto.CertificateRequest;
import com.talentlink.talentlinkbackend.entity.Certificate;
import com.talentlink.talentlinkbackend.entity.Profile;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.ProfileRepository;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import com.talentlink.talentlinkbackend.service.CertificateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;

@Controller
@RequestMapping("/me/certificates")
@RequiredArgsConstructor
public class CertificateController {

    private final CertificateService certificateService;
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;

    private Profile getCurrentProfile(Authentication authentication) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return profileRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Profile not found"));
    }

    private boolean isAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(a -> a.equals("ROLE_ADMIN"));
    }

    @GetMapping
    public String list(Model model, Authentication authentication) {
        Profile profile = getCurrentProfile(authentication);
        model.addAttribute("certificates", certificateService.getCertificates(profile.getId()));
        model.addAttribute("certificateRequest", new CertificateRequest());
        model.addAttribute("title", "Chứng chỉ - TalentLink");
        return "me/certificates";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("certificateRequest") CertificateRequest request,
                       @RequestParam("file") MultipartFile file,
                       Authentication authentication,
                       RedirectAttributes redirectAttributes) {
        Profile profile = getCurrentProfile(authentication);
        try {
            certificateService.saveCertificate(request, profile, file);
            redirectAttributes.addFlashAttribute("successMessage", "Lưu chứng chỉ thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/me/certificates";
    }

    // Xem file (inline) - chỉ chủ hồ sơ + admin
    @GetMapping("/{id}/view")
    public ResponseEntity<FileSystemResource> view(@PathVariable Long id, Authentication authentication) {
        return serveFile(id, authentication, true);
    }

    // Tải file (attachment) - chỉ chủ hồ sơ + admin
    @GetMapping("/{id}/download")
    public ResponseEntity<FileSystemResource> download(@PathVariable Long id, Authentication authentication) {
        return serveFile(id, authentication, false);
    }

    private ResponseEntity<FileSystemResource> serveFile(Long id, Authentication authentication, boolean inline) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Certificate cert = certificateService.getForView(id, user.getId(), isAdmin(authentication));
        File file = certificateService.getFile(cert.getFileName());

        MediaType mediaType = MediaType.APPLICATION_OCTET_STREAM;
        if (cert.getFileType() != null) {
            try { mediaType = MediaType.parseMediaType(cert.getFileType()); } catch (Exception ignored) {}
        }

        String disposition = inline ? "inline" : "attachment";
        return ResponseEntity.ok()
                .contentType(mediaType)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        disposition + "; filename=\"" + cert.getFileName() + "\"")
                .body(new FileSystemResource(file));
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Long id,
                         Authentication authentication,
                         RedirectAttributes redirectAttributes) {
        Profile profile = getCurrentProfile(authentication);
        try {
            certificateService.delete(id, profile);
            redirectAttributes.addFlashAttribute("successMessage", "Đã xoá chứng chỉ và file!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/me/certificates";
    }
}