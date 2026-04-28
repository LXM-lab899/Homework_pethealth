package com.pet.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("pet_deworm_record")
public class PetDewormRecord {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long petId;
    private String dewormType;
    private LocalDate recordDate;
    private LocalDate nextDate;
    private String remark;
    private LocalDateTime createTime;
}