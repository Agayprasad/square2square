package com.stackroute.userservice.service;

import com.stackroute.userservice.exception.InvalidCredentialsException;
import com.stackroute.userservice.exception.UserAlreadyExistsException;
import com.stackroute.userservice.exception.UserNotFoundException;
import com.stackroute.userservice.model.AuthRequest;
import com.stackroute.userservice.model.User;
import com.stackroute.userservice.repository.UserRepository;
import com.stackroute.userservice.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService, UserDetailsService {

    @Autowired
    UserRepository userRepository;





    @Override
    public User addUser(User user) throws  UserAlreadyExistsException {
        if(userRepository.findById(user.getEmailId()).isPresent())
            throw new UserAlreadyExistsException("User Already Eists. Please Login");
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

    @Override
    public String loginUser(AuthRequest authRequest) throws InvalidCredentialsException {
//        try{
//            authenticationManager.authenticate(
//                    new UsernamePasswordAuthenticationToken(authRequest.getEmailId(), authRequest.getPassword())
//            );
//        } catch (Exception e){
//            throw new InvalidCredentialsException("Invalid Email Id or password");
//        }
//        return  jwtUtil.generateToken(authRequest.getEmailId());
        return null;
    }

    @Override
    public UserDetails loadUserByUsername(String emailId) throws UsernameNotFoundException {
        User user = userRepository.findById(emailId).get();
        return new org.springframework.security.core.userdetails.User(user.getEmailId(), user.getPassword(), new ArrayList<>());
    }

}
