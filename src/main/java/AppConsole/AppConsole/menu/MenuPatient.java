package AppConsole.AppConsole.menu;

import AppConsole.AppConsole.entity.Reservation;
import AppConsole.AppConsole.entity.User;
import AppConsole.AppConsole.service.InfirmiereService;
import AppConsole.AppConsole.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class MenuPatient {

    @Autowired
    private PatientService patientService;

    @Autowired
    private InfirmiereService infermiereService;

    private Scanner scanner = new Scanner(System.in);

    public void afficher(User userConnecte) {
        boolean continuer = true;
        while (continuer) {
            System.out.println("******* Menu Patient ********");
            System.out.println("1. Rechercher des infirmieres");
            System.out.println("2. Faire une reservation");
            System.out.println("3. Mes reservations");
            System.out.println("4. Modifier mon profil");
            System.out.println("0. Deconnexion");
            System.out.print("Choisir : ");
            String choix = scanner.nextLine();

            switch (choix) {
                case "1" -> {
                    List<User> infermieres = patientService.rechercher();
                    infermieres.forEach(i -> System.out.println(
                            "- [" + i.getId() + "] " + i.getNom() + " - "+ i.getVille()
                    ));
                }

                case "2" -> {

                    List<User> infermieres = patientService.rechercher();
                    infermieres.forEach(i -> System.out.println(
                            "- [" + i.getId() + "] " + i.getNom()
                    ));

                    System.out.print("ID infirmiere : ");
                    Long idInf = Long.parseLong(scanner.nextLine());

                    User infirmiere = infermieres.stream()
                            .filter(i -> i.getId().equals(idInf))
                            .findFirst()
                            .orElse(null);

                    if (infirmiere == null) {
                        System.out.println("Infirmiere introuvable.");
                    } else {
                        System.out.print("Date (ex: 2025-06-20) : ");
                        String date = scanner.nextLine();

                        System.out.print("Heure (ex: 09:00) : ");
                        String heure = scanner.nextLine();

                        patientService.reserver(userConnecte, infirmiere, date, heure);
                        System.out.println("Reservation ruessite !");
                    }
                }

                case "3" -> {
                    List<Reservation> reservations = patientService.afficherReservation(userConnecte);
                    if (reservations.isEmpty()) {
                        System.out.println("Aucune reservation.");
                    } else {
                        reservations.forEach(r -> System.out.println(
                                "- " + r.getDate() + " " + r.getHeure()
                                        + " avec " + r.getInfermiere().getNom()
                                        + " [" + r.getStatutReservation() + "]"
                        ));
                    }
                }

                case "4" -> {
                    System.out.print("Nouveau nom : ");
                    String nom = scanner.nextLine();

                    System.out.print("Nouveau email : ");
                    String email = scanner.nextLine();

                    System.out.print("Nouvelle ville : ");
                    String ville = scanner.nextLine();

                    patientService.modifierProfil(userConnecte, nom,email, ville);
                    System.out.println("Profil mis a jour !");
                }

                case "0" -> continuer = false;

                default -> System.out.println("Choix invalide.");
            }
        }
    }
}