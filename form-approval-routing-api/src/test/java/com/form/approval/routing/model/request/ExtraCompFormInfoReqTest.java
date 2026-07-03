package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ExtraCompFormInfoReqTest {

	@Test
	public void testDefaultConstructor() {
		ExtraCompFormInfoReq req = new ExtraCompFormInfoReq();
		assertNotNull(req);
	}

	@Test
	public void testParameterizedConstructor() {
		ExtraCompFormInfoReq req = new ExtraCompFormInfoReq(7001L, "ADMIN", "LOOKUP1,LOOKUP2", "KEY1,KEY2", "FORM_INFO",
				"Display Value");

		assertEquals(7001L, req.getFormNo());
		assertEquals("ADMIN", req.getUserType());
		assertEquals("LOOKUP1,LOOKUP2", req.getLookupTypes());
		assertEquals("KEY1,KEY2", req.getConfigKeys());
		assertEquals("FORM_INFO", req.getFormInfoType());
		assertEquals("Display Value", req.getDisplayValue());
	}

	@Test
	public void testGettersAndSetters() {
		ExtraCompFormInfoReq req = new ExtraCompFormInfoReq();

		req.setFormNo(8001L);
		req.setUserType("USER");
		req.setLookupTypes("LOOKUP3");
		req.setConfigKeys("KEY3");
		req.setFormInfoType("DETAIL_INFO");
		req.setDisplayValue("Another Display");

		assertEquals(8001L, req.getFormNo());
		assertEquals("USER", req.getUserType());
		assertEquals("LOOKUP3", req.getLookupTypes());
		assertEquals("KEY3", req.getConfigKeys());
		assertEquals("DETAIL_INFO", req.getFormInfoType());
		assertEquals("Another Display", req.getDisplayValue());
	}

	@Test
	void testToString() {
		ExtraCompFormInfoReq req = new ExtraCompFormInfoReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
