package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class RouteAprvRespTest {

	@Test
	void testDefaultConstructor() {
		RouteAprvResp resp = new RouteAprvResp();

		assertEquals(0L, resp.getId());
		assertEquals(0, resp.getRank());
		assertEquals(0L, resp.getApproverId());
		assertNull(resp.getApproverEmpId());
		assertNull(resp.getApproverName());
		assertNull(resp.getDescription());
		assertNull(resp.getAlternateApproverName());
		assertEquals(0L, resp.getRouteId());
	}

	@Test
	void testParameterizedConstructor() {
		RouteAprvResp resp = new RouteAprvResp(1L, 2, 100L, "EMP123", "John Doe", "Approval Description", "Jane Smith",
				50L);

		assertEquals(1L, resp.getId());
		assertEquals(2, resp.getRank());
		assertEquals(100L, resp.getApproverId());
		assertEquals("EMP123", resp.getApproverEmpId());
		assertEquals("John Doe", resp.getApproverName());
		assertEquals("Approval Description", resp.getDescription());
		assertEquals("Jane Smith", resp.getAlternateApproverName());
		assertEquals(50L, resp.getRouteId());
	}

	@Test
	void testGettersAndSetters() {
		RouteAprvResp resp = new RouteAprvResp();
		resp.setId(10L);
		resp.setRank(5);
		resp.setApproverId(200L);
		resp.setApproverEmpId("EMP456");
		resp.setApproverName("Alice Brown");
		resp.setDescription("Another Description");
		resp.setAlternateApproverName("Bob White");
		resp.setRouteId(75L);

		assertEquals(10L, resp.getId());
		assertEquals(5, resp.getRank());
		assertEquals(200L, resp.getApproverId());
		assertEquals("EMP456", resp.getApproverEmpId());
		assertEquals("Alice Brown", resp.getApproverName());
		assertEquals("Another Description", resp.getDescription());
		assertEquals("Bob White", resp.getAlternateApproverName());
		assertEquals(75L, resp.getRouteId());
	}

	@Test
	void testToString() {
		RouteAprvResp resp = new RouteAprvResp(3L, 1, 300L, "EMP789", "Charlie Green", "Desc", "Delta Blue", 99L);

		String str = resp.toString();
		assertNotNull(str);
		assertTrue(str.contains("RouteAprvResp"));
		assertTrue(str.contains("Charlie Green"));
		assertTrue(str.contains("Delta Blue"));
	}
}