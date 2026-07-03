package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GetAllRouteReqTest {

	@Test
	void testNoArgsConstructorAndSettersGetters() {
		GetAllRouteReq req = new GetAllRouteReq();

		req.setPageSize(10);
		req.setPageNumber(2);
		req.setRouteName("Route A");
		req.setRouteType("TYPE1");
		req.setInitiatorId(100L);

		assertEquals(10, req.getPageSize());
		assertEquals(2, req.getPageNumber());
		assertEquals("Route A", req.getRouteName());
		assertEquals("TYPE1", req.getRouteType());
		assertEquals(100L, req.getInitiatorId());
	}

	@Test
	void testAllArgsConstructor() {
		GetAllRouteReq req = new GetAllRouteReq(20, 5, "Route B", "TYPE2", 200L);

		assertEquals(20, req.getPageSize());
		assertEquals(5, req.getPageNumber());
		assertEquals("Route B", req.getRouteName());
		assertEquals("TYPE2", req.getRouteType());
		assertEquals(200L, req.getInitiatorId());
	}

	@Test
	void testToString() {
		GetAllRouteReq req = new GetAllRouteReq(15, 3, "Route C", "TYPE3", 300L);

		String result = req.toString();

		assertTrue(result.contains("GetAllRouteReq"));
		assertTrue(result.contains("Route C"));
		assertTrue(result.contains("TYPE3"));
	}
}