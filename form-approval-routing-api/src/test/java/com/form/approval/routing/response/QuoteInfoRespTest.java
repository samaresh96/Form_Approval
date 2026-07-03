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
class QuoteInfoRespTest {

	@Test
	public void testDefaultConstructor() {
		QuoteInfoResp resp = new QuoteInfoResp();
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("key", "value");

		List<LookupDetails> lookupList = new ArrayList<>();
		lookupList.add(new LookupDetails());

		List<Locations> locationList = new ArrayList<>();
		locationList.add(new Locations());

		List<GetQuoteInfoResp> quoteInfoList = new ArrayList<>();
		quoteInfoList.add(new GetQuoteInfoResp());

		List<DriverList> driverList = new ArrayList<>();
		driverList.add(new DriverList());

		QuoteInfoResp resp = new QuoteInfoResp(true, "Success", "2026-01-29", configMap, lookupList, locationList,
				quoteInfoList, driverList);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-01-29", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(locationList, resp.getLocationList());
		assertEquals(quoteInfoList, resp.getQuoteInfo());
		assertEquals(driverList, resp.getDriverList());
	}

	@Test
	public void testGettersAndSetters() {
		QuoteInfoResp resp = new QuoteInfoResp();

		resp.setSuccess(true);
		resp.setMessage("OK");
		resp.setAccessedOn("2026-02-01");

		Map<String, String> configMap = new HashMap<>();
		resp.setConfigList(configMap);

		List<LookupDetails> lookupList = new ArrayList<>();
		resp.setLookupList(lookupList);

		List<Locations> locationList = new ArrayList<>();
		resp.setLocationList(locationList);

		List<GetQuoteInfoResp> quoteInfoList = new ArrayList<>();
		resp.setQuoteInfo(quoteInfoList);

		List<DriverList> driverList = new ArrayList<>();
		resp.setDriverList(driverList);

		assertTrue(resp.isSuccess());
		assertEquals("OK", resp.getMessage());
		assertEquals("2026-02-01", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(locationList, resp.getLocationList());
		assertEquals(quoteInfoList, resp.getQuoteInfo());
		assertEquals(driverList, resp.getDriverList());
	}

	@Test
	void testToString() {
		QuoteInfoResp resp = new QuoteInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
