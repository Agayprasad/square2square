package com.stackroute.userservice.controller;

import com.stackroute.userservice.exception.UserAlreadyExists;
import com.stackroute.userservice.exception.UserNotFoundException;
import com.stackroute.userservice.model.AuthRequest;
import com.stackroute.userservice.model.User;
import com.stackroute.userservice.service.UserServiceImpl;
import com.stackroute.userservice.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class UserController {

    @Autowired
    private UserServiceImpl userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private Environment environment;

    @PostMapping("/registration")
    public ResponseEntity addUser(@RequestBody User user) throws UserNotFoundException, UserAlreadyExists {

            userService.addUser(user);
            return new ResponseEntity(environment.getProperty("USER_DETAILS_ADDED"),HttpStatus.CREATED);

    }

    @PostMapping("/login")
    public String loginUser(@RequestBody AuthRequest authRequest) throws Exception {
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getEmailId(), authRequest.getPassword())
            );
        } catch (Exception e){
            throw new Exception("Invalid Email Id or password");
        }
        return  jwtUtil.generateToken(authRequest.getEmailId());
    }

    @GetMapping("/")
    public String welcome() {
        return "Welcome to Square2Square !!";
    }

    @GetMapping("/viewBuyerDetails")
    public ResponseEntity viewBuyerDetails(@RequestParam String emailId) throws  UserNotFoundException {
            User user = userService.viewBuyerDetails(emailId);
            return new ResponseEntity(user,HttpStatus.OK);
    }

    @GetMapping("/get")
    public List<User> getAllUser(){
        return userService.getAllUsers();
    }

    @PutMapping("/editProfile")
    public ResponseEntity editProfile(@RequestBody User user) throws UserNotFoundException {
        userService.editProfile(user);
        return new ResponseEntity(environment.getProperty("USER_DETAILS_UPDATED"),HttpStatus.CREATED);
    }
}
