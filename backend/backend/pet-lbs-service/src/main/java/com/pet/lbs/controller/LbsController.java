package com.pet.lbs.controller;

import com.pet.common.result.Result;
import com.pet.lbs.service.LbsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Map;

@RestController
@RequestMapping("/lbs")
public class LbsController {

    private final LbsService lbsService;

    public LbsController(LbsService lbsService) {
        this.lbsService = lbsService;
    }

    @GetMapping("/ip-location")
    public Result<Map<String, Object>> ipLocation(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return Result.success(lbsService.ipLocate(ip));
    }

    @GetMapping("/search")
    public Result<Map<String, Object>> search(String keywords, String city) {
        return Result.success(lbsService.keywordSearch(keywords, city));
    }

    @GetMapping("/route/driving")
    public Result<Map<String, Object>> driving(String origin, String destination) {
        return Result.success(lbsService.drivingRoute(origin, destination));
    }
}