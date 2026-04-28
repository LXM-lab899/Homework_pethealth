package com.pet.alert.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("pet_info")
public class PetInfo {
    private Long id;
    private Long userId;
    private String name;
}