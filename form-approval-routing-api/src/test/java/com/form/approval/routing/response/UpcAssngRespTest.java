package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class UpcAssngRespTest {

	@Test
	void testDefaultConstructor() {
		UpcAssngResp resp = new UpcAssngResp();

		assertEquals(0L, resp.getId());
		assertNull(resp.getUpcomingDate());
		assertNull(resp.getContractNo());
		assertNull(resp.getQuoteId());
		assertNull(resp.getPickupLocation());
		assertNull(resp.getDestinationocation());
	}

	@Test
	void testParameterizedConstructor() {
		UpcAssngResp resp = new UpcAssngResp(1L, "2026-05-22", "C123", "Q456", "Location A", "Location B");

		assertEquals(1L, resp.getId());
		assertEquals("2026-05-22", resp.getUpcomingDate());
		assertEquals("C123", resp.getContractNo());
		assertEquals("Q456", resp.getQuoteId());
		assertEquals("Location A", resp.getPickupLocation());
		assertEquals("Location B", resp.getDestinationocation());
	}

	@Test
	void testSettersAndGetters() {
		UpcAssngResp resp = new UpcAssngResp();

		resp.setId(2L);
		resp.setUpcomingDate("2026-06-01");
		resp.setContractNo("C789");
		resp.setQuoteId("Q101");
		resp.setPickupLocation("Location X");
		resp.setDestinationocation("Location Y");

		assertEquals(2L, resp.getId());
		assertEquals("2026-06-01", resp.getUpcomingDate());
		assertEquals("C789", resp.getContractNo());
		assertEquals("Q101", resp.getQuoteId());
		assertEquals("Location X", resp.getPickupLocation());
		assertEquals("Location Y", resp.getDestinationocation());
	}

	@Test
	void testToString() {
		UpcAssngResp resp = new UpcAssngResp(3L, "2026-07-01", "C999", "Q888", "Loc1", "Loc2");

		String str = resp.toString();
		assertNotNull(str);
		assertTrue(str.contains("UpcAssngResp"));
		assertTrue(str.contains("C999"));
		assertTrue(str.contains("Loc2"));
	}
}