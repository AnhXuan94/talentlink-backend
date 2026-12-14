package com.talentlink.talentlinkbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileUpdateRequest {

    @NotBlank(message = "Họ tên không được để trống")
    @Size(min = 2, max = 100, message = "Họ tên phải từ 2-100 ký tự")
    private String fullName;

    @Past(message = "Ngày sinh không được là ngày trong tương lai")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^(0[3|5|7|8|9])[0-9]{8}$",
            message = "Số điện thoại không hợp lệ (phải bắt đầu bằng 03/05/07/08/09 và có 10 số)")
    private String phone;

    @Size(max = 1000, message = "Giới thiệu tối đa 1000 ký tự")
    private String introduction;

    @Size(max = 100, message = "Vị trí mong muốn tối đa 100 ký tự")
    private String desiredPosition;

    @Size(max = 200, message = "Nơi làm việc mong muốn tối đa 200 ký tự")
    private String desiredLocation;
}