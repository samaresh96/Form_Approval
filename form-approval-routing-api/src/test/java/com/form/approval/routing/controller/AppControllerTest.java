package com.form.approval.routing.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.form.approval.routing.response.ScreenTextResponse;
import com.form.approval.routing.service.IAppConfigServiceImpl;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.utilities.Constant;

@ExtendWith(MockitoExtension.class)
class AppControllerTest {

	@InjectMocks
	private AppController appController;

	@Mock
	private IAppConfigServiceImpl appCofigService;

	@Mock
	private IMessageService iMessageService;

	@Test
	void testGetScreenTextValues_success() {

		int screenId = 10;
		int languageId = 1;

		ScreenTextResponse mockResponse = new ScreenTextResponse();

		when(appCofigService.getScreenTextValues(screenId, languageId)).thenReturn(mockResponse);

		ResponseEntity<ScreenTextResponse> response = appController.getScreenTextValues(screenId, languageId);

		assertNotNull(response);
		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(mockResponse, response.getBody());

		verify(iMessageService).getMessage(Constant.APP_CONFIG_API_REF);

		verify(appCofigService).getScreenTextValues(screenId, languageId);
	}

	@Test
	void testGetTransportScreenTextValues_success() {

		int screenId = 20;
		int languageId = 1;

		ScreenTextResponse mockResponse = new ScreenTextResponse();

		when(appCofigService.getTransportScreenTextValues(screenId, languageId)).thenReturn(mockResponse);

		ResponseEntity<ScreenTextResponse> response = appController.getTransportScreenTextValues(screenId, languageId);

		assertNotNull(response);
		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(mockResponse, response.getBody());

		verify(iMessageService).getMessage(Constant.APP_CONFIG_API_REF);

		verify(appCofigService).getTransportScreenTextValues(screenId, languageId);
	}
}