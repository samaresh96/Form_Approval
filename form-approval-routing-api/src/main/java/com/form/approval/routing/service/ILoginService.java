/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.form.approval.routing.model.request.ForgetPswReq;
import com.form.approval.routing.model.request.LogInReq;
import com.form.approval.routing.model.request.RegsiterUserReq;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.LogInResponseDTO;

public interface ILoginService {

	CommonResponseDTO checkLogin(LogInReq loginRequest);

	LogInResponseDTO registerUser(RegsiterUserReq regsiterUserReq);

	LogInResponseDTO forgetPasswordUser(ForgetPswReq forgetPswReq);
}
