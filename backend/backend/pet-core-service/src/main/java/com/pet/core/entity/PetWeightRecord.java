package com.pet.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("pet_weight_record")
public class PetWeightRecord {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long petId;
    private LocalDate recordDate;
    private BigDecimal weight;
    private String remark;
    private LocalDateTime createTime;
}