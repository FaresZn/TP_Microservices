package com.sesame.msreservationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients   // active la génération des clients Feign (StudentClient)
public class MsReservationServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsReservationServiceApplication.class, args);
    }
}
