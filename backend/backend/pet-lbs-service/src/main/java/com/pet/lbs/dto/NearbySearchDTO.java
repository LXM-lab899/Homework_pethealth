package com.pet.lbs.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NearbySearchDTO {

    @NotBlank(message = "经纬度不能为空")
    private String location; // 例如 116.481488,39.990464

    @NotBlank(message = "关键词不能为空")
    private String keywords; // 宠物医院 / 宠物店 / 救助站

    private Integer radius = 3000;

    private String city;

    private Integer page = 1;

    private Integer offset = 10;
}