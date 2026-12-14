package com.talentlink.talentlinkbackend.service;

import com.talentlink.talentlinkbackend.dto.CertificateRequest;
import com.talentlink.talentlinkbackend.entity.Certificate;
import com.talentlink.talentlinkbackend.entity.Profile;
import com.talentlink.talentlinkbackend.exceptions.CustomAccessDeniedException;
import com.talentlink.talentlinkbackend.exceptions.ResourceNotFoundException;
import com.talentlink.talentlinkbackend.repository.CertificateRepository;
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
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CertificateService {

    private static final Logger logger = LoggerFactory.getLogger(CertificateService.class);
    private static final long MAX_SIZE = 5 * 1024 * 1024; // 5MB

    private final CertificateRepository certificateRepository;

    @Value("${app.upload.cert-dir:./uploads/certificates}")
    private String certDir;

    public List<Certificate> getCertificates(Long profileId) {
        return certificateRepository.findByProfileIdOrderByCreatedAtDesc(profileId);
    }

    @Transactional
    public Certificate saveCertificate(CertificateRequest request, Profile profile,
                                       MultipartFile file) throws IOException {
        Certificate certificate;

        if (request.getId() != null) {
            // SỬA
            certificate = certificateRepository.findById(request.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Chứng chỉ không tồn tại"));
            if (!certificate.getProfile().getId().equals(profile.getId())) {
                throw new CustomAccessDeniedException("Bạn không có quyền sửa chứng chỉ của người khác");
            }
            // Nếu upload file mới -> xoá file cũ
            if (file != null && !file.isEmpty()) {
                deletePhysicalFile(certificate.getFileName());
            }
        } else {
            // THÊM mới: bắt buộc có file
            if (file == null || file.isEmpty()) {
                throw new ResourceNotFoundException("Vui lòng chọn file minh chứng");
            }
            certificate = new Certificate();
            certificate.setProfile(profile);
        }

        certificate.setName(request.getName().trim());
        certificate.setIssuer(request.getIssuer());
        certificate.setIssueDate(request.getIssueDate());

        // Xử lý file mới
        if (file != null && !file.isEmpty()) {
            validateFile(file);
            String fileName = saveFile(file);
            certificate.setFileName(fileName);
            certificate.setFileUrl("/certificates/" + fileName);
            certificate.setFileType(file.getContentType());
        }

        return certificateRepository.save(certificate);
    }

    /**
     * Validate: kiểm tra CẢ phần mở rộng + content type + kích thước.
     */
    private void validateFile(MultipartFile file) {
        String contentType = file.getContentType();
        String originalName = file.getOriginalFilename();
        String ext = "";
        if (originalName != null && originalName.contains(".")) {
            ext = originalName.substring(originalName.lastIndexOf(".") + 1).toLowerCase();
        }

        // Kiểm tra content type
        boolean validType = contentType != null &&
                (contentType.equals("application/pdf")
                        || contentType.equals("image/jpeg")
                        || contentType.equals("image/png"));

        // Kiểm tra phần mở rộng
        boolean validExt = ext.equals("pdf") || ext.equals("jpg") || ext.equals("jpeg") || ext.equals("png");

        if (!validType || !validExt) {
            throw new ResourceNotFoundException("Chỉ chấp nhận file PDF, JPG, PNG");
        }

        if (file.getSize() > MAX_SIZE) {
            throw new ResourceNotFoundException("File quá 5MB");
        }
    }

    private String saveFile(MultipartFile file) throws IOException {
        Path uploadPath = Paths.get(certDir).toAbsolutePath().normalize();
        Files.createDirectories(uploadPath);

        String originalName = file.getOriginalFilename();
        String extension = "";
        if (originalName != null && originalName.contains(".")) {
            extension = originalName.substring(originalName.lastIndexOf("."));
        }
        // Tên file sinh ngẫu nhiên (UUID)
        String fileName = UUID.randomUUID().toString() + extension;

        Path targetPath = uploadPath.resolve(fileName);
        file.transferTo(targetPath.toFile());
        return fileName;
    }

    /**
     * Kiểm tra quyền xem/tải: chỉ chủ hồ sơ hoặc admin.
     */
    public Certificate getForView(Long certId, Long currentUserId, boolean isAdmin) {
        Certificate cert = certificateRepository.findById(certId)
                .orElseThrow(() -> new ResourceNotFoundException("Chứng chỉ không tồn tại"));
        if (isAdmin) return cert;
        if (!cert.getProfile().getUser().getId().equals(currentUserId)) {
            throw new CustomAccessDeniedException("Bạn không có quyền xem chứng chỉ này");
        }
        return cert;
    }

    public File getFile(String fileName) {
        Path path = Paths.get(certDir).toAbsolutePath().resolve(fileName).normalize();
        File file = path.toFile();
        if (!file.exists()) {
            throw new ResourceNotFoundException("File không tồn tại");
        }
        return file;
    }

    @Transactional
    public void delete(Long id, Profile profile) {
        Certificate cert = certificateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chứng chỉ không tồn tại"));
        if (!cert.getProfile().getId().equals(profile.getId())) {
            throw new CustomAccessDeniedException("Bạn không có quyền xoá chứng chỉ của người khác");
        }
        deletePhysicalFile(cert.getFileName());
        certificateRepository.delete(cert);
    }

    private void deletePhysicalFile(String fileName) {
        try {
            if (fileName != null) {
                Path path = Paths.get(certDir).toAbsolutePath().resolve(fileName).normalize();
                File file = path.toFile();
                if (file.exists()) {
                    file.delete();
                    logger.info("Deleted certificate file: {}", fileName);
                }
            }
        } catch (Exception e) {
            logger.warn("Không thể xoá file: {}", e.getMessage());
        }
    }
}