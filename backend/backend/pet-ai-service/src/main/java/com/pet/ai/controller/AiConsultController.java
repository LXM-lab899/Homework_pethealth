package com.pet.ai.controller;

import com.pet.ai.dto.AiConsultDTO;
import com.pet.ai.entity.AiConsultRecord;
import com.pet.ai.service.AiConsultService;
import com.pet.common.result.Result;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ai")
public class AiConsultController {

    private final AiConsultService aiConsultService;

    public AiConsultController(AiConsultService aiConsultService) {
        this.aiConsultService = aiConsultService;
    }

    @PostMapping("/consult")
    public Result<Map<String, Object>> consult(@RequestHeader("Authorization") String authorization,
                                               @RequestBody @Valid AiConsultDTO dto) {
        String token = authorization.replace("Bearer ", "");
        return Result.success(aiConsultService.consult(token, dto));
    }

    @GetMapping("/history")
    public Result<List<AiConsultRecord>> history(@RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        return Result.success(aiConsultService.listMyConsults(token));
    }
}