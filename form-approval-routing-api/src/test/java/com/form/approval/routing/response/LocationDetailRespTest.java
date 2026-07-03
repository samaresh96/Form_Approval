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
class LocationDetailRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		LocationDetailResp resp = new LocationDetailResp();

		resp.setSuccess(true);
		resp.setMessage("Locations fetched");
		resp.setAccessedOn("2026-01-27");

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");
		resp.setConfigList(configMap);

		resp.setLocationList(new ArrayList<>());
		resp.setTotalCount(8L);

		// Assertions
		assertTrue(resp.isSuccess());
		assertEquals("Locations fetched", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertNotNull(resp.getLocationList());
		assertEquals(8L, resp.getTotalCount());
	}

	@Test
	public void testAllArgsConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		List<GetLocationResp> locationList = new ArrayList<>();

		LocationDetailResp resp = new LocationDetailResp(false, "Failed", "2026-01-26", configMap, locationList, 15L);

		// Assertions
		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-01-26", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(locationList, resp.getLocationList());
		assertEquals(15L, resp.getTotalCount());
	}

	@Test
	void testToString() {
		LocationDetailResp resp = new LocationDetailResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
