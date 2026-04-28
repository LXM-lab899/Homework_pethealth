//创建 Service 实现类
package com.pet.core.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.pet.common.util.JwtUtil;
import com.pet.core.dto.PetDTO;
import com.pet.core.entity.PetInfo;
import com.pet.core.mapper.PetInfoMapper;
import com.pet.core.service.PetService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetServiceImpl implements PetService {

    private final PetInfoMapper petInfoMapper;

    public PetServiceImpl(PetInfoMapper petInfoMapper) {
        this.petInfoMapper = petInfoMapper;
    }

    @Override
    public void addPet(String token, PetDTO petDTO) {
        Long userId = JwtUtil.getUserId(token);

        PetInfo pet = new PetInfo();
        pet.setUserId(userId);
        pet.setName(petDTO.getName());
        pet.setSpecies(petDTO.getSpecies());
        pet.setBreed(petDTO.getBreed());
        pet.setGender(petDTO.getGender());
        pet.setBirthDate(petDTO.getBirthDate());
        pet.setWeight(petDTO.getWeight());
        pet.setMedicalHistory(petDTO.getMedicalHistory());

        petInfoMapper.insert(pet);
    }

    @Override
    public List<PetInfo> listMyPets(String token) {
        Long userId = JwtUtil.getUserId(token);

        return petInfoMapper.selectList(
                new LambdaQueryWrapper<PetInfo>()
                        .eq(PetInfo::getUserId, userId)
                        .orderByDesc(PetInfo::getId)
        );
    }

    @Override
    public PetInfo getPetDetail(Long id, String token) {
        Long userId = JwtUtil.getUserId(token);

        PetInfo pet = petInfoMapper.selectById(id);
        if (pet == null) {
            throw new RuntimeException("宠物不存在");
        }
        if (!pet.getUserId().equals(userId)) {
            throw new RuntimeException("无权查看该宠物信息");
        }
        return pet;
    }

    @Override
    public void updatePet(Long id, PetDTO petDTO, String token) {
        Long userId = JwtUtil.getUserId(token);

        PetInfo pet = petInfoMapper.selectById(id);
        if (pet == null) {
            throw new RuntimeException("宠物不存在");
        }
        if (!pet.getUserId().equals(userId)) {
            throw new RuntimeException("无权修改该宠物信息");
        }

        pet.setName(petDTO.getName());
        pet.setSpecies(petDTO.getSpecies());
        pet.setBreed(petDTO.getBreed());
        pet.setGender(petDTO.getGender());
        pet.setBirthDate(petDTO.getBirthDate());
        pet.setWeight(petDTO.getWeight());
        pet.setMedicalHistory(petDTO.getMedicalHistory());

        petInfoMapper.updateById(pet);
    }

    @Override
    public void deletePet(Long id, String token) {
        Long userId = JwtUtil.getUserId(token);

        PetInfo pet = petInfoMapper.selectById(id);
        if (pet == null) {
            throw new RuntimeException("宠物不存在");
        }
        if (!pet.getUserId().equals(userId)) {
            throw new RuntimeException("无权删除该宠物信息");
        }

        petInfoMapper.deleteById(id);
    }
}