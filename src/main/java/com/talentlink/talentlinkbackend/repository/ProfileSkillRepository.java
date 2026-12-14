package com.talentlink.talentlinkbackend.repository;

import com.talentlink.talentlinkbackend.entity.ProfileSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProfileSkillRepository extends JpaRepository<ProfileSkill, Long> {

    // Đếm số sinh viên dùng 1 kỹ năng (cho AdminSkillService)
    long countBySkillId(Long skillId);

    // Lấy tất cả kỹ năng của 1 profile
    List<ProfileSkill> findByProfileId(Long profileId);

    // Kiểm tra profile có kỹ năng này không
    boolean existsByProfileIdAndSkillId(Long profileId, Long skillId);

    // Tìm ProfileSkill cụ thể
    Optional<ProfileSkill> findByProfileIdAndSkillId(Long profileId, Long skillId);

    // Xóa kỹ năng khỏi profile
    void deleteByProfileIdAndSkillId(Long profileId, Long skillId);
}