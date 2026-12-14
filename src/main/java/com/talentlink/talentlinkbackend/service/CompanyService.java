package com.talentlink.talentlinkbackend.service;

import com.talentlink.talentlinkbackend.dto.CompanyRequest;
import com.talentlink.talentlinkbackend.entity.Company;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.CompanyRepository;
import com.talentlink.talentlinkbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private static final Logger logger = LoggerFactory.getLogger(CompanyService.class);
    private static final long MAX_SIZE = 2 * 1024 * 1024; // 2MB

    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;

    @Value("${app.upload.logo-dir:./uploads/logos}")
    private String logoDir;

    /**
     * Lấy thông tin công ty của đối tác hiện tại.
     */
    public Company getCompanyForPartner(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getCompany() == null) {
            throw new RuntimeException("Đối tác chưa được gán công ty. Liên hệ admin.");
        }
        return user.getCompany();
    }

    /**
     * Cập nhật thông tin công ty + upload logo mới (nếu có).
     */
    @Transactional
    public Company updateCompany(CompanyRequest request, User user, MultipartFile logoFile) throws IOException {
        Company company = user.getCompany();
        if (company == null) {
            throw new RuntimeException("Đối tác chưa được gán công ty");
        }

        // Cập nhật thông tin
        company.setName(request.getName().trim());
        company.setIndustry(request.getIndustry());
        company.setSize(request.getSize());
        company.setAddress(request.getAddress());
        company.setWebsite(request.getWebsite());
        company.setDescription(request.getDescription());

        // Xử lý logo mới
        if (logoFile != null && !logoFile.isEmpty()) {
            validateLogo(logoFile);

            // Xóa logo cũ
            if (company.getLogoUrl() != null) {
                deleteOldLogo(company.getLogoUrl());
            }

            // Lưu logo mới
            String fileName = saveLogo(logoFile);
            company.setLogoUrl("/logos/" + fileName);
        }

        return companyRepository.save(company);
    }

    private void validateLogo(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("File không được để trống");
        }

        String contentType = file.getContentType();
        String originalName = file.getOriginalFilename();
        String ext = "";
        if (originalName != null && originalName.contains(".")) {
            ext = originalName.substring(originalName.lastIndexOf(".") + 1).toLowerCase();
        }

        boolean validType = contentType != null &&
                (contentType.equals("image/jpeg") || contentType.equals("image/png"));
        boolean validExt = ext.equals("jpg") || ext.equals("jpeg") || ext.equals("png");

        if (!validType || !validExt) {
            throw new RuntimeException("Chỉ chấp nhận file JPG hoặc PNG");
        }

        if (file.getSize() > MAX_SIZE) {
            throw new RuntimeException("File quá 2MB");
        }
    }

    private String saveLogo(MultipartFile file) throws IOException {
        Path uploadPath = Paths.get(logoDir).toAbsolutePath().normalize();
        Files.createDirectories(uploadPath);

        String originalName = file.getOriginalFilename();
        String extension = "";
        if (originalName != null && originalName.contains(".")) {
            extension = originalName.substring(originalName.lastIndexOf("."));
        }
        String fileName = UUID.randomUUID().toString() + extension;

        Path targetPath = uploadPath.resolve(fileName);
        file.transferTo(targetPath.toFile());
        return fileName;
    }

    private void deleteOldLogo(String logoUrl) {
        try {
            String fileName = logoUrl.replace("/logos/", "");
            Path path = Paths.get(logoDir).toAbsolutePath().resolve(fileName).normalize();
            File file = path.toFile();
            if (file.exists()) {
                file.delete();
                logger.info("Deleted old logo: {}", fileName);
            }
        } catch (Exception e) {
            logger.warn("Không thể xóa logo cũ: {}", e.getMessage());
        }
    }
}