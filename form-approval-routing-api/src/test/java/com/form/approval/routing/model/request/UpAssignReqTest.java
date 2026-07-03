package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class UpAssignReqTest {

	@Test
	void testNoArgsConstructorAndSetterGetter() {
		UpAssignReq req = new UpAssignReq();

		req.setDriverId(100L);

		assertEquals(100L, req.getDriverId());
	}

	@Test
	void testAllArgsConstructor() {
		UpAssignReq req = new UpAssignReq(200L);

		assertEquals(200L, req.getDriverId());
	}

	@Test
	void testToString() {
		UpAssignReq req = new UpAssignReq(300L);

		String result = req.toString();

		assertTrue(result.contains("driverId=300"));
		assertTrue(result.contains("UpAssignReq"));
	}
}