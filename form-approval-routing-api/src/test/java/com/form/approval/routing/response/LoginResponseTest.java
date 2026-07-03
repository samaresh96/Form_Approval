package com.form.approval.routing.response;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Map;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LoginResponseTest {

	private LoginResponse loginResponse;

	@Before
	public void setUp() {
		loginResponse = new LoginResponse();
	}

	@Test
	public void testNoArgsConstructor() {
		LoginResponse obj = new LoginResponse();
		assertNotNull(obj);
		assertFalse(obj.isValid());
		assertEquals(0, obj.getResultCode());
		assertNull(obj.getMessage());
		assertNull(obj.getUserName());
		assertEquals(0L, obj.getLoggedInUserId());
		assertNull(obj.getConfigList());
	}

	@Test
	public void testAllArgsConstructor() {
		Map<String, String> config = new HashMap<>();
		config.put("key1", "value1");

		LoginResponse obj = new LoginResponse(true, 1, "Login successful", "JohnDoe", 12345L, config);

		assertTrue(obj.isValid());
		assertEquals(1, obj.getResultCode());
		assertEquals("Login successful", obj.getMessage());
		assertEquals("JohnDoe", obj.getUserName());
		assertEquals(12345L, obj.getLoggedInUserId());
		assertEquals(config, obj.getConfigList());
	}

	@Test
	public void testGetterSetter() {
		LoginResponse obj = new LoginResponse();

		obj.setValid(true);
		obj.setResultCode(2);
		obj.setMessage("Test message");
		obj.setUserName("Alice");
		obj.setLoggedInUserId(98765L);

		Map<String, String> config = new HashMap<>();
		config.put("k", "v");
		obj.setConfigList(config);

		assertTrue(obj.isValid());
		assertEquals(2, obj.getResultCode());
		assertEquals("Test message", obj.getMessage());
		assertEquals("Alice", obj.getUserName());
		assertEquals(98765L, obj.getLoggedInUserId());
		assertEquals(config, obj.getConfigList());
	}

	@Test
	void testToString() {
		LoginResponse response = new LoginResponse();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, response.toString());
	}

}
