package com.sesame.msreservationservice;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

/** DTO : copie des données reçues du MS Student (pas une entité JPA). */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class Student {

    private Long idStudent;
    private String nomStudent;
    private String prenomStudent;
    private String nicStudent;
}
