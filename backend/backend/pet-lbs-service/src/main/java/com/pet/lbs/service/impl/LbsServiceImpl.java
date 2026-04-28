package com.pet.lbs.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.pet.lbs.config.AmapProperties;
import com.pet.lbs.service.LbsService;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

@Service
public class LbsServiceImpl implements LbsService {

    private final WebClient.Builder webClientBuilder;
    private final AmapProperties amapProperties;

    public LbsServiceImpl(WebClient.Builder webClientBuilder, AmapProperties amapProperties) {
        this.webClientBuilder = webClientBuilder;
        this.amapProperties = amapProperties;
    }

    @Override
    public Map<String, Object> ipLocate(String ip) {
        String url = "https://restapi.amap.com/v3/ip?key=" + amapProperties.getWebKey();
        if (ip != null && !ip.isBlank()) {
            url += "&ip=" + ip;
        }

        JsonNode node = webClientBuilder.build()
                .get()
                .uri(url)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block(Duration.ofSeconds(20));

        Map<String, Object> result = new HashMap<>();
        result.put("raw", node);
        return result;
    }

    @Override
    public Map<String, Object> keywordSearch(String keywords, String city) {
        String url = "https://restapi.amap.com/v3/place/text?key=" + amapProperties.getWebKey()
                + "&keywords=" + keywords
                + "&extensions=all"
                + "&offset=20"
                + "&page=1";

        if (city != null && !city.isBlank()) {
            url += "&city=" + city + "&citylimit=true";
        }

        JsonNode node = webClientBuilder.build()
                .get()
                .uri(url)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block(Duration.ofSeconds(20));

        if (node == null) {
            throw new RuntimeException("高德搜索接口返回为空");
        }

        String status = node.path("status").asText();
        if (!"1".equals(status)) {
            throw new RuntimeException("高德搜索失败：" + node.path("info").asText() + "（" + node.path("infocode").asText() + "）");
        }

        Map<String, Object> result = new HashMap<>();
        result.put("raw", node);
        return result;
    }
    @Override
    public Map<String, Object> drivingRoute(String origin, String destination) {
        String url = "https://restapi.amap.com/v3/direction/driving?key=" + amapProperties.getWebKey()
                + "&origin=" + origin
                + "&destination=" + destination
                + "&extensions=all";

        JsonNode node = webClientBuilder.build()
                .get()
                .uri(url)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block(Duration.ofSeconds(20));

        if (node == null) {
            throw new RuntimeException("高德路线规划接口返回为空");
        }

        String status = node.path("status").asText();
        if (!"1".equals(status)) {
            throw new RuntimeException(
                    "高德路线规划失败：" + node.path("info").asText() + "（" + node.path("infocode").asText() + "）"
            );
        }

        Map<String, Object> result = new HashMap<>();
        result.put("raw", node);
        return result;
    }



}