package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ContractDetailRespTest {

	@Test
	public void testDefaultConstructor() {
		ContractDetailResp resp = new ContractDetailResp();
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("key", "value");

		List<GetContractDetailsResp> contractDetails = new ArrayList<>();
		contractDetails.add(new GetContractDetailsResp());

		ContractDetailResp resp = new ContractDetailResp(true, "Success", "2025-01-01", configMap, contractDetails, 10L,
				null, null);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2025-01-01", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(contractDetails, resp.getContractDetails());
		assertEquals(10L, resp.getTotalCount());
	}

	@Test
	public void testGettersAndSetters() {
		ContractDetailResp resp = new ContractDetailResp();

		Map<String, String> configMap = new HashMap<>();
		configMap.put("env", "test");

		List<GetContractDetailsResp> contractDetails = new ArrayList<>();
		List<Locations> location = new ArrayList<>();
		List<DriverList> driverlist = new ArrayList<>();

		resp.setSuccess(true);
		resp.setMessage("OK");
		resp.setAccessedOn("2026-01-29");
		resp.setConfigList(configMap);
		resp.setContractDetails(contractDetails);
		resp.setTotalCount(5L);
		resp.setDriverList(driverlist);
		resp.setLocationList(location);

		assertTrue(resp.isSuccess());
		assertEquals("OK", resp.getMessage());
		assertEquals("2026-01-29", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(contractDetails, resp.getContractDetails());
		assertEquals(5L, resp.getTotalCount());
		assertEquals(driverlist, resp.getDriverList());
		assertEquals(location, resp.getLocationList());

	}

	@Test
	void testToString() {
		ContractDetailResp resp = new ContractDetailResp();
		String expectedString = "CommonResponseDTO [success=true, message=Sample Message, data=null]";
		assertEquals(expectedString, resp.toString());
	}

}
