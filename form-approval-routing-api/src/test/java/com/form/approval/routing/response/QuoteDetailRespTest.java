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
class QuoteDetailRespTest {

	@Test
	public void testDefaultConstructor() {

		QuoteDetailResp resp = new QuoteDetailResp();

		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		List<GetQuoteDetailsResp> quoteDetailsList = new ArrayList<>();
		quoteDetailsList.add(new GetQuoteDetailsResp());

		List<Locations> locationList = new ArrayList<>();
		locationList.add(new Locations());

		List<UserResponse> userList = new ArrayList<>();
		userList.add(new UserResponse());

		QuoteDetailResp resp = new QuoteDetailResp(true, "Success", "2026-01-29", configMap, quoteDetailsList, 1L,
				locationList, userList);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-01-29", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(quoteDetailsList, resp.getQuoteDetails());
		assertEquals(1L, resp.getTotalCount());
		assertEquals(locationList, resp.getLocationList());
		assertEquals(userList, resp.getUserList());
	}

	@Test
	public void testGettersAndSetters() {

		QuoteDetailResp resp = new QuoteDetailResp();

		resp.setSuccess(false);
		resp.setMessage("Failed");
		resp.setAccessedOn("2026-02-01");

		Map<String, String> configMap = new HashMap<>();
		resp.setConfigList(configMap);

		List<GetQuoteDetailsResp> quoteDetailsList = new ArrayList<>();
		resp.setQuoteDetails(quoteDetailsList);

		List<Locations> locationList = new ArrayList<>();
		resp.setLocationList(locationList);

		List<UserResponse> userList = new ArrayList<>();
		resp.setUserList(userList);

		resp.setTotalCount(5L);

		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-02-01", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(quoteDetailsList, resp.getQuoteDetails());
		assertEquals(locationList, resp.getLocationList());
		assertEquals(userList, resp.getUserList());
		assertEquals(5L, resp.getTotalCount());
	}

	@Test
	void testToString() {

		QuoteDetailResp resp = new QuoteDetailResp();

		String expected = resp.toString();

		assertEquals(expected, resp.toString());
	}
}