package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GrantFormInfoReqTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		GrantFormInfoReq req = new GrantFormInfoReq();

		req.setFormNo(1001L);
		req.setUserType("ADMIN");
		req.setLookupTypes("TYPE1,TYPE2");
		req.setConfigKeys("KEY1,KEY2");
		req.setFormInfoType("FORM_INFO");
		req.setDisplayValue("Display Value");

		assertEquals(1001L, req.getFormNo());
		assertEquals("ADMIN", req.getUserType());
		assertEquals("TYPE1,TYPE2", req.getLookupTypes());
		assertEquals("KEY1,KEY2", req.getConfigKeys());
		assertEquals("FORM_INFO", req.getFormInfoType());
		assertEquals("Display Value", req.getDisplayValue());
	}

	@Test
	public void testParameterizedConstructor() {
		GrantFormInfoReq req = new GrantFormInfoReq(2002L, "USER", "LOOKUP1", "CONF1", "FORM_TYPE", "Value");

		assertEquals(2002L, req.getFormNo());
		assertEquals("USER", req.getUserType());
		assertEquals("LOOKUP1", req.getLookupTypes());
		assertEquals("CONF1", req.getConfigKeys());
		assertEquals("FORM_TYPE", req.getFormInfoType());
		assertEquals("Value", req.getDisplayValue());
	}

	@Test
	void testToString() {
		GrantFormInfoReq req = new GrantFormInfoReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
