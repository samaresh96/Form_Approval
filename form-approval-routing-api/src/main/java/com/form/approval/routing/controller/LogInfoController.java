/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.form.approval.routing.model.request.GetLogDataReq;
import com.form.approval.routing.response.GetLogDataResp;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.service.LogInfoServiceImpl;
import com.form.approval.routing.utilities.Constant;

@RestController
public class LogInfoController {

	private LogInfoServiceImpl iogInfoServiceImpl;
	private IMessageService msgService;

	@Autowired
	LogInfoController(LogInfoServiceImpl iogInfoServiceImpl, IMessageService msgService) {
		this.iogInfoServiceImpl = iogInfoServiceImpl;
		this.msgService = msgService;
	}

	@PostMapping(path = "/GetLogData", consumes = "application/json", produces = "application/json")
	public ResponseEntity<GetLogDataResp> getLogData(@RequestBody GetLogDataReq getLogDataReq) {
		try {

			msgService.getMessage(Constant.OTPR_DUR);

			GetLogDataResp response = iogInfoServiceImpl.getLogData(getLogDataReq);

			return ResponseEntity.ok(response);

		} finally {
			Constant.getMessageMap().clear();
		}
	}
}
