package com.form.approval.routing.response;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetBudgetTransferFormInfoRespTest {

	@Test
	public void testNoArgsConstructor() {
		GetBudgetTransferFormInfoResp resp = new GetBudgetTransferFormInfoResp();
		assertNotNull(resp);
	}

	@Test
	public void testAllArgsConstructor() {

		GetBudgetTransferFormInfoResp resp = new GetBudgetTransferFormInfoResp(1001L, 2002L, 3003L, "TYPE_A", "FTA",
				"Budget Transfer Form", 4004L, "Main Route", "2025-01-01 10:00:00", 123, "New York", "John Doe",
				"Budget adjustment", 5005L, "Admin User", "2025-01-01", 6006L, "APPROVED", "Approved Status", "FUNDED",
				"FUNDED_NAME", "RESUBMITTED", "2025-01-02", "2025-01-01 09:00:00", "2025-01-01 08:00:00",
				"2025-01-03 12:00:00", "Rejected reason");

		assertEquals(1001L, resp.getFormNo());
		assertEquals("TYPE_A", resp.getFormType());
		assertEquals("FTA", resp.getFormAbbrev());
		assertEquals("Budget Transfer Form", resp.getFormTitle());
		assertEquals("John Doe", resp.getRequestor());
		assertEquals("Rejected reason", resp.getRejectionReason());
	}

	@Test
	public void testGettersAndSetters() {

		GetBudgetTransferFormInfoResp resp = new GetBudgetTransferFormInfoResp();

		resp.setFormNo(1111L);
		resp.setRoutingNo(2222L);
		resp.setFormId(3333L);
		resp.setFormType("TYPE_B");
		resp.setFormAbbrev("FTB");
		resp.setFormTitle("Updated Form");
		resp.setRoutingId(4444L);
		resp.setRouteName("Route B");
		resp.setBudgetTransferDatetime("2026-01-01");
		resp.setContCenter(321);
		resp.setLocationName("Chicago");
		resp.setRequestor("Jane Smith");
		resp.setJustification("Correction");
		resp.setInitiatedBy(5555L);
		resp.setInitiatedByName("Supervisor");
		resp.setInitiatedOn("2026-01-02");
		resp.setCurrentHolder(6666L);
		resp.setFormStatus("PENDING");
		resp.setFormStatusName("Pending Status");
		resp.setFundStatus("NOT_FUNDED");
		resp.setFundStatusName("FUNDED_NAME");
		resp.setResubmittedStatus("NO");
		resp.setUpdatedOn("2026-01-03");
		resp.setPreviousReviewDatetime("2026-01-02 09:00:00");
		resp.setReceivedDatetime("2026-01-01 08:00:00");
		resp.setFinalizedDatetime("2026-01-04 10:00:00");
		resp.setRejectionReason("None");

		assertEquals(1111L, resp.getFormNo());
		assertEquals(2222L, resp.getRoutingNo());
		assertEquals(3333L, resp.getFormId());
		assertEquals("TYPE_B", resp.getFormType());
		assertEquals("FTB", resp.getFormAbbrev());
		assertEquals("NOT_FUNDED", resp.getFundStatus());
		assertEquals("None", resp.getRejectionReason());
	}

	@Test
	void testToString() {
		GetBudgetTransferFormInfoResp resp = new GetBudgetTransferFormInfoResp();

		resp.setFormNo(1001L);
		resp.setFormId(2002L);
		resp.setFormType("TYPE_A");
		resp.setFormAbbrev("FTA");

		String result = resp.toString();

		assertTrue(result.contains("formNo=1001"));
		assertTrue(result.contains("formId=2002"));
		assertTrue(result.contains("formType=TYPE_A"));
		assertTrue(result.contains("formAbbrev=FTA"));
	}
}
