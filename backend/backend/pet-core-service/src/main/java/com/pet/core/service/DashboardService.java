package com.pet.core.service;

import java.util.Map;

public interface DashboardService {
    Map<String, Object> getDashboardData(String token);
}