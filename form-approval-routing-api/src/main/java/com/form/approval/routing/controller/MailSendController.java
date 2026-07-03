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
import org.springframework.web.bind.annotation.RestController;

import com.form.approval.routing.model.request.GenerateCodeRequest;
import com.form.approval.routing.model.request.TransportStatusReq;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.service.IRegistrationService;
import com.form.approval.routing.utilities.Constant;

/*
 * 
 * Date: Date: 02-June-2025
 * Class: OvertimepreapprovalLoginController.java
 * Purpose: Fetch record for 
 *
 */
@RestController
public class MailSendController {
	private IMessageService msgService;
	private IRegistrationService registrationService;

	@Autowired
	public MailSendController(IMessageService msgService, IRegistrationService registrationService) {
		this.msgService = msgService;
		this.registrationService = registrationService;
	}

	/*
	 * 
	 * Date: 03-June-2025 Method: OvertimepreapprovalLogin Purpose: For
	 * 
	 * 
	 */

	@PostMapping(path = "/SendFormEmail", produces = "application/json")
	ResponseEntity<CommonResponseDTO> sendFormEmail() {
		try {
			msgService.getMessage(Constant.DEC_API);

			CommonResponseDTO response = registrationService.sendFormEmail(new GenerateCodeRequest(),
					new TransportStatusReq());

			return new ResponseEntity<CommonResponseDTO>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

}
