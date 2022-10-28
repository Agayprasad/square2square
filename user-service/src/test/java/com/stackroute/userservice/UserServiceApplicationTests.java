package com.stackroute.userservice;

import com.stackroute.userservice.repository.UserRepository;
import com.stackroute.userservice.service.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class UserServiceApplicationTests {

	@Mock
	UserRepository userRepository;

	@Mock
	UserServiceImpl userService;

	@Mock
	private MockMvc mvc;

//	@Test
//	void contextLoads() {
//	}

//	@Test
//	public void loginTestValidDetails() throws Exception {
//		mvc.perform(MockMvcRequestBuilders.get("/")).andExpect(status().isForbidden());
//	}
}
