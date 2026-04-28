package com.pet.core.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class VaccineRecordDTO {

    @NotNull(message = "宠物ID不能为空")
    private Long petId;

    @NotBlank(message = "疫苗名称不能为空")
    private String vaccineName;

    @NotNull(message = "接种日期不能为空")
    private LocalDate recordDate;

    private LocalDate nextDate;
    private String remark;
}