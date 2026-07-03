package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AdditionalAccessReqTest {

	@Test
	void testNoArgsConstructor() {
		AdditionalAccessReq req = new AdditionalAccessReq();
		assertNotNull(req);
	}

	@Test
	void testSettersAndGetters() {

		AdditionalAccessReq req = new AdditionalAccessReq();

		req.setAdditionalAccessID(101L);
		req.setIndicator("IND");
		req.setAccessType("READ");

		assertEquals(101L, req.getAdditionalAccessID());
		assertEquals("IND", req.getIndicator());
		assertEquals("READ", req.getAccessType());
	}

	@Test
	void testAllArgsConstructor() {

		AdditionalAccessReq req = new AdditionalAccessReq(202L, "FLAG", "WRITE");

		assertEquals(202L, req.getAdditionalAccessID());
		assertEquals("FLAG", req.getIndicator());
		assertEquals("WRITE", req.getAccessType());
	}

	@Test
	void testToString() {

		AdditionalAccessReq req = new AdditionalAccessReq(303L, "X", "ADMIN");

		String result = req.toString();

		assertNotNull(result);
		assertTrue(result.contains("additionalAccessID=303"));
		assertTrue(result.contains("indicator=X"));
		assertTrue(result.contains("accessType=ADMIN"));
	}
}