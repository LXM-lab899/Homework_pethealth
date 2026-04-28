package com.pet.lbs.service;

import java.util.Map;

public interface LbsService {
    Map<String, Object> ipLocate(String ip);
    Map<String, Object> keywordSearch(String keywords, String city);
    Map<String, Object> drivingRoute(String origin, String destination);
}