package com.encora.web;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import com.encora.web.MyService.NotService;

@ExtendWith(MockitoExtension.class)
public class NotServiceTest{
	private final NotService service = new NotService();
	@Test
	void shouldSendEmailAsyncSuccessfully() throws Exception {
		CompletableFuture<String> future =service.sendEmailAsync("test@example.com");
		String result = future.get(1, TimeUnit.SECONDS);
		assertEquals("Email sent to test@example.com", result);
	}
}