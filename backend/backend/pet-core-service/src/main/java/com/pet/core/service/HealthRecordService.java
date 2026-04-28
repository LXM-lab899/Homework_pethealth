package com.pet.core.service;

import com.pet.core.dto.DewormRecordDTO;
import com.pet.core.dto.VaccineRecordDTO;
import com.pet.core.dto.WeightRecordDTO;
import com.pet.core.entity.PetDewormRecord;
import com.pet.core.entity.PetVaccineRecord;
import com.pet.core.entity.PetWeightRecord;

import java.util.List;
import java.util.Map;

public interface HealthRecordService {

    void addWeightRecord(String token, WeightRecordDTO dto);
    void updateWeightRecord(Long id, String token, WeightRecordDTO dto);
    void deleteWeightRecord(Long id, String token);

    void addVaccineRecord(String token, VaccineRecordDTO dto);
    void updateVaccineRecord(Long id, String token, VaccineRecordDTO dto);
    void deleteVaccineRecord(Long id, String token);

    void addDewormRecord(String token, DewormRecordDTO dto);
    void updateDewormRecord(Long id, String token, DewormRecordDTO dto);
    void deleteDewormRecord(Long id, String token);

    List<PetWeightRecord> listWeightRecords(Long petId, String token);
    List<PetVaccineRecord> listVaccineRecords(Long petId, String token);
    List<PetDewormRecord> listDewormRecords(Long petId, String token);

    Map<String, Object> getHealthOverview(Long petId, String token);
}