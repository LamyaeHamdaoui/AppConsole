package AppConsole.AppConsole.menu;

import AppConsole.AppConsole.entity.User;
import AppConsole.AppConsole.enums.Role;
import AppConsole.AppConsole.service.AuthService;
import AppConsole.AppConsole.service.InfirmiereService;
import AppConsole.AppConsole.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.Scanner;

@Component
public class MenuPrincipal {

    @Autowired private AuthService authService;
    @Autowired private MenuPatient menuPatient;
    @Autowired private MenuInfirmiere menuInfirmiere;

    private Scanner scanner = new Scanner(System.in);

    public void connexion() {
        boolean continuer = true;
        while (continuer) {
            System.out.println("\n***** APPLICATION INFIRMIÈRE *****");
            System.out.print("Email : ");
            String email = scanner.nextLine();
            System.out.print("Mot de passe : ");
            String motDePasse = scanner.nextLine();

            if (email.equals("exit")) {
                continuer = false;
                continue;
            }

            Optional<User> userOpt = authService.login(email, motDePasse);
            if (userOpt.isEmpty()) {
                System.out.println("Identifiants incorrects.");
                continue;
            }

            User user = userOpt.get();
            System.out.println("Bienvenue " + user.getNom() + " !");

            if (user.getRole() == Role.PATIENT) {
                menuPatient.afficher(user);
            } else {
                menuInfirmiere.afficher(user);
            }
        }
    }
}