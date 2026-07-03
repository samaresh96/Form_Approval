package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateUserReqTest {

	private UpdateUserReq updateUserReq;

	@Before
	public void setUp() {
		updateUserReq = new UpdateUserReq();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(updateUserReq);
	}

	@Test
	public void testParameterizedConstructor() {
		UpdateUserReq user = new UpdateUserReq(1L, "user123", 1001L, "John", "Doe", "john.doe@example.com", 10, "Admin",
				500L, "Description here", true, false, true, false, true, true, "Active", "CFG1", "avbhtstg", "", null);

		assertEquals(1L, user.getId());
		assertEquals("user123", user.getUserId());
		assertEquals(1001L, user.getEmployeeId());
		assertEquals("John", user.getFirstName());
		assertEquals("Doe", user.getLastName());
		assertEquals("john.doe@example.com", user.getEmailId());
		assertEquals(10, user.getLocationId());
		assertEquals("Admin", user.getUserType());
		assertEquals(500L, user.getAlternateApproverId());
		assertEquals("Description here", user.getDescription());
		assertTrue(user.isPrivilege());
		assertFalse(user.isRoutedActionForm());
		assertTrue(user.isGenerateReport());
		assertFalse(user.isBudgetTransfer());
		assertTrue(user.isReceivedEmail());
		assertTrue(user.isActive());
		assertEquals("Active", user.getIndicator());
		assertEquals("CFG1", user.getConfigKeys());
	}

	@Test
	public void testGettersAndSetters() {
		UpdateUserReq updateUserReq = new UpdateUserReq(1L, "user123", 1001L, "John", "Doe", "john.doe@example.com", 10,
				"Admin", 500L, "Description here", true, false, true, false, true, true, "Active", "CFG1", "avbhtstg",
				"", null);
		updateUserReq.setId(2L);
		updateUserReq.setUserId("user456");
		updateUserReq.setEmployeeId(2002L);
		updateUserReq.setFirstName("Jane");
		updateUserReq.setLastName("Smith");
		updateUserReq.setEmailId("jane.smith@example.com");
		updateUserReq.setLocationId(20);
		updateUserReq.setUserType("User");
		updateUserReq.setAlternateApproverId(600L);
		updateUserReq.setDescription("Another description");
		updateUserReq.setPrivilege(false);
		updateUserReq.setRoutedActionForm(true);
		updateUserReq.setGenerateReport(false);
		updateUserReq.setBudgetTransfer(true);
		updateUserReq.setReceivedEmail(false);
		updateUserReq.setActive(false);
		updateUserReq.setIndicator("Inactive");
		updateUserReq.setConfigKeys("CFG2");

		assertEquals(2L, updateUserReq.getId());
		assertEquals("user456", updateUserReq.getUserId());
		assertEquals(2002L, updateUserReq.getEmployeeId());
		assertEquals("Jane", updateUserReq.getFirstName());
		assertEquals("Smith", updateUserReq.getLastName());
		assertEquals("jane.smith@example.com", updateUserReq.getEmailId());
		assertEquals(20, updateUserReq.getLocationId());
		assertEquals("User", updateUserReq.getUserType());
		assertEquals(600L, updateUserReq.getAlternateApproverId());
		assertEquals("Another description", updateUserReq.getDescription());
		assertFalse(updateUserReq.isPrivilege());
		assertTrue(updateUserReq.isRoutedActionForm());
		assertFalse(updateUserReq.isGenerateReport());
		assertTrue(updateUserReq.isBudgetTransfer());
		assertFalse(updateUserReq.isReceivedEmail());
		assertFalse(updateUserReq.isActive());
		assertEquals("Inactive", updateUserReq.getIndicator());
		assertEquals("CFG2", updateUserReq.getConfigKeys());
	}

	@Test
	void testToString() {
		UpdateUserReq updateUserReq = new UpdateUserReq(1L, "user123", 1001L, "John", "Doe", "john.doe@example.com", 10,
				"Admin", 500L, "Description here", true, false, true, false, true, true, "Active", "CFG1", "avbhtstg",
				"", null);
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, updateUserReq.toString());
	}

}
