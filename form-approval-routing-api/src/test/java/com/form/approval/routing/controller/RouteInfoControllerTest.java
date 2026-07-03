package com.form.approval.routing.controller;

import static org.mockito.Mockito.when;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.form.approval.routing.response.AllRouteDetailsResp;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.GetUserRouteDetailsResp;
import com.form.approval.routing.response.RouteAprvDetailResp;
import com.form.approval.routing.response.RouteInfoResp;
import com.form.approval.routing.response.UpdateUserRouteDetailsResp;
import com.form.approval.routing.service.MessageServiceImpl;
import com.form.approval.routing.service.RouteInfoServiceImpl;

@SpringBootTest
class RouteInfoControllerTest {

	@InjectMocks
	private RouteInfoController routeInfoController;
	@MockBean
	private RouteInfoServiceImpl iRouteInfoServiceImpl;
	@MockBean
	private MessageServiceImpl msgService;

	@BeforeEach
	void setUp() {
		routeInfoController = new RouteInfoController(iRouteInfoServiceImpl, msgService);
	}

	@Test
	void testGetApproverRouteDetails() throws IOException {
		when(iRouteInfoServiceImpl.getApproverRouteDetails(null)).thenReturn(new CommonResponseDTO());
		routeInfoController.getApproverRouteDetails(null);
	}

	@Test
	void testReplaceRouteApproverDetails() throws IOException {
		when(iRouteInfoServiceImpl.replaceRouteApproverDetailsData(null)).thenReturn(new CommonResponseDTO());
		routeInfoController.replaceRouteApproverDetails(null);
	}

	@Test
	void testGetUserRouteInfo() throws IOException {
		when(iRouteInfoServiceImpl.getUserRouteInfo(null)).thenReturn(new RouteInfoResp());
		routeInfoController.getUserRouteInfo(null);
	}

	@Test
	void testGetUserRouteDetails() throws IOException {
		when(iRouteInfoServiceImpl.getUserRouteDetails(null)).thenReturn(new GetUserRouteDetailsResp());
		routeInfoController.getUserRouteDetails(null);
	}

	@Test
	void testUpdateUserRouteDetails() throws IOException {
		when(iRouteInfoServiceImpl.updateUserRoute(null)).thenReturn(new UpdateUserRouteDetailsResp(false, null));
		routeInfoController.updateUserRouteDetails(null);
	}

	@Test
	void testgetFormVsUser() {
		when( iRouteInfoServiceImpl.getAllRouteDetailsList(null)).thenReturn(new AllRouteDetailsResp());
		routeInfoController.getAllRouteList(null);
	}
	
	@Test
	void testgetRouteAprvDetail() {
		when( iRouteInfoServiceImpl.getRouteAprvDetail(1L)).thenReturn(new RouteAprvDetailResp());
		routeInfoController.getRouteAprvDetail(1L);
	}

}
