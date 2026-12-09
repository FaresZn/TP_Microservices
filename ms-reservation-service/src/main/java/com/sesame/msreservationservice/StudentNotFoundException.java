package com.sesame.msreservationservice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// Renvoie un 404 au client au lieu d'une erreur 500
@ResponseStatus(HttpStatus.NOT_FOUND)
public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(Long studentId) {
        super("Étudiant introuvable : id = " + studentId);
    }
}
