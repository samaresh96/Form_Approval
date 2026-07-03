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
class DriverInfoRespTest {

	@Test
	public void testDefaultConstructor() {
		DriverInfoResp resp = new DriverInfoResp();
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		List<GetDriverInfoResp> driverList = new ArrayList<>();
		driverList.add(new GetDriverInfoResp());

		DriverInfoResp resp = new DriverInfoResp(true, "Success", "2026-01-29", configMap, driverList);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-01-29", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(driverList, resp.getDriverInfo());
	}

	@Test
	public void testGettersAndSetters() {
		DriverInfoResp resp = new DriverInfoResp();

		resp.setSuccess(false);
		resp.setMessage("Failed");
		resp.setAccessedOn("2026-02-01");

		Map<String, String> configMap = new HashMap<>();
		resp.setConfigList(configMap);

		List<GetDriverInfoResp> driverList = new ArrayList<>();
		resp.setDriverInfo(driverList);

		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-02-01", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(driverList, resp.getDriverInfo());
	}

	@Test
	void testToString() {
		DriverInfoResp resp = new DriverInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
