package com.form.approval.routing.controller;

import static org.mockito.Mockito.when;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.form.approval.routing.response.GetLogDataResp;
import com.form.approval.routing.service.LogInfoServiceImpl;
import com.form.approval.routing.service.MessageServiceImpl;

@SpringBootTest
class LogInfoControllerTest {
	@InjectMocks
	private LogInfoController logInfoController;
	@MockBean
	private LogInfoServiceImpl iogInfoServiceImpl;
	@MockBean
	private MessageServiceImpl msgService;

	@BeforeEach
	void setUp() {
		logInfoController = new LogInfoController(iogInfoServiceImpl, msgService);
	}

	@Test
	void testGetLogData() throws IOException {
		when(iogInfoServiceImpl.getLogData(null)).thenReturn(new GetLogDataResp());
		logInfoController.getLogData(null);
	}

}
