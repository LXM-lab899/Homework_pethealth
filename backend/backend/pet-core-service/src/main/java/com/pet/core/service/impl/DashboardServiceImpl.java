package com.pet.core.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pet.common.util.JwtUtil;
import com.pet.core.entity.*;
import com.pet.core.mapper.*;
import com.pet.core.service.DashboardService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final PetInfoMapper petInfoMapper;
    private final PetWeightRecordMapper weightRecordMapper;
    private final PetVaccineRecordMapper vaccineRecordMapper;
    private final PetDewormRecordMapper dewormRecordMapper;
    private final AiConsultRecordMapper aiConsultRecordMapper;
    private final AlertMessageMapper alertMessageMapper;

    public DashboardServiceImpl(PetInfoMapper petInfoMapper,
                                PetWeightRecordMapper weightRecordMapper,
                                PetVaccineRecordMapper vaccineRecordMapper,
                                PetDewormRecordMapper dewormRecordMapper,
                                AiConsultRecordMapper aiConsultRecordMapper,
                                AlertMessageMapper alertMessageMapper) {
        this.petInfoMapper = petInfoMapper;
        this.weightRecordMapper = weightRecordMapper;
        this.vaccineRecordMapper = vaccineRecordMapper;
        this.dewormRecordMapper = dewormRecordMapper;
        this.aiConsultRecordMapper = aiConsultRecordMapper;
        this.alertMessageMapper = alertMessageMapper;
    }

    @Override
    public Map<String, Object> getDashboardData(String token) {
        Long userId = JwtUtil.getUserId(token);

        List<PetInfo> pets = petInfoMapper.selectList(
                new LambdaQueryWrapper<PetInfo>()
                        .eq(PetInfo::getUserId, userId)
                        .orderByAsc(PetInfo::getId)
        );

        List<Long> petIds = pets.stream().map(PetInfo::getId).toList();

        int petCount = pets.size();

        int unreadAlertCount = Math.toIntExact(alertMessageMapper.selectCount(
                new LambdaQueryWrapper<AlertMessage>()
                        .eq(AlertMessage::getUserId, userId)
                        .eq(AlertMessage::getIsRead, 0)
        ));

        int aiConsultCount = Math.toIntExact(aiConsultRecordMapper.selectCount(
                new LambdaQueryWrapper<AiConsultRecord>()
                        .eq(AiConsultRecord::getUserId, userId)
        ));

        int weightCount = petIds.isEmpty() ? 0 : Math.toIntExact(weightRecordMapper.selectCount(
                new LambdaQueryWrapper<PetWeightRecord>()
                        .in(PetWeightRecord::getPetId, petIds)
        ));

        int vaccineCount = petIds.isEmpty() ? 0 : Math.toIntExact(vaccineRecordMapper.selectCount(
                new LambdaQueryWrapper<PetVaccineRecord>()
                        .in(PetVaccineRecord::getPetId, petIds)
        ));

        int dewormCount = petIds.isEmpty() ? 0 : Math.toIntExact(dewormRecordMapper.selectCount(
                new LambdaQueryWrapper<PetDewormRecord>()
                        .in(PetDewormRecord::getPetId, petIds)
        ));

        List<String> petNames = new ArrayList<>();
        List<Object> latestWeights = new ArrayList<>();
        List<Integer> weightRecordCounts = new ArrayList<>();
        List<Integer> vaccineRecordCounts = new ArrayList<>();
        List<Integer> dewormRecordCounts = new ArrayList<>();

        for (PetInfo pet : pets) {
            petNames.add(pet.getName());
            latestWeights.add(pet.getWeight());

            int petWeightCount = Math.toIntExact(weightRecordMapper.selectCount(
                    new LambdaQueryWrapper<PetWeightRecord>()
                            .eq(PetWeightRecord::getPetId, pet.getId())
            ));

            int petVaccineCount = Math.toIntExact(vaccineRecordMapper.selectCount(
                    new LambdaQueryWrapper<PetVaccineRecord>()
                            .eq(PetVaccineRecord::getPetId, pet.getId())
            ));

            int petDewormCount = Math.toIntExact(dewormRecordMapper.selectCount(
                    new LambdaQueryWrapper<PetDewormRecord>()
                            .eq(PetDewormRecord::getPetId, pet.getId())
            ));

            weightRecordCounts.add(petWeightCount);
            vaccineRecordCounts.add(petVaccineCount);
            dewormRecordCounts.add(petDewormCount);
        }

        List<String> recent7Days = new ArrayList<>();
        List<Integer> aiTrend = new ArrayList<>();

        for (int i = 6; i >= 0; i--) {
            LocalDate day = LocalDate.now().minusDays(i);
            LocalDateTime start = day.atStartOfDay();
            LocalDateTime end = day.plusDays(1).atStartOfDay();

            int count = Math.toIntExact(aiConsultRecordMapper.selectCount(
                    new LambdaQueryWrapper<AiConsultRecord>()
                            .eq(AiConsultRecord::getUserId, userId)
                            .ge(AiConsultRecord::getCreateTime, start)
                            .lt(AiConsultRecord::getCreateTime, end)
            ));

            recent7Days.add(day.toString());
            aiTrend.add(count);
        }

        Map<String, Object> cards = new HashMap<>();
        cards.put("petCount", petCount);
        cards.put("unreadAlertCount", unreadAlertCount);
        cards.put("aiConsultCount", aiConsultCount);
        cards.put("weightCount", weightCount);
        cards.put("vaccineCount", vaccineCount);
        cards.put("dewormCount", dewormCount);

        Map<String, Object> latestWeightChart = new HashMap<>();
        latestWeightChart.put("petNames", petNames);
        latestWeightChart.put("weights", latestWeights);

        Map<String, Object> healthDistributionChart = new HashMap<>();
        healthDistributionChart.put("petNames", petNames);
        healthDistributionChart.put("weightCounts", weightRecordCounts);
        healthDistributionChart.put("vaccineCounts", vaccineRecordCounts);
        healthDistributionChart.put("dewormCounts", dewormRecordCounts);

        Map<String, Object> aiTrendChart = new HashMap<>();
        aiTrendChart.put("dates", recent7Days);
        aiTrendChart.put("counts", aiTrend);

        Map<String, Object> result = new HashMap<>();
        result.put("cards", cards);
        result.put("latestWeightChart", latestWeightChart);
        result.put("healthDistributionChart", healthDistributionChart);
        result.put("aiTrendChart", aiTrendChart);

        return result;
    }
}