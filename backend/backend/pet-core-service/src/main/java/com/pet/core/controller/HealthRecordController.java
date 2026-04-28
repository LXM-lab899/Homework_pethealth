package com.pet.core.controller;

import com.pet.common.result.Result;
import com.pet.core.dto.DewormRecordDTO;
import com.pet.core.dto.VaccineRecordDTO;
import com.pet.core.dto.WeightRecordDTO;
import com.pet.core.entity.PetDewormRecord;
import com.pet.core.entity.PetVaccineRecord;
import com.pet.core.entity.PetWeightRecord;
import com.pet.core.service.HealthRecordService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/health")
public class HealthRecordController {

    private final HealthRecordService healthRecordService;

    public HealthRecordController(HealthRecordService healthRecordService) {
        this.healthRecordService = healthRecordService;
    }

    @PostMapping("/weight")
    public Result<String> addWeight(@RequestHeader("Authorization") String authorization,
                                    @RequestBody @Valid WeightRecordDTO dto) {
        String token = authorization.replace("Bearer ", "");
        healthRecordService.addWeightRecord(token, dto);
        return Result.success("新增体重记录成功");
    }

    @PutMapping("/weight/{id}")
    public Result<String> updateWeight(@PathVariable Long id,
                                       @RequestHeader("Authorization") String authorization,
                                       @RequestBody @Valid WeightRecordDTO dto) {
        String token = authorization.replace("Bearer ", "");
        healthRecordService.updateWeightRecord(id, token, dto);
        return Result.success("修改体重记录成功");
    }

    @DeleteMapping("/weight/{id}")
    public Result<String> deleteWeight(@PathVariable Long id,
                                       @RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        healthRecordService.deleteWeightRecord(id, token);
        return Result.success("删除体重记录成功");
    }

    @PostMapping("/vaccine")
    public Result<String> addVaccine(@RequestHeader("Authorization") String authorization,
                                     @RequestBody @Valid VaccineRecordDTO dto) {
        String token = authorization.replace("Bearer ", "");
        healthRecordService.addVaccineRecord(token, dto);
        return Result.success("新增疫苗记录成功");
    }

    @PutMapping("/vaccine/{id}")
    public Result<String> updateVaccine(@PathVariable Long id,
                                        @RequestHeader("Authorization") String authorization,
                                        @RequestBody @Valid VaccineRecordDTO dto) {
        String token = authorization.replace("Bearer ", "");
        healthRecordService.updateVaccineRecord(id, token, dto);
        return Result.success("修改疫苗记录成功");
    }

    @DeleteMapping("/vaccine/{id}")
    public Result<String> deleteVaccine(@PathVariable Long id,
                                        @RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        healthRecordService.deleteVaccineRecord(id, token);
        return Result.success("删除疫苗记录成功");
    }

    @PostMapping("/deworm")
    public Result<String> addDeworm(@RequestHeader("Authorization") String authorization,
                                    @RequestBody @Valid DewormRecordDTO dto) {
        String token = authorization.replace("Bearer ", "");
        healthRecordService.addDewormRecord(token, dto);
        return Result.success("新增驱虫记录成功");
    }

    @PutMapping("/deworm/{id}")
    public Result<String> updateDeworm(@PathVariable Long id,
                                       @RequestHeader("Authorization") String authorization,
                                       @RequestBody @Valid DewormRecordDTO dto) {
        String token = authorization.replace("Bearer ", "");
        healthRecordService.updateDewormRecord(id, token, dto);
        return Result.success("修改驱虫记录成功");
    }

    @DeleteMapping("/deworm/{id}")
    public Result<String> deleteDeworm(@PathVariable Long id,
                                       @RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        healthRecordService.deleteDewormRecord(id, token);
        return Result.success("删除驱虫记录成功");
    }

    @GetMapping("/weight/{petId}")
    public Result<List<PetWeightRecord>> listWeight(@PathVariable Long petId,
                                                    @RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        return Result.success(healthRecordService.listWeightRecords(petId, token));
    }

    @GetMapping("/vaccine/{petId}")
    public Result<List<PetVaccineRecord>> listVaccine(@PathVariable Long petId,
                                                      @RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        return Result.success(healthRecordService.listVaccineRecords(petId, token));
    }

    @GetMapping("/deworm/{petId}")
    public Result<List<PetDewormRecord>> listDeworm(@PathVariable Long petId,
                                                    @RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        return Result.success(healthRecordService.listDewormRecords(petId, token));
    }

    @GetMapping("/overview/{petId}")
    public Result<Map<String, Object>> overview(@PathVariable Long petId,
                                                @RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        return Result.success(healthRecordService.getHealthOverview(petId, token));
    }
}