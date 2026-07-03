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
class UserFormInfoListRespTest {

	private UserFormInfoListResp resp;

	@Before
	public void setUp() {
		resp = new UserFormInfoListResp();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		Map<String, String> configMap = new HashMap<>();
		configMap.put("key1", "value1");

		List<LookupDetails> lookupList = new ArrayList<>();
		lookupList.add(new LookupDetails("Type1", 1, "Value1", "Abbr1", true));

		List<AssignInfoForm> assignList = new ArrayList<>();
		assignList.add(new AssignInfoForm(1L, "user1", "User One", "FormType1", "EFormType1"));

		List<UserResponse> userList = new ArrayList<>();
		userList.add(new UserResponse());

		List<UserFormInfoResp> formList = new ArrayList<>();
		formList.add(new UserFormInfoResp());

		UserFormInfoListResp response = new UserFormInfoListResp(true, "Success", "2026-01-16", configMap, lookupList,
				assignList, userList, formList);

		assertTrue(response.isSuccess());
		assertEquals("Success", response.getMessage());
		assertEquals("2026-01-16", response.getAccessedOn());
		assertEquals(configMap, response.getConfigList());
		assertEquals(lookupList, response.getLookupList());
		assertEquals(assignList, response.getAssignInfoFormList());
		assertEquals(userList, response.getUserList());
		assertEquals(formList, response.getFormList());
	}

	@Test
	public void testGettersAndSetters() {
		UserFormInfoListResp resp = new UserFormInfoListResp();
		resp.setSuccess(false);
		resp.setMessage("Failed");
		resp.setAccessedOn("2026-01-17");

		Map<String, String> configMap = new HashMap<>();
		configMap.put("key2", "value2");
		resp.setConfigList(configMap);

		List<LookupDetails> lookupList = new ArrayList<>();
		lookupList.add(new LookupDetails("Type2", 2, "Value2", "Abbr2", false));
		resp.setLookupList(lookupList);

		List<AssignInfoForm> assignList = new ArrayList<>();
		assignList.add(new AssignInfoForm(2L, "user2", "User Two", "FormType2", "EFormType2"));
		resp.setAssignInfoFormList(assignList);

		List<UserResponse> userList = new ArrayList<>();
		userList.add(new UserResponse());
		resp.setUserList(userList);

		List<UserFormInfoResp> formList = new ArrayList<>();
		formList.add(new UserFormInfoResp());
		resp.setFormList(formList);

		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-01-17", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(lookupList, resp.getLookupList());
		assertEquals(assignList, resp.getAssignInfoFormList());
		assertEquals(userList, resp.getUserList());
		assertEquals(formList, resp.getFormList());
	}

	@Test
	void testToString() {
		UserFormInfoListResp resp = new UserFormInfoListResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
