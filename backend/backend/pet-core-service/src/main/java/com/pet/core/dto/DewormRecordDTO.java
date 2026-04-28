package com.pet.core.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class DewormRecordDTO {

    @NotNull(message = "宠物ID不能为空")
    private Long petId;

    @NotBlank(message = "驱虫类型不能为空")
    private String dewormType;

    @NotNull(message = "驱虫日期不能为空")
    private LocalDate recordDate;

    private LocalDate nextDate;
    private String remark;
}