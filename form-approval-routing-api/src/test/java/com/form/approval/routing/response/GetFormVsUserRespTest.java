package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class GetFormVsUserRespTest {

	@Test
	void testDefaultConstructor() {
		GetFormVsUserResp resp = new GetFormVsUserResp();

		assertFalse(resp.isSuccess());
		assertNull(resp.getMessage());
		assertNull(resp.getAccessedOn());
		assertNull(resp.getFormVsUserList());
	}

	@Test
	void testParameterizedConstructor() {
		List<FormVsUserResp> list = new ArrayList<>();
		list.add(new FormVsUserResp(1L, "U101", 1001L, "John Doe", "john@example.com", 10, "Admin", true, "FormA"));

		GetFormVsUserResp resp = new GetFormVsUserResp(true, "Success", "2026-05-22", list);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-05-22", resp.getAccessedOn());
		assertNotNull(resp.getFormVsUserList());
		assertEquals(1, resp.getFormVsUserList().size());
		assertEquals("John Doe", resp.getFormVsUserList().get(0).getName());
	}

	@Test
	void testSettersAndGetters() {
		GetFormVsUserResp resp = new GetFormVsUserResp();

		resp.setSuccess(true);
		resp.setMessage("Updated");
		resp.setAccessedOn("2026-06-01");

		List<FormVsUserResp> list = new ArrayList<>();
		FormVsUserResp user = new FormVsUserResp();
		user.setName("Alice");
		list.add(user);

		resp.setFormVsUserList(list);

		assertTrue(resp.isSuccess());
		assertEquals("Updated", resp.getMessage());
		assertEquals("2026-06-01", resp.getAccessedOn());
		assertEquals(1, resp.getFormVsUserList().size());
		assertEquals("Alice", resp.getFormVsUserList().get(0).getName());
	}

	@Test
	void testToString() {
		GetFormVsUserResp resp = new GetFormVsUserResp(true, "Msg", "2026-05-22", null);
		String str = resp.toString();
		assertNotNull(str);
		assertTrue(str.contains("GetFormVsUserResp"));
		assertTrue(str.contains("Msg"));
	}
}