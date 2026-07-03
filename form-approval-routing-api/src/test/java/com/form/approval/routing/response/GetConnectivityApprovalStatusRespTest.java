package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GetConnectivityApprovalStatusRespTest {

	@Test
	void testDefaultConstructor() {
		GetConnectivityApprovalStatusResp resp = new GetConnectivityApprovalStatusResp();

		assertEquals(0L, resp.getId());
		assertEquals(0L, resp.getFormNo());
		assertEquals(0L, resp.getRouteDetailId());
		assertEquals(0L, resp.getApproverId());
		assertNull(resp.getApproverName());
		assertEquals(0, resp.getRank());
		assertNull(resp.getApprovalStatus());
		assertNull(resp.getAprvStatusAbbrev());
		assertEquals(0L, resp.getFormProgressApprover());
		assertEquals(0L, resp.getFormProgressAlternate());
		assertEquals(0, resp.getFormProgressStatus());
		assertNull(resp.getStatusUpdatedOn());
	}

	@Test
	void testParameterizedConstructor() {
		GetConnectivityApprovalStatusResp resp = new GetConnectivityApprovalStatusResp(1L, 100L, 200L, 300L, "John Doe",
				1, "APPROVED", "APR", 400L, 500L, 2, "2026-05-22");

		assertEquals(1L, resp.getId());
		assertEquals(100L, resp.getFormNo());
		assertEquals(200L, resp.getRouteDetailId());
		assertEquals(300L, resp.getApproverId());
		assertEquals("John Doe", resp.getApproverName());
		assertEquals(1, resp.getRank());
		assertEquals("APPROVED", resp.getApprovalStatus());
		assertEquals("APR", resp.getAprvStatusAbbrev());
		assertEquals(400L, resp.getFormProgressApprover());
		assertEquals(500L, resp.getFormProgressAlternate());
		assertEquals(2, resp.getFormProgressStatus());
		assertEquals("2026-05-22", resp.getStatusUpdatedOn());
	}

	@Test
	void testGettersAndSetters() {
		GetConnectivityApprovalStatusResp resp = new GetConnectivityApprovalStatusResp();

		resp.setId(10L);
		resp.setFormNo(20L);
		resp.setRouteDetailId(30L);
		resp.setApproverId(40L);
		resp.setApproverName("Alice");
		resp.setRank(2);
		resp.setApprovalStatus("PENDING");
		resp.setAprvStatusAbbrev("PND");
		resp.setFormProgressApprover(50L);
		resp.setFormProgressAlternate(60L);
		resp.setFormProgressStatus(3);
		resp.setStatusUpdatedOn("2026-05-23");

		assertEquals(10L, resp.getId());
		assertEquals(20L, resp.getFormNo());
		assertEquals(30L, resp.getRouteDetailId());
		assertEquals(40L, resp.getApproverId());
		assertEquals("Alice", resp.getApproverName());
		assertEquals(2, resp.getRank());
		assertEquals("PENDING", resp.getApprovalStatus());
		assertEquals("PND", resp.getAprvStatusAbbrev());
		assertEquals(50L, resp.getFormProgressApprover());
		assertEquals(60L, resp.getFormProgressAlternate());
		assertEquals(3, resp.getFormProgressStatus());
		assertEquals("2026-05-23", resp.getStatusUpdatedOn());
	}

	@Test
	void testToString() {
		GetConnectivityApprovalStatusResp resp = new GetConnectivityApprovalStatusResp();
		String str = resp.toString();
		assertNotNull(str);
		assertTrue(str.contains("GetConnectivityApprovalStatusResp"));
	}
}