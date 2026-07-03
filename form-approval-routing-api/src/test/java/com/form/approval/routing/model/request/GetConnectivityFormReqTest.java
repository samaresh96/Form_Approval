package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GetConnectivityFormReqTest {

	@Test
	void testDefaultConstructorAndSettersGetters() {
		GetConnectivityFormReq req = new GetConnectivityFormReq();

		req.setFormNo(1001L);
		req.setConfigKeys("KEY1");
		req.setRouteType("ROUTE");
		req.setLoggedInUserId("USER1");
		req.setLookupType("LOOKUP");

		assertEquals(1001L, req.getFormNo());
		assertEquals("KEY1", req.getConfigKeys());
		assertEquals("ROUTE", req.getRouteType());
		assertEquals("USER1", req.getLoggedInUserId());
		assertEquals("LOOKUP", req.getLookupType());
	}

	@Test
	void testAllArgsConstructor() {
		GetConnectivityFormReq req = new GetConnectivityFormReq(2002L, "KEY2", "ROUTE2", "USER2", "LOOKUP2", null);

		assertEquals(2002L, req.getFormNo());
		assertEquals("KEY2", req.getConfigKeys());
		assertEquals("ROUTE2", req.getRouteType());
		assertEquals("USER2", req.getLoggedInUserId());
		assertEquals("LOOKUP2", req.getLookupType());
	}

	@Test
	void testToString() {
		GetConnectivityFormReq req = new GetConnectivityFormReq(3003L, "KEY3", "ROUTE3", "USER3", "LOOKUP3", null);

		String result = req.toString();

		assertTrue(result.contains("GetConnectivityFormReq"));
		assertTrue(result.contains("3003"));
		assertTrue(result.contains("USER3"));
	}
}