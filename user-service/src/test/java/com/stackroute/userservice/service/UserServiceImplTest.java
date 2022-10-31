package com.stackroute.userservice.service;

import com.stackroute.userservice.exception.UserAlreadyExistsException;
import com.stackroute.userservice.exception.UserNotFoundException;
import com.stackroute.userservice.model.User;
import com.stackroute.userservice.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @MockBean
    private User user;

    @InjectMocks
    private UserServiceImpl userService;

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
    }

    @Test
    @DisplayName("It should add the user to the database")
    public void registerUser() throws UserAlreadyExistsException {
        when(userRepository.save(user)).thenReturn(user);
        User created = userService.addUser(user);
        assertThat(created.getEmailId()).isSameAs(user.getEmailId());
        verify(userRepository).save(user);
    }

    @Test
    @DisplayName("It should throw exception when add the user to the database")
    public void registerUser_Exception()  {
        when(userRepository.findById(user.getEmailId())).thenReturn(Optional.of(user));
        assertThrows(UserAlreadyExistsException.class,
                ()-> userService.addUser(user));
    }

    @Test
    @DisplayName("It should update the user to the database")
    public void updateUser() throws UserNotFoundException {
        when(userRepository.findById(user.getEmailId())).thenReturn(Optional.of(user));
        userService.editProfile(user);
        verify(userRepository).save(user);
        verify(userRepository).findById(user.getEmailId());
    }

    @Test
    @DisplayName("It should throw exception when update the user to the database")
    public void updateUser_Exception()  {
        when(userRepository.findById(user.getEmailId())).thenReturn(Optional.ofNullable(null));
        assertThrows(UserNotFoundException.class,
                ()-> userService.editProfile(user));
    }

    @Test
    @DisplayName("It should list all the user from the database")
    public void viewBuyerDetails() throws UserNotFoundException {
        when(userRepository.findById(user.getEmailId())).thenReturn(Optional.of(user));
        User expected = userService.viewBuyerDetails(user.getEmailId());
        assertThat(expected).isSameAs(user);
        verify(userRepository).findById(user.getEmailId());
    }

//    @Test
//    @DisplayName("It should throw exception when update the user to the database")
//    public void loadUserByUserName()  {
//        when(userRepository.findById(user.getEmailId())).thenReturn(Optional.ofNullable(user));
//        assertThrows(UserNotFoundException.class,
//                ()-> userService.editProfile(user));
//    }
}
