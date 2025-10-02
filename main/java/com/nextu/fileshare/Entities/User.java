package com.nextu.fileshare.Entities;

import com.nextu.fileshare.Enum.Role;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api")
@Entity
@Table(name ="users")
@Data // initalise les getters et setters automatiquement, pas besoin des les rédiger
public class User {

    @Id
    @GeneratedValue
    private Long id;

    private String lastname;

    private String firstname;

    private String email;

    private Role role;

    public User() {}

    public User(String name, String firstname, String email, String role) {
        try{
            this.role = Role.valueOf(role);
        }catch (IllegalArgumentException e){
            throw new IllegalArgumentException("Le role fourni est invalide.");
        }
        this.lastname = name;
        this.firstname = firstname;
        this.email = email;
    }
}
