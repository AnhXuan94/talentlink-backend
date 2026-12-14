package com.talentlink.talentlinkbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyRequest {

    @NotBlank(message = "Tên công ty không được để trống")
    @Size(max = 200, message = "Tên công ty tối đa 200 ký tự")
    private String name;

    @Size(max = 100, message = "Lĩnh vực tối đa 100 ký tự")
    private String industry;

    @Size(max = 50, message = "Quy mô tối đa 50 ký tự")
    private String size;

    @Size(max = 500, message = "Địa chỉ tối đa 500 ký tự")
    private String address;

    @Size(max = 255, message = "Website tối đa 255 ký tự")
    private String website;

    @Size(max = 2000, message = "Giới thiệu tối đa 2000 ký tự")
    private String description;
}