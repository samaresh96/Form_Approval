package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ActionFormDetailsRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		ActionFormDetailsResp resp = new ActionFormDetailsResp();

		resp.setAfNo(100L);
		resp.setRoutingNo(200L);
		resp.setFormId(300L);
		resp.setAfType("TYPE1");
		resp.setAfAbbrev("T1");
		resp.setAfTitle("Test Title");
		resp.setAfInitiator("John Doe");
		resp.setAfStatus("APPROVED");
		resp.setSubmittedDatetime("2026-01-01T10:00:00");
		resp.setFinalizedDatetime("2026-01-02T12:00:00");
		resp.setPreviousReviewedDatetime("2026-01-01T15:00:00");
		resp.setReceivedDatetime("2026-01-01T11:00:00");
		resp.setCurrentHolder(400L);
		resp.setInitiatedBy(500L);
		resp.setAfStatusAbbrev("APR");

		assertEquals(100L, resp.getAfNo());
		assertEquals(200L, resp.getRoutingNo());
		assertEquals(300L, resp.getFormId());
		assertEquals("TYPE1", resp.getAfType());
		assertEquals("T1", resp.getAfAbbrev());
		assertEquals("Test Title", resp.getAfTitle());
		assertEquals("John Doe", resp.getAfInitiator());
		assertEquals("APPROVED", resp.getAfStatus());
		assertEquals("2026-01-01T10:00:00", resp.getSubmittedDatetime());
		assertEquals("2026-01-02T12:00:00", resp.getFinalizedDatetime());
		assertEquals("2026-01-01T15:00:00", resp.getPreviousReviewedDatetime());
		assertEquals("2026-01-01T11:00:00", resp.getReceivedDatetime());
		assertEquals(400L, resp.getCurrentHolder());
		assertEquals(500L, resp.getInitiatedBy());
		assertEquals("APR", resp.getAfStatusAbbrev());
	}

	@Test
	public void testParameterizedConstructor() {
		ActionFormDetailsResp resp = new ActionFormDetailsResp(101L, 201L, 301L, "TYPE2", "T2", "Constructor Title",
				"Jane Smith", "PENDING", "2026-02-01T09:00:00", "2026-02-02T14:00:00", "2026-02-01T16:00:00",
				"2026-02-01T10:00:00", 401L, 501L, "PND");

		assertEquals(101L, resp.getAfNo());
		assertEquals(201L, resp.getRoutingNo());
		assertEquals(301L, resp.getFormId());
		assertEquals("TYPE2", resp.getAfType());
		assertEquals("T2", resp.getAfAbbrev());
		assertEquals("Constructor Title", resp.getAfTitle());
		assertEquals("Jane Smith", resp.getAfInitiator());
		assertEquals("PENDING", resp.getAfStatus());
		assertEquals("2026-02-01T09:00:00", resp.getSubmittedDatetime());
		assertEquals("2026-02-02T14:00:00", resp.getFinalizedDatetime());
		assertEquals("2026-02-01T16:00:00", resp.getPreviousReviewedDatetime());
		assertEquals("2026-02-01T10:00:00", resp.getReceivedDatetime());
		assertEquals(401L, resp.getCurrentHolder());
		assertEquals(501L, resp.getInitiatedBy());
		assertEquals("PND", resp.getAfStatusAbbrev());
	}

	@Test
	void testToString() {
		ActionFormDetailsResp info = new ActionFormDetailsResp();

		String expected = "RequestInfo{afNo=1, routingNo=2, formId=3, afType='TYPE', afTitle='Title', "
				+ "afInitiator='User', afStatus='PENDING', submittedDatetime='2026-01-01', "
				+ "finalizedDatetime='2026-01-02', receivedDatetime='2026-01-01', currentHolder=4, "
				+ "initiatedBy=5, approvedBy=6, afStatusAbbrev='PND'}";

		assertEquals(expected, info.toString());
	}

}
