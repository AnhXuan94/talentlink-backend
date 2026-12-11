package com.talentlink.talentlinkbackend.service;

import com.talentlink.talentlinkbackend.entity.Profile;
import com.talentlink.talentlinkbackend.entity.User;
import com.talentlink.talentlinkbackend.repository.ProfileRepository;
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
public class ProfileService {

    private static final Logger logger = LoggerFactory.getLogger(ProfileService.class);

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;

    @Value("${app.upload.dir}")
    private String uploadDir;

    /**
     * Upload avatar mới, xóa ảnh cũ nếu có.
     */
    @Transactional
    public String uploadAvatar(Long userId, MultipartFile file) throws IOException {
        // Validate file
        validateFile(file);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Profile profile = profileRepository.findByUserId(userId)
                .orElseGet(() -> {
                    Profile p = new Profile();
                    p.setUser(user);
                    p.setPrivacy("PRIVATE");
                    return profileRepository.save(p);
                });

        // Xóa ảnh cũ nếu có
        if (profile.getAvatarUrl() != null && !profile.getAvatarUrl().isEmpty()) {
            deleteOldAvatar(profile.getAvatarUrl());
        }

        // Lưu file mới
        String fileName = saveFile(file);
        String avatarUrl = "/avatars/" + fileName;

        profile.setAvatarUrl(avatarUrl);
        profileRepository.save(profile);

        return avatarUrl;
    }

    /**
     * Xóa avatar (dùng khi user muốn bỏ ảnh).
     */
    @Transactional
    public void deleteAvatar(Long userId) {
        Profile profile = profileRepository.findByUserId(userId).orElse(null);
        if (profile != null && profile.getAvatarUrl() != null) {
            deleteOldAvatar(profile.getAvatarUrl());
            profile.setAvatarUrl(null);
            profileRepository.save(profile);
        }
    }

    /**
     * Lấy avatar URL của user (null nếu chưa có).
     */
    public String getAvatarUrl(Long userId) {
        return profileRepository.findByUserId(userId)
                .map(Profile::getAvatarUrl)
                .orElse(null);
    }

    /**
     * Lấy chữ cái đầu tên để tạo avatar mặc định.
     * vd: "Huynh Thi Anh Xuan" -> "H"
     */
    public String getInitialLetter(Long userId) {
        return userRepository.findById(userId)
                .map(User::getFullName)
                .filter(name -> name != null && !name.trim().isEmpty())
                .map(name -> name.trim().substring(0, 1).toUpperCase())
                .orElse("?");
    }

    // --- Private helpers ---

    private void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("File không được để trống");
        }

        String contentType = file.getContentType();
        if (contentType == null ||
                (!contentType.equals("image/jpeg") && !contentType.equals("image/png"))) {
            throw new RuntimeException("Chỉ chấp nhận file JPG hoặc PNG");
        }

        if (file.getSize() > 2 * 1024 * 1024) { // 2MB
            throw new RuntimeException("File quá 2MB");
        }
    }

    private String saveFile(MultipartFile file) throws IOException {
        // Tạo thư mục nếu chưa có
        Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
        Files.createDirectories(uploadPath);

        // Tên file unique: uuid + extension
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

    private void deleteOldAvatar(String avatarUrl) {
        try {
            // avatarUrl có dạng "/avatars/xxx.jpg"
            String fileName = avatarUrl.replace("/avatars/", "");
            Path filePath = Paths.get(uploadDir).toAbsolutePath().resolve(fileName).normalize();
            File file = filePath.toFile();
            if (file.exists()) {
                file.delete();
                logger.info("Deleted old avatar: {}", fileName);
            }
        } catch (Exception e) {
            logger.warn("Không thể xóa ảnh cũ: {}", e.getMessage());
        }
    }
}