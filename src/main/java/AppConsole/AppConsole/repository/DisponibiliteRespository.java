package AppConsole.AppConsole.repository;

import AppConsole.AppConsole.entity.Disponibilite;
import AppConsole.AppConsole.entity.Reservation;
import AppConsole.AppConsole.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DisponibiliteRespository extends JpaRepository<Disponibilite , Long> {
    List<Disponibilite> findByInfermiere(User infermiere);
    Optional<Disponibilite> findByJour(String jour );

}
