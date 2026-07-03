package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ConnectivityFormDetailsRespTest {

	@Test
	void testNoArgsConstructorAndSettersGetters() {

		ConnectivityFormDetailsResp resp = new ConnectivityFormDetailsResp();

		resp.setFormNo(1L);
		resp.setFormId(2L);
		resp.setRouteNo(3L);
		resp.setFormType("TYPE");
		resp.setTitle("Test Title");
		resp.setSummary("Test Summary");
		resp.setInitiatedBy(100L);
		resp.setInitiatedByName("Admin");
		resp.setStatusAbbrev("APP");
		resp.setStatus("Approved");
		resp.setSubmittedDatetime("2026-01-27");
		resp.setPreviousReviewDatetime("2026-01-28");
		resp.setReceivedDatetime("2026-01-29");
		resp.setFinalizeDatetime("2026-01-30");

		assertEquals(1L, resp.getFormNo());
		assertEquals(2L, resp.getFormId());
		assertEquals(3L, resp.getRouteNo());
		assertEquals("TYPE", resp.getFormType());
		assertEquals("Test Title", resp.getTitle());
		assertEquals("Test Summary", resp.getSummary());
		assertEquals(100L, resp.getInitiatedBy());
		assertEquals("Admin", resp.getInitiatedByName());
		assertEquals("APP", resp.getStatusAbbrev());
		assertEquals("Approved", resp.getStatus());
		assertEquals("2026-01-27", resp.getSubmittedDatetime());
		assertEquals("2026-01-28", resp.getPreviousReviewDatetime());
		assertEquals("2026-01-29", resp.getReceivedDatetime());
		assertEquals("2026-01-30", resp.getFinalizeDatetime());
	}

	@Test
	void testAllArgsConstructor() {

		ConnectivityFormDetailsResp resp =
				new ConnectivityFormDetailsResp(
						1L,
						2L,
						3L,
						"TYPE",
						"Test Title",
						"Test Summary",
						100L,
						"Admin",
						"APP",
						"Approved",
						"2026-01-27",
						"2026-01-28",
						"2026-01-29",
						"2026-01-30");

		assertNotNull(resp);

		assertEquals(1L, resp.getFormNo());
		assertEquals(2L, resp.getFormId());
		assertEquals(3L, resp.getRouteNo());
		assertEquals("TYPE", resp.getFormType());
		assertEquals("Test Title", resp.getTitle());
		assertEquals("Test Summary", resp.getSummary());
		assertEquals(100L, resp.getInitiatedBy());
		assertEquals("Admin", resp.getInitiatedByName());
		assertEquals("APP", resp.getStatusAbbrev());
		assertEquals("Approved", resp.getStatus());
		assertEquals("2026-01-27", resp.getSubmittedDatetime());
		assertEquals("2026-01-28", resp.getPreviousReviewDatetime());
		assertEquals("2026-01-29", resp.getReceivedDatetime());
		assertEquals("2026-01-30", resp.getFinalizeDatetime());
	}

	@Test
	void testToString() {

		ConnectivityFormDetailsResp resp =
				new ConnectivityFormDetailsResp(
						1L,
						2L,
						3L,
						"TYPE",
						"Test Title",
						"Test Summary",
						100L,
						"Admin",
						"APP",
						"Approved",
						"2026-01-27",
						"2026-01-28",
						"2026-01-29",
						"2026-01-30");

		String result = resp.toString();

		assertNotNull(result);

		assertEquals(
				"ConnectivityFormDetailsResp [formNo=1, formId=2, routeNo=3, formType=TYPE, title=Test Title, summary=Test Summary, initiatedBy=100, initiatedByName=Admin, statusAbbrev=APP, status=Approved, submittedDatetime=2026-01-27, previousReviewDatetime=2026-01-28, receivedDatetime=2026-01-29, finalizeDatetime=2026-01-30]",
				result);
	}
}