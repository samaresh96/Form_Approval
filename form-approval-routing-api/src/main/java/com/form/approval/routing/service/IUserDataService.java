/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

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

public interface IUserDataService {

	CommonResponseDTO getuserDetailsData(GetUserDetailsReq getUserDetails);

	CommonResponseDTO updateuserDetailsData(UpdateUserReq updateRequest);

	UserInfoResp getuserInfo(GetUserDetailsReq getUserDetails);

	GetEmployeeInfoResp getEmployeeList(GetEmployeeReq getEmployeeReq);

	UserListResp getUserList(GetUserListReq getUserListReq);

	EmployeeInfoResp getEmployeInfo(GetEmployeeInfoReq getEmployeeInfoReq);

	UserInfoByIdResp getUserInfoById(GetUserInfoReq getUserInfoReq);

}
