package AppConsole.AppConsole.service;

import AppConsole.AppConsole.entity.Disponibilite;
import AppConsole.AppConsole.entity.Reservation;
import AppConsole.AppConsole.entity.User;
import AppConsole.AppConsole.enums.StatutReservation;
import AppConsole.AppConsole.repository.DisponibiliteRespository;
import AppConsole.AppConsole.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class InfirmiereService {

    @Autowired
    private ReservationRepository res;

    @Autowired
    private DisponibiliteRespository dispoRepo;


    public List<Reservation> planning(User infermiere) {
        return res.findByInfermiere(infermiere);
    }


    public void ajouterDisponibilite(User infirmiere, String jour, String debut, String fin) {
        Disponibilite disp = new Disponibilite(null, infirmiere, jour, debut, fin);
        dispoRepo.save(disp);
    }



    public void accepteReservation(Long id) {
        Optional<Reservation> opt = res.findById(id);
        if (opt.isEmpty()) {
            System.out.println("Réservation introuvable.");
            return;
        }
        Reservation r = opt.get();
        r.setStatutReservation(StatutReservation.CONFIRMEE);
        res.save(r);
    }

    public void refuserReservation(Long id) {
        Optional<Reservation> opt = res.findById(id);
        if (opt.isEmpty()) {
            System.out.println("Réservation introuvable.");
            return;
        }
        Reservation r = opt.get();
        r.setStatutReservation(StatutReservation.REFUSE);
        res.save(r);
    }
    public List<Disponibilite> mesDisponibilites(User infirmiere) {
        return dispoRepo.findByInfermiere(infirmiere);
    }
}