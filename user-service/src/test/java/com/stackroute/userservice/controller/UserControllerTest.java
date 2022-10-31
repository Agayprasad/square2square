package com.stackroute.userservice.controller;



import com.fasterxml.jackson.databind.ObjectMapper;
import com.stackroute.userservice.exception.UserAlreadyExistsException;
import com.stackroute.userservice.exception.UserNotFoundException;
import com.stackroute.userservice.model.AuthRequest;
import com.stackroute.userservice.model.User;
import com.stackroute.userservice.repository.UserRepository;
import com.stackroute.userservice.service.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;


import java.util.Optional;

@SpringBootTest
public class UserControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;
    private MockMvc mockMvc;
    @MockBean
    private User user;
    @MockBean
    private AuthRequest authRequest;

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private UserServiceImpl userService;

    @InjectMocks
    UserController userController;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup()
    {
        user = new User();
        user.setUserName("Rubella");
        user.setPassword("rubella@1");
        user.setEmailId("rubella@gmail.com");
        user.setCity("Tirunelveli");
        user.setMobileNumber(8956859565L);
        user.setProfilePicture("profile.jpeg");

        authRequest = new AuthRequest();
        authRequest.setEmailId("rubella@gmail.com");
        authRequest.setPassword("rubella@1");
        mockMvc =MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    @DisplayName("It should add the user")
    public void addUser() throws Exception {
        when(userService.addUser(any())).thenReturn(user);

        mockMvc.perform(post("/api/v1/registration")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isCreated()).andDo(MockMvcResultHandlers.print());
    }

    @Test
    public void addUser_Exception() throws Exception {
        Mockito.when(userService.addUser(any())).thenThrow(UserAlreadyExistsException.class);

//        mockMvc.perform(post("/api/v1/registration")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .accept(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(user)))
//                .andExpect(status().isBadRequest())
//                .andExpect(error ->
//                        assertTrue(error.getResolvedException() instanceof UserAlreadyExistsException));

    }


//    @Test
//    @DisplayName("It should login the user")
//    public void loginUser() throws Exception {
//
//        mockMvc.perform(post("/api/v1/login")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(authRequest)))
//                .andExpect(status().isCreated()).andDo(MockMvcResultHandlers.print());
//    }

    @Test
    @DisplayName("It should edit the user")
    public void editProfile() throws Exception {
        user.setPassword("rubella@001");
        when(userService.addUser(any())).thenReturn(user);

        mockMvc.perform(put("/api/v1/editProfile")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(user)))
                .andExpect(status().isCreated()).andDo(MockMvcResultHandlers.print());
    }


    @Test
    public void updateUser_recordNotFound() throws Exception {
    }
}
