package com.pet.core;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.pet.core.mapper")
public class PetCoreApplication {
    public static void main(String[] args) {
        SpringApplication.run(PetCoreApplication.class, args);
    }
}