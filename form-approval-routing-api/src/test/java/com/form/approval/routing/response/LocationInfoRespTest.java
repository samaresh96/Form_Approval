package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

class LocationInfoRespTest {

	@Test
	public void testNoArgsConstructorAndSettersGetters() {
		LocationInfoResp resp = new LocationInfoResp();

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		GetLocationResp location = new GetLocationResp();
		List<GetLocationResp> locationList = new ArrayList<>();
		locationList.add(location);

		resp.setSuccess(true);
		resp.setMessage("Success");
		resp.setAccessedOn("2026-01-27");
		resp.setConfigList(configMap);
		resp.setLocationListResp(locationList);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(locationList, resp.getLocationListResp());
	}

	@Test
	public void testAllArgsConstructor() {
		Map<String, Integer> configMap = new HashMap<>();
		configMap.put("config", 1);

		GetLocationResp location = new GetLocationResp();
		List<GetLocationResp> locationList = Arrays.asList(location);

		LocationInfoResp resp = new LocationInfoResp(true, "Data fetched", "2026-01-27", configMap, locationList);

		assertTrue(resp.isSuccess());
		assertEquals("Data fetched", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(locationList, resp.getLocationListResp());
	}

	@Test
	void testToString() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("k1", "v1");

		GetLocationResp location = new GetLocationResp();
		List<GetLocationResp> locationList = Arrays.asList(location);

		LocationInfoResp resp = new LocationInfoResp(true, "msg", "now", configMap, locationList);

		String toStr = resp.toString();

		// Ensure the toString() contains all field values
		assertTrue(toStr.contains("success=true"));
		assertTrue(toStr.contains("message=msg"));
		assertTrue(toStr.contains("accessedOn=now"));
		assertTrue(toStr.contains("configList={k1=v1}"));
		assertTrue(toStr.contains("locationList=" + locationList));
	}
}