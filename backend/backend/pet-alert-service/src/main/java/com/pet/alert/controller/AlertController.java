package com.pet.alert.controller;

import com.pet.alert.entity.AlertMessage;
import com.pet.alert.service.AlertService;
import com.pet.common.result.Result;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alerts")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @PostMapping("/scan")
    public Result<String> scan() {
        alertService.scanAndGenerateAlerts();
        return Result.success("扫描并生成提醒成功");
    }

    @GetMapping("/my")
    public Result<List<AlertMessage>> myAlerts(@RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        return Result.success(alertService.listMyAlerts(token));
    }

    @PutMapping("/{id}/read")
    public Result<String> markRead(@PathVariable Long id,
                                   @RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        alertService.markRead(id, token);
        return Result.success("标记已读成功");
    }
}