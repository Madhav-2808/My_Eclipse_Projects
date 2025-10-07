//package com.test; 
//
//import com.encora.web.MyService.UserService;
//import com.encora.web.Repo.UserRepository;
//import com.encora.web.model.MyModel;
//
//@ExtendWith(MockitoExtension.class)
//public class UserServiceTest {	 
//	@Mock
//	private UserRepository userRepository;
//	@InjectMocks
//	private UserService userService;
//	@Test
//	void shouldReturnUserName_whenUserExists() {
//	MyModel user = new MyModel(1L, "Alice");
//	when(userRepository.findById(1L)).thenReturn(Optional.of(user));
//	String result = userService.getUserNameById(1L);
//	assertEquals("Alice", result);
//	verify(userRepository).findById(1L);
//	}
//	@Test
//	void shouldReturnUnknown_whenUserNotFound( {
//	when(UserRepository.findByld(2L)).thenReturn(Optional.empty());
//	String result = UserService.getUserNameById(2L);
//	assertEquals("Unknown", result);
//} 