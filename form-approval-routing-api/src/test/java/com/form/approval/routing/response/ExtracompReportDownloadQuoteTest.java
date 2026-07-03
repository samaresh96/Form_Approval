package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExtracompReportDownloadQuoteTest {

	@Test
	void testQuotesRequired_space() {

		ExtracompReportDownloadQuote obj = new ExtracompReportDownloadQuote();

		assertTrue(obj.quotesRequired("hello world", null, null));
	}

	@Test
	void testQuotesRequired_tab() {

		ExtracompReportDownloadQuote obj = new ExtracompReportDownloadQuote();

		assertTrue(obj.quotesRequired("hello\tworld", null, null));
	}

	@Test
	void testQuotesRequired_comma() {

		ExtracompReportDownloadQuote obj = new ExtracompReportDownloadQuote();

		assertTrue(obj.quotesRequired("hello,world", null, null));
	}

	@Test
	void testQuotesRequired_false() {

		ExtracompReportDownloadQuote obj = new ExtracompReportDownloadQuote();

		assertFalse(obj.quotesRequired("helloworld", null, null));
	}

	@Test
	void testQuotesRequired_null() {

		ExtracompReportDownloadQuote obj = new ExtracompReportDownloadQuote();

		assertFalse(obj.quotesRequired(null, null, null));
	}
}
