/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.form.approval.routing.model.request.GetQuoteDetailsRequest;
import com.form.approval.routing.model.request.QuoteInfoReq;
import com.form.approval.routing.model.request.UpdateQuoteDetailsRequest;
import com.form.approval.routing.response.QuoteDetailResp;
import com.form.approval.routing.response.QuoteInfoResp;
import com.form.approval.routing.response.UpdateQuoteDetailsResp;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.service.IQuoteImpl;
import com.form.approval.routing.utilities.Constant;

@RestController
public class QuoteController {

	private IQuoteImpl iQuoteImpl;
	private IMessageService msgService;

	@Autowired
	QuoteController(IQuoteImpl iQuoteImpl, IMessageService msgService) {
		this.iQuoteImpl = iQuoteImpl;
		this.msgService = msgService;
	}

	@PostMapping(path = "/GetQuoteDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<QuoteDetailResp> getQuoteDetails(@RequestBody GetQuoteDetailsRequest getQuoteDetailsRequest) {
		try {
			msgService.getMessage(Constant.TRF_GTQD);

			QuoteDetailResp response = iQuoteImpl.getGetQuoteDetails(getQuoteDetailsRequest);

			return new ResponseEntity<QuoteDetailResp>(response, HttpStatus.OK);

		} finally {
			Constant.getMessageMap().clear();
		}

	}

	@PostMapping(path = "/GetQuoteInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<QuoteInfoResp> getQuoteInfo(@RequestBody QuoteInfoReq quoteInfoReq) {
		try {
			msgService.getMessage(Constant.TRF_GQI);

			QuoteInfoResp response = iQuoteImpl.getQuoteInfo(quoteInfoReq);

			return new ResponseEntity<QuoteInfoResp>(response, HttpStatus.OK);

		} finally {
			Constant.getMessageMap().clear();
		}

	}

	@PostMapping(path = "/UpdateQuoteDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<UpdateQuoteDetailsResp> updateQuoteDetails(
			@RequestBody UpdateQuoteDetailsRequest updateQuoteDetailsRequest) {
		try {
			msgService.getMessage(Constant.TRF_UQD);

			UpdateQuoteDetailsResp response = iQuoteImpl.updateQuoteDetails(updateQuoteDetailsRequest);

			return new ResponseEntity<UpdateQuoteDetailsResp>(response, HttpStatus.OK);

		} finally {
			Constant.getMessageMap().clear();
		}

	}

}
