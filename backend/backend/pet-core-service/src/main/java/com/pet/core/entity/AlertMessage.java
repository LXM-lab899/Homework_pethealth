package com.pet.core.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("alert_message")
public class AlertMessage {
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