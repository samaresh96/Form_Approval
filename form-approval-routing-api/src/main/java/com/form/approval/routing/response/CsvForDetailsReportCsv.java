/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import org.apache.commons.lang3.StringUtils;
import org.supercsv.prefs.CsvPreference;
import org.supercsv.quote.QuoteMode;
import org.supercsv.util.CsvContext;

public class CsvForDetailsReportCsv implements QuoteMode {
	@Override
	public boolean quotesRequired(String csvColumn, CsvContext context, CsvPreference preference) {
		if (context.getLineNumber() == 1) {
			return false;
		}
		return (csvColumn != null && StringUtils.contains(csvColumn, " ")) || StringUtils.contains(csvColumn, "\t")
				|| StringUtils.contains(csvColumn, ",");
	}
}
