package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserLoginTest {

	@Test
	public void testConstructor() {
		UserLogin userLogin = new UserLogin("testUser", "testPass", "key1,key2");

		assertEquals("testUser", userLogin.getUserId());
		assertEquals("testPass", userLogin.getPassword());
		assertEquals("key1,key2", userLogin.getConfigKeys());
	}

	@Test
	public void testGettersAndSetters() {
		UserLogin userLogin = new UserLogin(null, null, null);

		userLogin.setUserId("newUser");
		userLogin.setPassword("newPass");
		userLogin.setConfigKeys("keyA,keyB");

		assertEquals("newUser", userLogin.getUserId());
		assertEquals("newPass", userLogin.getPassword());
		assertEquals("keyA,keyB", userLogin.getConfigKeys());
	}

	@Test
	void testToString() {
		UserLogin req = new UserLogin();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
