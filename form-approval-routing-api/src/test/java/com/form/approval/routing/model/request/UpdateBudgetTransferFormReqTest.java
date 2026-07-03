package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateBudgetTransferFormReqTest {

	@Test
	public void testDefaultConstructor() {
		UpdateBudgetTransferFormReq req = new UpdateBudgetTransferFormReq();
		assertNotNull(req);
	}

	@Test
	public void testParameterizedConstructor() {
		List<BudgetTransferForm> transferList = new ArrayList<>();
		transferList.add(new BudgetTransferForm(1L, "ACC001", "Desc 1", 1000.00, 100.00, 200.00, "CR"));

		UpdateBudgetTransferFormReq req = new UpdateBudgetTransferFormReq("IND", 1001L, 2001L, "Budget Transfer Form",
				3001L, "2024-01-01", 123, "John Doe", "Business justification", 4001L, "SUBMITTED", "APPROVED", transferList);

		assertEquals("IND", req.getIndicator());
		assertEquals(1001L, req.getFormNumber());
		assertEquals(2001L, req.getFormId());
		assertEquals("Budget Transfer Form", req.getFormTitle());
		assertEquals(3001L, req.getRouteId());
		assertEquals("2024-01-01", req.getBudgetTrasferDt());
		assertEquals(123, req.getCostCenter());
		assertEquals("John Doe", req.getRequestor());
		assertEquals("Business justification", req.getJustification());
		assertEquals(4001L, req.getInitiatedBy());
		assertEquals("SUBMITTED", req.getFormStatus());
		assertEquals("APPROVED", req.getFundStatus());
		assertEquals(1, req.getBudgetTransferList().size());
	}

	@Test
	public void testGettersAndSetters() {
		UpdateBudgetTransferFormReq req = new UpdateBudgetTransferFormReq();
		List<BudgetTransferForm> transferList = new ArrayList<>();

		req.setIndicator("UPD");
		req.setFormNumber(1111L);
		req.setFormId(2222L);
		req.setFormTitle("Updated Form");
		req.setRouteId(3333L);
		req.setBudgetTrasferDt("2024-02-01");
		req.setCostCenter(456);
		req.setRequestor("Jane Smith");
		req.setJustification("Updated justification");
		req.setInitiatedBy(4444L);
		req.setFormStatus("DRAFT");
		req.setFundStatus("PENDING");
		req.setBudgetTransferList(transferList);

		assertEquals("UPD", req.getIndicator());
		assertEquals(1111L, req.getFormNumber());
		assertEquals(2222L, req.getFormId());
		assertEquals("Updated Form", req.getFormTitle());
		assertEquals(3333L, req.getRouteId());
		assertEquals("2024-02-01", req.getBudgetTrasferDt());
		assertEquals(456, req.getCostCenter());
		assertEquals("Jane Smith", req.getRequestor());
		assertEquals("Updated justification", req.getJustification());
		assertEquals(4444L, req.getInitiatedBy());
		assertEquals("DRAFT", req.getFormStatus());
		assertEquals("PENDING", req.getFundStatus());
		assertEquals(transferList, req.getBudgetTransferList());
	}

	@Test
	void testToString() {
		UpdateBudgetTransferFormReq req = new UpdateBudgetTransferFormReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
