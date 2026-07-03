package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BudgetTransferReqTest {

	@Test
	public void testDefaultConstructor() {
		BudgetTransferReq req = new BudgetTransferReq();
		assertEquals(0L, req.getFormNo());
	}

	@Test
	public void testParameterizedConstructor() {
		long expectedFormNo = 1001L;
		BudgetTransferReq req = new BudgetTransferReq(expectedFormNo);
		assertEquals(expectedFormNo, req.getFormNo());
	}

	@Test
	public void testSetterAndGetter() {
		BudgetTransferReq req = new BudgetTransferReq();
		long expectedFormNo = 2002L;

		req.setFormNo(expectedFormNo);

		assertEquals(expectedFormNo, req.getFormNo());
	}

	@Test
	void testToString() {
		BudgetTransferReq req = new BudgetTransferReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
