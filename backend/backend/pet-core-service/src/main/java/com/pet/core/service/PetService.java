//创建 Service 接口
package com.pet.core.service;

import com.pet.core.dto.PetDTO;
import com.pet.core.entity.PetInfo;

import java.util.List;

public interface PetService {

    void addPet(String token, PetDTO petDTO);

    List<PetInfo> listMyPets(String token);

    PetInfo getPetDetail(Long id, String token);

    void updatePet(Long id, PetDTO petDTO, String token);

    void deletePet(Long id, String token);
}