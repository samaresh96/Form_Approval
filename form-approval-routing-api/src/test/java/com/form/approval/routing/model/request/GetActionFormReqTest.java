package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetActionFormReqTest {

	@Test
	public void testNoArgsConstructor() {
		GetActionFormReq req = new GetActionFormReq();
		assertNotNull(req);
	}

	@Test
	public void testAllArgsConstructorAndGetters() {
		GetActionFormReq req = new GetActionFormReq(1L, 10L, "ADMIN", "LOOKUP_TYPE", "CONFIG_KEY", "FORM_INFO",
				"DISPLAY", true, "NEW", null);

		assertEquals(1L, req.getFormId());
		assertEquals(10L, req.getFormNo());
		assertEquals("ADMIN", req.getUserType());
		assertEquals("LOOKUP_TYPE", req.getLookupTypes());
		assertEquals("CONFIG_KEY", req.getConfigKeys());
		assertEquals("FORM_INFO", req.getFormInfoType());
		assertEquals("DISPLAY", req.getDisplayValue());
		assertTrue(req.isDetails());
	}

	@Test
	public void testSettersAndGetters() {
		GetActionFormReq req = new GetActionFormReq();

		req.setFormId(2L);
		req.setFormNo(20L);
		req.setUserType("USER");
		req.setLookupTypes("LOOKUP");
		req.setConfigKeys("KEYS");
		req.setFormInfoType("INFO");
		req.setDisplayValue("VALUE");
		req.setDetails(false);

		assertEquals(2L, req.getFormId());
		assertEquals(20L, req.getFormNo());
		assertEquals("USER", req.getUserType());
		assertEquals("LOOKUP", req.getLookupTypes());
		assertEquals("KEYS", req.getConfigKeys());
		assertEquals("INFO", req.getFormInfoType());
		assertEquals("VALUE", req.getDisplayValue());
		assertFalse(req.isDetails());
	}

	@Test
	void testToString() {
		GetActionFormReq req = new GetActionFormReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
