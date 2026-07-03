package com.form.approval.routing.controller;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.service.LoginImpl;

@SpringBootTest
class LoginControllerTest {
	@InjectMocks
	private LoginController loginController;
	@Mock
	private LoginImpl iLoginService;
	@Mock
	private IMessageService msgService;

	@BeforeEach
	void setUp() {
		loginController = new LoginController(msgService, iLoginService);
	}

	@Test
	void testLogInCheck() {
		when( iLoginService.checkLogin(null)).thenReturn(new CommonResponseDTO());
		loginController.logInCheck(null);
	}

}
