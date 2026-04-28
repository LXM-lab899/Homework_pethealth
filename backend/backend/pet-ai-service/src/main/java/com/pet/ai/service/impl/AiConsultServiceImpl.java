package com.pet.ai.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.pet.ai.config.AiModelProperties;
import com.pet.ai.dto.AiConsultDTO;
import com.pet.ai.entity.AiConsultRecord;
import com.pet.ai.entity.PetInfo;
import com.pet.ai.mapper.AiConsultRecordMapper;
import com.pet.ai.mapper.PetInfoMapper;
import com.pet.ai.service.AiConsultService;
import com.pet.common.util.JwtUtil;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RefreshScope
public class AiConsultServiceImpl implements AiConsultService {

    private final AiConsultRecordMapper aiConsultRecordMapper;
    private final PetInfoMapper petInfoMapper;
    private final WebClient.Builder webClientBuilder;
    private final AiModelProperties aiModelProperties;

    public AiConsultServiceImpl(AiConsultRecordMapper aiConsultRecordMapper,
                                PetInfoMapper petInfoMapper,
                                WebClient.Builder webClientBuilder,
                                AiModelProperties aiModelProperties) {
        this.aiConsultRecordMapper = aiConsultRecordMapper;
        this.petInfoMapper = petInfoMapper;
        this.webClientBuilder = webClientBuilder;
        this.aiModelProperties = aiModelProperties;
    }

    @Override
    public Map<String, Object> consult(String token, AiConsultDTO dto) {
        Long userId = JwtUtil.getUserId(token);

        PetInfo pet = petInfoMapper.selectById(dto.getPetId());
        if (pet == null) {
            throw new RuntimeException("宠物不存在");
        }
        if (!pet.getUserId().equals(userId)) {
            throw new RuntimeException("无权为该宠物发起问诊");
        }

        String aiReply = callQwen(pet.getName(), dto.getSymptomText());

        AiConsultRecord record = new AiConsultRecord();
        record.setUserId(userId);
        record.setPetId(dto.getPetId());
        record.setPetName(pet.getName());
        record.setSymptomText(dto.getSymptomText());
        record.setAiResponse(aiReply);
        aiConsultRecordMapper.insert(record);

        Map<String, Object> result = new HashMap<>();
        result.put("petName", pet.getName());
        result.put("symptomText", dto.getSymptomText());
        result.put("aiResponse", aiReply);
        return result;
    }

    @Override
    public List<AiConsultRecord> listMyConsults(String token) {
        Long userId = JwtUtil.getUserId(token);
        return aiConsultRecordMapper.selectList(
                new LambdaQueryWrapper<AiConsultRecord>()
                        .eq(AiConsultRecord::getUserId, userId)
                        .orderByDesc(AiConsultRecord::getCreateTime)
                        .orderByDesc(AiConsultRecord::getId)
        );
    }

    private String callQwen(String petName, String symptomText) {
        if (aiModelProperties.getApiKey() == null || aiModelProperties.getApiKey().isBlank()) {
            throw new RuntimeException("AI API Key 未配置，请检查 Nacos 配置");
        }
        if (aiModelProperties.getBaseUrl() == null || aiModelProperties.getBaseUrl().isBlank()) {
            throw new RuntimeException("AI baseUrl 未配置，请检查 Nacos 配置");
        }
        if (aiModelProperties.getModel() == null || aiModelProperties.getModel().isBlank()) {
            throw new RuntimeException("AI model 未配置，请检查 Nacos 配置");
        }

        Map<String, Object> systemMessage = Map.of(
                "role", "system",
                "content", aiModelProperties.getSystemPrompt()
        );

        Map<String, Object> userMessage = Map.of(
                "role", "user",
                "content", "宠物名称：" + petName + "\n症状描述：" + symptomText
        );

        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", aiModelProperties.getModel());
        requestBody.put("messages", List.of(systemMessage, userMessage));
        requestBody.put("temperature", aiModelProperties.getTemperature() == null ? 0.2 : aiModelProperties.getTemperature());

        JsonNode responseNode = webClientBuilder.build()
                .post()
                .uri(aiModelProperties.getBaseUrl() + "/chat/completions")
                .contentType(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + aiModelProperties.getApiKey())
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block(Duration.ofSeconds(60));

        if (responseNode == null) {
            throw new RuntimeException("AI 接口返回为空");
        }

        JsonNode choices = responseNode.get("choices");
        if (choices == null || !choices.isArray() || choices.isEmpty()) {
            throw new RuntimeException("AI 接口返回格式异常：" + responseNode);
        }

        JsonNode contentNode = choices.get(0).path("message").path("content");
        if (contentNode.isMissingNode() || contentNode.asText().isBlank()) {
            throw new RuntimeException("AI 回复内容为空");
        }

        return contentNode.asText();
    }
}