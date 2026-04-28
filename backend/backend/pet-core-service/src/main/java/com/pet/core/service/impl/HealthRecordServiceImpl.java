package com.pet.core.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pet.common.util.JwtUtil;
import com.pet.core.dto.DewormRecordDTO;
import com.pet.core.dto.VaccineRecordDTO;
import com.pet.core.dto.WeightRecordDTO;
import com.pet.core.entity.PetDewormRecord;
import com.pet.core.entity.PetInfo;
import com.pet.core.entity.PetVaccineRecord;
import com.pet.core.entity.PetWeightRecord;
import com.pet.core.mapper.PetDewormRecordMapper;
import com.pet.core.mapper.PetInfoMapper;
import com.pet.core.mapper.PetVaccineRecordMapper;
import com.pet.core.mapper.PetWeightRecordMapper;
import com.pet.core.service.HealthRecordService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class HealthRecordServiceImpl implements HealthRecordService {

    private final PetInfoMapper petInfoMapper;
    private final PetWeightRecordMapper weightRecordMapper;
    private final PetVaccineRecordMapper vaccineRecordMapper;
    private final PetDewormRecordMapper dewormRecordMapper;

    public HealthRecordServiceImpl(PetInfoMapper petInfoMapper,
                                   PetWeightRecordMapper weightRecordMapper,
                                   PetVaccineRecordMapper vaccineRecordMapper,
                                   PetDewormRecordMapper dewormRecordMapper) {
        this.petInfoMapper = petInfoMapper;
        this.weightRecordMapper = weightRecordMapper;
        this.vaccineRecordMapper = vaccineRecordMapper;
        this.dewormRecordMapper = dewormRecordMapper;
    }

    private PetInfo checkPetOwner(Long petId, String token) {
        Long userId = JwtUtil.getUserId(token);
        PetInfo pet = petInfoMapper.selectById(petId);
        if (pet == null) {
            throw new RuntimeException("宠物不存在");
        }
        if (!pet.getUserId().equals(userId)) {
            throw new RuntimeException("无权操作该宠物");
        }
        return pet;
    }

    private void syncPetWeight(Long petId) {
        PetInfo pet = petInfoMapper.selectById(petId);
        if (pet == null) {
            return;
        }

        PetWeightRecord latest = weightRecordMapper.selectOne(
                new LambdaQueryWrapper<PetWeightRecord>()
                        .eq(PetWeightRecord::getPetId, petId)
                        .orderByDesc(PetWeightRecord::getRecordDate)
                        .orderByDesc(PetWeightRecord::getId)
                        .last("limit 1")
        );

        BigDecimal newWeight = latest == null ? null : latest.getWeight();
        pet.setWeight(newWeight);
        petInfoMapper.updateById(pet);
    }

    @Override
    public void addWeightRecord(String token, WeightRecordDTO dto) {
        checkPetOwner(dto.getPetId(), token);

        PetWeightRecord record = new PetWeightRecord();
        record.setPetId(dto.getPetId());
        record.setRecordDate(dto.getRecordDate());
        record.setWeight(dto.getWeight());
        record.setRemark(dto.getRemark());
        weightRecordMapper.insert(record);

        syncPetWeight(dto.getPetId());
    }

    @Override
    public void updateWeightRecord(Long id, String token, WeightRecordDTO dto) {
        PetWeightRecord record = weightRecordMapper.selectById(id);
        if (record == null) {
            throw new RuntimeException("体重记录不存在");
        }

        checkPetOwner(record.getPetId(), token);

        record.setRecordDate(dto.getRecordDate());
        record.setWeight(dto.getWeight());
        record.setRemark(dto.getRemark());
        weightRecordMapper.updateById(record);

        syncPetWeight(record.getPetId());
    }

    @Override
    public void deleteWeightRecord(Long id, String token) {
        PetWeightRecord record = weightRecordMapper.selectById(id);
        if (record == null) {
            throw new RuntimeException("体重记录不存在");
        }

        checkPetOwner(record.getPetId(), token);

        Long petId = record.getPetId();
        weightRecordMapper.deleteById(id);
        syncPetWeight(petId);
    }

    @Override
    public void addVaccineRecord(String token, VaccineRecordDTO dto) {
        checkPetOwner(dto.getPetId(), token);

        PetVaccineRecord record = new PetVaccineRecord();
        record.setPetId(dto.getPetId());
        record.setVaccineName(dto.getVaccineName());
        record.setRecordDate(dto.getRecordDate());
        record.setNextDate(dto.getNextDate());
        record.setRemark(dto.getRemark());
        vaccineRecordMapper.insert(record);
    }

    @Override
    public void updateVaccineRecord(Long id, String token, VaccineRecordDTO dto) {
        PetVaccineRecord record = vaccineRecordMapper.selectById(id);
        if (record == null) {
            throw new RuntimeException("疫苗记录不存在");
        }

        checkPetOwner(record.getPetId(), token);

        record.setVaccineName(dto.getVaccineName());
        record.setRecordDate(dto.getRecordDate());
        record.setNextDate(dto.getNextDate());
        record.setRemark(dto.getRemark());
        vaccineRecordMapper.updateById(record);
    }

    @Override
    public void deleteVaccineRecord(Long id, String token) {
        PetVaccineRecord record = vaccineRecordMapper.selectById(id);
        if (record == null) {
            throw new RuntimeException("疫苗记录不存在");
        }

        checkPetOwner(record.getPetId(), token);
        vaccineRecordMapper.deleteById(id);
    }

    @Override
    public void addDewormRecord(String token, DewormRecordDTO dto) {
        checkPetOwner(dto.getPetId(), token);

        PetDewormRecord record = new PetDewormRecord();
        record.setPetId(dto.getPetId());
        record.setDewormType(dto.getDewormType());
        record.setRecordDate(dto.getRecordDate());
        record.setNextDate(dto.getNextDate());
        record.setRemark(dto.getRemark());
        dewormRecordMapper.insert(record);
    }

    @Override
    public void updateDewormRecord(Long id, String token, DewormRecordDTO dto) {
        PetDewormRecord record = dewormRecordMapper.selectById(id);
        if (record == null) {
            throw new RuntimeException("驱虫记录不存在");
        }

        checkPetOwner(record.getPetId(), token);

        record.setDewormType(dto.getDewormType());
        record.setRecordDate(dto.getRecordDate());
        record.setNextDate(dto.getNextDate());
        record.setRemark(dto.getRemark());
        dewormRecordMapper.updateById(record);
    }

    @Override
    public void deleteDewormRecord(Long id, String token) {
        PetDewormRecord record = dewormRecordMapper.selectById(id);
        if (record == null) {
            throw new RuntimeException("驱虫记录不存在");
        }

        checkPetOwner(record.getPetId(), token);
        dewormRecordMapper.deleteById(id);
    }

    @Override
    public List<PetWeightRecord> listWeightRecords(Long petId, String token) {
        checkPetOwner(petId, token);
        return weightRecordMapper.selectList(
                new LambdaQueryWrapper<PetWeightRecord>()
                        .eq(PetWeightRecord::getPetId, petId)
                        .orderByDesc(PetWeightRecord::getRecordDate)
                        .orderByDesc(PetWeightRecord::getId)
        );
    }

    @Override
    public List<PetVaccineRecord> listVaccineRecords(Long petId, String token) {
        checkPetOwner(petId, token);
        return vaccineRecordMapper.selectList(
                new LambdaQueryWrapper<PetVaccineRecord>()
                        .eq(PetVaccineRecord::getPetId, petId)
                        .orderByDesc(PetVaccineRecord::getRecordDate)
                        .orderByDesc(PetVaccineRecord::getId)
        );
    }

    @Override
    public List<PetDewormRecord> listDewormRecords(Long petId, String token) {
        checkPetOwner(petId, token);
        return dewormRecordMapper.selectList(
                new LambdaQueryWrapper<PetDewormRecord>()
                        .eq(PetDewormRecord::getPetId, petId)
                        .orderByDesc(PetDewormRecord::getRecordDate)
                        .orderByDesc(PetDewormRecord::getId)
        );
    }

    @Override
    public Map<String, Object> getHealthOverview(Long petId, String token) {
        checkPetOwner(petId, token);

        List<PetWeightRecord> weights = listWeightRecords(petId, token);
        List<PetVaccineRecord> vaccines = listVaccineRecords(petId, token);
        List<PetDewormRecord> deworms = listDewormRecords(petId, token);

        Map<String, Object> result = new HashMap<>();
        result.put("weightRecords", weights);
        result.put("vaccineRecords", vaccines);
        result.put("dewormRecords", deworms);
        result.put("latestWeight", weights.isEmpty() ? null : weights.get(0));
        result.put("latestVaccine", vaccines.isEmpty() ? null : vaccines.get(0));
        result.put("latestDeworm", deworms.isEmpty() ? null : deworms.get(0));
        return result;
    }
}