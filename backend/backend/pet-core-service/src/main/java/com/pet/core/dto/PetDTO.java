package com.pet.core.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class PetDTO {

    @NotBlank(message = "宠物名称不能为空")
    private String name;

    private String species;
    private String breed;
    private String gender;
    private LocalDate birthDate;
    private BigDecimal weight;
    private String medicalHistory;
}