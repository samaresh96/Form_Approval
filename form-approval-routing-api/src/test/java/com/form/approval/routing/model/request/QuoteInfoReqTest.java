package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class QuoteInfoReqTest {

	@Test
	public void testDefaultConstructor() {
		QuoteInfoReq req = new QuoteInfoReq();
		assertNotNull(req);
	}

	@Test
	public void testParameterizedConstructor() {
		QuoteInfoReq req = new QuoteInfoReq(101L, "TYPE1", "KEY1", "Display Value");

		assertEquals(101L, req.getFormNo());
		assertEquals("TYPE1", req.getLookupTypes());
		assertEquals("KEY1", req.getConfigKeys());
		assertEquals("Display Value", req.getDisplayValue());
	}

	@Test
	public void testGettersAndSetters() {
		QuoteInfoReq req = new QuoteInfoReq();

		req.setFormNo(202L);
		req.setLookupTypes("TYPE2");
		req.setConfigKeys("KEY2");
		req.setDisplayValue("Another Display");

		assertEquals(202L, req.getFormNo());
		assertEquals("TYPE2", req.getLookupTypes());
		assertEquals("KEY2", req.getConfigKeys());
		assertEquals("Another Display", req.getDisplayValue());
	}

	@Test
	void testToString() {
		QuoteInfoReq req = new QuoteInfoReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
