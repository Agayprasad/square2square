package com.stackroute.userservice.service;

import com.stackroute.userservice.exception.InvalidCredentialsException;
import com.stackroute.userservice.exception.UserAlreadyExistsException;
import com.stackroute.userservice.exception.UserNotFoundException;
import com.stackroute.userservice.model.AuthRequest;
import com.stackroute.userservice.model.User;

import java.util.List;

public interface UserService {
    public User addUser(User user) throws  UserAlreadyExistsException;

    public List<User> getAllUsers();

    public User viewBuyerDetails(String emailId) throws UserNotFoundException;

    public User editProfile(User user) throws UserNotFoundException;

    public String loginUser(AuthRequest authRequest) throws InvalidCredentialsException;

}
