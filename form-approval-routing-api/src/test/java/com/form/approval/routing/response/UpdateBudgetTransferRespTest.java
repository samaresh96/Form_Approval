package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateBudgetTransferRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		UpdateBudgetTransferResp resp = new UpdateBudgetTransferResp();

		resp.setSuccess(true);
		resp.setMessage("Budget transfer updated");
		resp.setAccessedOn("2026-01-27");
		resp.setId(123L);

		// Assertions
		assertTrue(resp.isSuccess());
		assertEquals("Budget transfer updated", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(123L, resp.getId());
	}

	@Test
	public void testAllArgsConstructor() {
		UpdateBudgetTransferResp resp = new UpdateBudgetTransferResp(false, "Update failed", "2026-01-26", 456L);

		// Assertions
		assertFalse(resp.isSuccess());
		assertEquals("Update failed", resp.getMessage());
		assertEquals("2026-01-26", resp.getAccessedOn());
		assertEquals(456L, resp.getId());
	}

	@Test
	void testToString() {
		UpdateBudgetTransferResp resp = new UpdateBudgetTransferResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
