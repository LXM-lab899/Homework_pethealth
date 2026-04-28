package com.pet.core.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("ai_consult_record")
public class AiConsultRecord {
    private Long id;
    private Long userId;
    private Long petId;
    private String petName;
    private String symptomText;
    private String aiResponse;
    private LocalDateTime createTime;
}