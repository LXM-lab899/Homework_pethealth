//创建Service接口
package com.pet.auth.service;

import com.pet.auth.dto.LoginDTO;
import com.pet.auth.dto.RegisterDTO;

import java.util.Map;

public interface AuthService {

    void register(RegisterDTO registerDTO);

    Map<String, Object> login(LoginDTO loginDTO);

    Map<String, Object> getCurrentUser(String token);
}