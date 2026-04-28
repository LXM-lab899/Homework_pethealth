package com.pet.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pet.core.entity.PetInfo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface PetInfoMapper extends BaseMapper<PetInfo> {
}