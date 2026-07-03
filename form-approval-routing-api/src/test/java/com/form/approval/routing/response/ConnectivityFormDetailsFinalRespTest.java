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
class ConnectivityFormDetailsFinalRespTest {

	@Test
	void testNoArgsConstructorAndSettersGetters() {

		ConnectivityFormDetailsFinalResp resp = new ConnectivityFormDetailsFinalResp();

		resp.setSuccess(true);
		resp.setMessage("Success");
		resp.setAccessedOn("2026-01-27");
		resp.setTotalCount(5L);

		List<ConnectivityFormDetailsResp> detailsList = new ArrayList<>();
		resp.setConnectivityFormDetailsResp(detailsList);

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");
		resp.setConfigList(configMap);

		List<UserResponse> userList = new ArrayList<>();
		resp.setBulkApproveUserList(userList);

		List<LookupDetails> lookupList = new ArrayList<>();
		resp.setLookupList(lookupList);

		List<UserFormInfoResp> formList = new ArrayList<>();
		resp.setFormList(formList);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(5L, resp.getTotalCount());

		assertEquals(detailsList, resp.getConnectivityFormDetailsResp());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(userList, resp.getBulkApproveUserList());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(formList, resp.getFormList());
	}

	@Test
	void testAllArgsConstructor() {

		List<ConnectivityFormDetailsResp> detailsList = new ArrayList<>();

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		List<UserResponse> userList = new ArrayList<>();
		List<LookupDetails> lookupList = new ArrayList<>();
		List<UserFormInfoResp> formList = new ArrayList<>();

		ConnectivityFormDetailsFinalResp resp =
				new ConnectivityFormDetailsFinalResp(
						false,
						"Failed",
						"2026-01-26",
						10L,
						detailsList,
						configMap,
						userList,
						lookupList,
						formList);

		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-01-26", resp.getAccessedOn());
		assertEquals(10L, resp.getTotalCount());

		assertEquals(detailsList, resp.getConnectivityFormDetailsResp());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(userList, resp.getBulkApproveUserList());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(formList, resp.getFormList());
	}

	@Test
	void testToString() {

		List<ConnectivityFormDetailsResp> detailsList = new ArrayList<>();

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		List<UserResponse> userList = new ArrayList<>();
		List<LookupDetails> lookupList = new ArrayList<>();
		List<UserFormInfoResp> formList = new ArrayList<>();

		ConnectivityFormDetailsFinalResp resp =
				new ConnectivityFormDetailsFinalResp(
						true,
						"Success",
						"2026-01-27",
						5L,
						detailsList,
						configMap,
						userList,
						lookupList,
						formList);

		String result = resp.toString();

		assertNotNull(result);

		assertEquals(
				"ConnectivityFormDetailsFinalResp [success=true, message=Success, accessedOn=2026-01-27, count=5, connectivityFormDetailsResp=[], configList={key1=value1}, bulkApproveUserList=[], lookupList=[], formList=[]]",
				result);
	}
}