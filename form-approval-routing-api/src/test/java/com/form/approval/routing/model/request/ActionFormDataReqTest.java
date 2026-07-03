package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ActionFormDataReqTest {

	@Test
	void testNoArgsConstructorAndSettersGetters() {
		ActionFormDataReq req = new ActionFormDataReq();

		req.setStatus("APPROVED");
		req.setStart("2026-01-01");
		req.setEnd("2026-01-31");

		assertEquals("APPROVED", req.getStatus());
		assertEquals("2026-01-01", req.getStart());
		assertEquals("2026-01-31", req.getEnd());
	}

	@Test
	void testAllArgsConstructor() {
		ActionFormDataReq req = new ActionFormDataReq("PENDING", "2026-02-01", "2026-02-28");

		assertEquals("PENDING", req.getStatus());
		assertEquals("2026-02-01", req.getStart());
		assertEquals("2026-02-28", req.getEnd());
	}

	@Test
	void testToString() {
		ActionFormDataReq req = new ActionFormDataReq("REJECTED", "A", "B");

		String result = req.toString();

		assertTrue(result.contains("REJECTED"));
		assertTrue(result.contains("A"));
		assertTrue(result.contains("B"));
	}
}