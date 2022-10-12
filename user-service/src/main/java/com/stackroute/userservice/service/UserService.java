package com.stackroute.userservice.service;

import com.stackroute.userservice.exception.UserAlreadyExists;
import com.stackroute.userservice.exception.UserNotFoundException;
import com.stackroute.userservice.model.User;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface UserService {
    public User addUser(User user) throws UserNotFoundException, UserAlreadyExists;

    public List<User> getAllUsers();

    public User viewBuyerDetails(String emailId) throws UserNotFoundException;

    public User editProfile(User user) throws UserNotFoundException;

}
