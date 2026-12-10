package com.talentlink.talentlinkbackend.repository;

import com.talentlink.talentlinkbackend.entity.ProfileSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProfileSkillRepository extends JpaRepository<ProfileSkill, ProfileSkill.ProfileSkillId> {

    List<ProfileSkill> findByProfileId(Long profileId);

    Optional<ProfileSkill> findByProfileIdAndSkillId(Long profileId, Long skillId);

    boolean existsByProfileIdAndSkillId(Long profileId, Long skillId);

    void deleteByProfileIdAndSkillId(Long profileId, Long skillId);

    // Lấy kỹ năng theo nhóm (category)
    @Query("SELECT ps FROM ProfileSkill ps JOIN ps.skill s WHERE ps.profile.id = :profileId AND s.category = :category ORDER BY ps.level DESC")
    List<ProfileSkill> findByProfileIdAndCategory(@Param("profileId") Long profileId, @Param("category") String category);
}