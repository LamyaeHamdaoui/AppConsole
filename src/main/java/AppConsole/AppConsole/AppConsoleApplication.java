package AppConsole.AppConsole;

import AppConsole.AppConsole.entity.User;
import AppConsole.AppConsole.enums.Role;
import AppConsole.AppConsole.menu.MenuPrincipal;
import AppConsole.AppConsole.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class AppConsoleApplication implements CommandLineRunner {

	@Autowired
    private UserRepository userRepo;

	@Autowired
	private MenuPrincipal menuPrincipal;

	public static void main(String[] args) {
		SpringApplication.run(AppConsoleApplication.class, args);
	}

	@Override
	public void run(String... args) {
		userRepo.saveAll(List.of(
				new User(null, "Lamyae Hamdaoui", "lamyae@gmail.com", "1234", "Fes" , Role.PATIENT),
				new User(null, "Issam hm ", "issam@test.com", "1234", "Rabat" , Role.PATIENT),
				new User(null, "fatih Aouni", "fatih@gmail.com", "1234", "Oujda" , Role.INFIRMIERE)
		));

		menuPrincipal.connexion();
	}
}