package com.nextu.fileshare.dto;

import com.nextu.fileshare.Enum.Role;
import lombok.Getter;

@Getter
public class UserDTO {

    private Long id;
    private String lastname;
    private String firstname;
    private String email;
    private Role role;

    public void setId(Long id) {
        this.id = id;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
