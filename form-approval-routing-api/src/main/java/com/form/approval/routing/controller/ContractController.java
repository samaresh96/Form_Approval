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

import com.form.approval.routing.model.request.GetCancelContractReq;
import com.form.approval.routing.model.request.GetContractDetailsRequest;
import com.form.approval.routing.response.CancelContractResp;
import com.form.approval.routing.response.ContractDetailResp;
import com.form.approval.routing.service.IContractServiceImpl;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.utilities.Constant;

@RestController
public class ContractController {
	private IContractServiceImpl iContractServiceImpl;
	private IMessageService msgService;

	@Autowired
	ContractController(IContractServiceImpl iContractServiceImpl, IMessageService msgService) {
		this.iContractServiceImpl = iContractServiceImpl;
		this.msgService = msgService;
	}

	@PostMapping(path = "/GetContractDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<ContractDetailResp> getContractDetails(
			@RequestBody GetContractDetailsRequest getContractDetailsRequest) {
		try {
			msgService.getMessage(Constant.TRF_GTCD);

			ContractDetailResp response = iContractServiceImpl.getGetContractDetails(getContractDetailsRequest);

			return new ResponseEntity<ContractDetailResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/CancelContractDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<CancelContractResp> getCancelContractDetails(
			@RequestBody GetCancelContractReq getCancelContractReq) {
		try {
			msgService.getMessage(Constant.TRF_GCCD);

			CancelContractResp response = iContractServiceImpl.getCancelContractDetails(getCancelContractReq);

			return new ResponseEntity<CancelContractResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

}
