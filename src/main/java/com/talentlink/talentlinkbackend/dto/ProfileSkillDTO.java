package com.talentlink.talentlinkbackend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileSkillDTO {

    private Long skillId;
    private String skillName;
    private String category;
    private Integer level; // 1-5

    // Mô tả mức độ
    public String getLevelDescription() {
        if (level == null) return "";
        switch (level) {
            case 1: return "Beginner - Mới bắt đầu";
            case 2: return "Elementary - Cơ bản";
            case 3: return "Intermediate - Trung bình";
            case 4: return "Advanced - Nâng cao";
            case 5: return "Expert - Chuyên gia";
            default: return "";
        }
    }
}