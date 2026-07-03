package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.supercsv.prefs.CsvPreference;
import org.supercsv.util.CsvContext;

class BTCsvReportQuoteTest {

    @Test
    void testQuotesRequired_withSpace() {
        BTCsvReportQuote quote = new BTCsvReportQuote();
        CsvContext context = new CsvContext(1, 1, 0); // dummy context
        CsvPreference preference = CsvPreference.STANDARD_PREFERENCE;

        assertTrue(quote.quotesRequired("Hello World", context, preference));
    }

    @Test
    void testQuotesRequired_withTab() {
        BTCsvReportQuote quote = new BTCsvReportQuote();
        CsvContext context = new CsvContext(1, 1, 0); // dummy context
        CsvPreference preference = CsvPreference.STANDARD_PREFERENCE;

        assertTrue(quote.quotesRequired("Hello\tWorld", context, preference));
    }

    @Test
    void testQuotesRequired_noSpaceOrTab() {
        BTCsvReportQuote quote = new BTCsvReportQuote();
        CsvContext context = new CsvContext(1, 1, 0); // dummy context
        CsvPreference preference = CsvPreference.STANDARD_PREFERENCE;

        assertFalse(quote.quotesRequired("HelloWorld", context, preference));
    }

    @Test
    void testQuotesRequired_null() {
        BTCsvReportQuote quote = new BTCsvReportQuote();
		CsvContext context = new CsvContext(1, 1, 0); // dummy context
        CsvPreference preference = CsvPreference.STANDARD_PREFERENCE;

        assertFalse(quote.quotesRequired(null, context, preference));
    }
}