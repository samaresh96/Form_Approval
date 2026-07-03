package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PaymentFormInfoReqTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		PaymentFormInfoReq req = new PaymentFormInfoReq();

		// Use setters
		req.setFormNo(100L);
		req.setUserType("Admin");
		req.setLookupTypes("TypeA,TypeB");
		req.setConfigKeys("Key1,Key2");
		req.setFormInfoType("FormType1");
		req.setDisplayValue("Display Name");

		// Assertions
		assertEquals(100L, req.getFormNo());
		assertEquals("Admin", req.getUserType());
		assertEquals("TypeA,TypeB", req.getLookupTypes());
		assertEquals("Key1,Key2", req.getConfigKeys());
		assertEquals("FormType1", req.getFormInfoType());
		assertEquals("Display Name", req.getDisplayValue());
	}

	@Test
	public void testAllArgsConstructor() {
		PaymentFormInfoReq req = new PaymentFormInfoReq(101L, "User", "TypeC", "Key3", "FormType2", "Display Value 2");

		// Assertions
		assertEquals(101L, req.getFormNo());
		assertEquals("User", req.getUserType());
		assertEquals("TypeC", req.getLookupTypes());
		assertEquals("Key3", req.getConfigKeys());
		assertEquals("FormType2", req.getFormInfoType());
		assertEquals("Display Value 2", req.getDisplayValue());
	}

	@Test
	void testToString() {
		PaymentFormInfoReq req = new PaymentFormInfoReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
