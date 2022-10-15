package com.stackroute.userservice.service;

import com.stackroute.userservice.exception.UserAlreadyExists;
import com.stackroute.userservice.exception.UserNotFoundException;
import com.stackroute.userservice.model.User;
import com.stackroute.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserServiceImpl implements UserService{

    @Autowired
    UserRepository userRepository;

    @Override
    public User addUser(User user) throws UserNotFoundException, UserAlreadyExists {
        if(userRepository.findById(user.getEmailId()).isPresent())
            throw new UserAlreadyExists("User Already Eists. Please Login");
        if((user.getUserName() == null)
                || (user.getEmailId() == null)
                || (user.getPassword() == null)
                || (user.getCity() == null)
                || (user.getProfilePicture() == null)) {
            throw new UserNotFoundException("User details not found");
        }

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User viewBuyerDetails(String emailId) throws UserNotFoundException {
        User user = userRepository.findById(emailId).orElseThrow(()->new UserNotFoundException("User not found"));

        return user;
    }

    @Override
    public User editProfile(User user) throws UserNotFoundException {
        User theUser = userRepository.findById(user.getEmailId()).orElseThrow(()->new UserNotFoundException("User not found"));
        if(user.getUserName() != null)
            theUser.setUserName(user.getUserName());
        if(user.getPassword() != null)
            theUser.setPassword(user.getPassword());
        if(user.getCity() != null)
            theUser.setCity(user.getCity());
        if(user.getMobileNumber() != null)
            theUser.setMobileNumber(user.getMobileNumber());
        if (user.getProfilePicture()!=null)
            theUser.setProfilePicture(user.getProfilePicture());
        return userRepository.save(theUser);
    }


}
