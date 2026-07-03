package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetBudgetTransferFormRespTest {

	@Test
	public void testNoArgsConstructor() {
		GetBudgetTransferFormResp resp = new GetBudgetTransferFormResp();
		assertNotNull(resp);
	}

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		GetBudgetTransferFormResp resp = new GetBudgetTransferFormResp();

		resp.setFormNo(101L);
		resp.setFormId(201L);
		resp.setRoutingNo(301L);
		resp.setFormType("BUDGET");
		resp.setFormTitle("Budget Transfer Form");
		resp.setSummary("Transfer details summary");
		resp.setInitiatedBy(401L);
		resp.setInitiatedByName("John Doe");
		resp.setStatusAbbrev("APP");
		resp.setFormStatus("APPROVED");
		resp.setSubmittedDateTime("2026-02-19T10:00:00");
		resp.setPreviousReviewDatetime("2026-02-18T15:00:00");
		resp.setReceivedDatetime("2026-02-19T09:30:00");
		resp.setFinalizedDatetime("2026-02-19T12:00:00");

		assertEquals(101L, resp.getFormNo());
		assertEquals(201L, resp.getFormId());
		assertEquals(301L, resp.getRoutingNo());
		assertEquals("BUDGET", resp.getFormType());
		assertEquals("Budget Transfer Form", resp.getFormTitle());
		assertEquals("Transfer details summary", resp.getSummary());
		assertEquals(401L, resp.getInitiatedBy());
		assertEquals("John Doe", resp.getInitiatedByName());
		assertEquals("APP", resp.getStatusAbbrev());
		assertEquals("APPROVED", resp.getFormStatus());
		assertEquals("2026-02-19T10:00:00", resp.getSubmittedDateTime());
		assertEquals("2026-02-18T15:00:00", resp.getPreviousReviewDatetime());
		assertEquals("2026-02-19T09:30:00", resp.getReceivedDatetime());
		assertEquals("2026-02-19T12:00:00", resp.getFinalizedDatetime());
	}

	@Test
	public void testParameterizedConstructor() {
		GetBudgetTransferFormResp resp = new GetBudgetTransferFormResp(102L, 202L, 302L, "BUDGET_ADJ",
				"Adjustment Form", "Adjustment summary", 402L, "Jane Smith", "PND", "PENDING", "2026-02-18T11:00:00",
				"2026-02-17T14:00:00", "2026-02-18T10:30:00", "2026-02-18T16:00:00");

		assertEquals(102L, resp.getFormNo());
		assertEquals(202L, resp.getFormId());
		assertEquals(302L, resp.getRoutingNo());
		assertEquals("BUDGET_ADJ", resp.getFormType());
		assertEquals("Adjustment Form", resp.getFormTitle());
		assertEquals("Adjustment summary", resp.getSummary());
		assertEquals(402L, resp.getInitiatedBy());
		assertEquals("Jane Smith", resp.getInitiatedByName());
		assertEquals("PND", resp.getStatusAbbrev());
		assertEquals("PENDING", resp.getFormStatus());
		assertEquals("2026-02-18T11:00:00", resp.getSubmittedDateTime());
		assertEquals("2026-02-17T14:00:00", resp.getPreviousReviewDatetime());
		assertEquals("2026-02-18T10:30:00", resp.getReceivedDatetime());
		assertEquals("2026-02-18T16:00:00", resp.getFinalizedDatetime());
	}

	@Test
	void testToString() {
		GetBudgetTransferFormResp resp = new GetBudgetTransferFormResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
