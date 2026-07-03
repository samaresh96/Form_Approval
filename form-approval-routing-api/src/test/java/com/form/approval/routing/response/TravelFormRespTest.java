package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TravelFormRespTest {

	private TravelFormResp resp;

	@Before
	public void setUp() {
		resp = new TravelFormResp();
	}

	@Test
	public void testSettersAndGetters() {
		TravelFormResp resp = new TravelFormResp();
		resp.setSuccess(true);
		resp.setMessage("Test Message");
		resp.setAccessedOn("2026-01-21");

		List<UserResponse> userList = new ArrayList<>();
		List<LookupDetails> lookupList = new ArrayList<>();
		List<Locations> locationList = new ArrayList<>();
		List<UserRouteResponse> routeList = new ArrayList<>();
		List<TravelFormInfoResp> travelFormList = new ArrayList<>();
		List<TravelFormDetails> travelFormDetails = new ArrayList<>();

		resp.setUserList(userList);
		resp.setLookupList(lookupList);
		resp.setLocationList(locationList);
		resp.setRouteList(routeList);
		resp.setTravelFormList(travelFormList);
		resp.setTravelFormDetails(travelFormDetails);

		assertTrue(resp.isSuccess());
		assertEquals("Test Message", resp.getMessage());
		assertEquals("2026-01-21", resp.getAccessedOn());
		assertEquals(userList, resp.getUserList());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(locationList, resp.getLocationList());
		assertEquals(routeList, resp.getRouteList());
		assertEquals(travelFormList, resp.getTravelFormList());
		assertEquals(travelFormDetails, resp.getTravelFormDetails());
	}

	@Test
	public void testAllArgsConstructor() {

		List<UserResponse> userList = new ArrayList<>();
		List<LookupDetails> lookupList = new ArrayList<>();
		List<Locations> locationList = new ArrayList<>();
		List<UserRouteResponse> routeList = new ArrayList<>();
		List<TravelFormInfoResp> travelFormList = new ArrayList<>();
		List<TravelFormDetails> travelFormDetails = new ArrayList<>();

		TravelFormResp resp = new TravelFormResp(true, "Constructor Test", "2026-01-21", userList, lookupList,
				locationList, routeList, travelFormList, travelFormDetails);

		assertTrue(resp.isSuccess());
		assertEquals("Constructor Test", resp.getMessage());
		assertEquals("2026-01-21", resp.getAccessedOn());
		assertEquals(userList, resp.getUserList());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(locationList, resp.getLocationList());
		assertEquals(routeList, resp.getRouteList());
		assertEquals(travelFormList, resp.getTravelFormList());
		assertEquals(travelFormDetails, resp.getTravelFormDetails());
	}

	@Test
	void testToString() {
		TravelFormResp resp = new TravelFormResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
