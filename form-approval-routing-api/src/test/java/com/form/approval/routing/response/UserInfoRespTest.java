package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserInfoRespTest {

	private UserInfoResp resp;

	@Before
	public void setUp() {
		resp = new UserInfoResp();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		List<UserResponse> userList = new ArrayList<>();
		userList.add(new UserResponse());

		List<GetUserDetailsResp> userDetails = new ArrayList<>();
		userDetails.add(new GetUserDetailsResp());

		List<LookupDetails> lookupList = new ArrayList<>();
		lookupList.add(new LookupDetails("Type1", 1, "Value1", "Abbr1", true));

		List<Locations> locationList = new ArrayList<>();
		locationList.add(new Locations(1L, "LOC1", "Location 1"));

		UserInfoResp response = new UserInfoResp(true, "Success", "2026-01-16", userList, userDetails, lookupList,
				locationList, null);

		assertTrue(response.isSuccess());
		assertEquals("Success", response.getMessage());
		assertEquals("2026-01-16", response.getAccessedOn());
		assertEquals(userList, response.getUserList());
		assertEquals(userDetails, response.getUserDetails());
		assertEquals(lookupList, response.getLookupList());
		assertEquals(locationList, response.getLocationList());
	}

	@Test
	public void testGettersAndSetters() {
		UserInfoResp resp = new UserInfoResp();
		resp.setSuccess(false);
		resp.setMessage("Failed");
		resp.setAccessedOn("2026-01-17");

		List<UserResponse> userList = new ArrayList<>();
		userList.add(new UserResponse());
		resp.setUserList(userList);

		List<GetUserDetailsResp> userDetails = new ArrayList<>();
		userDetails.add(new GetUserDetailsResp());
		resp.setUserDetails(userDetails);

		List<LookupDetails> lookupList = new ArrayList<>();
		lookupList.add(new LookupDetails("Type2", 2, "Value2", "Abbr2", false));
		resp.setLookupList(lookupList);

		List<Locations> locationList = new ArrayList<>();
		locationList.add(new Locations(2L, "LOC2", "Location 2"));
		resp.setLocationList(locationList);

		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-01-17", resp.getAccessedOn());
		assertEquals(userList, resp.getUserList());
		assertEquals(userDetails, resp.getUserDetails());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(locationList, resp.getLocationList());
	}

	@Test
	void testToString() {
		UserInfoResp resp = new UserInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
