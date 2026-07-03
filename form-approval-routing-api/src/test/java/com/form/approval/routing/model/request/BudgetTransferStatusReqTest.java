package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BudgetTransferStatusReqTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		BudgetTransferStatusReq req = new BudgetTransferStatusReq();

		req.setFormNo(111L);
		req.setFormId(222L);
		req.setFundStatus("APPROVED");
		req.setLoggedInUserId("user123");
		req.setComment("Test comment");
		req.setIndicator("ACTIVE");

		assertEquals(111L, req.getFormNo());
		assertEquals(222L, req.getFormId());
		assertEquals("APPROVED", req.getFundStatus());
		assertEquals("user123", req.getLoggedInUserId());
		assertEquals("Test comment", req.getComment());
		assertEquals("ACTIVE", req.getIndicator());
	}

	@Test
	public void testParameterizedConstructor() {
		BudgetTransferStatusReq req = new BudgetTransferStatusReq(333L, 444L, "PENDING", // fundStatus
				"adminUser", // loggedInUserId
				"Constructor test", "INACTIVE", null, false, 0, 0, 0, null);

		assertEquals(333L, req.getFormNo());
		assertEquals(444L, req.getFormId());
		assertEquals("PENDING", req.getFundStatus());
		assertEquals("adminUser", req.getLoggedInUserId());
		assertEquals("Constructor test", req.getComment());
		assertEquals("INACTIVE", req.getIndicator());
	}

	@Test
	void testToString() {
		BudgetTransferStatusReq req = new BudgetTransferStatusReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
