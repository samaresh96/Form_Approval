package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserFormInfoReqTest {

	private UserFormInfoReq userFormInfoReq;

	@Before
	public void setUp() {
		userFormInfoReq = new UserFormInfoReq();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(userFormInfoReq);
	}

	@Test
	public void testParameterizedConstructor() {
		UserFormInfoReq req = new UserFormInfoReq(1L, "ADMIN", "LOOKUP1,LOOKUP2", "CFG_KEY1", "FORM_TYPE_A",
				"ADMIN,USER");

		assertEquals(1L, req.getId());
		assertEquals("ADMIN", req.getUserType());
		assertEquals("LOOKUP1,LOOKUP2", req.getLookupTypes());
		assertEquals("CFG_KEY1", req.getConfigKeys());
		assertEquals("FORM_TYPE_A", req.getFormInfoType());
	}

	@Test
	public void testGettersAndSetters() {

		UserFormInfoReq userFormInfoReq = new UserFormInfoReq(1L, "ADMIN", "LOOKUP1,LOOKUP2", "CFG_KEY1", "FORM_TYPE_A",
				"ADMIN,USER");
		userFormInfoReq.setId(10L);
		userFormInfoReq.setUserType("USER");
		userFormInfoReq.setLookupTypes("LOOKUP3");
		userFormInfoReq.setConfigKeys("CFG_KEY2");
		userFormInfoReq.setFormInfoType("FORM_TYPE_B");
		userFormInfoReq.setUserId("user123");
		userFormInfoReq.setPagesize(50);
		userFormInfoReq.setPageNumber(2);

		assertEquals(10L, userFormInfoReq.getId());
		assertEquals("USER", userFormInfoReq.getUserType());
		assertEquals("LOOKUP3", userFormInfoReq.getLookupTypes());
		assertEquals("CFG_KEY2", userFormInfoReq.getConfigKeys());
		assertEquals("FORM_TYPE_B", userFormInfoReq.getFormInfoType());
		assertEquals("user123", userFormInfoReq.getUserId());
		assertEquals(50, userFormInfoReq.getPagesize());
		assertEquals(2, userFormInfoReq.getPageNumber());
	}

	@Test
	void testToString() {
		UserFormInfoReq req = new UserFormInfoReq(1L, "ADMIN", "LOOKUP1,LOOKUP2", "CFG_KEY1", "FORM_TYPE_A",
				"ADMIN,USER");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
