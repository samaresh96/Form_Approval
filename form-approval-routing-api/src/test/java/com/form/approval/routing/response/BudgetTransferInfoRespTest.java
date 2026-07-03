package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BudgetTransferInfoRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		BudgetTransferInfoResp resp = new BudgetTransferInfoResp();

		resp.setSuccess(true);
		resp.setMessage("Fetched successfully");
		resp.setAccessedOn("2026-01-27");

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");
		resp.setConfigList(configMap);

		List<UserRouteResponse> routeList = new ArrayList<>();
		resp.setRouteList(routeList);

		List<Locations> locationList = new ArrayList<>();
		resp.setLocationList(locationList);

		List<GetBudgetTransferFormDetailResp> budgetFormList = new ArrayList<>();
		resp.setBudgettransferFormDetailList(budgetFormList);

		List<GetBudgetTransferFormInfoResp> budgetFormInfoList = new ArrayList<>();
		resp.setBudgettransferFormInfoList(budgetFormInfoList);

		assertTrue(resp.isSuccess());
		assertEquals("Fetched successfully", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(routeList, resp.getRouteList());
		assertEquals(locationList, resp.getLocationList());
		assertEquals(budgetFormList, resp.getBudgettransferFormDetailList());
		assertEquals(budgetFormInfoList, resp.getBudgettransferFormInfoList());
	}

	@Test
	public void testAllArgsConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		List<UserRouteResponse> routeList = new ArrayList<>();
		List<Locations> locationList = new ArrayList<>();
		List<GetBudgetTransferFormDetailResp> budgetFormList = new ArrayList<>();
		List<GetBudgetTransferFormInfoResp> budgetFormInfoList = new ArrayList<>();

		BudgetTransferInfoResp resp = new BudgetTransferInfoResp(false, "Failed", "2026-01-26", configMap, routeList,
				locationList, budgetFormInfoList, budgetFormList, null, null, null);

		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-01-26", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(routeList, resp.getRouteList());
		assertEquals(locationList, resp.getLocationList());
		assertEquals(budgetFormList, resp.getBudgettransferFormDetailList());
		assertEquals(budgetFormInfoList, resp.getBudgettransferFormInfoList());
	}

	@Test
	public void testExtraFieldsGettersAndSetters() {

		BudgetTransferInfoResp resp = new BudgetTransferInfoResp();

		List<BudgetTransferDocResp> docList = new ArrayList<>();
		docList.add(new BudgetTransferDocResp());

		List<GetBudgetApprovalStatusResp> statusList = new ArrayList<>();
		statusList.add(new GetBudgetApprovalStatusResp());

		List<FileDetails> fileList = new ArrayList<>();
		fileList.add(new FileDetails());

		resp.setBudgettransferFormDocList(docList);
		resp.setApprovalStatusList(statusList);
		resp.setFormAbbrev("BT-01");

		resp.setDocumentList(fileList);

		assertEquals(docList, resp.getBudgettransferFormDocList());
		assertEquals(statusList, resp.getApprovalStatusList());
		assertEquals("BT-01", resp.getFormAbbrev());
		assertEquals(fileList, resp.getDocumentList());
	}

	@Test
	void testToString() {
		BudgetTransferInfoResp resp = new BudgetTransferInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
