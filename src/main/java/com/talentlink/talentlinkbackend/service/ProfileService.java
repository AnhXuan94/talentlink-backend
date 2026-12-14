package com.talentlink.talentlinkbackend.service;

import com.talentlink.talentlinkbackend.dto.ProfileUpdateRequest;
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

    @Value("${app.upload.dir:./uploads/avatars}")
    private String uploadDir;

    // ===== AVATAR =====

    @Transactional
    public String uploadAvatar(Long userId, MultipartFile file) throws IOException {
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

        if (profile.getAvatarUrl() != null && !profile.getAvatarUrl().isEmpty()) {
            deleteOldAvatar(profile.getAvatarUrl());
        }

        String fileName = saveFile(file);
        String avatarUrl = "/avatars/" + fileName;

        profile.setAvatarUrl(avatarUrl);
        profileRepository.save(profile);

        return avatarUrl;
    }

    @Transactional
    public void deleteAvatar(Long userId) {
        Profile profile = profileRepository.findByUserId(userId).orElse(null);
        if (profile != null && profile.getAvatarUrl() != null) {
            deleteOldAvatar(profile.getAvatarUrl());
            profile.setAvatarUrl(null);
            profileRepository.save(profile);
        }
    }

    public String getAvatarUrl(Long userId) {
        return profileRepository.findByUserId(userId)
                .map(Profile::getAvatarUrl)
                .orElse(null);
    }

    public String getInitialLetter(Long userId) {
        return userRepository.findById(userId)
                .map(User::getFullName)
                .filter(name -> name != null && !name.trim().isEmpty())
                .map(name -> name.trim().substring(0, 1).toUpperCase())
                .orElse("?");
    }

    // ===== PROFILE UPDATE =====

    @Transactional
    public void updateProfile(Long userId, ProfileUpdateRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Profile profile = profileRepository.findByUserId(userId)
                .orElseGet(() -> {
                    Profile p = new Profile();
                    p.setUser(user);
                    p.setPrivacy("PRIVATE");
                    return profileRepository.save(p);
                });

        user.setFullName(request.getFullName().trim());
        userRepository.save(user);

        profile.setDateOfBirth(request.getDateOfBirth());
        profile.setPhone(request.getPhone().trim());
        profile.setIntroduction(request.getIntroduction());
        profile.setDesiredPosition(request.getDesiredPosition());
        profile.setDesiredLocation(request.getDesiredLocation());
        profileRepository.save(profile);
    }

    // ===== PRIVATE HELPERS =====

    private void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("File không được để trống");
        }
        String contentType = file.getContentType();
        if (contentType == null ||
                (!contentType.equals("image/jpeg") && !contentType.equals("image/png"))) {
            throw new RuntimeException("Chỉ chấp nhận file JPG hoặc PNG");
        }
        if (file.getSize() > 2 * 1024 * 1024) {
            throw new RuntimeException("File quá 2MB");
        }
    }

    private String saveFile(MultipartFile file) throws IOException {
        Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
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

    private void deleteOldAvatar(String avatarUrl) {
        try {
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