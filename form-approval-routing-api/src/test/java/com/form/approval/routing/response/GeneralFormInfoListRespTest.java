package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.model.request.GrantDetailXmlString;

@SpringBootTest
class GeneralFormInfoListRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		GeneralFormInfoListResp resp = new GeneralFormInfoListResp();

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key", "value");

		List<LookupDetails> lookupList = new ArrayList<>();
		lookupList.add(new LookupDetails());

		List<GeneralInfoForm> generalInfoFormList = new ArrayList<>();
		generalInfoFormList.add(new GeneralInfoForm());

		List<UserResponse> userList = new ArrayList<>();
		userList.add(new UserResponse());

		List<UserFormInfoResp> formList = new ArrayList<>();
		formList.add(new UserFormInfoResp());

		List<UserRouteResponse> existingRouteList = new ArrayList<>();
		existingRouteList.add(new UserRouteResponse());

		List<Locations> locationList = new ArrayList<>();
		locationList.add(new Locations());

		resp.setSuccess(true);
		resp.setMessage("Success");
		resp.setAccessedOn("2024-01-01");
		resp.setConfigList(configMap);
		resp.setLookupList(lookupList);
		resp.setAssignInfoFormList(generalInfoFormList);
		resp.setUserList(userList);
		resp.setFormList(formList);
		resp.setxistingRouteList(existingRouteList);
		resp.setLocationList(locationList);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2024-01-01", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(generalInfoFormList, resp.getAssignInfoFormList());
		assertEquals(userList, resp.getUserList());
		assertEquals(formList, resp.getFormList());
		assertEquals(existingRouteList, resp.getExistingRouteList());
		assertEquals(locationList, resp.getLocationList());
	}

	@Test
	public void testParameterizedConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("env", "test");

		List<LookupDetails> lookupList = new ArrayList<>();
		lookupList.add(new LookupDetails());

		List<GeneralInfoForm> generalInfoFormList = new ArrayList<>();
		generalInfoFormList.add(new GeneralInfoForm());

		List<UserResponse> userList = new ArrayList<>();
		userList.add(new UserResponse());

		List<UserFormInfoResp> formList = new ArrayList<>();
		formList.add(new UserFormInfoResp());

		List<UserRouteResponse> existingRouteList = new ArrayList<>();
		existingRouteList.add(new UserRouteResponse());

		List<Locations> locationList = new ArrayList<>();
		locationList.add(new Locations());

		GeneralFormInfoListResp resp = new GeneralFormInfoListResp(true, "OK", "2024-02-01", configMap, lookupList,
				generalInfoFormList, userList, formList, existingRouteList, locationList);

		assertTrue(resp.isSuccess());
		assertEquals("OK", resp.getMessage());
		assertEquals("2024-02-01", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(generalInfoFormList, resp.getAssignInfoFormList());
		assertEquals(userList, resp.getUserList());
		assertEquals(formList, resp.getFormList());
		assertEquals(existingRouteList, resp.getExistingRouteList());
		assertEquals(locationList, resp.getLocationList());
	}

	@Test
	void testToString() {
		GeneralFormInfoListResp resp = new GeneralFormInfoListResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
