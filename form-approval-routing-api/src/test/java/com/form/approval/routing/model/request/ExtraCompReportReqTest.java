package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ExtraCompReportReqTest {

	@Test
	public void testNoArgsConstructor() {
		ExtraCompReportReq req = new ExtraCompReportReq();
		assertNotNull(req);
	}

	@Test
	public void testAllArgsConstructor() {
		ExtraCompReportReq req = new ExtraCompReportReq("APPROVED", "2025-01-01", "2025-12-31", "report.xlsx", 12345L);

		assertEquals("APPROVED", req.getFormStatus());
		assertEquals("2025-01-01", req.getStartDate());
		assertEquals("2025-12-31", req.getEndDate());
		assertEquals("MONTHLY", req.getReportType());
		assertEquals(12345L, req.getFormNumber());
	}

	@Test
	public void testGettersAndSetters() {
		ExtraCompReportReq req = new ExtraCompReportReq();

		req.setFormStatus("PENDING");
		req.setStartDate("2026-01-01");
		req.setEndDate("2026-12-31");
		req.setReportType("YEARLY");
		req.setFormNumber(9999L);

		assertEquals("PENDING", req.getFormStatus());
		assertEquals("2026-01-01", req.getStartDate());
		assertEquals("2026-12-31", req.getEndDate());
		assertEquals("YEARLY", req.getReportType());
		assertEquals(9999L, req.getFormNumber());
	}

	@Test
	void testToString() {
		ExtraCompReportReq req = new ExtraCompReportReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
