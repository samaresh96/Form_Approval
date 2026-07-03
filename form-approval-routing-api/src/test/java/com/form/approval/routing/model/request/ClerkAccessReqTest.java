package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ClerkAccessReqTest {

	@Test
	void testNoArgsConstructor() {
		ClerkAccessReq req = new ClerkAccessReq();
		assertNotNull(req);
	}

	@Test
	void testSettersAndGetters() {

		ClerkAccessReq req = new ClerkAccessReq();

		req.setClerkAccessID(111L);
		req.setIndicator("IND");
		req.setAccessType("READ");

		assertEquals(111L, req.getClerkAccessID());
		assertEquals("IND", req.getIndicator());
		assertEquals("READ", req.getAccessType());
	}

	@Test
	void testAllArgsConstructor() {

		ClerkAccessReq req = new ClerkAccessReq(222L, "FLAG", "WRITE");

		assertEquals(222L, req.getClerkAccessID());
		assertEquals("FLAG", req.getIndicator());
		assertEquals("WRITE", req.getAccessType());
	}

	@Test
	void testToString() {

		ClerkAccessReq req = new ClerkAccessReq(333L, "X", "ADMIN");

		String result = req.toString();

		assertNotNull(result);
		assertTrue(result.contains("ClerkAccessID=333"));
		assertTrue(result.contains("indicator=X"));
		assertTrue(result.contains("accessType=ADMIN"));
	}
}