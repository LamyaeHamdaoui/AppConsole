package AppConsole.AppConsole.repository;

import AppConsole.AppConsole.entity.Reservation;
import AppConsole.AppConsole.entity.User;
import AppConsole.AppConsole.enums.StatutReservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByDate(String date);
    List<Reservation> findByHeure(String heure);
    List<Reservation> findByStatutReservation(StatutReservation statut);
    List<Reservation> findByPatient(User patient);
    List<Reservation> findByInfermiere(User infermiere);
}
