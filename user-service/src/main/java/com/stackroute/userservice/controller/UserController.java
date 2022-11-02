package com.stackroute.userservice.controller;

import com.stackroute.userservice.exception.InvalidCredentialsException;
import com.stackroute.userservice.exception.UserAlreadyExistsException;
import com.stackroute.userservice.exception.UserNotFoundException;
import com.stackroute.userservice.model.AuthRequest;
import com.stackroute.userservice.model.User;
import com.stackroute.userservice.service.UserServiceImpl;
import com.stackroute.userservice.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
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
    public ResponseEntity addUser(@RequestBody User user) throws UserNotFoundException, UserAlreadyExistsException {

            userService.addUser(user);
            return new ResponseEntity(environment.getProperty("USER_DETAILS_ADDED"),HttpStatus.CREATED);

    }

    @PostMapping("/login")
    public String loginUser(@RequestBody AuthRequest authRequest) throws Exception {
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getEmailId(), authRequest.getPassword()));
        } catch (DisabledException e) {
            throw new Exception("USER_DISABLED", e);
        } catch (BadCredentialsException e) {
            throw new Exception("INVALID_CREDENTIALS", e);
        }
        return  jwtUtil.generateToken(authRequest.getEmailId());
    }

    @GetMapping("/")
    @Operation(summary = "Welcome user", description = "Welcome page")
    @SecurityRequirement(name = "Bearer Authentication")
    public String welcome() {
        return "Welcome to Square2Square Application User service !!";
    }

    @GetMapping("/viewBuyerDetails")
    @Operation(summary = "View Buyer Details", description = "Buyer details")
    @SecurityRequirement(name = "Bearer Authentication")
    public ResponseEntity viewBuyerDetails(@RequestParam String emailId) throws  UserNotFoundException {
            User user = userService.viewBuyerDetails(emailId);
            return new ResponseEntity(user,HttpStatus.OK);
    }

    @GetMapping("/get")
    @Operation(summary = "All user", description = "All User")
    @SecurityRequirement(name = "Bearer Authentication")
    public List<User> getAllUser(){
        return userService.getAllUsers();
    }

    @PutMapping("/editProfile")
    @Operation(summary = "Edit user details", description = "Edit profile")
    @SecurityRequirement(name = "Bearer Authentication")
    public ResponseEntity editProfile(@RequestBody User user) throws UserNotFoundException {
        userService.editProfile(user);
        return new ResponseEntity(environment.getProperty("USER_DETAILS_UPDATED"),HttpStatus.CREATED);
    }
}
