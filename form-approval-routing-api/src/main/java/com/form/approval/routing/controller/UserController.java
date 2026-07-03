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

import com.form.approval.routing.model.request.GetEmployeeInfoReq;
import com.form.approval.routing.model.request.GetEmployeeReq;
import com.form.approval.routing.model.request.GetUserDetailsReq;
import com.form.approval.routing.model.request.GetUserInfoReq;
import com.form.approval.routing.model.request.GetUserListReq;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.EmployeeInfoResp;
import com.form.approval.routing.response.GetEmployeeInfoResp;
import com.form.approval.routing.response.UpdateUserReq;
import com.form.approval.routing.response.UserInfoByIdResp;
import com.form.approval.routing.response.UserInfoResp;
import com.form.approval.routing.response.UserListResp;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.service.IUserDataService;
import com.form.approval.routing.utilities.Constant;

/*
 * 
 * Date: 09-September-2024
 * Class: OpraPageLoadController.java
 * Purpose: Fetch record for Approval chain
 *
 */
@RestController
public class UserController {

	private IUserDataService iUserDataService;
	private IMessageService msgService;

	@Autowired
	UserController(IUserDataService iUserDataService, IMessageService msgService) {
		this.iUserDataService = iUserDataService;
		this.msgService = msgService;
	}

	/*
	 * 
	 * Date: 03-June-2025 Method: getOverTimePreApprovalData Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetUserDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<CommonResponseDTO> getuserDetails(@RequestBody GetUserDetailsReq getUserDetails) {
		try {

			msgService.getMessage(Constant.OTPR_DUR);

			CommonResponseDTO response = iUserDataService.getuserDetailsData(getUserDetails);

			return new ResponseEntity<CommonResponseDTO>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	/*
	 * 
	 * Date: 03-June-2025 Method: UpdateUserDetails Purpose: For API REF UUD
	 * 
	 */
	@PostMapping(path = "/UpdateUserDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<CommonResponseDTO> updateuserDetails(@RequestBody UpdateUserReq updateUserDetailsRequest) {
		try {

			msgService.getMessage(Constant.UUD_API);

			CommonResponseDTO response = iUserDataService.updateuserDetailsData(updateUserDetailsRequest);

			return new ResponseEntity<CommonResponseDTO>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	/*
	 * 
	 * Date: 03-June-2025 Method: GetUserInfo Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetUserInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<UserInfoResp> getuserInfo(@RequestBody GetUserDetailsReq getUserInfo) {
		try {

			msgService.getMessage(Constant.OTPR_DUR);

			UserInfoResp response = iUserDataService.getuserInfo(getUserInfo);

			return new ResponseEntity<UserInfoResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	@PostMapping(path = "/GetEmployeeInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<GetEmployeeInfoResp> getEmployeeInfo(@RequestBody GetEmployeeReq getEmployeeReq) {
		try {

			msgService.getMessage(Constant.UUD_GUI);

			GetEmployeeInfoResp response = iUserDataService.getEmployeeList(getEmployeeReq);

			return new ResponseEntity<GetEmployeeInfoResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	/*
	 * 
	 * Date: 17-Feb-2026 Method: GetUserList Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetUserList", consumes = "application/json", produces = "application/json")
	ResponseEntity<UserListResp> getUserList(@RequestBody GetUserListReq getUserListReq) {
		try {

			msgService.getMessage(Constant.TRF_GDD);

			UserListResp response = iUserDataService.getUserList(getUserListReq);

			return new ResponseEntity<UserListResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	/*
	 * 
	 * Date: 17-Feb-2026 Method: GetEmployeeInfoById Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetEmployeeInfoById", consumes = "application/json", produces = "application/json")
	ResponseEntity<EmployeeInfoResp> getEmployeeInfoById(@RequestBody GetEmployeeInfoReq getEmployeeInfoReq) {
		try {

			msgService.getMessage(Constant.TRF_GDD);

			EmployeeInfoResp response = iUserDataService.getEmployeInfo(getEmployeeInfoReq);

			return new ResponseEntity<EmployeeInfoResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	/*
	 * 
	 * Date: 23-Jun-2026 Method: GetUserInfoById Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetUserInfoById", consumes = "application/json", produces = "application/json")
	ResponseEntity<UserInfoByIdResp> getUserInfoById(@RequestBody GetUserInfoReq getUserInfoReq) {
		try {

			msgService.getMessage(Constant.TRF_GDD);

			UserInfoByIdResp response = iUserDataService.getUserInfoById(getUserInfoReq);

			return new ResponseEntity<UserInfoByIdResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

}
