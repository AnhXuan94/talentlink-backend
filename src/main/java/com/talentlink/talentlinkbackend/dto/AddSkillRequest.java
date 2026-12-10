package com.talentlink.talentlinkbackend.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddSkillRequest {

    @NotNull(message = "Skill ID không được để trống")
    private Long skillId;

    @NotNull(message = "Mức độ không được để trống")
    @Min(value = 1, message = "Mức độ tối thiểu là 1")
    @Max(value = 5, message = "Mức độ tối đa là 5")
    private Integer level;
}