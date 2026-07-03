package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PersonnelReportReqTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		PersonnelReportReq req = new PersonnelReportReq();

		req.setFormStatus("APPROVED");
		req.setReportType("ALL");
		req.setStartDate("2025-01-01");
		req.setEndDate("2025-01-31");
		req.setFinalized(true);

		assertEquals("APPROVED", req.getFormStatus());
		assertEquals("ALL", req.getReportType());
		assertEquals("2025-01-01", req.getStartDate());
		assertEquals("2025-01-31", req.getEndDate());
		assertTrue(req.isFinalized());
	}

	@Test
	public void testAllArgsConstructor() {
		PersonnelReportReq req = new PersonnelReportReq("PENDING", "CUSTOM", "2025-02-01", "2025-02-28", false);

		assertEquals("PENDING", req.getFormStatus());
		assertEquals("CUSTOM", req.getReportType());
		assertEquals("2025-02-01", req.getStartDate());
		assertEquals("2025-02-28", req.getEndDate());
		assertFalse(req.isFinalized());
	}

	@Test
	void testToString() {
		PersonnelReportReq req = new PersonnelReportReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
