package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetUserDetailsRespTest {

	private GetUserDetailsResp getUserDetailsResp;

	@Before
	public void setUp() {
		getUserDetailsResp = new GetUserDetailsResp();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(getUserDetailsResp);
	}

	@Test
	public void testParameterizedConstructor() {
		GetUserDetailsResp resp = new GetUserDetailsResp(1L, "user123", "pass123", 101L, "John Doe", "john@example.com",
				5, "ADMIN", 202L, "Test description", true, false, true, false, true, true, "Y");

		assertEquals(1L, resp.getId());
		assertEquals("user123", resp.getUserId());
		assertEquals("pass123", resp.getPassword());
		assertEquals(101L, resp.getEmployeeId());
		assertEquals("John Doe", resp.getName());
		assertEquals("john@example.com", resp.getEmailId());
		assertEquals(5, resp.getLocationId());
		assertEquals("ADMIN", resp.getUserType());
		assertEquals(202L, resp.getAlternateApproverId());
		assertEquals("Test description", resp.getDescription());
		assertTrue(resp.isPrivilege());
		assertFalse(resp.isRoutedActionForm());
		assertTrue(resp.isGenerateReport());
		assertFalse(resp.isBudgetTransfer());
		assertTrue(resp.isReceivedEmail());
		assertTrue(resp.isActive());
		assertEquals("Y", resp.getIndicator());
	}

	@Test
	public void testGettersAndSetters() {
		GetUserDetailsResp getUserDetailsResp = new GetUserDetailsResp(1L, "user123", "pass123", 101L, "John Doe",
				"john@example.com", 5, "ADMIN", 202L, "Test description", true, false, true, false, true, true, "Y");
		getUserDetailsResp.setId(2L);
		getUserDetailsResp.setUserId("user456");
		getUserDetailsResp.setPassword("pass456");
		getUserDetailsResp.setEmployeeId(202L);
		getUserDetailsResp.setName("Jane Smith");
		getUserDetailsResp.setEmailId("jane@example.com");
		getUserDetailsResp.setLocationId(10);
		getUserDetailsResp.setUserType("USER");
		getUserDetailsResp.setAlternateApproverId(303L);
		getUserDetailsResp.setDescription("Updated description");
		getUserDetailsResp.setPrivilege(false);
		getUserDetailsResp.setRoutedActionForm(true);
		getUserDetailsResp.setGenerateReport(false);
		getUserDetailsResp.setBudgetTransfer(true);
		getUserDetailsResp.setReceivedEmail(false);
		getUserDetailsResp.setActive(false);
		getUserDetailsResp.setIndicator("N");

		assertEquals(2L, getUserDetailsResp.getId());
		assertEquals("user456", getUserDetailsResp.getUserId());
		assertEquals("pass456", getUserDetailsResp.getPassword());
		assertEquals(202L, getUserDetailsResp.getEmployeeId());
		assertEquals("Jane Smith", getUserDetailsResp.getName());
		assertEquals("jane@example.com", getUserDetailsResp.getEmailId());
		assertEquals(10, getUserDetailsResp.getLocationId());
		assertEquals("USER", getUserDetailsResp.getUserType());
		assertEquals(303L, getUserDetailsResp.getAlternateApproverId());
		assertEquals("Updated description", getUserDetailsResp.getDescription());
		assertFalse(getUserDetailsResp.isPrivilege());
		assertTrue(getUserDetailsResp.isRoutedActionForm());
		assertFalse(getUserDetailsResp.isGenerateReport());
		assertTrue(getUserDetailsResp.isBudgetTransfer());
		assertFalse(getUserDetailsResp.isReceivedEmail());
		assertFalse(getUserDetailsResp.isActive());
		assertEquals("N", getUserDetailsResp.getIndicator());
	}

	@Test
	void testToString() {
		GetUserDetailsResp getUserDetailsResp = new GetUserDetailsResp(1L, "user123", "pass123", 101L, "John Doe",
				"john@example.com", 5, "ADMIN", 202L, "Test description", true, false, true, false, true, true, "Y");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, getUserDetailsResp.toString());
	}
}
