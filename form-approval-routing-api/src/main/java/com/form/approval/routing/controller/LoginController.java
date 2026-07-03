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

import com.form.approval.routing.model.request.ForgetPswReq;
import com.form.approval.routing.model.request.LogInReq;
import com.form.approval.routing.model.request.RegsiterUserReq;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.LogInResponseDTO;
import com.form.approval.routing.service.ILoginService;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.utilities.Constant;

/*
 * 
 * Date: Date: 02-June-2025
 * Class: OvertimepreapprovalLoginController.java
 * Purpose: Fetch record for 
 *
 */
@RestController
public class LoginController {
	private IMessageService msgService;
	private ILoginService registrationService;

	@Autowired
	public LoginController(IMessageService msgService, ILoginService registrationService) {
		this.msgService = msgService;
		this.registrationService = registrationService;
	}

	/*
	 * 
	 * Date: 03-June-2025 Method: OvertimepreapprovalLogin Purpose: For API REF LOG
	 * 
	 */

	@PostMapping(path = "/LogInCheck", consumes = "application/json", produces = "application/json")
	ResponseEntity<CommonResponseDTO> logInCheck(@RequestBody LogInReq logInReq) {
		try {

			msgService.getMessage(Constant.LOG);

			CommonResponseDTO response = registrationService.checkLogin(logInReq);

			return new ResponseEntity<CommonResponseDTO>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 27-Feb-2026 Method: SubmitRegistration Purpose: For API REF LOG_PAPW
	 * 
	 */

	@PostMapping(path = "/RegisterEmployee", consumes = "application/json", produces = "application/json")
	ResponseEntity<LogInResponseDTO> registerUser(@RequestBody RegsiterUserReq registerUserReq) {
		try {

			msgService.getMessage(Constant.URG_API);

			LogInResponseDTO response = registrationService.registerUser(registerUserReq);

			return new ResponseEntity<LogInResponseDTO>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/ForgetPasswordUser", consumes = "application/json", produces = "application/json")
	ResponseEntity<LogInResponseDTO> forgetPasswordUser(@RequestBody ForgetPswReq forgetPswReq) {
		try {

			msgService.getMessage(Constant.URG_API);

			LogInResponseDTO response = registrationService.forgetPasswordUser(forgetPswReq);

			return new ResponseEntity<LogInResponseDTO>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

}
