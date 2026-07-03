package com.form.approval.routing.controller;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.EmployeeInfoResp;
import com.form.approval.routing.response.GetEmployeeInfoResp;
import com.form.approval.routing.response.UserInfoByIdResp;
import com.form.approval.routing.response.UserInfoResp;
import com.form.approval.routing.response.UserListResp;
import com.form.approval.routing.service.MessageServiceImpl;
import com.form.approval.routing.service.UserDataServiceImpl;

@SpringBootTest
class UserControllerTest {
	@InjectMocks
	private UserController userController;
	@MockBean
	private UserDataServiceImpl iUserDataService;
	@MockBean
	private MessageServiceImpl msgService;

	@BeforeEach
	void setUp() {
		userController = new UserController(iUserDataService, msgService);
	}

	@Test
	void testGetuserDetails() {
		when(iUserDataService.getuserDetailsData(null)).thenReturn(new CommonResponseDTO());
		userController.getuserDetails(null);
	}

	@Test
	void testUpdateuserDetails() {
		when(iUserDataService.updateuserDetailsData(null)).thenReturn(new CommonResponseDTO());
		userController.updateuserDetails(null);
	}

	@Test
	void testGetuserInfo() {
		when(iUserDataService.getuserInfo(null)).thenReturn(new UserInfoResp());
		userController.getuserInfo(null);
	}

	@Test
	void testGetUserList() {
		when(iUserDataService.getUserList(null)).thenReturn(new UserListResp());
		userController.getUserList(null);
	}

	@Test
	void testGetEmployeeInfo() {
		when(iUserDataService.getEmployeeList(null)).thenReturn(new GetEmployeeInfoResp());
		userController.getEmployeeInfo(null);
	}

	@Test
	void testGetEmployeeInfoById() {
		when(iUserDataService.getEmployeInfo(null)).thenReturn(new EmployeeInfoResp(false, null, null, null));
		userController.getEmployeeInfoById(null);
	}

	@Test
	void testGetUserInfoById() {
		when(iUserDataService.getUserInfoById(null)).thenReturn(new UserInfoByIdResp());
		userController.getUserInfoById(null);
	}

}
