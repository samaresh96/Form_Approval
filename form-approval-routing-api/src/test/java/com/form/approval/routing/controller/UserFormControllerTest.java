package com.form.approval.routing.controller;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.GetFormVsUserResp;
import com.form.approval.routing.response.UserFormInfoListResp;
import com.form.approval.routing.service.MessageServiceImpl;
import com.form.approval.routing.service.UserFormImpl;

@SpringBootTest
class UserFormControllerTest {

	@InjectMocks
	private UserFormController userFormController;
	@MockBean
	private UserFormImpl iUserFormImpl;
	@MockBean
	private MessageServiceImpl msgService;

	@BeforeEach
	void setUp() {
		userFormController = new UserFormController(iUserFormImpl, msgService);
	}

	@Test
	void testgetUserFormDetails() {
		when( iUserFormImpl.getUserFormDetails(null)).thenReturn(new CommonResponseDTO());
		userFormController.getUserFormDetails(null);
	}

	@Test
	void tesgetUserFormInfo() {
		when( iUserFormImpl.getUserFormInfo(null)).thenReturn(new UserFormInfoListResp());
		userFormController.getUserFormInfo(null);
	}

	@Test
	void testupdateUserFormDetails() {
		when( iUserFormImpl.updateUserFormDetails(null)).thenReturn(new CommonResponseDTO());
		userFormController.updateUserFormDetails(null);
	}

	@Test
	void testgetFormVsUser() {
		when( iUserFormImpl.getFormVsUser(null)).thenReturn(new GetFormVsUserResp());
		userFormController.getFormVsUser(null);
	}

}
