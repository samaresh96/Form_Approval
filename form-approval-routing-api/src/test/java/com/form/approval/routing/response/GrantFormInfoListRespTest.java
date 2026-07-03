package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GrantFormInfoListRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		GrantFormInfoListResp resp = new GrantFormInfoListResp();

		// Use setters
		resp.setSuccess(true);
		resp.setMessage("Operation successful");
		resp.setAccessedOn("2026-01-27 12:00");

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");
		resp.setConfigList(configMap);

		resp.setLookupList(Collections.emptyList());
		resp.setGrantFormList(Collections.emptyList());
		resp.setUserList(Collections.emptyList());
		resp.setFormList(Collections.emptyList());
		resp.setExistingRouteList(Collections.emptyList());
		resp.setLocationList(Collections.emptyList());
		resp.setGrantFromDetails(Collections.emptyList());

		// Assertions
		assertTrue(resp.isSuccess());
		assertEquals("Operation successful", resp.getMessage());
		assertEquals("2026-01-27 12:00", resp.getAccessedOn());
		assertEquals(1, resp.getConfigList().size());
		assertNotNull(resp.getLookupList());
		assertNotNull(resp.getGrantFormList());
		assertNotNull(resp.getUserList());
		assertNotNull(resp.getFormList());
		assertNotNull(resp.getExistingRouteList());
		assertNotNull(resp.getLocationList());
		assertNotNull(resp.getGrantFromDetails());
	}

	@Test
	public void testAllArgsConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("keyA", "valueA");

		GrantFormInfoListResp resp = new GrantFormInfoListResp(false, "Operation failed", "2026-01-26 15:30", configMap,
				Collections.emptyList(), // lookupList
				Collections.emptyList(), // grantFormList
				Collections.emptyList(), // userList
				Collections.emptyList(), // formList
				Collections.emptyList(), // existingRouteList
				Collections.emptyList(), // locationList
				Collections.emptyList() // grantFromDetails
		);

		// Assertions
		assertFalse(resp.isSuccess());
		assertEquals("Operation failed", resp.getMessage());
		assertEquals("2026-01-26 15:30", resp.getAccessedOn());
		assertEquals(1, resp.getConfigList().size());
		assertNotNull(resp.getLookupList());
		assertNotNull(resp.getGrantFormList());
		assertNotNull(resp.getUserList());
		assertNotNull(resp.getFormList());
		assertNotNull(resp.getExistingRouteList());
		assertNotNull(resp.getLocationList());
		assertNotNull(resp.getGrantFromDetails());
	}

	@Test
	void testToString() {
		GrantFormInfoListResp resp = new GrantFormInfoListResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
