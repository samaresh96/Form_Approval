package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EmailPoolReqTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		EmailPoolReq req = new EmailPoolReq();

		req.setIndicator("CREATE");
		req.setLoggedInUserId("user123");
		req.setEmailPoolId(1L);
		req.setFormNo(100L);
		req.setFormId(200L);
		req.setFormRoutingId(300L);
		req.setTransportRequestQuote(400L);
		req.setMailType("INFO");
		req.setFormName("Test Form");
		req.setContractNo("CN001");
		req.setFormTitle("Form Title");
		req.setInitiatedBy(10L);
		req.setInitiatedByName("John");
		req.setInitiatedOn("2026-02-23");
		req.setInitiatorEmailId("john@example.com");
		req.setApproverId(20L);
		req.setApproverName("Manager");
		req.setApprovedOn("2026-02-24");
		req.setNextApproverId(30L);
		req.setNextApproverName("Director");
		req.setNextApproverEmailId("director@example.com");
		req.setCopiedTo("copy@example.com");
		req.setMailedOn("2026-02-25");
		req.setLastTriedOn("2026-02-26");
		req.setNumberOfTimesTried(2);
		req.setStatus("PENDING");
		req.setFinalised(true);

		assertEquals("CREATE", req.getIndicator());
		assertEquals("user123", req.getLoggedInUserId());
		assertEquals(Long.valueOf(1L), req.getEmailPoolId());
		assertEquals(Long.valueOf(100L), req.getFormNo());
		assertEquals(Long.valueOf(200L), req.getFormId());
		assertEquals(Long.valueOf(300L), req.getFormRoutingId());
		assertEquals(Long.valueOf(400L), req.getTransportRequestQuote());
		assertEquals("INFO", req.getMailType());
		assertEquals("Test Form", req.getFormName());
		assertEquals("CN001", req.getContractNo());
		assertEquals("Form Title", req.getFormTitle());
		assertEquals(Long.valueOf(10L), req.getInitiatedBy());
		assertEquals("John", req.getInitiatedByName());
		assertEquals("2026-02-23", req.getInitiatedOn());
		assertEquals("john@example.com", req.getInitiatorEmailId());
		assertEquals(20L, req.getApproverId());
		assertEquals("Manager", req.getApproverName());
		assertEquals("2026-02-24", req.getApprovedOn());
		assertEquals(30L, req.getNextApproverId());
		assertEquals("Director", req.getNextApproverName());
		assertEquals("director@example.com", req.getNextApproverEmailId());
		assertEquals("copy@example.com", req.getCopiedTo());
		assertEquals("2026-02-25", req.getMailedOn());
		assertEquals("2026-02-26", req.getLastTriedOn());
		assertEquals(2, req.getNumberOfTimesTried());
		assertEquals("PENDING", req.getStatus());
		assertTrue(req.isFinalised());
	}

	@Test
	public void testParameterizedConstructor() {
		EmailPoolReq req = new EmailPoolReq("CREATE", "user123", 1L, 100L, 200L, 300L, 400L, "INFO", "Test Form",
				"CN001", "Form Title", 10L, "John", "2026-02-23", "john@example.com", 20L, "Manager", "2026-02-24", 30L,
				"Director", "director@example.com", "copy@example.com", "2026-02-25", "2026-02-26", 2, "PENDING", true, "PENDING", "PENDING");

		assertEquals("CREATE", req.getIndicator());
		assertEquals("user123", req.getLoggedInUserId());
		assertEquals(Long.valueOf(1L), req.getEmailPoolId());
		assertEquals(Long.valueOf(100L), req.getFormNo());
		assertEquals(Long.valueOf(200L), req.getFormId());
		assertEquals(Long.valueOf(300L), req.getFormRoutingId());
		assertEquals(Long.valueOf(400L), req.getTransportRequestQuote());
		assertEquals("INFO", req.getMailType());
		assertEquals("Test Form", req.getFormName());
		assertEquals("CN001", req.getContractNo());
		assertEquals("Form Title", req.getFormTitle());
		assertEquals(Long.valueOf(10L), req.getInitiatedBy());
		assertEquals("John", req.getInitiatedByName());
		assertEquals("2026-02-23", req.getInitiatedOn());
		assertEquals("john@example.com", req.getInitiatorEmailId());
		assertEquals(20L, req.getApproverId());
		assertEquals("Manager", req.getApproverName());
		assertEquals("2026-02-24", req.getApprovedOn());
		assertEquals(30L, req.getNextApproverId());
		assertEquals("Director", req.getNextApproverName());
		assertEquals("director@example.com", req.getNextApproverEmailId());
		assertEquals("copy@example.com", req.getCopiedTo());
		assertEquals("2026-02-25", req.getMailedOn());
		assertEquals("2026-02-26", req.getLastTriedOn());
		assertEquals(2, req.getNumberOfTimesTried());
		assertEquals("PENDING", req.getStatus());
		assertTrue(req.isFinalised());
	}

	@Test
	void testToString() {
		EmailPoolReq req = new EmailPoolReq();
		String expectedString = "CommonResponseDTO [success=true, message=Sample Message, data=null]";
		assertEquals(expectedString, req.toString());
	}

}
