package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GetConnectivityFormDetailRespTest {

	@Test
	void testDefaultConstructor() {
		GetConnectivityFormDetailResp resp = new GetConnectivityFormDetailResp();

		assertEquals(0L, resp.getId());
		assertEquals(0L, resp.getFormNo());
		assertNull(resp.getAccount());
		assertNull(resp.getDescription());
		assertNull(resp.getAcBalance());
		assertNull(resp.getFromAmount());
		assertNull(resp.getToAmount());
	}

	@Test
	void testParameterizedConstructor() {
		GetConnectivityFormDetailResp resp = new GetConnectivityFormDetailResp(1L, 1001L, "ACC123", "Test Description",
				"5000", "100", "1000");

		assertEquals(1L, resp.getId());
		assertEquals(1001L, resp.getFormNo());
		assertEquals("ACC123", resp.getAccount());
		assertEquals("Test Description", resp.getDescription());
		assertEquals("5000", resp.getAcBalance());
		assertEquals("100", resp.getFromAmount());
		assertEquals("1000", resp.getToAmount());
	}

	@Test
	void testGettersAndSetters() {
		GetConnectivityFormDetailResp resp = new GetConnectivityFormDetailResp();

		resp.setId(2L);
		resp.setFormNo(2002L);
		resp.setAccount("ACC456");
		resp.setDescription("Another Description");
		resp.setAcBalance("10000");
		resp.setFromAmount("200");
		resp.setToAmount("2000");

		assertEquals(2L, resp.getId());
		assertEquals(2002L, resp.getFormNo());
		assertEquals("ACC456", resp.getAccount());
		assertEquals("Another Description", resp.getDescription());
		assertEquals("10000", resp.getAcBalance());
		assertEquals("200", resp.getFromAmount());
		assertEquals("2000", resp.getToAmount());
	}

	@Test
	void testToString() {
		GetConnectivityFormDetailResp resp = new GetConnectivityFormDetailResp();
		String str = resp.toString();

		assertNotNull(str);
		assertTrue(str.contains("GetConnectivityFormDetailResp"));
	}
}