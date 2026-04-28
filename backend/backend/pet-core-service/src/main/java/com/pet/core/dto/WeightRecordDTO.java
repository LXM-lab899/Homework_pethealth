package com.pet.core.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class WeightRecordDTO {

    @NotNull(message = "宠物ID不能为空")
    private Long petId;

    @NotNull(message = "记录日期不能为空")
    private LocalDate recordDate;

    @NotNull(message = "体重不能为空")
    private BigDecimal weight;

    private String remark;
}