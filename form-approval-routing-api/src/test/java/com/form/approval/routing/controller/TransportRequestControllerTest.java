package com.form.approval.routing.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import javax.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.model.request.GetTransportRequest;
import com.form.approval.routing.response.CopyTransportFormResp;
import com.form.approval.routing.response.DashboardDetailsResp;
import com.form.approval.routing.response.DriverDetailsResp;
import com.form.approval.routing.response.DriverInfoResp;
import com.form.approval.routing.response.LoginResponse;
import com.form.approval.routing.response.TransportDetailResp;
import com.form.approval.routing.response.TransportRequestResp;
import com.form.approval.routing.response.UpAssignResp;
import com.form.approval.routing.response.UpdateDriverDetailsResp;
import com.form.approval.routing.response.UpdateTransportationRequestResp;
import com.form.approval.routing.service.ITransportRequestImpl;
import com.form.approval.routing.service.MessageServiceImpl;

@SpringBootTest
class TransportRequestControllerTest {

	@InjectMocks
	private TransportRequestController transportRequestController;
	@MockBean
	private ITransportRequestImpl iTransportRequestImpl;
	@MockBean
	private MessageServiceImpl msgService;

	@BeforeEach
	void setUp() {
		transportRequestController = new TransportRequestController(iTransportRequestImpl, msgService);
	}

	@Test
	void testGetTransportFormInfo() {
		when(iTransportRequestImpl.getTransportInfoRequest(null)).thenReturn(new TransportRequestResp());
		transportRequestController.getTransportFormInfo(null);
	}

	@Test
	void testgetTransportrFormDetails() {
		when(iTransportRequestImpl.getGetTransportFormDetails(null)).thenReturn(new TransportDetailResp());
		transportRequestController.getTransportFormDetails(null);
	}

	@Test
	void testupdateTransportFormDetails() throws JsonProcessingException {
		when(iTransportRequestImpl.updateTransportFormDetails(null)).thenReturn(new UpdateTransportationRequestResp());
		transportRequestController.updateTransportFormDetails(null);
	}

	@Test
	void testgetDriverInfo() throws JsonProcessingException {
		when(iTransportRequestImpl.getDriverInfo(null)).thenReturn(new DriverInfoResp());
		transportRequestController.getDriverInfo(null);
	}

	@Test
	void testgetDriverDetails() throws JsonProcessingException {
		when(iTransportRequestImpl.getDriverDetails(null)).thenReturn(new DriverDetailsResp());
		transportRequestController.getDriverDetails(null);
	}

	@Test
	void testupdateDriverDetailsResp() throws JsonProcessingException {
		when(iTransportRequestImpl.updateDriverDetails(null)).thenReturn(new UpdateDriverDetailsResp());
		transportRequestController.updateDriverDetailsResp(null);
	}

	@Test
	void testcopyTransportForm() throws JsonProcessingException {
		when(iTransportRequestImpl.copyTransportForm(null)).thenReturn(new CopyTransportFormResp());
		transportRequestController.copyTransportForm(null);
	}

	@Test
	void testupdateTransportFormStatus() throws JsonProcessingException {
		when(iTransportRequestImpl.updateTransportFormStatus(null)).thenReturn(new CopyTransportFormResp());
		transportRequestController.updateTransportFormStatus(null);
	}

	@Test
	void testgetDashboardDetails() throws JsonProcessingException {
		when(iTransportRequestImpl.getDashboardDetails(null)).thenReturn(new DashboardDetailsResp());
		transportRequestController.getDashboardDetails(null);
	}

	@Test
	void testuserlogin() throws JsonProcessingException {
		when(iTransportRequestImpl.logInService(null)).thenReturn(new LoginResponse());
		transportRequestController.userlogin(null);
	}

	@Test
	void testGetUpcomingAssignments() throws JsonProcessingException {
		when(iTransportRequestImpl.getUpcomingAssignments(null)).thenReturn(new UpAssignResp());
		transportRequestController.getUpcomingAssignments(null);
	}

	@Test
	void testPrintPageSuccess() {

		GetTransportRequest request = new GetTransportRequest();

		javax.servlet.http.HttpServletResponse response = new org.springframework.mock.web.MockHttpServletResponse();

		when(iTransportRequestImpl.printPageTransport(org.mockito.ArgumentMatchers.eq(request),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class), org.mockito.ArgumentMatchers.anyString()))
				.thenAnswer(invocation -> {

					StringBuilder mainHtml = invocation.getArgument(3);
					mainHtml.append("HTML_CONTENT");

					return true;
				});

		ResponseEntity<String> result = transportRequestController.printPage(request, response);

		assertEquals(HttpStatus.OK, result.getStatusCode());
		assertEquals("HTML_CONTENT", result.getBody());
	}

	@Test
	void testPrintPageFailure() throws Exception {

		GetTransportRequest request = new GetTransportRequest();

		org.springframework.mock.web.MockHttpServletResponse response = new org.springframework.mock.web.MockHttpServletResponse();

		when(iTransportRequestImpl.printPageTransport(org.mockito.ArgumentMatchers.eq(request),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class), org.mockito.ArgumentMatchers.anyString()))
				.thenReturn(false);

		ResponseEntity<String> result = transportRequestController.printPage(request, response);

		assertEquals(null, result);

		assertEquals("application/octet-stream", response.getContentType());

		assertEquals("inline; filename=\"Document_Not_Found.pdf\"", response.getHeader("Content-Disposition"));
	}

	@Test
	void testPrintPageException() {

		GetTransportRequest request = new GetTransportRequest();

		javax.servlet.http.HttpServletResponse response = new org.springframework.mock.web.MockHttpServletResponse();

		when(iTransportRequestImpl.printPageTransport(org.mockito.ArgumentMatchers.eq(request),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class), org.mockito.ArgumentMatchers.anyString()))
				.thenThrow(new RuntimeException("Test Exception"));

		ResponseEntity<String> result = transportRequestController.printPage(request, response);

		assertEquals(null, result);
	}

	@Test
	void testPrintPageOuterCatch() throws Exception {

		GetTransportRequest request = new GetTransportRequest();

		HttpServletResponse response = org.mockito.Mockito.mock(HttpServletResponse.class);

		javax.servlet.ServletOutputStream outputStream = org.mockito.Mockito
				.mock(javax.servlet.ServletOutputStream.class);

		when(iTransportRequestImpl.printPageTransport(org.mockito.ArgumentMatchers.any(),
				org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.any(),
				org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.anyString())).thenReturn(false);

		when(response.getOutputStream()).thenThrow(new RuntimeException("OutputStream Exception"));

		ResponseEntity<String> result = transportRequestController.printPage(request, response);

		assertEquals(null, result);
	}

	@Test
	void testPrintPageInnerCatch() throws Exception {

		GetTransportRequest request = new GetTransportRequest();

		HttpServletResponse response = org.mockito.Mockito.mock(HttpServletResponse.class);

		javax.servlet.ServletOutputStream outputStream = new javax.servlet.ServletOutputStream() {

			@Override
			public void write(int b) {
			}

			@Override
			public void close() throws java.io.IOException {
				throw new java.io.IOException("Close Exception");
			}

			@Override
			public boolean isReady() {
				return false;
			}

			@Override
			public void setWriteListener(javax.servlet.WriteListener writeListener) {
			}
		};

		when(iTransportRequestImpl.printPageTransport(org.mockito.ArgumentMatchers.any(),
				org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.any(),
				org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.anyString())).thenReturn(false);

		when(response.getOutputStream()).thenReturn(outputStream);

		ResponseEntity<String> result = transportRequestController.printPage(request, response);

		assertEquals(null, result);
	}

}
