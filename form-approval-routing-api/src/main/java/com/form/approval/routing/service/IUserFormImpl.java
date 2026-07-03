/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.form.approval.routing.model.request.GetUserFormDetails;
import com.form.approval.routing.model.request.UpdateUserFormDetailsReq;
import com.form.approval.routing.model.request.UserFormInfoReq;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.GetFormVsUserResp;
import com.form.approval.routing.response.UserFormInfoListResp;

public interface IUserFormImpl {
	public CommonResponseDTO getUserFormDetails(GetUserFormDetails getUserFormDetails);

	public UserFormInfoListResp getUserFormInfo(UserFormInfoReq userFormInfoReq);

	public CommonResponseDTO updateUserFormDetails(UpdateUserFormDetailsReq updateUserFormDetailsReq);

	GetFormVsUserResp getFormVsUser(String formType);
}
