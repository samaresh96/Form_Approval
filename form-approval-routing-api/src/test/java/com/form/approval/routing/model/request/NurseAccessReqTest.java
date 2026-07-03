package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class NurseAccessReqTest {

	@Test
	void testNoArgsConstructor() {
		NurseAccessReq req = new NurseAccessReq();
		assertNotNull(req);
	}

	@Test
	void testSettersAndGetters() {

		NurseAccessReq req = new NurseAccessReq();

		req.setNurseAccessID(111L);
		req.setIndicator("IND");
		req.setAccessType("READ");

		assertEquals(111L, req.getNurseAccessID());
		assertEquals("IND", req.getIndicator());
		assertEquals("READ", req.getAccessType());
	}

	@Test
	void testAllArgsConstructor() {

		NurseAccessReq req = new NurseAccessReq(222L, "FLAG", "WRITE");

		assertEquals(222L, req.getNurseAccessID());
		assertEquals("FLAG", req.getIndicator());
		assertEquals("WRITE", req.getAccessType());
	}

	@Test
	void testToString() {

		NurseAccessReq req = new NurseAccessReq(333L, "X", "ADMIN");

		String result = req.toString();

		assertNotNull(result);
		assertTrue(result.contains("NurseAccessID=333"));
		assertTrue(result.contains("indicator=X"));
		assertTrue(result.contains("accessType=ADMIN"));
	}
}