package com.stackroute.userservice.repository;

import com.stackroute.userservice.model.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataMongoTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    @DisplayName("It should save the user to the database")
    void save(){
        User user = new User();
        user.setUserName("Rubella");
        user.setPassword("rubella@1");
        user.setEmailId("rubella@gmail.com");
        user.setCity("Thirunelveli");
        user.setMobileNumber(8956859565L);
        user.setProfilePicture("profile.jpeg");

        User newUser = userRepository.save(user);
        Assertions.assertNotNull(newUser);
        assertThat(newUser.getEmailId()).isNotEqualTo(null);
    }

    @Test
    @DisplayName("It should return the user by the email Id")
    void getUserByEmailId(){
        User user = new User();
        user.setUserName("Rubella");
        user.setPassword("rubella@1");
        user.setEmailId("rubella@gmail.com");
        user.setCity("Thirunelveli");
        user.setMobileNumber(8956859565L);
        user.setProfilePicture("profile.jpeg");
        userRepository.save(user);

        User newUser = userRepository.findById(user.getEmailId()).get();
        Assertions.assertNotNull(newUser);
        Assertions.assertEquals("Rubella",newUser.getUserName());

    }

    @Test
    @DisplayName("It should update the user")
    void update(){
        User user = new User();
        user.setUserName("Rubella");
        user.setPassword("rubella@1");
        user.setEmailId("rubella@gmail.com");
        user.setCity("Thirunelveli");
        user.setMobileNumber(8956859565L);
        user.setProfilePicture("profile.jpeg");
         userRepository.save(user);

        User exsistingUser = userRepository.findById("rubella@gmail.com").get();
        exsistingUser.setPassword("rubella@001");
        User updatedUser = userRepository.save(exsistingUser);

        Assertions.assertEquals("Rubella",updatedUser.getUserName());
        Assertions.assertEquals("rubella@001",updatedUser.getPassword());
    }
}
