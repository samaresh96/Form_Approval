package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetUserDetailsReqTest {

	private GetUserDetailsReq getUserDetailsReq;

	@Before
	public void setUp() {
		getUserDetailsReq = new GetUserDetailsReq();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(getUserDetailsReq);
	}

	@Test
	public void testParameterizedConstructor() {
		GetUserDetailsReq req = new GetUserDetailsReq(1L, "user123", 101, true, false, true, false, true, 20, 2,
				"ADMIN", "LOOKUP_TYPE", "KEY1,KEY2", "Display Value", null, null);

		assertEquals(1L, req.getId());
		assertEquals("user123", req.getUserId());
		assertEquals(101, req.getLocationId());
		assertTrue(req.isPrivilege());
		assertFalse(req.isRoutedActionForm());
		assertTrue(req.isGenerateReport());
		assertFalse(req.isBudgetTransfer());
		assertTrue(req.isReciveEmail());
		assertEquals(20, req.getPageSize());
		assertEquals(2, req.getPageNumber());
		assertEquals("ADMIN", req.getUserType());
		assertEquals("LOOKUP_TYPE", req.getLookupType());
		assertEquals("KEY1,KEY2", req.getConfigKeys());
		assertEquals("Display Value", req.getDisplayValue());
	}

	@Test
	public void testGettersAndSetters() {
		GetUserDetailsReq getUserDetailsReq = new GetUserDetailsReq(1L, "user123", 101, true, false, true, false, true,
				20, 2, "ADMIN", "LOOKUP_TYPE", "KEY1,KEY2", "Display Value", null, null);
		getUserDetailsReq.setId(10L);
		getUserDetailsReq.setUserId("user999");
		getUserDetailsReq.setLocationId(202);
		getUserDetailsReq.setPrivilege(true);
		getUserDetailsReq.setRoutedActionForm(true);
		getUserDetailsReq.setGenerateReport(false);
		getUserDetailsReq.setBudgetTransfer(true);
		getUserDetailsReq.setReciveEmail(false);
		getUserDetailsReq.setPageSize(50);
		getUserDetailsReq.setPageNumber(5);
		getUserDetailsReq.setUserType("USER");
		getUserDetailsReq.setLookupType("TYPE2");
		getUserDetailsReq.setConfigKeys("CFG1");
		getUserDetailsReq.setDisplayValue("Value");

		assertEquals(10L, getUserDetailsReq.getId());
		assertEquals("user999", getUserDetailsReq.getUserId());
		assertEquals(202, getUserDetailsReq.getLocationId());
		assertTrue(getUserDetailsReq.isPrivilege());
		assertTrue(getUserDetailsReq.isRoutedActionForm());
		assertFalse(getUserDetailsReq.isGenerateReport());
		assertTrue(getUserDetailsReq.isBudgetTransfer());
		assertFalse(getUserDetailsReq.isReciveEmail());
		assertEquals(50, getUserDetailsReq.getPageSize());
		assertEquals(5, getUserDetailsReq.getPageNumber());
		assertEquals("USER", getUserDetailsReq.getUserType());
		assertEquals("TYPE2", getUserDetailsReq.getLookupType());
		assertEquals("CFG1", getUserDetailsReq.getConfigKeys());
		assertEquals("Value", getUserDetailsReq.getDisplayValue());
	}

	@Test
	void testToString() {
		GetUserDetailsReq req = new GetUserDetailsReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
