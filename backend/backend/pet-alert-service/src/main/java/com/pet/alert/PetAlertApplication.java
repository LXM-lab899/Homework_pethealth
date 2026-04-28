package com.pet.alert;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@MapperScan("com.pet.alert.mapper")
@EnableScheduling
public class PetAlertApplication {
    public static void main(String[] args) {
        SpringApplication.run(PetAlertApplication.class, args);
    }
}