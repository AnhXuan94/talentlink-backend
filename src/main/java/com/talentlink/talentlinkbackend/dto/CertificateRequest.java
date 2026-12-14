package com.talentlink.talentlinkbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificateRequest {

    private Long id;

    @NotBlank(message = "Tên chứng chỉ không được để trống")
    @Size(max = 200, message = "Tên tối đa 200 ký tự")
    private String name;

    @Size(max = 200, message = "Đơn vị cấp tối đa 200 ký tự")
    private String issuer;

    private LocalDate issueDate;
}