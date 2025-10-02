package com.nextu.fileshare.dto;

import com.nextu.fileshare.Entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDTO userToUserDTO(User user);
    User userDtoToUser(UserDTO userDTO);
}
