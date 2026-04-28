package com.pet.alert.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("alert_message")
public class AlertMessage {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long userId;
    private Long petId;
    private String alertType;
    private String title;
    private String content;
    private LocalDate relatedDate;
    private Integer isRead;
    private LocalDateTime createTime;
}