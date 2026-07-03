package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DriverDetailsRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		DriverDetailsResp resp = new DriverDetailsResp();

		// Mock Map and List
		Map<String, String> config = new HashMap<>();
		config.put("key1", "value1");

		List<GetDriverInfoResp> driverList = new ArrayList<>();
		driverList.add(new GetDriverInfoResp(1L, 101L, "Driver One", true));
		driverList.add(new GetDriverInfoResp(2L, 102L, "Driver Two", false));

		// Set values
		resp.setSuccess(true);
		resp.setMessage("Fetched successfully");
		resp.setAccessedOn("2026-01-27");
		resp.setConfigList(config);
		resp.setDriverInfo(driverList);

		// Assertions
		assertTrue(resp.isSuccess());
		assertEquals("Fetched successfully", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(1, resp.getConfigList().size());
		assertEquals(2, resp.getDriverInfo().size());
	}

	@Test
	public void testAllArgsConstructor() {
		Map<String, String> config = new HashMap<>();
		config.put("key2", "value2");

		List<GetDriverInfoResp> driverList = Collections
				.singletonList(new GetDriverInfoResp(3L, 103L, "Driver Three", true));

		DriverDetailsResp resp = new DriverDetailsResp();

		// Assertions
		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-01-26", resp.getAccessedOn());
		assertEquals(1, resp.getConfigList().size());
		assertEquals(1, resp.getDriverInfo().size());
	}

	@Test
	void testToString() {
		DriverDetailsResp resp = new DriverDetailsResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
