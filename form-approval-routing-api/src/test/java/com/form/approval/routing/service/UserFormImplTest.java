package com.form.approval.routing.service;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.model.request.GetUserFormDetails;
import com.form.approval.routing.model.request.UpdateUserFormDetailsReq;
import com.form.approval.routing.model.request.UserFormInfoReq;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.repo.UserFormRepo;
import com.form.approval.routing.response.AssignInfoForm;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.FormVsUserResp;
import com.form.approval.routing.response.GetFormVsUserResp;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.UserFormInfoListResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class UserFormImplTest {

	@Mock
	private Utility utility;

	@Mock
	private UserDetailsRepo userDetailsRepo;

	@Mock
	private UserFormRepo userFormRepo;

	@InjectMocks
	private UserFormImpl userFormImpl;

	@Before
	    public void setUp() {
	        when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");
	    }

	@Test
	public void testGetUserFormDetails_Success() throws SQLException {
		GetUserFormDetails req = new GetUserFormDetails();
		req.setUserId("1L");
		req.setId(1L);
		req.setPageNo(1);
		req.setPageSize(10);
		req.setConfigKeys("KEY");
		req.setUserTypes("ADMIN");
		req.setLookupTypes("LOOKUP");

		when(userFormRepo.assignInfoFormListCount("1L", null)).thenReturn(Arrays.asList(5L));
		when(userFormRepo.assignInfoFormList(anyLong(), toString(), null, anyInt(), anyInt()))
				.thenReturn(Arrays.asList(new AssignInfoForm()));
		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));
		when(userDetailsRepo.getUserInfo(anyString())).thenReturn(Arrays.asList(new UserResponse()));
		when(userDetailsRepo.getLookupValues(anyString())).thenReturn(Arrays.asList(new LookupDetails()));

		CommonResponseDTO response = userFormImpl.getUserFormDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(5L, response.getCount());
		assertNotNull(response.getUserList());
		assertNotNull(response.getLookupList());
	}

	@Test
	public void testGetUserFormDetails_SQLException() throws SQLException {
		GetUserFormDetails req = new GetUserFormDetails();
		req.setUserId("1L");

		when(userFormRepo.assignInfoFormListCount("", null)).thenThrow(new SQLException("DB Error"));

		userFormImpl.getUserFormDetails(req);
	}

	@Test
	public void testGetUserFormInfo_WithId() throws SQLException {
		UserFormInfoReq req = new UserFormInfoReq();
		req.setId(1L);
		req.setUserId("1L");
		req.setPagesize(10);
		req.setPageNumber(1);
		req.setUserType("ADMIN");
		req.setLookupTypes("LOOKUP");
		req.setFormInfoType("FORM");

		when(userDetailsRepo.getUserInfo(anyString())).thenReturn(Arrays.asList(new UserResponse()));
		when(userDetailsRepo.getLookupValues(anyString())).thenReturn(Arrays.asList(new LookupDetails()));
		when(userFormRepo.getFormInfoList(anyString())).thenReturn(Arrays.asList(new UserFormInfoResp()));
		when(userFormRepo.assignInfoFormList(0L, "", null, 0, 0)).thenReturn(Arrays.asList(new AssignInfoForm()));

		UserFormInfoListResp response = userFormImpl.getUserFormInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getAssignInfoFormList());
		assertNotNull(response.getUserList());
	}

	@Test
	public void testGetUserFormInfo_WithoutId() throws SQLException {
		UserFormInfoReq req = new UserFormInfoReq();
		req.setId(0L);
		req.setUserType("ADMIN");
		req.setLookupTypes("LOOKUP");
		req.setFormInfoType("FORM");

		when(userDetailsRepo.getUserInfo(anyString())).thenReturn(Arrays.asList(new UserResponse()));
		when(userDetailsRepo.getLookupValues(anyString())).thenReturn(Arrays.asList(new LookupDetails()));
		when(userFormRepo.getFormInfoList(anyString())).thenReturn(Arrays.asList(new UserFormInfoResp()));

		UserFormInfoListResp response = userFormImpl.getUserFormInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNull(response.getAssignInfoFormList());
	}

	@Test
	    public void testGetUserFormInfo_SQLException() throws SQLException {
	        when(userDetailsRepo.getUserInfo(anyString()))
	                .thenThrow(new SQLException("DB Error"));

	        userFormImpl.getUserFormInfo(new UserFormInfoReq());
	    }

	@Test
	public void testUpdateUserFormDetails_Success() throws SQLException {
		UpdateUserFormDetailsReq req = new UpdateUserFormDetailsReq();

		when(userFormRepo.updateuserFormDetails(req)).thenReturn(Arrays.asList(1L));

		CommonResponseDTO response = userFormImpl.updateUserFormDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(Constant.getMessageMap().get(Constant.UUF_RUS), response.getMessage());
	}

	@Test
	public void testUpdateUserFormDetails_Failure() throws SQLException {
		UpdateUserFormDetailsReq req = new UpdateUserFormDetailsReq();

		when(userFormRepo.updateuserFormDetails(req)).thenReturn(Arrays.asList(0L));

		CommonResponseDTO response = userFormImpl.updateUserFormDetails(req);

		assertNotNull(response);
		assertEquals(Constant.getMessageMap().get(Constant.UUF_UNU), response.getMessage());
	}

	@Test
	public void testUpdateUserFormDetails_SQLException() throws SQLException {
	        when(userFormRepo.updateuserFormDetails(any()))
	                .thenThrow(new SQLException("DB Error"));

	        userFormImpl.updateUserFormDetails(new UpdateUserFormDetailsReq());
	}

	@Test
	public void testGetFormVsUser_Success() throws SQLException {
		String formType = "TEST";

		List<FormVsUserResp> mockList = Arrays.asList(new FormVsUserResp());

		when(userFormRepo.getFormVsUserList(formType)).thenReturn(mockList);
		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");
		when(utility.printJson(any())).thenReturn("json");

		GetFormVsUserResp response = userFormImpl.getFormVsUser(formType);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(Constant.getMessageMap().get(Constant.GFI_RFS), response.getMessage());
		assertEquals(1, response.getFormVsUserList().size());
	}

	@Test
	public void testGetFormVsUser_NoData() throws SQLException {
		String formType = "TEST";

		when(userFormRepo.getFormVsUserList(formType)).thenReturn(Collections.emptyList());
		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");
		when(utility.printJson(any())).thenReturn("json");

		GetFormVsUserResp response = userFormImpl.getFormVsUser(formType);

		assertNotNull(response);
		assertFalse(response.isSuccess());
		assertEquals(Constant.getMessageMap().get(Constant.GFI_RNS), response.getMessage());
		assertTrue(response.getFormVsUserList().isEmpty());
	}

	@Test
	public void testGetFormVsUser_SQLException() throws SQLException {
		String formType = "TEST";

		when(userFormRepo.getFormVsUserList(any())).thenThrow(new SQLException("DB Error"));

		userFormImpl.getFormVsUser(formType);
	}

}
