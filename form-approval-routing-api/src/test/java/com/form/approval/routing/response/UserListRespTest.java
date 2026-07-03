package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UserListRespTest {

	@Test
	public void testNoArgsConstructor() {
		UserListResp obj = new UserListResp();
		assertNotNull(obj);
		assertFalse(obj.isSuccess());
		assertNull(obj.getMessage());
		assertNull(obj.getAccessedOn());
		assertNull(obj.getUserList());
		assertNull(obj.getConfigList());
	}

	@Test
	public void testAllArgsConstructor() {
		List<UserResponse> users = new ArrayList<>();
		users.add(new UserResponse(0, "John", "Doe", null, null, null));

		Map<String, String> config = new HashMap<>();
		config.put("key1", "value1");

		UserListResp obj = new UserListResp(true, "Success", "2026-02-20", users, config);

		assertTrue(obj.isSuccess());
		assertEquals("Success", obj.getMessage());
		assertEquals("2026-02-20", obj.getAccessedOn());
		assertEquals(users, obj.getUserList());
		assertEquals(config, obj.getConfigList());
	}

	@Test
	public void testGetterSetter() {
		UserListResp obj = new UserListResp();

		obj.setSuccess(true);
		obj.setMessage("Message");
		obj.setAccessedOn("2026-02-20");
		List<UserResponse> users = new ArrayList<>();
		users.add(new UserResponse(0, "Alice", "Smith", null, null, null));
		obj.setUserList(users);
		Map<String, String> config = new HashMap<>();
		config.put("k", "v");
		obj.setConfigList(config);

		assertTrue(obj.isSuccess());
		assertEquals("Message", obj.getMessage());
		assertEquals("2026-02-20", obj.getAccessedOn());
		assertEquals(users, obj.getUserList());
		assertEquals(config, obj.getConfigList());
	}

	@Test
	void testToString() {
		UserListResp obj = new UserListResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, obj.toString());
	}

}
