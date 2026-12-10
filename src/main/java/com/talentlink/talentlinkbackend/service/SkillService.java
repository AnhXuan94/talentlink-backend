package com.talentlink.talentlinkbackend.service;

import com.talentlink.talentlinkbackend.dto.AddSkillRequest;
import com.talentlink.talentlinkbackend.dto.ProfileSkillDTO;
import com.talentlink.talentlinkbackend.entity.Profile;
import com.talentlink.talentlinkbackend.entity.ProfileSkill;
import com.talentlink.talentlinkbackend.entity.Skill;
import com.talentlink.talentlinkbackend.repository.ProfileRepository;
import com.talentlink.talentlinkbackend.repository.ProfileSkillRepository;
import com.talentlink.talentlinkbackend.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SkillService {

    private final SkillRepository skillRepository;
    private final ProfileSkillRepository profileSkillRepository;
    private final ProfileRepository profileRepository;

    // Lấy tất cả kỹ năng theo nhóm (cho dropdown)
    public Map<String, List<Skill>> getAllSkillsByCategory() {
        List<Skill> allSkills = skillRepository.findAll();
        return allSkills.stream()
                .collect(Collectors.groupingBy(
                        skill -> skill.getCategory() != null ? skill.getCategory() : "Other"
                ));
    }

    // Tìm kiếm kỹ năng (cho autocomplete)
    public List<Skill> searchSkills(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return skillRepository.findAll();
        }
        return skillRepository.searchByName(keyword.trim());
    }

    // Lấy kỹ năng của một profile
    public List<ProfileSkillDTO> getProfileSkills(Long profileId) {
        List<ProfileSkill> profileSkills = profileSkillRepository.findByProfileId(profileId);
        return profileSkills.stream()
                .map(ps -> ProfileSkillDTO.builder()
                        .skillId(ps.getSkill().getId())
                        .skillName(ps.getSkill().getName())
                        .category(ps.getSkill().getCategory())
                        .level(ps.getLevel())
                        .build())
                .collect(Collectors.toList());
    }

    // Lấy kỹ năng theo nhóm (cho trang hồ sơ)
    public Map<String, List<ProfileSkillDTO>> getProfileSkillsByCategory(Long profileId) {
        List<ProfileSkillDTO> allSkills = getProfileSkills(profileId);
        return allSkills.stream()
                .collect(Collectors.groupingBy(
                        skill -> skill.getCategory() != null ? skill.getCategory() : "Other"
                ));
    }

    // Thêm kỹ năng vào profile
    @Transactional
    public ProfileSkillDTO addSkillToProfile(Long profileId, AddSkillRequest request) {
        // Kiểm tra profile tồn tại
        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hồ sơ"));

        // Kiểm tra skill tồn tại
        Skill skill = skillRepository.findById(request.getSkillId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy kỹ năng"));

        // Kiểm tra không trùng
        if (profileSkillRepository.existsByProfileIdAndSkillId(profileId, request.getSkillId())) {
            throw new RuntimeException("Kỹ năng này đã được thêm vào hồ sơ");
        }

        // Tạo mới
        ProfileSkill profileSkill = ProfileSkill.builder()
                .profile(profile)
                .skill(skill)
                .level(request.getLevel())
                .build();

        profileSkill = profileSkillRepository.save(profileSkill);

        return ProfileSkillDTO.builder()
                .skillId(skill.getId())
                .skillName(skill.getName())
                .category(skill.getCategory())
                .level(profileSkill.getLevel())
                .build();
    }

    // Cập nhật mức độ kỹ năng
    @Transactional
    public ProfileSkillDTO updateSkillLevel(Long profileId, Long skillId, Integer newLevel) {
        ProfileSkill profileSkill = profileSkillRepository
                .findByProfileIdAndSkillId(profileId, skillId)
                .orElseThrow(() -> new RuntimeException("Kỹ năng không tồn tại trong hồ sơ"));

        profileSkill.setLevel(newLevel);
        profileSkill = profileSkillRepository.save(profileSkill);

        return ProfileSkillDTO.builder()
                .skillId(profileSkill.getSkill().getId())
                .skillName(profileSkill.getSkill().getName())
                .category(profileSkill.getSkill().getCategory())
                .level(profileSkill.getLevel())
                .build();
    }

    // Xóa kỹ năng khỏi profile
    @Transactional
    public void removeSkillFromProfile(Long profileId, Long skillId) {
        if (!profileSkillRepository.existsByProfileIdAndSkillId(profileId, skillId)) {
            throw new RuntimeException("Kỹ năng không tồn tại trong hồ sơ");
        }
        profileSkillRepository.deleteByProfileIdAndSkillId(profileId, skillId);
    }
}