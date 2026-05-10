package AppConsole.AppConsole.menu;

import AppConsole.AppConsole.entity.Disponibilite;
import AppConsole.AppConsole.entity.Reservation;
import AppConsole.AppConsole.entity.User;
import AppConsole.AppConsole.service.InfirmiereService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;


@Component
public class MenuInfirmiere {

    @Autowired
    private InfirmiereService infirmiereService;

    private Scanner scanner = new Scanner(System.in);

    public void afficher(User infirmiere) {
        boolean continuer = true;
        while (continuer) {
            System.out.println("\n***** MENU INFIRMIÈRE *****");
            System.out.println("1. Mon planning");
            System.out.println("2. Accepter une réservation");
            System.out.println("3. Refuser une réservation");
            System.out.println("4. Ajouter une disponibilité");
            System.out.println("5. Mes disponibilités");
            System.out.println("0. Déconnexion");
            System.out.print("Choix : ");
            String choix = scanner.nextLine();

            switch (choix) {
                case "1" -> {
                    List<Reservation> reservations = infirmiereService.planning(infirmiere);
                    if (reservations.isEmpty()) {
                        System.out.println("Aucune réservation.");
                    } else {
                        reservations.forEach(r -> System.out.println(
                                "[" + r.getId() + "] " + r.getDate() + " " + r.getHeure()
                                        + " - " + r.getPatient().getNom()
                                        + " [" + r.getStatutReservation() + "]"
                        ));
                    }
                }

                case "2" -> {
                    System.out.print("Id de reservation : ");
                    Long id = Long.parseLong(scanner.nextLine()); 
                    infirmiereService.accepteReservation(id);
                    System.out.println("Réservation acceptée.");
                }

                case "3" -> {
                    System.out.print("Id de reservation : ");
                    Long id = Long.parseLong(scanner.nextLine());
                    infirmiereService.refuserReservation(id);
                    System.out.println("Réservation refusée.");
                }

                case "4" -> {
                    System.out.print("Jour : ");
                    String jour = scanner.nextLine();

                    System.out.print("Heure début : ");
                    String debut = scanner.nextLine();

                    System.out.print("Heure fin : ");
                    String fin = scanner.nextLine();

                    infirmiereService.ajouterDisponibilite(infirmiere, jour, debut, fin);
                    System.out.println("Disponibilité ajoutée.");
                }

                case "5" -> {
                    List<Disponibilite> disponibilites = infirmiereService.mesDisponibilites(infirmiere);
                    if (disponibilites.isEmpty()) {
                        System.out.println("Aucune disponibilité.");
                    } else {
                        System.out.println("Mes disponibilités : ");

                        disponibilites.forEach(d -> System.out.println(
                                "- " + d.getJour() + " : " + d.getHeureDebut() + " - " + d.getHeureFin()
                        ));
                    }
                }

                case "0" -> continuer = false;
                default -> System.out.println("Choix invalide.");
            }
        }
    }
}