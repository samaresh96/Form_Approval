package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetUserRouteDetailsRespTest {

	private GetUserRouteDetailsResp getUserRouteDetailsResp;

	@Before
	public void setUp() {
		getUserRouteDetailsResp = new GetUserRouteDetailsResp();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(getUserRouteDetailsResp);
	}

	@Test
	public void testParameterizedConstructor() {
		Map<String, String> config = new HashMap<>();
		config.put("key1", "value1");

		List<String> records = new ArrayList<>();
		records.add("record1");
		records.add("record2");

		GetUserRouteDetailsResp resp = new GetUserRouteDetailsResp(true, "Success", "2026-01-16T10:00:00", config,
				records, 2L);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-01-16T10:00:00", resp.getAccessedOn());
		assertEquals(1, resp.getConfigList().size());
		assertEquals(2, resp.getRecords().size());
		assertEquals(2L, resp.getCount());
	}

	@Test
	public void testGettersAndSetters() {
		GetUserRouteDetailsResp getUserRouteDetailsResp = new GetUserRouteDetailsResp();
		Map<String, String> config = new HashMap<>();
		config.put("key2", "value2");
		List<String> records = new ArrayList<>();
		records.add("recordX");

		getUserRouteDetailsResp.setSuccess(false);
		getUserRouteDetailsResp.setMessage("Failed");
		getUserRouteDetailsResp.setAccessedOn("2026-01-16T11:00:00");
		getUserRouteDetailsResp.setConfigList(config);
		getUserRouteDetailsResp.setRecords(records);
		getUserRouteDetailsResp.setCount(1L);

		assertFalse(getUserRouteDetailsResp.isSuccess());
		assertEquals("Failed", getUserRouteDetailsResp.getMessage());
		assertEquals("2026-01-16T11:00:00", getUserRouteDetailsResp.getAccessedOn());
		assertEquals(1, getUserRouteDetailsResp.getConfigList().size());
		assertEquals(1, getUserRouteDetailsResp.getRecords().size());
		assertEquals(1L, getUserRouteDetailsResp.getCount());
	}

	@Test
	void testToString() {
		GetUserRouteDetailsResp getUserRouteDetailsResp = new GetUserRouteDetailsResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, getUserRouteDetailsResp.toString());
	}

}
