package com.pet.ai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AiConsultDTO {

    @NotNull(message = "宠物ID不能为空")
    private Long petId;

    @NotBlank(message = "症状描述不能为空")
    private String symptomText;
}