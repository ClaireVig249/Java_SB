package com.nextu.fileshare.Entities.services;

import com.nextu.fileshare.Entities.User;
import com.nextu.fileshare.Entities.repositories.UserRepository;
import com.nextu.fileshare.Enum.Role;
import org.springframework.http.StreamingHttpOutputMessage;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Service
public class UserServiceImplementation implements UserService {

    private final UserRepository userRepository;

    public UserServiceImplementation(UserRepository userRepository) { // injection de dépendances par controlleur
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(@RequestBody User user){
        if (Role.ADMIN == user.getRole()){ // verif des droits
            userRepository.save(user); // save dans le repository
             System.out.println("Utilisateur créé");
            return user;
        }else{
            throw new SecurityException("Vous n'avez pas les droits pour effectuer cette action.");
        }

        // verif compte deja existant
        /*if (){

        }else{
            throw new AccountAlreadyExists("L'email fournit est déjà associé à un compte.");
        }*/

        // verif adresse email valide (depuis un form ?)
        /*if (){

        }else{
            throw new InvalidEmailException("L'email fourni est invalide");
        }*/
    }


}
