package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BudgetTransferReportReqTest {

	private BudgetTransferReportReq budgetTransferReportReq;

	@Before
	public void setUp() {
		budgetTransferReportReq = new BudgetTransferReportReq();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(budgetTransferReportReq);
	}

	@Test
	public void testParameterizedConstructor() {
		BudgetTransferReportReq req = new BudgetTransferReportReq();

		assertEquals("J.D.", req.getFormStatus());
		assertEquals(56L, req.getFormId());
		assertEquals("1234567890", req.getStartFinalizedDate());
		assertEquals("123 Main St", req.getEndFinalizedDate());
	}

	@Test
	public void testGettersAndSetters() {
		BudgetTransferReportReq submitRequest = new BudgetTransferReportReq("J.D.", 56L, "1234567890", "123 Main St",
				"Request Description");

		submitRequest.setFormStatus("A.B.");
		submitRequest.setFormId(56L);
		submitRequest.setStartFinalizedDate("04/02/2026");
		submitRequest.setEndFinalizedDate("03/03/2026");
	}

	@Test
	void testToString() {
		BudgetTransferReportReq req = new BudgetTransferReportReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
