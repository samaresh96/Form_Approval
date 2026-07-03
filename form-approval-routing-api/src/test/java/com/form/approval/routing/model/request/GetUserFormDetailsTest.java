package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetUserFormDetailsTest {

	private GetUserFormDetails getUserFormDetails;

	@Before
	public void setUp() {
		getUserFormDetails = new GetUserFormDetails();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(getUserFormDetails);
	}

	@Test
	public void testParameterizedConstructor() {
		GetUserFormDetails req = new GetUserFormDetails(1L, "user123", 25, 3, "CFG_KEY", "LOOKUP1,LOOKUP2",
				"ADMIN,USER", "ADMIN,USER");

		assertEquals(1L, req.getId());
		assertEquals("user123", req.getUserId());
		assertEquals(25, req.getPageSize());
		assertEquals(3, req.getPageNo());
		assertEquals("CFG_KEY", req.getConfigKeys());
		assertEquals("LOOKUP1,LOOKUP2", req.getLookupTypes());
		assertEquals("ADMIN,USER", req.getUserTypes());
	}

	@Test
	public void testGettersAndSetters() {
		GetUserFormDetails getUserFormDetails = new GetUserFormDetails(1L, "user123", 25, 3, "CFG_KEY",
				"LOOKUP1,LOOKUP2", "ADMIN,USER", "ADMIN,USER");
		getUserFormDetails.setId(10L);
		getUserFormDetails.setUserId("user999");
		getUserFormDetails.setPageSize(50);
		getUserFormDetails.setPageNo(5);
		getUserFormDetails.setConfigKeys("CFG1");
		getUserFormDetails.setLookupTypes("TYPE1");
		getUserFormDetails.setUserTypes("GUEST");

		assertEquals(10L, getUserFormDetails.getId());
		assertEquals("user999", getUserFormDetails.getUserId());
		assertEquals(50, getUserFormDetails.getPageSize());
		assertEquals(5, getUserFormDetails.getPageNo());
		assertEquals("CFG1", getUserFormDetails.getConfigKeys());
		assertEquals("TYPE1", getUserFormDetails.getLookupTypes());
		assertEquals("GUEST", getUserFormDetails.getUserTypes());
	}

	@Test
	void testToString() {
		GetUserFormDetails req = new GetUserFormDetails(1L, "user123", 25, 3, "CFG_KEY", "LOOKUP1,LOOKUP2",
				"ADMIN,USER", "ADMIN,USER");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
