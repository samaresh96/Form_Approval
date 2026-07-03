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
class PurchasingFormInfoRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		PurchasingFormInfoResp resp = new PurchasingFormInfoResp();

		resp.setSuccess(true);
		resp.setMessage("Fetched successfully");
		resp.setAccessedOn("2026-01-27");

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");
		resp.setConfigList(configMap);

		resp.setLookupList(new ArrayList<>());
		resp.setRouteList(new ArrayList<>());
		resp.setUserInfoList(new ArrayList<>());
		resp.setLocationList(new ArrayList<>());
		resp.setPurchasingFormList(new ArrayList<>());
		resp.setPurchaseFormDetails(new ArrayList<>());

		// Assertions
		assertTrue(resp.isSuccess());
		assertEquals("Fetched successfully", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertNotNull(resp.getLookupList());
		assertNotNull(resp.getRouteList());
		assertNotNull(resp.getUserInfoList());
		assertNotNull(resp.getLocationList());
		assertNotNull(resp.getPurchasingFormList());
		assertNotNull(resp.getPurchaseFormDetails());
	}

	@Test
	public void testAllArgsConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		List<LookupDetails> lookupList = new ArrayList<>();
		List<UserRouteResponse> routeList = new ArrayList<>();
		List<UserResponse> userInfoList = new ArrayList<>();
		List<Locations> locationList = new ArrayList<>();
		List<GetPurchasingFormResp> purchasingFormList = new ArrayList<>();
		List<GetPurchasingFormDetailsResp> purchaseFormDetails = new ArrayList<>();

		PurchasingFormInfoResp resp = new PurchasingFormInfoResp(false, "Failed", "2026-01-26", configMap, lookupList,
				routeList, userInfoList, locationList, purchasingFormList, purchaseFormDetails);

		// Assertions
		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-01-26", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(routeList, resp.getRouteList());
		assertEquals(userInfoList, resp.getUserInfoList());
		assertEquals(locationList, resp.getLocationList());
		assertEquals(purchasingFormList, resp.getPurchasingFormList());
		assertEquals(purchaseFormDetails, resp.getPurchaseFormDetails());
	}

	@Test
	void testToString() {
		PurchasingFormInfoResp resp = new PurchasingFormInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
