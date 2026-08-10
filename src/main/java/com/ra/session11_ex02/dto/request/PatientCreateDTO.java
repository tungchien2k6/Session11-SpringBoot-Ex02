package com.ra.session11_ex02.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PatientCreateDTO {
    @NotBlank(message = "Tên bệnh nhân không được để trống")
    private String fullName;

    @NotNull(message = "Tuổi không được để trống")
    private Integer age;
}