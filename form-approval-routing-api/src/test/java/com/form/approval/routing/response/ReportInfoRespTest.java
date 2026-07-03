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
class ReportInfoRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		ReportInfoResp resp = new ReportInfoResp();

		Map<String, String> configMap = new HashMap<>();
		configMap.put("type", "report");

		LookupDetails lookup = new LookupDetails();
		List<LookupDetails> lookupList = Arrays.asList(lookup);

		resp.setSuccess(true);
		resp.setMessage("Success");
		resp.setAccessedOn("2026-02-14");
		resp.setConfigList(configMap);
		resp.setLookupList(lookupList);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-02-14", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(lookupList, resp.getLookupList());
	}

	@Test
	public void testParameterizedConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("env", "test");

		LookupDetails lookup = new LookupDetails();
		List<LookupDetails> lookupList = Arrays.asList(lookup);

		ReportInfoResp resp = new ReportInfoResp(true, "Loaded", "2026-02-14", configMap, lookupList, null);

		assertTrue(resp.isSuccess());
		assertEquals("Loaded", resp.getMessage());
		assertEquals("2026-02-14", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(lookupList, resp.getLookupList());
	}

	@Test
	void testToString() {
		ReportInfoResp resp = new ReportInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
