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
class FormInfoListRespTest {

	@Test
	public void testNoArgsConstructor() {
		FormInfoListResp resp = new FormInfoListResp();
		assertNotNull(resp);
	}

	@Test
	public void testAllArgsConstructorAndGetters() {
		Map<String, String> configMap = new HashMap<>();
		List<UserFormInfoResp> formList = new ArrayList<>();

		FormInfoListResp resp = new FormInfoListResp(true, "Success", "2024-01-01", configMap, formList);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2024-01-01", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(formList, resp.getFormList());
	}

	@Test
	public void testSettersAndGetters() {
		FormInfoListResp resp = new FormInfoListResp();

		Map<String, String> configMap = new HashMap<>();
		List<UserFormInfoResp> formList = new ArrayList<>();

		resp.setSuccess(true);
		resp.setMessage("OK");
		resp.setAccessedOn("2024-02-01");
		resp.setConfigList(configMap);
		resp.setFormList(formList);

		assertTrue(resp.isSuccess());
		assertEquals("OK", resp.getMessage());
		assertEquals("2024-02-01", resp.getAccessedOn());
		assertEquals(configMap, resp.getConfigList());
		assertEquals(formList, resp.getFormList());
	}

	@Test
	void testToString() {
		FormInfoListResp resp = new FormInfoListResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
