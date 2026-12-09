package com.sesame.msreservationservice;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final StudentClient studentClient;
    private final ReservationRepository reservationRepository;

    public Reservation createReservation(Long studentId, String yearUniv,
                                         LocalDate startDate, LocalDate endDate) {
        // 1. Vérifier que l'étudiant existe via Feign
        Student student;
        try {
            student = studentClient.getStudentById(studentId);
        } catch (FeignException.NotFound e) {
            throw new StudentNotFoundException(studentId);
        }
        System.out.println("Student reçu du MS Student : " + student);

        // 2. Créer la réservation
        Reservation res = new Reservation();
        res.setStudentId(studentId);
        res.setYearUniv(yearUniv);
        res.setStartDate(startDate);
        res.setEndDate(endDate);
        res.setEstValide(true);

        // 3. Sauvegarder
        return reservationRepository.save(res);
    }

    public List<Reservation> getAll() {
        return reservationRepository.findAll();
    }
}
