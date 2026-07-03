package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LogInReqTest {
	private LogInReq logInReq;

	@Before
	public void setUp() {
		logInReq = new LogInReq();
	}

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		LogInReq req = new LogInReq();

		req.setUserId("user1");
		req.setPassword("pass123");
		req.setConfigKeys("KEY1,KEY2");
		req.setImpersonateUserId("impUser");

		assertEquals("user1", req.getUserId());
		assertEquals("pass123", req.getPassword());
		assertEquals("KEY1,KEY2", req.getConfigKeys());
		assertEquals("impUser", req.getImpersonateUserId());
	}

	@Test
	public void testParameterizedConstructor() {
		LogInReq req = new LogInReq("admin", "admin123", "CONFIG_A", "impersonator", null, null);

		assertEquals("admin", req.getUserId());
		assertEquals("admin123", req.getPassword());
		assertEquals("CONFIG_A", req.getConfigKeys());
		assertEquals("impersonator", req.getImpersonateUserId());
	}

	@Test
	void testToString() {
		LogInReq req = new LogInReq("user123", "password123", null, null, null, null);
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
