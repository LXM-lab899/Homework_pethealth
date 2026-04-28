package com.pet.alert.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pet.alert.entity.AlertMessage;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AlertMessageMapper extends BaseMapper<AlertMessage> {
}