package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DashboardDetailsRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		DashboardDetailsResp resp = new DashboardDetailsResp();

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		DashboardDataResp dataResp = new DashboardDataResp();

		DashboardCountResp countResp = new DashboardCountResp(10L, 50L, 20L, 15000.50, 0);

		List<DashboardDataResp> dataList = Arrays.asList(dataResp);
		List<DashboardCountResp> countList = Arrays.asList(countResp);

		resp.setSuccess(true);
		resp.setMessage("Success");
		resp.setAccessedOn("2026-02-14");
		resp.setConfigList(configMap);
		resp.setDashboardDetails(dataList);
		resp.setCountList(countList);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-02-14", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(dataList, resp.getDashboardDetails());
		assertEquals(countList, resp.getCountList());
	}

	@Test
	public void testParameterizedConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("env", "prod");

		DashboardDataResp dataResp = new DashboardDataResp();

		DashboardCountResp countResp = new DashboardCountResp(5L, 25L, 10L, 8000.00, 0);

		List<DashboardDataResp> dataList = Arrays.asList(dataResp);
		List<DashboardCountResp> countList = Arrays.asList(countResp);

		DashboardDetailsResp resp = new DashboardDetailsResp(true, "Loaded", "2026-02-14", configMap, dataList,
				countList, null, null);

		assertTrue(resp.isSuccess());
		assertEquals("Loaded", resp.getMessage());
		assertEquals("2026-02-14", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(dataList, resp.getDashboardDetails());
		assertEquals(countList, resp.getCountList());
	}

	@Test
	public void testLocationListAndLookupList() {

		DashboardDetailsResp resp = new DashboardDetailsResp();

		Locations location = new Locations();
		List<Locations> locationList = Arrays.asList(location);

		LookupDetails lookup = new LookupDetails();
		List<LookupDetails> lookupList = Arrays.asList(lookup);

		resp.setLocationList(locationList);
		resp.setLookupList(lookupList);

		assertEquals(locationList, resp.getLocationList());
		assertEquals(lookupList, resp.getLookupList());
	}

	@Test
	void testToString() {

		DashboardDetailsResp resp = new DashboardDetailsResp();

		String expected = resp.toString();

		assertEquals(expected, resp.toString());
	}
}
