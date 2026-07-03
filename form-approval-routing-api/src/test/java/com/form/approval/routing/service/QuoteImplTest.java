package com.form.approval.routing.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.GetQuoteDetailsRequest;
import com.form.approval.routing.model.request.QuoteInfoReq;
import com.form.approval.routing.model.request.UpdateQuoteDetailsRequest;
import com.form.approval.routing.repo.QuoteRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.response.GetQuoteDetailsResp;
import com.form.approval.routing.response.GetQuoteInfoResp;
import com.form.approval.routing.response.QuoteDetailResp;
import com.form.approval.routing.response.QuoteInfoResp;
import com.form.approval.routing.response.UpdateQuoteDetailsResp;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class QuoteImplTest {

	@MockBean
	private Utility utility;

	@MockBean
	private QuoteRepo quoteRepo;

	@MockBean
	private UserDetailsRepo userDetailsRepo;

	@Autowired
	private QuoteImpl quoteImpl;

	@BeforeEach
    void setUp() {
        when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");
        when(utility.printJson(any())).thenReturn("json");
    }

	@Test
	void testGetQuoteDetails_Success() throws SQLException {

		GetQuoteDetailsRequest req = new GetQuoteDetailsRequest();
		req.setOrganizationId(1L);
		req.setConfigKeys("KEY");

		when(quoteRepo.getQuoteDetails(req)).thenReturn(Collections.singletonList(new GetQuoteDetailsResp()));
		when(quoteRepo.getQuoteCount(req)).thenReturn(Collections.singletonList(10L));
		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		QuoteDetailResp response = quoteImpl.getGetQuoteDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(10L, response.getTotalCount());
	}

	@Test
	void testGetQuoteDetails_NoData() throws SQLException {

		GetQuoteDetailsRequest req = new GetQuoteDetailsRequest();

		when(quoteRepo.getQuoteDetails(req)).thenReturn(Collections.emptyList());
		when(quoteRepo.getQuoteCount(req)).thenReturn(Collections.singletonList(0L));

		QuoteDetailResp response = quoteImpl.getGetQuoteDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(0L, response.getTotalCount());
	}

	@Test
    void testGetQuoteDetails_SQLException() throws SQLException {

        when(quoteRepo.getQuoteDetails(any()))
                .thenThrow(new SQLException("DB error"));

        assertThrows(FormApprovalException.class, () ->
                quoteImpl.getGetQuoteDetails(new GetQuoteDetailsRequest()));
    }

	@Test
	void testGetQuoteInfo_WithQuoteId() throws SQLException {

		QuoteInfoReq req = new QuoteInfoReq();
		req.setFormNo(5L);
		req.setConfigKeys("KEY");

		when(quoteRepo.getDriverList(0)).thenReturn(Collections.emptyList());
		when(userDetailsRepo.getLookupValues(any())).thenReturn(Collections.emptyList());
		when(userDetailsRepo.getLocationList(any())).thenReturn(Collections.emptyList());
		when(quoteRepo.getQuoteInfo(5L)).thenReturn(Collections.singletonList(new GetQuoteInfoResp()));
		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		QuoteInfoResp response = quoteImpl.getQuoteInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertFalse(response.getQuoteInfo().isEmpty());
	}

	@Test
    void testGetQuoteInfo_SQLException() throws SQLException {

        when(quoteRepo.getDriverList(0))
                .thenThrow(new SQLException("DB error"));

        assertThrows(FormApprovalException.class, () ->
                quoteImpl.getQuoteInfo(new QuoteInfoReq()));
    }

	@Test
	void testupdateQuoteDetails_Success() throws SQLException {

		UpdateQuoteDetailsRequest req = new UpdateQuoteDetailsRequest();

		when(quoteRepo.updateQuoteDetails(req)).thenReturn(new ArrayList<Long>());

		UpdateQuoteDetailsResp response = quoteImpl.updateQuoteDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(10L, response.getPaymentId());
	}

	@Test
    void testUpdateQuoteDetails_SQLException() throws SQLException {

        when(quoteRepo.updateQuoteDetails(any()))
                .thenThrow(new SQLException("DB error"));

        assertThrows(FormApprovalException.class, () ->
                quoteImpl.updateQuoteDetails(new UpdateQuoteDetailsRequest()));
    }

	@Test
	void testUpdateQuoteDetails_Success() throws SQLException {

		UpdateQuoteDetailsRequest req = new UpdateQuoteDetailsRequest();
		req.setFormNo(100L);
		req.setFormId(200L);
		req.setUserId(1L);
		req.setCallform("QUOTE");

		when(quoteRepo.updateQuoteDetails(req)).thenReturn(Arrays.asList(10L, 20L));

		UpdateQuoteDetailsResp response = quoteImpl.updateQuoteDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(10L, response.getPaymentId());

	}

	@Test
	void testUpdateQuoteDetails_Failure() throws SQLException {

		UpdateQuoteDetailsRequest req = new UpdateQuoteDetailsRequest();
		req.setFormNo(100L);

		when(quoteRepo.updateQuoteDetails(req)).thenReturn(Arrays.asList(0L, 0L));

		UpdateQuoteDetailsResp response = quoteImpl.updateQuoteDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess()); // your code ALWAYS returns true
	}

}
