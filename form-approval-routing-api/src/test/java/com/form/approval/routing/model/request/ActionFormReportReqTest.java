package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ActionFormReportReqTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		ActionFormReportReq req = new ActionFormReportReq();

		req.setFormStatus("APPROVED");
		req.setFormType("ALL");
		req.setStartDate("2025-01-01");
		req.setEndDate("2025-01-31");

		assertEquals("APPROVED", req.getFormStatus());
		assertEquals("ALL", req.getFormType());
		assertEquals("2025-01-01", req.getStartDate());
		assertEquals("2025-01-31", req.getEndDate());
	}

	@Test
	public void testAllArgsConstructor() {
		ActionFormReportReq req = new ActionFormReportReq("PENDING", 0, "CUSTOM", "2025-02-01", "2025-02-28");

		assertEquals("PENDING", req.getFormStatus());
		assertEquals("CUSTOM", req.getFormType());
		assertEquals("2025-02-01", req.getStartDate());
		assertEquals("2025-02-28", req.getEndDate());
	}

	@Test
	public void testNullValues() {
		ActionFormReportReq req = new ActionFormReportReq(null, 0, null, null, null);

		assertNull(req.getFormStatus());
		assertNull(req.getFormType());
		assertNull(req.getStartDate());
		assertNull(req.getEndDate());
	}

	@Test
	void testToString() {
		ActionFormReportReq req = new ActionFormReportReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
