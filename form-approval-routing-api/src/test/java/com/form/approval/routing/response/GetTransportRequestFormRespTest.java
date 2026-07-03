package com.form.approval.routing.response;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetTransportRequestFormRespTest {

	@Test
	public void testNoArgsConstructor() {
		GetTransportRequestFormResp resp = new GetTransportRequestFormResp();
		assertNotNull(resp);
	}

	@Test
	public void testAllArgsConstructor() {
		GetTransportRequestFormResp resp = new GetTransportRequestFormResp();
//		GetTransportRequestFormResp resp = new GetTransportRequestFormResp(1L, 2L, 3L, "FORM_TYPE", "Test Title",
//				"Test Summary", 100L, "John Doe", "SUBMITTED", "2025-01-01 10:00", "2025-01-02 11:00",
//				"2025-01-03 12:00", "2025-01-04 13:00");

		assertEquals(1L, resp.getTfNo());
		assertEquals(2L, resp.getFormId());
		assertEquals(3L, resp.getRouteId());
		assertEquals("FORM_TYPE", resp.getFormType());
		assertEquals("Test Title", resp.getTfTitle());
		assertEquals("Test Summary", resp.getSummary());
		assertEquals(100L, resp.getInitiatedBy());
		assertEquals("John Doe", resp.getInitiatedByName());
		assertEquals("SUBMITTED", resp.getStatus());
		assertEquals("2025-01-01 10:00", resp.getSubmittedDatetime());
		assertEquals("2025-01-02 11:00", resp.getPreviousReviewDatetime());
		assertEquals("2025-01-03 12:00", resp.getReceivedDatetime());
		assertEquals("2025-01-04 13:00", resp.getFinalizeDatetime());
	}

	@Test
	public void testGettersAndSetters() {
		GetTransportRequestFormResp resp = new GetTransportRequestFormResp();

		resp.setTfNo(10L);
		resp.setFormId(20L);
		resp.setRouteId(30L);
		resp.setFormType("TYPE");
		resp.setTfTitle("Title");
		resp.setSummary("Summary");
		resp.setInitiatedBy(200L);
		resp.setInitiatedByName("Alice");
		resp.setStatus("APPROVED");
		resp.setSubmittedDatetime("2025-02-01");
		resp.setPreviousReviewDatetime("2025-02-02");
		resp.setReceivedDatetime("2025-02-03");
		resp.setFinalizeDatetime("2025-02-04");

		assertEquals(10L, resp.getTfNo());
		assertEquals(20L, resp.getFormId());
		assertEquals(30L, resp.getRouteId());
		assertEquals("TYPE", resp.getFormType());
		assertEquals("Title", resp.getTfTitle());
		assertEquals("Summary", resp.getSummary());
		assertEquals(200L, resp.getInitiatedBy());
		assertEquals("Alice", resp.getInitiatedByName());
		assertEquals("APPROVED", resp.getStatus());
		assertEquals("2025-02-01", resp.getSubmittedDatetime());
		assertEquals("2025-02-02", resp.getPreviousReviewDatetime());
		assertEquals("2025-02-03", resp.getReceivedDatetime());
		assertEquals("2025-02-04", resp.getFinalizeDatetime());
	}

	@Test
	void testToString() {
		GetTransportRequestFormResp resp = new GetTransportRequestFormResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
