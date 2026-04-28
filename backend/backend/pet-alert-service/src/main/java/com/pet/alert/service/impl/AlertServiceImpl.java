package com.pet.alert.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pet.alert.entity.*;
import com.pet.alert.mapper.*;
import com.pet.alert.service.AlertService;
import com.pet.common.util.JwtUtil;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AlertServiceImpl implements AlertService {

    private final AlertMessageMapper alertMessageMapper;
    private final PetInfoMapper petInfoMapper;
    private final PetVaccineRecordMapper vaccineRecordMapper;
    private final PetDewormRecordMapper dewormRecordMapper;

    public AlertServiceImpl(AlertMessageMapper alertMessageMapper,
                            PetInfoMapper petInfoMapper,
                            PetVaccineRecordMapper vaccineRecordMapper,
                            PetDewormRecordMapper dewormRecordMapper) {
        this.alertMessageMapper = alertMessageMapper;
        this.petInfoMapper = petInfoMapper;
        this.vaccineRecordMapper = vaccineRecordMapper;
        this.dewormRecordMapper = dewormRecordMapper;
    }

    @Override
    public void scanAndGenerateAlerts() {
        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusDays(7);

        List<PetVaccineRecord> vaccineList = vaccineRecordMapper.selectList(
                new LambdaQueryWrapper<PetVaccineRecord>()
                        .between(PetVaccineRecord::getNextDate, today, endDate)
        );

        for (PetVaccineRecord record : vaccineList) {
            PetInfo pet = petInfoMapper.selectById(record.getPetId());
            if (pet == null) {
                continue;
            }

            boolean exists = alertMessageMapper.selectCount(
                    new LambdaQueryWrapper<AlertMessage>()
                            .eq(AlertMessage::getUserId, pet.getUserId())
                            .eq(AlertMessage::getPetId, pet.getId())
                            .eq(AlertMessage::getAlertType, "VACCINE")
                            .eq(AlertMessage::getRelatedDate, record.getNextDate())
                            .eq(AlertMessage::getTitle, "疫苗到期提醒")
            ) > 0;

            if (!exists) {
                AlertMessage msg = new AlertMessage();
                msg.setUserId(pet.getUserId());
                msg.setPetId(pet.getId());
                msg.setAlertType("VACCINE");
                msg.setTitle("疫苗到期提醒");
                msg.setContent("宠物【" + pet.getName() + "】的疫苗【" + record.getVaccineName() + "】将在 "
                        + record.getNextDate() + " 到期，请及时安排接种。");
                msg.setRelatedDate(record.getNextDate());
                msg.setIsRead(0);
                alertMessageMapper.insert(msg);
            }
        }

        List<PetDewormRecord> dewormList = dewormRecordMapper.selectList(
                new LambdaQueryWrapper<PetDewormRecord>()
                        .between(PetDewormRecord::getNextDate, today, endDate)
        );

        for (PetDewormRecord record : dewormList) {
            PetInfo pet = petInfoMapper.selectById(record.getPetId());
            if (pet == null) {
                continue;
            }

            boolean exists = alertMessageMapper.selectCount(
                    new LambdaQueryWrapper<AlertMessage>()
                            .eq(AlertMessage::getUserId, pet.getUserId())
                            .eq(AlertMessage::getPetId, pet.getId())
                            .eq(AlertMessage::getAlertType, "DEWORM")
                            .eq(AlertMessage::getRelatedDate, record.getNextDate())
                            .eq(AlertMessage::getTitle, "驱虫到期提醒")
            ) > 0;

            if (!exists) {
                AlertMessage msg = new AlertMessage();
                msg.setUserId(pet.getUserId());
                msg.setPetId(pet.getId());
                msg.setAlertType("DEWORM");
                msg.setTitle("驱虫到期提醒");
                msg.setContent("宠物【" + pet.getName() + "】的【" + record.getDewormType() + "】将在 "
                        + record.getNextDate() + " 到期，请及时安排驱虫。");
                msg.setRelatedDate(record.getNextDate());
                msg.setIsRead(0);
                alertMessageMapper.insert(msg);
            }
        }
    }

    @Override
    public List<AlertMessage> listMyAlerts(String token) {
        Long userId = JwtUtil.getUserId(token);
        return alertMessageMapper.selectList(
                new LambdaQueryWrapper<AlertMessage>()
                        .eq(AlertMessage::getUserId, userId)
                        .orderByAsc(AlertMessage::getIsRead)
                        .orderByDesc(AlertMessage::getCreateTime)
        );
    }

    @Override
    public void markRead(Long id, String token) {
        Long userId = JwtUtil.getUserId(token);
        AlertMessage msg = alertMessageMapper.selectById(id);
        if (msg == null) {
            throw new RuntimeException("提醒不存在");
        }
        if (!msg.getUserId().equals(userId)) {
            throw new RuntimeException("无权操作该提醒");
        }
        msg.setIsRead(1);
        alertMessageMapper.updateById(msg);
    }
}