package AppConsole.AppConsole.service;

import AppConsole.AppConsole.entity.User;
import AppConsole.AppConsole.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository user ;

    public Optional<User> login(String email , String motDePasse){
        return user.findByEmailAndMotDePasse (email , motDePasse);
    }
}


