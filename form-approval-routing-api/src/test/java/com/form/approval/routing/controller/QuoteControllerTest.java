package com.form.approval.routing.controller;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.response.QuoteDetailResp;
import com.form.approval.routing.response.QuoteInfoResp;
import com.form.approval.routing.response.UpdateQuoteDetailsResp;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.service.QuoteImpl;

@SpringBootTest
class QuoteControllerTest {

	@InjectMocks
	private QuoteController quoteController;

	@Mock
	private QuoteImpl iQuoteImpl;
	@Mock
	private IMessageService msgService;

	@BeforeEach
	void setUp() {
		quoteController = new QuoteController(iQuoteImpl, msgService);
	}

	@Test
	void testgetQuoteDetails() {
		quoteController = new QuoteController(iQuoteImpl, msgService);
		when(iQuoteImpl.getGetQuoteDetails(null)).thenReturn(new QuoteDetailResp());
		quoteController.getQuoteDetails(null);
	}

	@Test
	void testgetQuoteInfo() {
		when(iQuoteImpl.getQuoteInfo(null)).thenReturn(new QuoteInfoResp());
		quoteController.getQuoteInfo(null);
	}

	@Test
	void testUpdateQuoteDetails() {
		quoteController = new QuoteController(iQuoteImpl, msgService);
		when(iQuoteImpl.updateQuoteDetails(null)).thenReturn(new UpdateQuoteDetailsResp());
		quoteController.updateQuoteDetails(null);
	}

}
