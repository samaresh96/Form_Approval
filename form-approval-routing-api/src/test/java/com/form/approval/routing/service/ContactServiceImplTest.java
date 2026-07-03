package com.form.approval.routing.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.ContactAdminReq;
import com.form.approval.routing.response.ContactAdminReqResp;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class ContactServiceImplTest {

	@InjectMocks
	private ContactServiceImpl service;

	@Mock
	private Utility utility;

	@BeforeEach
	void setUp() {
		 when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");
	        when(utility.printJson(any())).thenReturn("json");
	}

	@Test
	void testGetContactAdmin_emptyConfigKeys() {
		ContactAdminReq req = new ContactAdminReq();
		req.setConfigKeys(""); // blank

		when(utility.printJson(req)).thenReturn(null);
		when(utility.responseDate(any())).thenReturn("2026-02-20T10:00");

		ContactAdminReqResp resp = service.getContactAdmin(req);

		assertTrue(resp.isSuccess());
		assertEquals("2026-02-20T10:00", resp.getAccessedOn());
		assertEquals(Collections.emptyMap(), resp.getConfigList());
	}

	@Test
	void testGetContactAdmin_withConfigKeys() {
		ContactAdminReq req = new ContactAdminReq();
		req.setConfigKeys("KEY1,KEY2");

		Map<String, String> config = new HashMap<>();
		config.put("KEY1", "VAL1");
		config.put("KEY2", "VAL2");

		when(utility.printJson(req)).thenReturn(null);
		when(utility.getConfigList("KEY1,KEY2")).thenReturn(config);
		when(utility.responseDate(any())).thenReturn("2026-02-20T10:00");

		ContactAdminReqResp resp = service.getContactAdmin(req);

		assertTrue(resp.isSuccess());
		assertEquals(config, resp.getConfigList());
		assertEquals("2026-02-20T10:00", resp.getAccessedOn());
	}

	@Test
	void testGetContactAdmin_exception() {
		ContactAdminReq req = new ContactAdminReq();
		req.setConfigKeys("KEY1");

		when(utility.printJson(req)).thenThrow(new FormApprovalException("", ""));

		service.getContactAdmin(req);
	}
}