package com.form.approval.routing.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import javax.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.form.approval.routing.model.request.ConnectivityFormRequestParams;
import com.form.approval.routing.model.request.ConnectivityStatusReq;
import com.form.approval.routing.model.request.CopyConnectivityFormReq;
import com.form.approval.routing.model.request.GetConnectivityFormReq;
import com.form.approval.routing.model.request.UpdateConnectivityFormReq;
import com.form.approval.routing.response.ConnectivityFormDetailsFinalResp;
import com.form.approval.routing.response.ConnectivityFormInfoResp;
import com.form.approval.routing.response.CopyConnectivityForm;
import com.form.approval.routing.response.UpdateConnectivityResp;
import com.form.approval.routing.service.IConnectivityFormServiceImpl;
import com.form.approval.routing.service.IMessageService;

@ExtendWith(MockitoExtension.class)
class ConnectivityFormControllerTest {

	@InjectMocks
	private ConnectivityFormController connectivityFormController;

	@Mock
	private IConnectivityFormServiceImpl connectivityFormServiceImpl;

	@Mock
	private IMessageService msgService;

	@Test
	void testGetConnectivityFormDetails() throws Exception {

		ConnectivityFormRequestParams request = new ConnectivityFormRequestParams();
		ConnectivityFormDetailsFinalResp responseObj = new ConnectivityFormDetailsFinalResp();

		when(connectivityFormServiceImpl.getConnectivityFormDetails(request)).thenReturn(responseObj);

		ResponseEntity<ConnectivityFormDetailsFinalResp> response = connectivityFormController
				.getConnectivityFormDetails(request);

		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(responseObj, response.getBody());
	}

	@Test
	void testGetConnectivityFormInfo() throws Exception {

		GetConnectivityFormReq request = new GetConnectivityFormReq();
		ConnectivityFormInfoResp responseObj = new ConnectivityFormInfoResp();

		when(connectivityFormServiceImpl.getConnectivityFormInfo(request)).thenReturn(responseObj);

		ResponseEntity<ConnectivityFormInfoResp> response = connectivityFormController.getConnectivityFormInfo(request);

		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(responseObj, response.getBody());
	}

	@Test
	void testUpdateConnectivityFormDetails() throws Exception {

		UpdateConnectivityFormReq request = new UpdateConnectivityFormReq();
		UpdateConnectivityResp responseObj = new UpdateConnectivityResp();

		when(connectivityFormServiceImpl.updateConnectivityFormFormDetails(request)).thenReturn(responseObj);

		ResponseEntity<UpdateConnectivityResp> response = connectivityFormController
				.updateConnectivityFormDetails(request);

		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(responseObj, response.getBody());
	}

	@Test
	void testUpdateConnectivityFormStatus() throws Exception {

		ConnectivityStatusReq request = new ConnectivityStatusReq();
		CopyConnectivityForm responseObj = new CopyConnectivityForm();

		when(connectivityFormServiceImpl.updateConnectivityFormStatus(request)).thenReturn(responseObj);

		ResponseEntity<CopyConnectivityForm> response = connectivityFormController
				.updateConnectivityFormStatus(request);

		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(responseObj, response.getBody());
	}

	@Test
	void testCopyConnectivityForm() throws Exception {

		CopyConnectivityFormReq request = new CopyConnectivityFormReq();
		CopyConnectivityForm responseObj = new CopyConnectivityForm();

		when(connectivityFormServiceImpl.copyConnectivityForm(request)).thenReturn(responseObj);

		ResponseEntity<CopyConnectivityForm> response = connectivityFormController.copyConnectivityForm(request);

		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals(responseObj, response.getBody());
	}

	@Test
	void testPrintPageSuccess() {

		ConnectivityFormRequestParams request = new ConnectivityFormRequestParams();

		javax.servlet.http.HttpServletResponse response = new org.springframework.mock.web.MockHttpServletResponse();

		when(connectivityFormServiceImpl.printPageConectivity(org.mockito.ArgumentMatchers.eq(request),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class), org.mockito.ArgumentMatchers.anyString()))
				.thenAnswer(invocation -> {

					StringBuilder mainHtml = invocation.getArgument(3);
					mainHtml.append("HTML_CONTENT");

					return true;
				});

		ResponseEntity<String> result = connectivityFormController.printPage(request, response);

		assertEquals(HttpStatus.OK, result.getStatusCode());
		assertEquals("HTML_CONTENT", result.getBody());
	}

	@Test
	void testPrintPageFailure() throws Exception {

		ConnectivityFormRequestParams request = new ConnectivityFormRequestParams();

		org.springframework.mock.web.MockHttpServletResponse response = new org.springframework.mock.web.MockHttpServletResponse();

		when(connectivityFormServiceImpl.printPageConectivity(org.mockito.ArgumentMatchers.eq(request),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class), org.mockito.ArgumentMatchers.anyString()))
				.thenReturn(false);

		ResponseEntity<String> result = connectivityFormController.printPage(request, response);

		assertEquals(null, result);

		assertEquals("application/octet-stream", response.getContentType());

		assertEquals("inline; filename=\"Document_Not_Found.pdf\"", response.getHeader("Content-Disposition"));
	}

	@Test
	void testPrintPageException() {

		ConnectivityFormRequestParams request = new ConnectivityFormRequestParams();

		javax.servlet.http.HttpServletResponse response = new org.springframework.mock.web.MockHttpServletResponse();

		when(connectivityFormServiceImpl.printPageConectivity(org.mockito.ArgumentMatchers.eq(request),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class), org.mockito.ArgumentMatchers.anyString()))
				.thenThrow(new RuntimeException("Test Exception"));

		ResponseEntity<String> result = connectivityFormController.printPage(request, response);

		assertEquals(null, result);
	}

	@Test
	void testPrintPageOuterCatch() throws Exception {

		ConnectivityFormRequestParams request = new ConnectivityFormRequestParams();

		HttpServletResponse response = org.mockito.Mockito.mock(HttpServletResponse.class);

		javax.servlet.ServletOutputStream outputStream = org.mockito.Mockito
				.mock(javax.servlet.ServletOutputStream.class);

		when(connectivityFormServiceImpl.printPageConectivity(org.mockito.ArgumentMatchers.any(),
				org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.any(),
				org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.anyString())).thenReturn(false);

		when(response.getOutputStream()).thenThrow(new RuntimeException("OutputStream Exception"));

		ResponseEntity<String> result = connectivityFormController.printPage(request, response);

		assertEquals(null, result);
	}

	@Test
	void testPrintPageInnerCatch() throws Exception {

		ConnectivityFormRequestParams request = new ConnectivityFormRequestParams();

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

		when(connectivityFormServiceImpl.printPageConectivity(org.mockito.ArgumentMatchers.any(),
				org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.any(),
				org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.anyString())).thenReturn(false);

		when(response.getOutputStream()).thenReturn(outputStream);

		ResponseEntity<String> result = connectivityFormController.printPage(request, response);

		assertEquals(null, result);
	}
}