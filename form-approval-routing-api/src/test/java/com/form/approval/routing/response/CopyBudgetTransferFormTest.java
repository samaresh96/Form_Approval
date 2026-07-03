package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CopyBudgetTransferFormTest {

	@Test
	public void testNoArgsConstructorAndSetters() {

		CopyBudgetTransferForm form = new CopyBudgetTransferForm();

		form.setSuccess(true);
		form.setMessage("Copied successfully");
		form.setAccessedOn("2026-01-27");
		form.setId(101L);

		assertTrue(form.isSuccess());
		assertEquals("Copied successfully", form.getMessage());
		assertEquals("2026-01-27", form.getAccessedOn());
		assertEquals(101L, form.getId());
	}

	@Test
	public void testAllArgsConstructor() {

		CopyBudgetTransferForm form = new CopyBudgetTransferForm(false, "Failed", "2026-01-26", 102L);

		assertFalse(form.isSuccess());
		assertEquals("Failed", form.getMessage());
		assertEquals("2026-01-26", form.getAccessedOn());
		assertEquals(102L, form.getId());
	}

	@Test
	public void testConstructorWithBudgetTransferDetailResp() {

		BudgetTransferDetailResp detailResp = new BudgetTransferDetailResp();

		CopyBudgetTransferForm form = new CopyBudgetTransferForm(true, "Success", "2026-01-28", 200L, detailResp);

		assertTrue(form.isSuccess());
		assertEquals("Success", form.getMessage());
		assertEquals("2026-01-28", form.getAccessedOn());
		assertEquals(200L, form.getId());
		assertEquals(detailResp, form.getBudgetTransferDetailResp());
	}

	@Test
	void testToString() {

		BudgetTransferDetailResp detailResp = new BudgetTransferDetailResp();

		CopyBudgetTransferForm form = new CopyBudgetTransferForm(true, "Success", "2026-01-28", 200L, detailResp);

		String expected = "CopyBudgetTransferForm [success=true, message=Success, accessedOn=2026-01-28, id=200, budgetTransferDetailResp="
				+ detailResp + "]";

		assertEquals(expected, form.toString());
	}
}