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

import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.service.IRegistrationService;
import com.form.approval.routing.utilities.Constant;

@ExtendWith(MockitoExtension.class)
class MailSendControllerTest {

	@InjectMocks
	private MailSendController mailSendController;

	@Mock
	private IMessageService msgService;

	@Mock
	private IRegistrationService registrationService;

	@Test
	void testSendFormEmail() {

		CommonResponseDTO responseDTO = new CommonResponseDTO();

		when(registrationService.sendFormEmail(org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.any()))
				.thenReturn(responseDTO);

		ResponseEntity<CommonResponseDTO> response = mailSendController.sendFormEmail();

		assertNotNull(response);
		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(responseDTO, response.getBody());

		verify(msgService).getMessage(Constant.DEC_API);

		verify(registrationService).sendFormEmail(org.mockito.ArgumentMatchers.any(),
				org.mockito.ArgumentMatchers.any());
	}
}