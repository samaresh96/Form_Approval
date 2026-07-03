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
import com.form.approval.routing.model.request.GetBudgetTransferFormReq;
import com.form.approval.routing.response.BudgetTransferDetailResp;
import com.form.approval.routing.response.BudgetTransferInfoResp;
import com.form.approval.routing.response.CopyBudgetTransferForm;
import com.form.approval.routing.response.UpdateBudgetTransferResp;
import com.form.approval.routing.service.BudgetTransferFormServcImpl;
import com.form.approval.routing.service.MessageServiceImpl;

@SpringBootTest
class BudgetTransferControllerTest {
	@InjectMocks
	private BudgetTransferController budgetTransferController;
	@MockBean
	private BudgetTransferFormServcImpl iBudgetTransferFormServcImpl;
	@MockBean
	private MessageServiceImpl msgService;

	@BeforeEach
	void setUp() {
		budgetTransferController = new BudgetTransferController(iBudgetTransferFormServcImpl, msgService);
	}

	@Test
	void testGetBudgetTransferFormDetails() {
		when(iBudgetTransferFormServcImpl.getBudgetTransferFormDetails(null)).thenReturn(new BudgetTransferDetailResp());
		budgetTransferController.getBudgetTransferFormDetails(null);
	}

	@Test
	void testGetBudgetTransferFormInfo() {
		when(iBudgetTransferFormServcImpl.getBudgetTransferFormInfo(null)).thenReturn(new BudgetTransferInfoResp());
		budgetTransferController.getBudgetTransferFormInfo(null);
	}

	@Test
	void testUpdateBudgetTransferFormDetails() throws JsonProcessingException {
		when(iBudgetTransferFormServcImpl.updateBudgetTransferFormDetails(null)).thenReturn(new UpdateBudgetTransferResp());
		budgetTransferController.updateBudgetTransferFormDetails(null);
	}

	@Test
	void testCopyBudgetTransferForm() throws JsonProcessingException {
		when(iBudgetTransferFormServcImpl.copyBudgetTransferForm(null)).thenReturn(new CopyBudgetTransferForm());
		budgetTransferController.copyBudgetTransferForm(null);
	}

	@Test
	void testUpdateBudgetTransferFormStatus() throws JsonProcessingException {
		when(iBudgetTransferFormServcImpl.updateBudgetTransferFormStatus(null)).thenReturn(new CopyBudgetTransferForm());
		budgetTransferController.updateBudgetTransferFormStatus(null);
	}

	@Test
	void testPrintPageSuccess() {

		GetBudgetTransferFormReq request = new GetBudgetTransferFormReq();

		javax.servlet.http.HttpServletResponse response = new org.springframework.mock.web.MockHttpServletResponse();

		when(iBudgetTransferFormServcImpl.printBudgetTransfer(org.mockito.ArgumentMatchers.eq(request),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class), org.mockito.ArgumentMatchers.anyString()))
				.thenAnswer(invocation -> {

					StringBuilder mainHtml = invocation.getArgument(3);
					mainHtml.append("HTML_CONTENT");

					return true;
				});

		ResponseEntity<String> result = budgetTransferController.printPage(request, response);

		assertEquals(HttpStatus.OK, result.getStatusCode());
		assertEquals("HTML_CONTENT", result.getBody());
	}

	@Test
	void testPrintPageFailure() throws Exception {

		GetBudgetTransferFormReq request = new GetBudgetTransferFormReq();

		org.springframework.mock.web.MockHttpServletResponse response = new org.springframework.mock.web.MockHttpServletResponse();

		when(iBudgetTransferFormServcImpl.printBudgetTransfer(org.mockito.ArgumentMatchers.eq(request),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class), org.mockito.ArgumentMatchers.anyString()))
				.thenReturn(false);

		ResponseEntity<String> result = budgetTransferController.printPage(request, response);

		assertEquals(null, result);

		assertEquals("application/octet-stream", response.getContentType());

		assertEquals("inline; filename=\"Document_Not_Found.pdf\"", response.getHeader("Content-Disposition"));
	}

	@Test
	void testPrintPageException() {

		GetBudgetTransferFormReq request = new GetBudgetTransferFormReq();

		javax.servlet.http.HttpServletResponse response = new org.springframework.mock.web.MockHttpServletResponse();

		when(iBudgetTransferFormServcImpl.printBudgetTransfer(org.mockito.ArgumentMatchers.eq(request),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class),
				org.mockito.ArgumentMatchers.any(StringBuilder.class), org.mockito.ArgumentMatchers.anyString()))
				.thenThrow(new RuntimeException("Test Exception"));

		ResponseEntity<String> result = budgetTransferController.printPage(request, response);

		assertEquals(null, result);
	}

	@Test
	void testPrintPageOuterCatch() throws Exception {

		GetBudgetTransferFormReq request = new GetBudgetTransferFormReq();

		HttpServletResponse response = org.mockito.Mockito.mock(HttpServletResponse.class);

		javax.servlet.ServletOutputStream outputStream = org.mockito.Mockito
				.mock(javax.servlet.ServletOutputStream.class);

		when(iBudgetTransferFormServcImpl.printBudgetTransfer(org.mockito.ArgumentMatchers.any(),
				org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.any(),
				org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.anyString())).thenReturn(false);

		when(response.getOutputStream()).thenThrow(new RuntimeException("OutputStream Exception"));

		ResponseEntity<String> result = budgetTransferController.printPage(request, response);

		assertEquals(null, result);
	}

	@Test
	void testPrintPageInnerCatch() throws Exception {

		GetBudgetTransferFormReq request = new GetBudgetTransferFormReq();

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

		when(iBudgetTransferFormServcImpl.printBudgetTransfer(org.mockito.ArgumentMatchers.any(),
				org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.any(),
				org.mockito.ArgumentMatchers.any(), org.mockito.ArgumentMatchers.anyString())).thenReturn(false);

		when(response.getOutputStream()).thenReturn(outputStream);

		ResponseEntity<String> result = budgetTransferController.printPage(request, response);

		assertEquals(null, result);
	}

}
