package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GetConnectivityFormRespTest {

	@Test
	void testGetConnectivityFormResp_allFields() {

		GetConnectivityFormResp resp = new GetConnectivityFormResp();

		resp.setFormNo(1L);
		resp.setFormId(2L);
		resp.setRoutingNo(3L);
		resp.setFormType("TYPE");
		resp.setFormTitle("TITLE");
		resp.setSummary("SUMMARY");
		resp.setInitiatedBy(10L);
		resp.setInitiatedByName("John");
		resp.setStatusAbbrev("NEW");
		resp.setFormStatus("SUBMITTED");
		resp.setSubmittedDateTime("2026-01-01");
		resp.setPreviousReviewDatetime("2025-12-31");
		resp.setReceivedDatetime("2026-01-02");
		resp.setFinalizedDatetime("2026-01-03");

		assertEquals(1L, resp.getFormNo());
		assertEquals(2L, resp.getFormId());
		assertEquals(3L, resp.getRoutingNo());
		assertEquals("TYPE", resp.getFormType());
		assertEquals("TITLE", resp.getFormTitle());
		assertEquals("SUMMARY", resp.getSummary());
		assertEquals(10L, resp.getInitiatedBy());
		assertEquals("John", resp.getInitiatedByName());
		assertEquals("NEW", resp.getStatusAbbrev());
		assertEquals("SUBMITTED", resp.getFormStatus());
		assertEquals("2026-01-01", resp.getSubmittedDateTime());
		assertEquals("2025-12-31", resp.getPreviousReviewDatetime());
		assertEquals("2026-01-02", resp.getReceivedDatetime());
		assertEquals("2026-01-03", resp.getFinalizedDatetime());
	}

	@Test
	void testGetConnectivityFormResp_constructor() {

		GetConnectivityFormResp resp = new GetConnectivityFormResp(1L, 2L, 3L, "TYPE", "TITLE", "SUMMARY", 10L, "John",
				"NEW", "SUBMITTED", "2026-01-01", "2025-12-31", "2026-01-02", "2026-01-03");

		assertEquals(1L, resp.getFormNo());
		assertEquals("TITLE", resp.getFormTitle());
		assertEquals("John", resp.getInitiatedByName());
		assertEquals("SUBMITTED", resp.getFormStatus());
	}

	@Test
	void testGetConnectivityFormResp_toString() {

		GetConnectivityFormResp resp = new GetConnectivityFormResp();
		resp.setFormTitle("TITLE");

		String result = resp.toString();

		assertNotNull(result);
		assertTrue(result.contains("TITLE"));
		assertTrue(result.contains("GetConnectivityFormResp"));
	}
}
