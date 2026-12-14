package com.talentlink.talentlinkbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectRequest {

    private Long id; // null = thêm mới, có giá trị = sửa

    @NotBlank(message = "Tên dự án không được để trống")
    @Size(max = 200, message = "Tên dự án tối đa 200 ký tự")
    private String name;

    @Size(max = 100, message = "Vai trò tối đa 100 ký tự")
    private String role;

    @Size(max = 255, message = "Công nghệ tối đa 255 ký tự")
    private String technologies;

    @NotBlank(message = "Link GitHub không được để trống")
    @Pattern(regexp = "^https?:\\/\\/.+", message = "Link GitHub phải là URL hợp lệ (bắt đầu bằng http:// hoặc https://)")
    private String githubUrl;

    @Pattern(regexp = "^$|^https?:\\/\\/.+", message = "Link demo phải là URL hợp lệ (bắt đầu bằng http:// hoặc https://)")
    private String demoUrl;

    @Size(max = 2000, message = "Mô tả tối đa 2000 ký tự")
    private String description;
}