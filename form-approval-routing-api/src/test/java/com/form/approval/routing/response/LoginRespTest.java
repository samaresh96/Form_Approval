package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LoginRespTest {

	@Test
	public void testNoArgsConstructor() {
		LoginResp resp = new LoginResp();
		assertNotNull(resp);
	}

	@Test
	public void testAllArgsConstructor() {
		LoginResp resp = new LoginResp(true, 200, 101, "John Doe", "ADMIN", "JD101", "Administrator",
				"john.doe@example.com", "password123", "201,202", null, null);

		assertTrue(resp.isValid());
		assertEquals(200, resp.getStatusCode());
		assertEquals(101, resp.getLoggedInUserId());
		assertEquals("John Doe", resp.getLoggedInUserName());
		assertEquals("ADMIN", resp.getLoggedInUserType());
		assertEquals("JD101", resp.getLoggedInUserUserId());
		assertEquals("Administrator", resp.getLoggedInUserTypeName());
		assertEquals("john.doe@example.com", resp.getLoggedInUserEmail());
		assertEquals("password123", resp.getLoggedInPassword());
		assertEquals("201,202", resp.getAlternateApproverIds());
	}

	@Test
	public void testGettersAndSetters() {
		LoginResp resp = new LoginResp();

		resp.setValid(false);
		resp.setStatusCode(401);
		resp.setLoggedInUserId(202);
		resp.setLoggedInUserName("Jane Smith");
		resp.setLoggedInUserType("USER");
		resp.setLoggedInUserUserId("JS202");
		resp.setLoggedInUserTypeName("Standard User");
		resp.setLoggedInUserEmail("jane.smith@example.com");
		resp.setLoggedInPassword("securePass");
		resp.setAlternateApproverIds("301,302");

		assertFalse(resp.isValid());
		assertEquals(401, resp.getStatusCode());
		assertEquals(202, resp.getLoggedInUserId());
		assertEquals("Jane Smith", resp.getLoggedInUserName());
		assertEquals("USER", resp.getLoggedInUserType());
		assertEquals("JS202", resp.getLoggedInUserUserId());
		assertEquals("Standard User", resp.getLoggedInUserTypeName());
		assertEquals("jane.smith@example.com", resp.getLoggedInUserEmail());
		assertEquals("securePass", resp.getLoggedInPassword());
		assertEquals("301,302", resp.getAlternateApproverIds());
	}

	@Test
	void testToString() {
		LoginResp resp = new LoginResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}
}
