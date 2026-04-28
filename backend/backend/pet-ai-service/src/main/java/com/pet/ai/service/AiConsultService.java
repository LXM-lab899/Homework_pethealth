package com.pet.ai.service;

import com.pet.ai.dto.AiConsultDTO;
import com.pet.ai.entity.AiConsultRecord;

import java.util.List;
import java.util.Map;

public interface AiConsultService {
    Map<String, Object> consult(String token, AiConsultDTO dto);
    List<AiConsultRecord> listMyConsults(String token);
}