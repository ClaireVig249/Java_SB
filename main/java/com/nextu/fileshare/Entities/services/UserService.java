package com.nextu.fileshare.Entities.services;

import com.nextu.fileshare.Controllers.UserController;
import com.nextu.fileshare.Entities.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

    User createUser(final User user);
}
