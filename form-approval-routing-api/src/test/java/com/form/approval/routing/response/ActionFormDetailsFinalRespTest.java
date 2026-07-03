package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ActionFormDetailsFinalRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		ActionFormDetailsFinalResp resp = new ActionFormDetailsFinalResp();

		resp.setSuccess(true);
		resp.setMessage("Operation Successful");
		resp.setAccessedOn("2026-02-19");
		resp.setCount(5L);

		List<ActionFormDetailsResp> actionForms = new ArrayList<>();
		List<UserResponse> bulkUsers = new ArrayList<>();
		List<LookupDetails> lookups = new ArrayList<>();
		List<UserFormInfoResp> forms = new ArrayList<>();
		Map<String, String> config = new HashMap<>();

		resp.setActionFormDetailsList(actionForms);
		resp.setBulkApproveUserList(bulkUsers);
		resp.setLookupList(lookups);
		resp.setFormList(forms);
		resp.setConfigList(config);

		assertTrue(resp.isSuccess());
		assertEquals("Operation Successful", resp.getMessage());
		assertEquals("2026-02-19", resp.getAccessedOn());
		assertEquals(5L, resp.getCount());
		assertEquals(actionForms, resp.getActionFormDetailsList());
		assertEquals(bulkUsers, resp.getBulkApproveUserList());
		assertEquals(lookups, resp.getLookupList());
		assertEquals(forms, resp.getFormList());
		assertEquals(config, resp.getConfigList());
	}

	@Test
	public void testParameterizedConstructor() {
		List<ActionFormDetailsResp> actionForms = new ArrayList<>();
		List<UserResponse> bulkUsers = new ArrayList<>();
		List<LookupDetails> lookups = new ArrayList<>();
		List<UserFormInfoResp> forms = new ArrayList<>();
		Map<String, String> config = new HashMap<>();

		ActionFormDetailsFinalResp resp = new ActionFormDetailsFinalResp(true, "Success", "2026-02-19", 10L,
				actionForms, config, bulkUsers, lookups, forms);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-02-19", resp.getAccessedOn());
		assertEquals(10L, resp.getCount());
		assertEquals(actionForms, resp.getActionFormDetailsList());
		assertEquals(bulkUsers, resp.getBulkApproveUserList());
		assertEquals(lookups, resp.getLookupList());
		assertEquals(forms, resp.getFormList());
		assertEquals(config, resp.getConfigList());
	}

	@Test
	void testToString() {
		ActionFormDetailsFinalResp resp = new ActionFormDetailsFinalResp();

		String expected = "ActionFormDetailsFinalResp{"
				+ "success=true, message='OK', accessedOn='2026-01-22', count=1, "
				+ "actionFormDetailsList=[], configList={}}";

		assertEquals(expected, resp.toString());
	}

}
