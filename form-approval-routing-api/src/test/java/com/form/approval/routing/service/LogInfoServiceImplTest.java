package com.form.approval.routing.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.model.request.GetLogDataReq;
import com.form.approval.routing.response.GetLogDataResp;

@SpringBootTest
class LogInfoServiceImplTest {
	@InjectMocks
	private LogInfoServiceImpl logInfoService;

	@Before
	public void setUp() {
		logInfoService = new LogInfoServiceImpl();
	}

	@Test
	public void testGetLogData_WhenRequestIsValid() throws IOException {

		GetLogDataReq req = new GetLogDataReq();
		req.setFunctionName("testFunction");
		req.setError("NullPointerException");
		req.setDateTime("2026-01-16 10:30:00");
		req.setErrorFrom("UnitTest");

		GetLogDataResp response = logInfoService.getLogData(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals("Record found successful.", response.getMessage());
	}

	@Test
	public void testGetLogData_WhenRequestIsNull() throws IOException {

		GetLogDataResp response = logInfoService.getLogData(null);

		assertNotNull(response);
		assertFalse(response.isSuccess());
		assertEquals("Log not found", response.getMessage());
	}
}
