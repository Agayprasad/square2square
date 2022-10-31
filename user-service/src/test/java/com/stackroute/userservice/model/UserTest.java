package com.stackroute.userservice.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
public class UserTest {

    @Test
    public void testUserConstructor(){
        User user = new User("Rubella","Thanjavur","rubella@gmail.com","rubella@01",8596586958L,"profile.png");
        assertEquals("Rubella",user.getUserName());
        assertEquals("Thanjavur",user.getCity());
        assertEquals("rubella@gmail.com",user.getEmailId());
        assertEquals("rubella@01",user.getPassword());
        assertEquals(8596586958L,user.getMobileNumber());
        assertEquals("profile.png",user.getProfilePicture());
    }

    @Test
    public void testGetUserName(){
        User user = new User();
        user.setUserName("Rubella");
        assertTrue(user.getUserName() == "Rubella");
    }

    @Test
    public void testGetCity(){
        User user = new User();
        user.setCity("Thanjavur");
        assertTrue(user.getCity() == "Thanjavur");
    }

    @Test
    public void testGetEmailId(){
        User user = new User();
        user.setEmailId("rubella@gmail.com");
        assertTrue(user.getEmailId() == "rubella@gmail.com");
    }

    @Test
    public void testGetPassword(){
        User user = new User();
        user.setPassword("rubella@01");
        assertTrue(user.getPassword() == "rubella@01");
    }

    @Test
    public void testGetMobileNumber(){
        User user = new User();
        user.setMobileNumber(8596586958L);
        assertTrue(user.getMobileNumber() == 8596586958L);
    }

    @Test
    public void testGetProfilePicture(){
        User user = new User();
        user.setProfilePicture("profile.png");
        assertTrue(user.getProfilePicture() == "profile.png");
    }

}
