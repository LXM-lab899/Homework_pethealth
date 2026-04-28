package com.pet.ai.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pet.ai.entity.PetInfo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PetInfoMapper extends BaseMapper<PetInfo> {
}