package com.sesame.msstudentservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Chaque instance a sa propre base H2 en mémoire.
 * On insère les mêmes étudiants au démarrage pour que les 2 instances
 * connaissent l'étudiant 1, quelle que soit celle choisie par le load balancer.
 */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initStudents(StudentRepository repo) {
        return args -> {
            repo.save(new Student(null, "Ben Ali", "Sami", "11111111"));
            repo.save(new Student(null, "Trabelsi", "Amira", "22222222"));
            repo.save(new Student(null, "Gharbi", "Youssef", "33333333"));
        };
    }
}
