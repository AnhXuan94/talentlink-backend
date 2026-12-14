package com.talentlink.talentlinkbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SkillRequest {

    private Long id; // null = thêm mới, có giá trị = sửa

    @NotBlank(message = "Tên kỹ năng không được để trống")
    @Size(min = 2, max = 100, message = "Tên kỹ năng phải từ 2-100 ký tự")
    private String name;

    @NotBlank(message = "Nhóm kỹ năng không được để trống")
    private String category;
}