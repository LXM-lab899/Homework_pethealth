package com.pet.ai;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.pet.ai.mapper")
public class PetAiApplication {
    public static void main(String[] args) {
        SpringApplication.run(PetAiApplication.class, args);
    }
}