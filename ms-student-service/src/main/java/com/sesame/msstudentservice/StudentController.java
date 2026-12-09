package com.sesame.msstudentservice;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentRepository studentRepository;

    @Value("${spring.application.name}")
    private String serviceName;

    @Value("${server.port}")
    private String port;          // 8081 ou 8082 selon l'instance

    // GET /student : liste de tous les étudiants
    @GetMapping("/student")
    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    // GET /student/{id} : appelé par ms-reservation-service via OpenFeign
    @GetMapping(value = "/student/{student-id}", produces = "application/json")
    public Student getById(@PathVariable("student-id") Long id) {
        return studentRepository.findById(id)
                // 404 => côté Feign, cela devient une FeignException.NotFound
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student " + id + " introuvable"));
    }

    // POST /student : ajouter un étudiant (corps JSON)
    @PostMapping("/student")
    public Student add(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    // GET /api/instance : indique quelle instance a répondu (test du load balancing)
    @GetMapping("/api/instance")
    public Map<String, String> instance() {
        return Map.of("service", serviceName, "port", port);
    }
}
