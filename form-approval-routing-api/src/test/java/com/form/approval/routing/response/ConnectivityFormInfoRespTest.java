package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ConnectivityFormInfoRespTest {

	@Test
	public void testDefaultConstructor() {
		ConnectivityFormInfoResp resp = new ConnectivityFormInfoResp();

		assertFalse(resp.isSuccess());
		assertNull(resp.getMessage());
		assertNull(resp.getAccessedOn());
		assertNull(resp.getConfigList());
		assertNull(resp.getRouteList());
		assertNull(resp.getConnectivityFormInfo());
		assertNull(resp.getLookupList());
		assertNull(resp.getNurseAccessList());
		assertNull(resp.getClerkAccessList());
		assertNull(resp.getAdditionalAccessList());
		assertNull(resp.getEmpLocList());
	}

	@Test
	public void testParameterizedConstructor() {

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key", "value");

		List<UserRouteResponse> routeList = new ArrayList<>();
		List<GetConnectivityFormInfoResp> connectivityFormInfo = new ArrayList<>();
		List<LookupDetails> lookupList = new ArrayList<>();
		List<GetNurseAccessDetailsResp> nurseAccessList = new ArrayList<>();
		List<GetClerkAccessDetailsResp> clerkAccessList = new ArrayList<>();
		List<GetAdditionalAccessDetailsResp> additionalAccessList = new ArrayList<>();
		List<GetEmpLocDetailsResp> empLocList = new ArrayList<>();

		ConnectivityFormInfoResp resp = new ConnectivityFormInfoResp(true, "Success", "2026-05-19", configMap,
				routeList, connectivityFormInfo, lookupList, nurseAccessList, clerkAccessList, additionalAccessList,
				empLocList, null, null, 0);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-05-19", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(routeList, resp.getRouteList());
		assertEquals(connectivityFormInfo, resp.getConnectivityFormInfo());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(nurseAccessList, resp.getNurseAccessList());
		assertEquals(clerkAccessList, resp.getClerkAccessList());
		assertEquals(additionalAccessList, resp.getAdditionalAccessList());
		assertEquals(empLocList, resp.getEmpLocList());
	}

	@Test
	public void testGettersAndSetters() {

		ConnectivityFormInfoResp resp = new ConnectivityFormInfoResp();

		Map<String, String> configMap = new HashMap<>();
		List<UserRouteResponse> routeList = new ArrayList<>();
		List<GetConnectivityFormInfoResp> connectivityFormInfo = new ArrayList<>();
		List<LookupDetails> lookupList = new ArrayList<>();
		List<GetNurseAccessDetailsResp> nurseAccessList = new ArrayList<>();
		List<GetClerkAccessDetailsResp> clerkAccessList = new ArrayList<>();
		List<GetAdditionalAccessDetailsResp> additionalAccessList = new ArrayList<>();
		List<GetEmpLocDetailsResp> empLocList = new ArrayList<>();

		resp.setSuccess(true);
		resp.setMessage("Test Message");
		resp.setAccessedOn("2026-05-19");
		resp.setConfigList(configMap);
		resp.setRouteList(routeList);
		resp.setConnectivityFormInfo(connectivityFormInfo);
		resp.setLookupList(lookupList);
		resp.setNurseAccessList(nurseAccessList);
		resp.setClerkAccessList(clerkAccessList);
		resp.setAdditionalAccessList(additionalAccessList);
		resp.setEmpLocList(empLocList);

		assertTrue(resp.isSuccess());
		assertEquals("Test Message", resp.getMessage());
		assertEquals("2026-05-19", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(routeList, resp.getRouteList());
		assertEquals(connectivityFormInfo, resp.getConnectivityFormInfo());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(nurseAccessList, resp.getNurseAccessList());
		assertEquals(clerkAccessList, resp.getClerkAccessList());
		assertEquals(additionalAccessList, resp.getAdditionalAccessList());
		assertEquals(empLocList, resp.getEmpLocList());
	}

	@Test
	void testToString() {
		ConnectivityFormInfoResp response = new ConnectivityFormInfoResp();
		String expectedString = "CommonResponseDTO [success=true, message=Sample Message, data=null]";
		assertEquals(expectedString, response.toString());
	}

}
