package com.form.approval.routing.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.model.request.GetEmployeeReq;
import com.form.approval.routing.model.request.GetUserDetailsReq;
import com.form.approval.routing.model.request.GetUserInfoReq;
import com.form.approval.routing.model.request.GetUserListReq;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.EmployeeResp;
import com.form.approval.routing.response.GetUserDetailsResp;
import com.form.approval.routing.response.Locations;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.UpdateUserReq;
import com.form.approval.routing.response.UserDetailsCountResp;
import com.form.approval.routing.response.UserInfoResp;
import com.form.approval.routing.response.UserList;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class UserDataServiceImplTest {

	@Mock
	private Utility utility;

	@Mock
	private UserDetailsRepo userDetailsRepo;

	@InjectMocks
	private UserDataServiceImpl userDataService;

	@BeforeEach
	public void setUp() {
		userDataService = new UserDataServiceImpl(utility, userDetailsRepo);

	}

	@Test
	public void testGetUserDetailsData_Success() throws SQLException {
		GetUserDetailsReq getUserDetailsReq = new GetUserDetailsReq();
		getUserDetailsReq.setConfigKeys("KEY1");
		getUserDetailsReq.setId(1);
		getUserDetailsReq.setUserType("ADMIN");
		getUserDetailsReq.setLookupType("LOOKUP");
		getUserDetailsReq.setDisplayValue("DISPLAY");
		List<GetUserDetailsResp> userList = Arrays.asList(new GetUserDetailsResp());
		List<UserDetailsCountResp> countList = Arrays.asList(new UserDetailsCountResp(null, null));

		when(utility.printJson(any())).thenReturn("json");
		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));
		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		when(userDetailsRepo.getUserDetails(getUserDetailsReq)).thenReturn(userList);
		when(userDetailsRepo.getUserDetailsCount(getUserDetailsReq)).thenReturn(countList);

		CommonResponseDTO response = userDataService.getuserDetailsData(getUserDetailsReq);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(5L, response.getCount());
		assertEquals(userList, response.getUserList());
	}

	@Test
	public void testGetUserDetailsData_EmptyResult() throws SQLException {
		GetUserDetailsReq getUserDetailsReq = new GetUserDetailsReq();
		getUserDetailsReq.setConfigKeys("KEY1");
		getUserDetailsReq.setId(1);
		getUserDetailsReq.setUserType("ADMIN");
		getUserDetailsReq.setLookupType("LOOKUP");
		getUserDetailsReq.setDisplayValue("DISPLAY");
		when(utility.printJson(any())).thenReturn("json");
		when(userDetailsRepo.getUserDetails(getUserDetailsReq)).thenReturn(Collections.emptyList());
		when(userDetailsRepo.getUserDetailsCount(getUserDetailsReq))
				.thenReturn(Arrays.asList(new UserDetailsCountResp(null, null)));
		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		CommonResponseDTO response = userDataService.getuserDetailsData(getUserDetailsReq);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(0L, response.getCount());
	}

	@Test
	public void testGetUserDetailsData_SQLException() throws SQLException {
		GetUserDetailsReq getUserDetailsReq = new GetUserDetailsReq();
		getUserDetailsReq.setConfigKeys("KEY1");
		getUserDetailsReq.setId(1);
		getUserDetailsReq.setUserType("ADMIN");
		getUserDetailsReq.setLookupType("LOOKUP");
		getUserDetailsReq.setDisplayValue("DISPLAY");
		when(utility.printJson(any())).thenReturn("json");
		when(userDetailsRepo.getUserDetails(any())).thenThrow(new SQLException());

		userDataService.getuserDetailsData(getUserDetailsReq);
	}

	@Test
	public void testUpdateUserDetails_Success() throws SQLException {
		UpdateUserReq updateReq = new UpdateUserReq();
		updateReq.setConfigKeys("KEY");

		when(utility.printJson(any())).thenReturn("json");
		when(utility.getConfigList(anyString())).thenReturn(Collections.emptyMap());
		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");
		when(userDetailsRepo.updateUserDetails(updateReq)).thenReturn(Arrays.asList(1L));

		CommonResponseDTO response = userDataService.updateuserDetailsData(updateReq);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(Constant.getMessageMap().get(Constant.UUD_RUS), response.getMessage());
	}

	@Test
	public void testUpdateUserDetails_Failure() throws SQLException {
		UpdateUserReq updateReq = new UpdateUserReq();

		when(utility.printJson(any())).thenReturn("json");
		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");
		when(userDetailsRepo.updateUserDetails(updateReq)).thenReturn(Arrays.asList(0L));

		CommonResponseDTO response = userDataService.updateuserDetailsData(updateReq);

		assertNotNull(response);
		assertEquals(Constant.getMessageMap().get(Constant.UUD_UTU), response.getMessage());
	}

	@Test
	public void testUpdateUserDetails_SQLException() throws SQLException {
		UpdateUserReq updateReq = new UpdateUserReq();

		when(utility.printJson(any())).thenReturn("json");
		when(userDetailsRepo.updateUserDetails(updateReq)).thenThrow(new SQLException());

		userDataService.updateuserDetailsData(updateReq);
	}

	@Test
	public void testGetUserInfo_WithData() throws SQLException {
		GetUserDetailsReq getUserDetailsReq = new GetUserDetailsReq();
		getUserDetailsReq.setConfigKeys("KEY1");
		getUserDetailsReq.setId(1);
		getUserDetailsReq.setUserType("ADMIN");
		getUserDetailsReq.setLookupType("LOOKUP");
		getUserDetailsReq.setDisplayValue("DISPLAY");
		when(utility.printJson(any())).thenReturn("json");
		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		when(userDetailsRepo.getUserDetails(getUserDetailsReq)).thenReturn(Arrays.asList(new GetUserDetailsResp()));
		when(userDetailsRepo.getUserInfo(anyString())).thenReturn(Arrays.asList(new UserResponse()));
		when(userDetailsRepo.getLookupValues(anyString())).thenReturn(Arrays.asList(new LookupDetails()));
		when(userDetailsRepo.getLocationList(anyString())).thenReturn(Arrays.asList(new Locations()));
		when(userDetailsRepo.getEmployeeList("")).thenReturn(Arrays.asList(new EmployeeResp()));

		UserInfoResp response = userDataService.getuserInfo(getUserDetailsReq);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getUserDetails());
	}

	@Test
	public void testGetUserInfo_SQLException() throws SQLException {
		GetUserDetailsReq getUserDetailsReq = new GetUserDetailsReq();
		getUserDetailsReq.setConfigKeys("KEY1");
		getUserDetailsReq.setId(1);
		getUserDetailsReq.setUserType("ADMIN");
		getUserDetailsReq.setLookupType("LOOKUP");
		getUserDetailsReq.setDisplayValue("DISPLAY");
		when(utility.printJson(any())).thenReturn("json");
		when(userDetailsRepo.getUserInfo(anyString())).thenThrow(new SQLException());

		userDataService.getuserInfo(getUserDetailsReq);
	}

	@Test
	public void testgetEmployeeList() throws SQLException {
		GetEmployeeReq getEmployeeReq = new GetEmployeeReq();

		when(utility.printJson(any())).thenReturn("json");
		when(userDetailsRepo.getEmployeeList(getEmployeeReq.getSearch())).thenReturn(new ArrayList<EmployeeResp>());

		userDataService.getEmployeeList(getEmployeeReq);
	}

	@Test
	public void testgetEmployeeList_EXcp() throws SQLException {
		GetEmployeeReq getEmployeeReq = new GetEmployeeReq();

		when(utility.printJson(any())).thenReturn("json");
		when(userDetailsRepo.getEmployeeList(getEmployeeReq.getSearch())).thenThrow(new SQLException());

		userDataService.getEmployeeList(getEmployeeReq);
	}

	@Test
	public void testgetUserList() throws SQLException {
		GetUserListReq req = new GetUserListReq();

		when(utility.printJson(any())).thenReturn("json");
		when(userDetailsRepo.getUserInfo(req.getUserType())).thenReturn(new ArrayList<UserResponse>());

		userDataService.getUserList(req);
	}

	@Test
	public void testgetUserList_EXcp() throws SQLException {
		GetUserListReq req = new GetUserListReq();

		when(utility.printJson(any())).thenReturn("json");
		when(userDetailsRepo.getUserInfo(req.getUserType())).thenThrow(new SQLException());

		userDataService.getUserList(req);
	}
	
	@Test
	public void testgetUserInfoById() throws SQLException {
		GetUserInfoReq req = new GetUserInfoReq();

		when(utility.printJson(any())).thenReturn("json");
		when(userDetailsRepo.getUserInfobyId(req.getUserId())).thenReturn(new ArrayList<UserList>());

		userDataService.getUserInfoById(req);
	}

	@Test
	public void testgetUserInfoById_EXcp() throws SQLException {
		GetUserInfoReq req = new GetUserInfoReq();

		when(utility.printJson(any())).thenReturn("json");
		when(userDetailsRepo.getUserInfobyId(req.getUserId())).thenThrow(new SQLException());

		userDataService.getUserInfoById(req);
	}
}
