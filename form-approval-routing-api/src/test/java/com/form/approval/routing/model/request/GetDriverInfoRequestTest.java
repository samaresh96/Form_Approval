package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GetDriverInfoRequestTest {

	@Test
	void testNoArgsConstructorAndSettersGetters() {
		GetDriverInfoRequest req = new GetDriverInfoRequest();

		req.setDriverId(100L);
		req.setPageSize(10);
		req.setPageNumber(1);
		req.setConfigKeys("Key1,Key2");
		req.setDriverName("John");

		assertEquals(100L, req.getDriverId());
		assertEquals(10, req.getPageSize());
		assertEquals(1, req.getPageNumber());
		assertEquals("Key1,Key2", req.getConfigKeys());
		assertEquals("John", req.getDriverName());
	}

	@Test
	void testAllArgsConstructor() {
		GetDriverInfoRequest req = new GetDriverInfoRequest(200L, 20, 2, "KeyA,KeyB", "Mike");

		assertEquals(200L, req.getDriverId());
		assertEquals(20, req.getPageSize());
		assertEquals(2, req.getPageNumber());
		assertEquals("KeyA,KeyB", req.getConfigKeys());
		assertEquals("Mike", req.getDriverName());
	}

	@Test
	void testToString() {
		GetDriverInfoRequest req = new GetDriverInfoRequest(300L, 30, 3, "KeyX", "David");

		String result = req.toString();

		assertTrue(result.contains("GetDriverInfoRequest"));
		assertTrue(result.contains("300"));
		assertTrue(result.contains("David"));
	}
}