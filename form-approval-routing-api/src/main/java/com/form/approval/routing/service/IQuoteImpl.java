/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.form.approval.routing.model.request.GetQuoteDetailsRequest;
import com.form.approval.routing.model.request.QuoteInfoReq;
import com.form.approval.routing.model.request.UpdateQuoteDetailsRequest;
import com.form.approval.routing.response.QuoteDetailResp;
import com.form.approval.routing.response.QuoteInfoResp;
import com.form.approval.routing.response.UpdateQuoteDetailsResp;

public interface IQuoteImpl {

	QuoteInfoResp getQuoteInfo(QuoteInfoReq quoteInfoReq);

	QuoteDetailResp getGetQuoteDetails(GetQuoteDetailsRequest getQuoteDetailsRequest);

	UpdateQuoteDetailsResp updateQuoteDetails(UpdateQuoteDetailsRequest updateQuoteDetailsRequest);

}
