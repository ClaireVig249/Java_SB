package com.nextu.fileshare.dto;

import com.nextu.fileshare.Entities.User;

public class UserMapperImplementation implements UserMapper{

    @Override
    public UserDTO userToUserDTO(User user) {
        if (user == null) {
            return null;
        }
        UserDTO userDTO = new UserDTO();
        userDTO.setId(user.getId());
        userDTO.setLastname(user.getLastname());
        userDTO.setFirstname(user.getFirstname());
        userDTO.setEmail(user.getEmail());
        userDTO.setRole(user.getRole());

        return userDTO;
    }

    @Override
    public User userDtoToUser(UserDTO userDTO) {
        if (userDTO == null) {
            return null;
        } else {
            User user = new User();
            user.setId(userDTO.getId());
            user.setLastname(userDTO.getLastname());
            user.setFirstname(userDTO.getFirstname());
            user.setEmail(userDTO.getEmail());
            user.setRole(userDTO.getRole());

            return user;
        }
    }
}
