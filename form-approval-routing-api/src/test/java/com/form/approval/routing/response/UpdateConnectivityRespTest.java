package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class UpdateConnectivityRespTest {

	@Test
	void testDefaultConstructor() {
		UpdateConnectivityResp resp = new UpdateConnectivityResp();

		assertFalse(resp.isSuccess());
		assertNull(resp.getMessage());
		assertNull(resp.getAccessedOn());
		assertEquals(0L, resp.getId());
	}

	@Test
	void testParameterizedConstructor() {
		UpdateConnectivityResp resp = new UpdateConnectivityResp(true, "Updated Successfully", "2026-05-22", 123L);

		assertTrue(resp.isSuccess());
		assertEquals("Updated Successfully", resp.getMessage());
		assertEquals("2026-05-22", resp.getAccessedOn());
		assertEquals(123L, resp.getId());
	}

	@Test
	void testSettersAndGetters() {
		UpdateConnectivityResp resp = new UpdateConnectivityResp();

		resp.setSuccess(true);
		resp.setMessage("Success");
		resp.setAccessedOn("2026-06-01");
		resp.setId(456L);

		assertTrue(resp.isSuccess());
		assertEquals("Success", resp.getMessage());
		assertEquals("2026-06-01", resp.getAccessedOn());
		assertEquals(456L, resp.getId());
	}

	@Test
	void testToString() {
		UpdateConnectivityResp resp = new UpdateConnectivityResp(true, "Message", "2026-05-22", 789L);

		String str = resp.toString();
		assertNotNull(str);
		assertTrue(str.contains("UpdateConnectivityResp"));
		assertTrue(str.contains("Message"));
		assertTrue(str.contains("789"));
	}
}