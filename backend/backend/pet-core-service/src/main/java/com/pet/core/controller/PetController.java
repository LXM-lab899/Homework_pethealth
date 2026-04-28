package com.pet.core.controller;

import com.pet.common.result.Result;
import com.pet.core.dto.PetDTO;
import com.pet.core.entity.PetInfo;
import com.pet.core.service.PetService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pets")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping("/test")
    public Result<String> test() {
        return Result.success("pet core service is running");
    }

    @PostMapping
    public Result<String> addPet(@RequestHeader("Authorization") String authorization,
                                 @RequestBody @Valid PetDTO petDTO) {
        String token = authorization.replace("Bearer ", "");
        petService.addPet(token, petDTO);
        return Result.success("新增宠物成功");
    }

    @GetMapping("/my")
    public Result<List<PetInfo>> listMyPets(@RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        return Result.success(petService.listMyPets(token));
    }
    @GetMapping("/{id}")
    public Result<PetInfo> getPetDetail(@PathVariable("id") Long id,
                                        @RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        return Result.success(petService.getPetDetail(id, token));
    }

    @PutMapping("/{id}")
    public Result<String> updatePet(@PathVariable("id") Long id,
                                    @RequestHeader("Authorization") String authorization,
                                    @RequestBody @Valid PetDTO petDTO) {
        String token = authorization.replace("Bearer ", "");
        petService.updatePet(id, petDTO, token);
        return Result.success("修改宠物成功");
    }

    @DeleteMapping("/{id}")
    public Result<String> deletePet(@PathVariable("id") Long id,
                                    @RequestHeader("Authorization") String authorization) {
        String token = authorization.replace("Bearer ", "");
        petService.deletePet(id, token);
        return Result.success("删除宠物成功");
    }

}