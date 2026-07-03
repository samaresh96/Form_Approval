package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BudgetTransferRespReportRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		BudgetTransferRespReportResp resp = new BudgetTransferRespReportResp();

		resp.setFormtype("BT");
		resp.setId("123");
		resp.setTitle("Budget Adjustment");
		resp.setJustification("Reallocation of funds");
		resp.setAccountnumber("ACC001");
		resp.setAccountdescription("Marketing Budget");
		resp.setFromamount("1000");
		resp.setToamount("2000");

		assertEquals("BT", resp.getFormtype());
		assertEquals("123", resp.getId());
		assertEquals("Budget Adjustment", resp.getTitle());
		assertEquals("Reallocation of funds", resp.getJustification());
		assertEquals("ACC001", resp.getAccountnumber());
		assertEquals("Marketing Budget", resp.getAccountdescription());
		assertEquals("1000", resp.getFromamount());
		assertEquals("2000", resp.getToamount());
	}

	@Test
	public void testParameterizedConstructor() {
		BudgetTransferRespReportResp resp = new BudgetTransferRespReportResp("BT", "456", "Transfer Funds",
				"Operational Need", "ACC002", "Operations Budget", "500", "1500");

		assertEquals("BT", resp.getFormtype());
		assertEquals("456", resp.getId());
		assertEquals("Transfer Funds", resp.getTitle());
		assertEquals("Operational Need", resp.getJustification());
		assertEquals("ACC002", resp.getAccountnumber());
		assertEquals("Operations Budget", resp.getAccountdescription());
		assertEquals("500", resp.getFromamount());
		assertEquals("1500", resp.getToamount());
	}

	@Test
	void testToString() {
		BudgetTransferRespReportResp resp = new BudgetTransferRespReportResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
