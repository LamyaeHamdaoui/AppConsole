package AppConsole.AppConsole.service;

import AppConsole.AppConsole.entity.Reservation;
import AppConsole.AppConsole.entity.User;
import AppConsole.AppConsole.enums.Role;
import AppConsole.AppConsole.enums.StatutReservation;
import AppConsole.AppConsole.repository.DisponibiliteRespository;
import AppConsole.AppConsole.repository.ReservationRepository;
import AppConsole.AppConsole.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class PatientService {

    @Autowired
    private UserRepository user;

    @Autowired
    private ReservationRepository reservation;

    @Autowired
    private DisponibiliteRespository disponibilite;

    public List<User> rechercher() {
        return user.findByRole(Role.INFIRMIERE);
    }

    public Reservation reserver(User infermiere, User patient, String date, String heure) {
        Reservation res = new Reservation(
                null,
                patient,
                infermiere,   // infermiere en 2ème position dans l'entité
                date,
                heure,
                StatutReservation.EN_ATTENTE
        );
        return reservation.save(res);
    }

    public List<Reservation> afficherReservation(User patient) {
        return reservation.findByPatient(patient);
    }

    public void modifierProfil(User patient, String email, String nom, String ville) {
        patient.setNom(nom);
        patient.setEmail(email);
        patient.setVille(ville);
        user.save(patient);
    }
}