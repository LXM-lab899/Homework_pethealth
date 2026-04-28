package com.pet.auth;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.pet.auth.mapper")
public class PetAuthApplication {
    public static void main(String[] args) {
        SpringApplication.run(PetAuthApplication.class, args);
    }
}