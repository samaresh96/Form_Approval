package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CopyTransportFormReqTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		CopyTransportFormReq req = new CopyTransportFormReq();

		// Use setters
		req.setFormNo(100L);
		req.setFormId(200L);
		req.setInitiatedBy(300L);
		req.setUserId("400L");

		// Assert values via getters
		assertEquals(100L, req.getFormNo());
		assertEquals(200L, req.getFormId());
		assertEquals(300L, req.getInitiatedBy());
		assertEquals(400L, req.getUserId());
	}

	@Test
	public void testAllArgsConstructor() {
		CopyTransportFormReq req = new CopyTransportFormReq(101L, 201L, 301L, "401L");

		// Assert constructor values
		assertEquals(101L, req.getFormNo());
		assertEquals(201L, req.getFormId());
		assertEquals(301L, req.getInitiatedBy());
		assertEquals(401L, req.getUserId());
	}

	@Test
	void testToString() {
		CopyTransportFormReq req = new CopyTransportFormReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
