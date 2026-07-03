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
class ContractFormInfoRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		ContractFormInfoResp resp = new ContractFormInfoResp();

		resp.setSuccess(true);
		resp.setMessage("Contracts fetched");
		resp.setAccessedOn("2026-01-27");

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");
		resp.setConfigList(configMap);

		resp.setLookupList(new ArrayList<>());
		resp.setRouteList(new ArrayList<>());
		resp.setUserInfoList(new ArrayList<>());
		resp.setLocationList(new ArrayList<>());
		resp.setContractFormList(new ArrayList<>());
		resp.setContractFormDetails(new ArrayList<>());

		// Assertions
		assertTrue(resp.isSuccess());
		assertEquals("Contracts fetched", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertNotNull(resp.getLookupList());
		assertNotNull(resp.getRouteList());
		assertNotNull(resp.getUserInfoList());
		assertNotNull(resp.getLocationList());
		assertNotNull(resp.getContractFormList());
		assertNotNull(resp.getContractFormDetails());
	}

	@Test
	public void testAllArgsConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		List<LookupDetails> lookupList = new ArrayList<>();
		List<UserRouteResponse> routeList = new ArrayList<>();
		List<UserResponse> userInfoList = new ArrayList<>();
		List<Locations> locationList = new ArrayList<>();
		List<GetPurchasingFormResp> contractFormList = new ArrayList<>();
		List<GetContractFormDetailsResp> contractFormDetails = new ArrayList<>();

		ContractFormInfoResp resp = new ContractFormInfoResp(false, "Failed", "2026-01-26", configMap, lookupList,
				routeList, userInfoList, locationList, contractFormList, contractFormDetails);

		// Assertions
		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-01-26", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(routeList, resp.getRouteList());
		assertEquals(userInfoList, resp.getUserInfoList());
		assertEquals(locationList, resp.getLocationList());
		assertEquals(contractFormList, resp.getContractFormList());
		assertEquals(contractFormDetails, resp.getContractFormDetails());
	}

	@Test
	void testToString() {
		ContractFormInfoResp resp = new ContractFormInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
