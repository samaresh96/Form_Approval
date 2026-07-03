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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.form.approval.routing.model.request.GetUserFormDetails;
import com.form.approval.routing.model.request.UpdateUserFormDetailsReq;
import com.form.approval.routing.model.request.UserFormInfoReq;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.GetFormVsUserResp;
import com.form.approval.routing.response.UserFormInfoListResp;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.service.IUserFormImpl;
import com.form.approval.routing.utilities.Constant;

@RestController
public class UserFormController {
	private IUserFormImpl iUserFormImpl;
	private IMessageService msgService;

	@Autowired
	UserFormController(IUserFormImpl iUserFormImpl, IMessageService msgService) {
		this.iUserFormImpl = iUserFormImpl;
		this.msgService = msgService;
	}

	/*
	 * 
	 * Date: 03-June-2025 Method: GetUserFormDetails Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetUserFormDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<CommonResponseDTO> getUserFormDetails(@RequestBody GetUserFormDetails getUserFormDetails) {

		CommonResponseDTO response = iUserFormImpl.getUserFormDetails(getUserFormDetails);

		return new ResponseEntity<CommonResponseDTO>(response, HttpStatus.OK);

	}

	/*
	 * 
	 * Date: 03-June-2025 Method: getUserFormInfo Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetUserFormInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<UserFormInfoListResp> getUserFormInfo(@RequestBody UserFormInfoReq userFormInfoReq) {

		UserFormInfoListResp response = iUserFormImpl.getUserFormInfo(userFormInfoReq);

		return new ResponseEntity<UserFormInfoListResp>(response, HttpStatus.OK);

	}

	/*
	 * 
	 * Date: 03-June-2025 Method: getUserFormInfo Purpose: For API ref UUF
	 * 
	 */
	@PostMapping(path = "/UpdateUserFormDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<CommonResponseDTO> updateUserFormDetails(
			@RequestBody UpdateUserFormDetailsReq updateUserFormDetailsReq) {
		try {

			msgService.getMessage(Constant.UUF_API);

			CommonResponseDTO response = iUserFormImpl.updateUserFormDetails(updateUserFormDetailsReq);

			return new ResponseEntity<CommonResponseDTO>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/GetFormVsUserDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<GetFormVsUserResp> getFormVsUser(@RequestParam("formType") String formType) {
		try {
			msgService.getMessage(Constant.ACFO_GFI);

			GetFormVsUserResp response = iUserFormImpl.getFormVsUser(formType);

			return new ResponseEntity<GetFormVsUserResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}
}
