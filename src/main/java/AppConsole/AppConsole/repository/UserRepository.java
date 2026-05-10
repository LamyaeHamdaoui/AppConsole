package AppConsole.AppConsole.repository;


import AppConsole.AppConsole.entity.User;
import AppConsole.AppConsole.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository  extends JpaRepository<User, Long> {

    List<User> findByRole(Role role );
    Optional<User> findByEmailAndMotDePasse (String email , String  motDePasse  );
}
