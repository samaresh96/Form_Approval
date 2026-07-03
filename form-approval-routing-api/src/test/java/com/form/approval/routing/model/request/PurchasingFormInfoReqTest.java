package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PurchasingFormInfoReqTest {

	private PurchasingFormInfoReq req;

	@Before
	public void setUp() {
		req = new PurchasingFormInfoReq();
	}

	@Test
	public void testSettersAndGetters() {
		PurchasingFormInfoReq req = new PurchasingFormInfoReq();
		req.setConfigKeys("KEY1,KEY2");
		req.setLookupTypes("TYPE1");
		req.setUserType("ADMIN");
		req.setDisplayValue("Display Text");
		req.setFormNumber(12345L);

		assertEquals("KEY1,KEY2", req.getConfigKeys());
		assertEquals("TYPE1", req.getLookupTypes());
		assertEquals("ADMIN", req.getUserType());
		assertEquals("Display Text", req.getDisplayValue());
		assertEquals(12345L, req.getFormNumber());
	}

	@Test
	public void testParameterizedConstructor() {
		PurchasingFormInfoReq req = new PurchasingFormInfoReq("CFG1", "LOOKUP1", "USER", "Sample Display", 9999L);

		assertEquals("CFG1", req.getConfigKeys());
		assertEquals("LOOKUP1", req.getLookupTypes());
		assertEquals("USER", req.getUserType());
		assertEquals("Sample Display", req.getDisplayValue());
		assertEquals(9999L, req.getFormNumber());
	}

	@Test
	void testToString() {
		PurchasingFormInfoReq req = new PurchasingFormInfoReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
