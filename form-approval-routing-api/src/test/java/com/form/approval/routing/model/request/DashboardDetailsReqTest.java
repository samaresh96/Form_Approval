package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DashboardDetailsReqTest {

	@Test
	void testNoArgsConstructorAndSettersGetters() {
		DashboardDetailsReq req = new DashboardDetailsReq();

		req.setStartDate("2026-01-01");
		req.setEndDate("2026-01-31");
		req.setConfigKeys("KEY1,KEY2");
		req.setContractNo("C123");
		req.setPickupLocCode(10);
		req.setDestinationLoc("Kolkata");
		req.setBusType("AC");
		req.setDriverName("John");
		req.setLookupType("TYPE1");
		req.setDisplayValue("DISPLAY");

		assertEquals("2026-01-01", req.getStartDate());
		assertEquals("2026-01-31", req.getEndDate());
		assertEquals("KEY1,KEY2", req.getConfigKeys());
		assertEquals("C123", req.getContractNo());
		assertEquals(10, req.getPickupLocCode());
		assertEquals("Kolkata", req.getDestinationLoc());
		assertEquals("AC", req.getBusType());
		assertEquals("John", req.getDriverName());
		assertEquals("TYPE1", req.getLookupType());
		assertEquals("DISPLAY", req.getDisplayValue());
	}

	@Test
	void testAllArgsConstructor() {
		DashboardDetailsReq req = new DashboardDetailsReq("2026-01-01", "2026-01-31", "KEY1,KEY2", "C123", 10,
				"Kolkata", "AC", "John", "TYPE1", "DISPLAY");

		assertEquals("2026-01-01", req.getStartDate());
		assertEquals("2026-01-31", req.getEndDate());
		assertEquals("KEY1,KEY2", req.getConfigKeys());
		assertEquals("C123", req.getContractNo());
		assertEquals(10, req.getPickupLocCode());
		assertEquals("Kolkata", req.getDestinationLoc());
		assertEquals("AC", req.getBusType());
		assertEquals("John", req.getDriverName());
		assertEquals("TYPE1", req.getLookupType());
		assertEquals("DISPLAY", req.getDisplayValue());
	}

	@Test
	void testToString() {
		DashboardDetailsReq req = new DashboardDetailsReq("2026-01-01", "2026-01-31", "KEY1", "C123", 10, "Kolkata",
				"AC", "John", "TYPE1", "DISPLAY");

		String result = req.toString();

		assertTrue(result.contains("DashboardDetailsReq"));
		assertTrue(result.contains("2026-01-01"));
		assertTrue(result.contains("C123"));
	}
}