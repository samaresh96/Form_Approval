package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetBudgetTransferFormDetailRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		GetBudgetTransferFormDetailResp resp = new GetBudgetTransferFormDetailResp();

		// Use setters
		resp.setId(100L);
		resp.setFormNo(200L);
		resp.setAccount("AC12345");
		resp.setDescription("Budget transfer for January");
		resp.setAcBalance("5000.0");
		resp.setFromAmount("1500.0");
		resp.setToAmount("1500.0");

		// Assertions
		assertEquals(100L, resp.getId());
		assertEquals(200L, resp.getFormNo());
		assertEquals("AC12345", resp.getAccount());
		assertEquals("Budget transfer for January", resp.getDescription());
		assertEquals("5000.0", resp.getAcBalance(), "0.001");
		assertEquals("1500.0", resp.getFromAmount(), "0.001");
		assertEquals("1500.0", resp.getToAmount(), "0.001");
	}

	@Test
	public void testAllArgsConstructor() {
		GetBudgetTransferFormDetailResp resp = new GetBudgetTransferFormDetailResp();

		// Assertions
		assertEquals(101L, resp.getId());
		assertEquals(201L, resp.getFormNo());
		assertEquals("AC67890", resp.getAccount());
		assertEquals("Budget transfer for February", resp.getDescription());
		assertEquals("10000.0", resp.getAcBalance(), "0.001");
		assertEquals("2000.0", resp.getFromAmount(), "0.001");
		assertEquals("2000.0", resp.getToAmount(), "0.001");
	}

	@Test
	void testToString() {
		GetBudgetTransferFormDetailResp resp = new GetBudgetTransferFormDetailResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
