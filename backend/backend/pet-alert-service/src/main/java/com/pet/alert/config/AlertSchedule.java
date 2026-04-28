package com.pet.alert.config;

import com.pet.alert.service.AlertService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AlertSchedule {

    private final AlertService alertService;

    public AlertSchedule(AlertService alertService) {
        this.alertService = alertService;
    }

    @Scheduled(cron = "0 0 8 * * ?")
    public void dailyScan() {
        alertService.scanAndGenerateAlerts();
    }
}