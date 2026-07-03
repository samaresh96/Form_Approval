package com.form.approval.routing.response;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Map;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ContactAdminReqRespTest {
	private ContactAdminReqResp contactAdminReqResp;

	@Before
	public void setUp() {
		contactAdminReqResp = new ContactAdminReqResp();
	}

	@Test
	public void testNoArgsConstructor() {
		ContactAdminReqResp obj = new ContactAdminReqResp();
		assertNotNull(obj);
		assertFalse(obj.isSuccess());
		assertNull(obj.getMessage());
		assertNull(obj.getAccessedOn());
		assertNull(obj.getConfigList());
	}

	@Test
	public void testAllArgsConstructor() {
		Map<String, String> config = new HashMap<>();
		config.put("adminEmail", "admin@example.com");

		ContactAdminReqResp obj = new ContactAdminReqResp(true, "Request processed", "2026-02-20", config);

		assertTrue(obj.isSuccess());
		assertEquals("Request processed", obj.getMessage());
		assertEquals("2026-02-20", obj.getAccessedOn());
		assertEquals(config, obj.getConfigList());
	}

	@Test
	public void testGetterSetter() {
		ContactAdminReqResp obj = new ContactAdminReqResp();

		obj.setSuccess(true);
		obj.setMessage("Test message");
		obj.setAccessedOn("2026-02-20");

		Map<String, String> config = new HashMap<>();
		config.put("k", "v");
		obj.setConfigList(config);

		assertTrue(obj.isSuccess());
		assertEquals("Test message", obj.getMessage());
		assertEquals("2026-02-20", obj.getAccessedOn());
		assertEquals(config, obj.getConfigList());
	}

	@Test
	void testToString() {
		ContactAdminReqResp response = new ContactAdminReqResp();
		String expectedString = "CommonResponseDTO [success=true, message=Sample Message, data=null]";
		assertEquals(expectedString, response.toString());
	}

}
