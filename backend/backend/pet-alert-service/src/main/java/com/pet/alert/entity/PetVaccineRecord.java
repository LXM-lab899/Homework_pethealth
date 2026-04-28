package com.pet.alert.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;

@Data
@TableName("pet_vaccine_record")
public class PetVaccineRecord {
    private Long id;
    private Long petId;
    private String vaccineName;
    private LocalDate recordDate;
    private LocalDate nextDate;
    private String remark;
}