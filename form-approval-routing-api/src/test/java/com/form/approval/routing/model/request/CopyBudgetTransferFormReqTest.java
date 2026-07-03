package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CopyBudgetTransferFormReqTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		CopyBudgetTransferFormReq req = new CopyBudgetTransferFormReq();

		// Set values
		req.setFormNo(101L);
		req.setFormId(1001L);
		req.setInitiatedBy(500L);

		// Assertions
		assertEquals(101L, req.getFormNo());
		assertEquals(1001L, req.getFormId());
		assertEquals(500L, req.getInitiatedBy());
	}

	@Test
	public void testAllArgsConstructor() {
		CopyBudgetTransferFormReq req = new CopyBudgetTransferFormReq(102L, 1002L, 501L);

		// Assertions
		assertEquals(102L, req.getFormNo());
		assertEquals(1002L, req.getFormId());
		assertEquals(501L, req.getInitiatedBy());
	}

	@Test
	void testToString() {
		CopyBudgetTransferFormReq req = new CopyBudgetTransferFormReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
