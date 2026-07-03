package com.form.approval.routing.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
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

import com.form.approval.routing.model.request.GetAllRouteReq;
import com.form.approval.routing.model.request.GetRouteInfoReq;
import com.form.approval.routing.model.request.GetUserRouteInfoReq;
import com.form.approval.routing.model.request.ReplaceRouteApprvrDetailsReq;
import com.form.approval.routing.model.request.UpdateUserRouteReq;
import com.form.approval.routing.repo.RouteInfoRepo;
import com.form.approval.routing.response.AllRouteDetailsResp;
import com.form.approval.routing.response.AllRouteListResp;
import com.form.approval.routing.response.ApprvRouteListResp;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.GetRouteInfoResp;
import com.form.approval.routing.response.GetUserRouteDetailsResp;
import com.form.approval.routing.response.GetUserRouteResp;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.RouteAprvDetailResp;
import com.form.approval.routing.response.RouteAprvResp;
import com.form.approval.routing.response.RouteInfoResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.response.UserRouteDetailListResp;
import com.form.approval.routing.response.UserRouteListResp;
import com.form.approval.routing.response.UserRouteResponse;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class RouteInfoServiceImplTest {
	@Mock
	private Utility utility;

	@Mock
	private RouteInfoRepo routeInfoRepo;

	@InjectMocks
	private RouteInfoServiceImpl routeInfoService;

	@Before
    public void setUp() {
        when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");
        when(utility.printJson(any())).thenReturn("json");
    }

	@Test
	public void testGetApproverRouteDetails_Success() throws SQLException {
		GetRouteInfoReq req = new GetRouteInfoReq();
		req.setUserId("1L");
		req.setConfigKeys("KEY");

		when(routeInfoRepo.getApproverRouteDetails(req)).thenReturn(Arrays.asList(new GetRouteInfoResp()));
		when(routeInfoRepo.getRouteInfoCount("1L", null)).thenReturn(Arrays.asList(10L));
		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		CommonResponseDTO response = routeInfoService.getApproverRouteDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(10L, response.getCount());
		assertFalse(response.getRecords().isEmpty());
	}

	@Test
	public void testGetApproverRouteDetails_NoData() throws SQLException {
		GetRouteInfoReq req = new GetRouteInfoReq();
		req.setUserId("1L");

		when(routeInfoRepo.getApproverRouteDetails(req)).thenReturn(Collections.emptyList());
		when(routeInfoRepo.getRouteInfoCount("1L", null)).thenReturn(Arrays.asList(0L));

		CommonResponseDTO response = routeInfoService.getApproverRouteDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(0L, response.getCount());
		assertTrue(response.getRecords().isEmpty());
	}

	@Test
    public void testGetApproverRouteDetails_SQLException() throws SQLException {
        when(routeInfoRepo.getApproverRouteDetails(any()))
                .thenThrow(new SQLException());

        routeInfoService.getApproverRouteDetails(new GetRouteInfoReq());
    }

	@Test
	public void testReplaceRouteApproverDetails_Success() throws SQLException {
		ReplaceRouteApprvrDetailsReq req = new ReplaceRouteApprvrDetailsReq();

		when(routeInfoRepo.replaceRouteApproverDetails(req)).thenReturn(Arrays.asList(1L));

		CommonResponseDTO response = routeInfoService.replaceRouteApproverDetailsData(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(Constant.getMessageMap().get(Constant.RRAD_RUS), response.getMessage());
	}

	@Test
	public void testReplaceRouteApproverDetails_Failure() throws SQLException {
		ReplaceRouteApprvrDetailsReq req = new ReplaceRouteApprvrDetailsReq();

		when(routeInfoRepo.replaceRouteApproverDetails(req)).thenReturn(Arrays.asList(0L));

		CommonResponseDTO response = routeInfoService.replaceRouteApproverDetailsData(req);

		assertNotNull(response);
		assertEquals(Constant.getMessageMap().get(Constant.RRAD_UUF), response.getMessage());
	}

	@Test
    public void testReplaceRouteApproverDetails_SQLException() throws SQLException {
        when(routeInfoRepo.replaceRouteApproverDetails(any()))
                .thenThrow(new SQLException());

        routeInfoService.replaceRouteApproverDetailsData(
                new ReplaceRouteApprvrDetailsReq());
    }

	@Test
	public void testGetUserRouteInfo_Success() throws SQLException {
		GetUserRouteInfoReq req = new GetUserRouteInfoReq();
		req.setUserType("ADMIN");
		req.setLookupType("LOOKUP");
		req.setUserId(1L);
		req.setRouteId(1L);
		req.setConfigKeys("KEY");

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));
		when(routeInfoRepo.getUserInfo(anyString())).thenReturn(Arrays.asList(new UserResponse()));
		when(routeInfoRepo.getUserRouteInfo("NEW", "NEW")).thenReturn(Arrays.asList(new UserRouteResponse()));
		when(routeInfoRepo.getLookupValues(anyString())).thenReturn(Arrays.asList(new LookupDetails()));
		when(routeInfoRepo.getUserRouteList(anyLong(), false)).thenReturn(Arrays.asList(new UserRouteListResp()));
		when(routeInfoRepo.getUserRouteDetailList(anyLong())).thenReturn(Arrays.asList(new UserRouteDetailListResp()));
		when(routeInfoRepo.getApprvRouteList()).thenReturn(Arrays.asList(new ApprvRouteListResp()));

		RouteInfoResp response = routeInfoService.getUserRouteInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getUserList());
	}

	@Test
    public void testGetUserRouteInfo_SQLException() throws SQLException {
        when(routeInfoRepo.getUserInfo(anyString()))
                .thenThrow(new SQLException());

        routeInfoService.getUserRouteInfo(new GetUserRouteInfoReq());
    }

	@Test
	public void testGetUserRouteDetails_Success() throws SQLException {
		GetRouteInfoReq req = new GetRouteInfoReq();
		req.setUserId("1L");
		req.setConfigKeys("KEY");

		when(routeInfoRepo.getUserRouteDetails(req)).thenReturn(Arrays.asList(new GetUserRouteResp()));
		when(routeInfoRepo.getUserRouteCount("1L", null)).thenReturn(Arrays.asList(3L));
		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		GetUserRouteDetailsResp response = routeInfoService.getUserRouteDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(3L, response.getCount());
	}

	@Test
	public void testGetUserRouteDetails_NoData() throws SQLException {
		GetRouteInfoReq req = new GetRouteInfoReq();
		req.setUserId("1L");

		when(routeInfoRepo.getUserRouteDetails(req)).thenReturn(Collections.emptyList());
		when(routeInfoRepo.getUserRouteCount("1L", null)).thenReturn(Arrays.asList(0L));

		GetUserRouteDetailsResp response = routeInfoService.getUserRouteDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(0L, response.getCount());
	}

	@Test
    public void testGetUserRouteDetails_SQLException() throws SQLException {
        when(routeInfoRepo.getUserRouteDetails(any()))
                .thenThrow(new SQLException());

        routeInfoService.getUserRouteDetails(new GetRouteInfoReq());
    }

	@Test
	public void testUpdateUserRouteDetails_success_withRoutes() throws Exception {

		List<Long> routeIds = Arrays.asList(1L, 2L);

		UpdateUserRouteReq updateUserRouteReq = new UpdateUserRouteReq();

		when(routeInfoRepo.updateRoute(updateUserRouteReq)).thenReturn(routeIds);

		when(routeInfoRepo.updateUserRoute(updateUserRouteReq)).thenReturn(Arrays.asList(10L));

		boolean response = routeInfoService.updateUserRouteDetails(updateUserRouteReq);

		assertNotNull(response);
//		assertTrue(response.isSuccess());

		verify(routeInfoRepo, times(1)).updateRoute(updateUserRouteReq);

		verify(routeInfoRepo, times(2)).updateUserRoute(updateUserRouteReq);

		verify(updateUserRouteReq, times(2)).setRouteId(anyLong());
	}

	@Test
	public void testUpdateUserRouteDetails_success_withEmptyList() throws Exception {

		UpdateUserRouteReq updateUserRouteReq = new UpdateUserRouteReq();

		when(routeInfoRepo.updateRoute(updateUserRouteReq)).thenReturn(Collections.emptyList());

		boolean response = routeInfoService.updateUserRouteDetails(updateUserRouteReq);

		assertNotNull(response);

		verify(routeInfoRepo, times(1)).updateRoute(updateUserRouteReq);

		verify(routeInfoRepo, never()).updateUserRoute(any());

		verify(updateUserRouteReq, never()).setRouteId(anyLong());
	}

	@Test
	public void testUpdateUserRouteDetails_exception() throws Exception {
		UpdateUserRouteReq updateUserRouteReq = new UpdateUserRouteReq();

		when(routeInfoRepo.updateRoute(updateUserRouteReq)).thenThrow(new SQLException("DB Error"));

		routeInfoService.updateUserRouteDetails(updateUserRouteReq);
	}

	@Test
	public void testGetAllRouteDetailsList_NoData() throws SQLException {
		GetAllRouteReq req = new GetAllRouteReq();
		req.setRouteType("TEST");

		when(routeInfoRepo.getAllRouteList(req)).thenReturn(Collections.emptyList());
		when(routeInfoRepo.getAllRouteListCount(req)).thenReturn(Arrays.asList(0L));

		AllRouteDetailsResp response = routeInfoService.getAllRouteDetailsList(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(0L, response.getTotalCount());
		assertTrue(response.getAllRouteList().isEmpty());
	}

	@Test
	public void testGetAllRouteDetailsList_WithData() throws SQLException {
		GetAllRouteReq req = new GetAllRouteReq();
		req.setRouteType("TEST");

		AllRouteListResp mockResp = new AllRouteListResp();
		List<AllRouteListResp> mockList = Arrays.asList(mockResp);

		when(routeInfoRepo.getAllRouteList(req)).thenReturn(mockList);
		when(routeInfoRepo.getAllRouteListCount(req)).thenReturn(Arrays.asList(1L));

		AllRouteDetailsResp response = routeInfoService.getAllRouteDetailsList(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(1L, response.getTotalCount());
		assertEquals(1, response.getAllRouteList().size());
	}

	@Test
	public void testGetAllRouteDetailsList_Exception() throws SQLException {
		GetAllRouteReq req = new GetAllRouteReq();
		req.setRouteType("TEST");

		when(routeInfoRepo.getAllRouteList(req)).thenThrow(new SQLException("DB error"));

		routeInfoService.getAllRouteDetailsList(req);
	}

	@Test
	public void testGetRouteAprvDetail_Success() throws SQLException {
		

		when(routeInfoRepo.getRouteAprvDetailList(1L)).thenReturn(Arrays.asList(new RouteAprvResp()));

		RouteAprvDetailResp response = routeInfoService.getRouteAprvDetail(1L);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getRouteAprvList());
	}

	@Test
    public void testGetRouteAprvDetail_SQLException() throws SQLException {
        when(routeInfoRepo.getRouteAprvDetailList(1L))
                .thenThrow(new SQLException("DB error"));

        routeInfoService.getRouteAprvDetail(1L);
    }

}
