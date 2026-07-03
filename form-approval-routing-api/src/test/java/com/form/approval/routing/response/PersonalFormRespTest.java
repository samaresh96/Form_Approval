package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.Before;
import org.junit.jupiter.api.Test;

class PersonalFormRespTest {

	@Before
	public void setUp() {
		new PersonalFormResp();
	}

	@Test
	public void testSettersAndGetters() {
		PersonalFormResp personalFormResp = new PersonalFormResp();
		List<UserResponse> userList = Arrays.asList(new UserResponse());
		List<LookupDetails> lookupList = Arrays.asList(new LookupDetails());
		List<Locations> locationList = Arrays.asList(new Locations());
		List<UserRouteResponse> routeList = Arrays.asList(new UserRouteResponse());
		List<PersonalFormResponse> personalFormList = Arrays.asList(new PersonalFormResponse());

		personalFormResp.setSuccess(true);
		personalFormResp.setMessage("Success");
		personalFormResp.setAccessedOn("2025-01-01");
		personalFormResp.setUserList(userList);
		personalFormResp.setLookupList(lookupList);
		personalFormResp.setLocationList(locationList);
		personalFormResp.setRouteList(routeList);
		personalFormResp.setPersonalFormList(personalFormList);

		assertEquals(true, personalFormResp.isSuccess());
		assertEquals("Success", personalFormResp.getMessage());
		assertEquals("2025-01-01", personalFormResp.getAccessedOn());
		assertEquals(userList, personalFormResp.getUserList());
		assertEquals(lookupList, personalFormResp.getLookupList());
		assertEquals(locationList, personalFormResp.getLocationList());
		assertEquals(routeList, personalFormResp.getRouteList());
	}

	@Test
	public void testParameterizedConstructor() {

		List<UserResponse> userList = Arrays.asList(new UserResponse());
		List<LookupDetails> lookupList = Arrays.asList(new LookupDetails());
		List<Locations> locationList = Arrays.asList(new Locations());
		List<UserRouteResponse> routeList = Arrays.asList(new UserRouteResponse());
		List<PersonalFormResponse> personalFormList = Arrays.asList(new PersonalFormResponse());

		PersonalFormResp resp = new PersonalFormResp(true, "Data fetched", "2025-02-01", userList, lookupList,
				locationList, routeList, personalFormList, null, null);

		assertEquals(true, resp.isSuccess());
		assertEquals("Data fetched", resp.getMessage());
		assertEquals("2025-02-01", resp.getAccessedOn());
		assertEquals(userList, resp.getUserList());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(locationList, resp.getLocationList());
		assertEquals(routeList, resp.getRouteList());
		assertEquals(personalFormList, resp.getPersonalFormList());
	}

	@Test
	void testToString() {
		PersonalFormResp personalFormResp = new PersonalFormResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, personalFormResp.toString());
	}

}
