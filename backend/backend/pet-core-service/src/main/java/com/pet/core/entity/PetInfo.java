//创建实体类
package com.pet.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("pet_info")
public class PetInfo {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;
    private String name;
    private String species;
    private String breed;
    private String gender;
    private LocalDate birthDate;
    private BigDecimal weight;
    private String medicalHistory;

    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}