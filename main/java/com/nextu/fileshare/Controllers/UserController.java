package com.nextu.fileshare.Controllers;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.nextu.fileshare.Entities.User;
import com.nextu.fileshare.Entities.repositories.UserRepository;
import com.nextu.fileshare.Entities.services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;

    public UserController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping("/allUsers") // s'adapte au verbe HTTP - @PutMapping ou PostMapping par exemple
    public List<User> allUsers(){
//        emailSender.sendEmail("test", "test");
        return userRepository.findAll();
    }

    @RequestMapping(
            path="/users/{id}",
            produces = {"application/xml"}
    )
    public String getUserAsXml(@PathVariable Long id) {

        User user1 = new User("a", "a", "a", "USER");
        User user2 = new User("b", "b", "b", "USER");
        User user3 = new User("c", "c", "c", "USER");

        try {
            List<User> users = List.of(user1, user2, user3);
            XmlMapper xmlMapper = new XmlMapper();
            return xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(users);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @PostMapping(
            path="/user/new",
            consumes = "application/json",
            produces = {"application/json"}
    )
    public String create(@RequestBody User user){
        userService.createUser(user);
        return "Utilisateur créé";
    }
}
