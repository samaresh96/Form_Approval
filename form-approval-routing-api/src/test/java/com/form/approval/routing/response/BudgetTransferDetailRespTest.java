package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BudgetTransferDetailRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		BudgetTransferDetailResp resp = new BudgetTransferDetailResp();

		resp.setSuccess(true);
		resp.setMessage("Budget transfers fetched");
		resp.setAccessedOn("2026-01-27");

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");
		resp.setConfigList(configMap);

		resp.setBudgettransferFormList(new ArrayList<>());
		resp.setTotalCount(5L);

		// Assertions
		assertTrue(resp.isSuccess());
		assertEquals("Budget transfers fetched", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertNotNull(resp.getBudgettransferFormList());
		assertEquals(5L, resp.getTotalCount());
	}

	@Test
	public void testAllArgsConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		List<GetBudgetTransferFormResp> budgetList = new ArrayList<>();

		BudgetTransferDetailResp resp = new BudgetTransferDetailResp(false, "Failed", "2026-01-26", configMap,
				budgetList, 10L, null, null, null);

		// Assertions
		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-01-26", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(budgetList, resp.getBudgettransferFormList());
		assertEquals(10L, resp.getTotalCount());
	}

	@Test
	void testToString() {
		BudgetTransferDetailResp resp = new BudgetTransferDetailResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
