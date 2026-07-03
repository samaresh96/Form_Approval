package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PersonalFormReqTest {

	@Test
	public void testNoArgsConstructor() {
		PersonalFormReq req = new PersonalFormReq();
		assertNotNull(req);
	}

	@Test
	public void testParameterizedConstructor() {
		PersonalFormReq req = new PersonalFormReq(1L, "USER001", "ADMIN", "LOOKUP_TYPE", "CONFIG_KEY", "Display Value",
				100L, "NEW", "NEW");

		assertEquals(1L, req.getId());
		assertEquals("USER001", req.getUserId());
		assertEquals("ADMIN", req.getUserType());
		assertEquals("LOOKUP_TYPE", req.getLookupType());
		assertEquals("CONFIG_KEY", req.getConfigKeys());
		assertEquals("Display Value", req.getDisplayValue());
		assertEquals(100L, req.getFormNo());
	}

	@Test
	public void testSettersAndGetters() {
		PersonalFormReq req = new PersonalFormReq();

		req.setId(2L);
		req.setUserId("USER002");
		req.setUserType("EMPLOYEE");
		req.setLookupType("ROLE");
		req.setConfigKeys("KEY_123");
		req.setDisplayValue("Some Value");
		req.setFormNo(200L);

		assertEquals(2L, req.getId());
		assertEquals("USER002", req.getUserId());
		assertEquals("EMPLOYEE", req.getUserType());
		assertEquals("ROLE", req.getLookupType());
		assertEquals("KEY_123", req.getConfigKeys());
		assertEquals("Some Value", req.getDisplayValue());
		assertEquals(200L, req.getFormNo());
	}

	@Test
	void testToString() {
		PersonalFormReq req = new PersonalFormReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
