package com.talentlink.talentlinkbackend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "profile_skills")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@IdClass(ProfileSkill.ProfileSkillId.class)
public class ProfileSkill {

    @Id
    @ManyToOne
    @JoinColumn(name = "profile_id", nullable = false)
    private Profile profile;

    @Id
    @ManyToOne
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;

    @Column(nullable = false)
    private Integer level; // 1-5

    // Composite key class
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProfileSkillId implements java.io.Serializable {
        private Long profile;
        private Long skill;
    }
}