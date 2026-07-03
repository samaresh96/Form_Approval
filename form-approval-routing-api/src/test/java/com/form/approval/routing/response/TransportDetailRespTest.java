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
class TransportDetailRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		TransportDetailResp resp = new TransportDetailResp();

		resp.setSuccess(true);
		resp.setMessage("Transport details fetched");
		resp.setAccessedOn("2026-01-27");

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");
		resp.setConfigList(configMap);

		resp.setTransportRequestForm(new ArrayList<>());
		resp.setTotalCount(12L);

		// Assertions
		assertTrue(resp.isSuccess());
		assertEquals("Transport details fetched", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertNotNull(resp.getTransportRequestForm());
		assertEquals(12L, resp.getTotalCount());
	}

	@Test
	public void testAllArgsConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		List<GetTransportRequestFormResp> transportList = new ArrayList<>();

		TransportDetailResp resp = new TransportDetailResp(false, "Failed", "2026-01-26", configMap, transportList, 7L,
				null, null, null);

		// Assertions
		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-01-26", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(transportList, resp.getTransportRequestForm());
		assertEquals(7L, resp.getTotalCount());
	}

	@Test
	public void testAdditionalListSettersAndGetters() {

		TransportDetailResp resp = new TransportDetailResp();

		List<LookupDetails> lookupList = new ArrayList<>();
		lookupList.add(new LookupDetails());

		List<UserFormInfoResp> formList = new ArrayList<>();
		formList.add(new UserFormInfoResp());

		List<GetTransportRequestFormResp> transportRequestFormList = new ArrayList<>();
		transportRequestFormList.add(new GetTransportRequestFormResp());

		List<UserResponse> bulkApproveUserList = new ArrayList<>();
		bulkApproveUserList.add(new UserResponse());

		resp.setLookupList(lookupList);
		resp.setFormList(formList);
		resp.setTransportRequestFormList(transportRequestFormList);
		resp.setBulkApproveUserList(bulkApproveUserList);

		assertEquals(lookupList, resp.getLookupList());
		assertEquals(formList, resp.getFormList());
		assertEquals(transportRequestFormList, resp.getTransportRequestFormList());
		assertEquals(bulkApproveUserList, resp.getBulkApproveUserList());
	}

	@Test
	void testToString() {
		TransportDetailResp resp = new TransportDetailResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
