package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CopyActionFormReqTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		CopyActionFormReq req = new CopyActionFormReq();

		// Use setters
		req.setFormNo(100L);
		req.setFormId(200L);
		req.setInitiatedBy(300L);
		req.setOrganisedBy(400L);

		// Assertions
		assertEquals(100L, req.getFormNo());
		assertEquals(200L, req.getFormId());
		assertEquals(300L, req.getInitiatedBy());
		assertEquals(400L, req.getOrganisedBy());
	}

	@Test
	public void testAllArgsConstructor() {
		CopyActionFormReq req = new CopyActionFormReq(101L, 201L, 301L, 401L);

		// Assertions
		assertEquals(101L, req.getFormNo());
		assertEquals(201L, req.getFormId());
		assertEquals(301L, req.getInitiatedBy());
		assertEquals(401L, req.getOrganisedBy());
	}

	@Test
	void testToString() {
		CopyActionFormReq req = new CopyActionFormReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
