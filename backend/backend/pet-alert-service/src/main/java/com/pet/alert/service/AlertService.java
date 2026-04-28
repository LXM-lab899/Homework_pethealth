package com.pet.alert.service;

import com.pet.alert.entity.AlertMessage;

import java.util.List;

public interface AlertService {

    void scanAndGenerateAlerts();

    List<AlertMessage> listMyAlerts(String token);

    void markRead(Long id, String token);
}