package com.form.approval.routing.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.sql.SQLException;
import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.LogInReq;
import com.form.approval.routing.repo.LoginRepo;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.LoginResp;
import com.form.approval.routing.response.MenuResp;
import com.form.approval.routing.utilities.Utility;

@ExtendWith(MockitoExtension.class)
class LoginImplTest {

	@InjectMocks
	private LoginImpl loginService;

	@Mock
	private LoginRepo loginRepo;

	@Mock
	private Utility utility;

	private LogInReq request;

	@BeforeEach
	void setup() {
		request = new LogInReq();
		request.setConfigKeys("CFG");
		when(utility.printJson(any())).thenReturn("json");
		when(utility.responseDate(any())).thenReturn("NOW");
		when(utility.getConfigList(any())).thenReturn(new HashMap<String, String>());
	}

	/*
	 * ===================================================== SUCCESS LOGIN
	 * =====================================================
	 */
	@Test
	void testCheckLogin_success() throws Exception {

		LoginResp loginResp = new LoginResp();
		loginResp.setValid(true);
		loginResp.setLoggedInUserId(12);
		loginResp.setLoggedInUserType("ADMIN");

		List<LoginResp> dbList = Arrays.asList(loginResp);

		when(loginRepo.checkLoginData(any())).thenReturn(dbList);
		when(loginRepo.menuListByUserType(anyString(), anyInt(),anyString())).thenReturn(Arrays.asList(new MenuResp()));

		CommonResponseDTO resp = loginService.checkLogin(request);

		assertTrue(resp.isSuccess());
		assertNotNull(resp.getMenuList());

		verify(loginRepo).menuListByUserType("ADMIN", 11,anyString());
	}

	/*
	 * ===================================================== WRONG USERNAME
	 * (statusCode = 1) =====================================================
	 */
	@Test
	void testCheckLogin_wrongUsername() throws Exception {

		LoginResp loginResp = new LoginResp();
		loginResp.setValid(false);
		loginResp.setStatusCode(1);

		when(loginRepo.checkLoginData(any())).thenReturn(Arrays.asList(loginResp));

		CommonResponseDTO resp = loginService.checkLogin(request);

		assertFalse(resp.isSuccess());
		assertNull(resp.getMenuList());
	}

	/*
	 * ===================================================== WRONG PASSWORD
	 * (statusCode = 2) =====================================================
	 */
	@Test
	void testCheckLogin_wrongPassword() throws Exception {

		LoginResp loginResp = new LoginResp();
		loginResp.setValid(false);
		loginResp.setStatusCode(2);

		when(loginRepo.checkLoginData(any())).thenReturn(Arrays.asList(loginResp));

		CommonResponseDTO resp = loginService.checkLogin(request);

		assertFalse(resp.isSuccess());
	}

	/*
	 * ===================================================== USER NOT FOUND (empty
	 * list) =====================================================
	 */
	@Test
    void testCheckLogin_userNotFound() throws Exception {

        when(loginRepo.checkLoginData(any()))
                .thenReturn(Collections.emptyList());

        CommonResponseDTO resp = loginService.checkLogin(request);

        assertFalse(resp.isSuccess());
    }

	/*
	 * ===================================================== CONFIG KEYS BLANK
	 * BRANCH =====================================================
	 */
	@Test
	void testCheckLogin_configKeysBlank() throws Exception {

		request.setConfigKeys("");

		LoginResp loginResp = new LoginResp();
		loginResp.setValid(false);
		loginResp.setStatusCode(1);

		when(loginRepo.checkLoginData(any())).thenReturn(Arrays.asList(loginResp));

		CommonResponseDTO resp = loginService.checkLogin(request);

		assertNotNull(resp);
		verify(utility, never()).getConfigList(anyString());
	}

	/*
	 * ===================================================== SQLException branch
	 * =====================================================
	 */
	@Test
    void testCheckLogin_sqlException() throws Exception {

        when(loginRepo.checkLoginData(any()))
                .thenThrow(new SQLException("DB Error"));

        assertThrows(FormApprovalException.class,
                () -> loginService.checkLogin(request));
    }
}