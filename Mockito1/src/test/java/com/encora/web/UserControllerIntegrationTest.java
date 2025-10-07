package com.encora.web;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.test.web.servlet.MockMvc;
import org.junit.jupiter.api.BeforeEach;  
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest; 
import com.encora.web.Repo.UserRepository;
import com.encora.web.model.User;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
class UserControllerIntegrationTest {
	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private UserRepository userRepository;
	@BeforeEach
	void setup() {
		userRepository.save(new User(1L, "Alice"));
	}
	
	@Test
	void shouldReturnUserFromDatabase() throws Exception {
		mockMvc.perform(get("/users/1"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.name").value("Alice"));
	}
	@Test
	void shouldReturnNotFoundForMissingUser() throws Exception {
		mockMvc.perform(get("/users/99"))
			.andExpect(status().isNotFound());
	}
}