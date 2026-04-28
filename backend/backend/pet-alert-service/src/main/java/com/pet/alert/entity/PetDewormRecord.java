package com.pet.alert.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;

@Data
@TableName("pet_deworm_record")
public class PetDewormRecord {
    private Long id;
    private Long petId;
    private String dewormType;
    private LocalDate recordDate;
    private LocalDate nextDate;
    private String remark;
}