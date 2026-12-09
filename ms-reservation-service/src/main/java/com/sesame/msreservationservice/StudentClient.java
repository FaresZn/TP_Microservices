package com.sesame.msreservationservice;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

// name = spring.application.name du MS Student. Pas d'URL : Eureka la fournit.
@FeignClient(name = "ms-student-service")
public interface StudentClient {

    @GetMapping(value = "/student/{student-id}", produces = "application/json")
    Student getStudentById(@PathVariable("student-id") Long studentId);

    @GetMapping("/api/instance")
    Map<String, String> getInstance();
}
