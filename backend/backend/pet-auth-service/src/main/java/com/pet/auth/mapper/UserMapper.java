//创建 Mapper
package com.pet.auth.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.pet.auth.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}