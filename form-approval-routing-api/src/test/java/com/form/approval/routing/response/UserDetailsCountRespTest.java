package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class UserDetailsCountRespTest {

	@Test
	void testParameterizedConstructor() {
		UserDetailsCountResp resp = new UserDetailsCountResp(100L, 75L);

		assertEquals(100L, resp.getCount());
		assertEquals(75L, resp.getActiveUserCount());
	}

	@Test
	void testSettersAndGetters() {
		UserDetailsCountResp resp = new UserDetailsCountResp(null, null);

		resp.setCount(200L);
		resp.setActiveUserCount(150L);

		assertEquals(200L, resp.getCount());
		assertEquals(150L, resp.getActiveUserCount());
	}

	@Test
	void testToString() {
		UserDetailsCountResp resp = new UserDetailsCountResp(50L, 25L);
		String str = resp.toString();

		assertNotNull(str);
		assertTrue(str.contains("UserDetailsCountResp"));
		assertTrue(str.contains("50"));
		assertTrue(str.contains("25"));
	}
}