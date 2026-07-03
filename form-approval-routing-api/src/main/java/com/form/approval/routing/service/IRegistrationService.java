/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.form.approval.routing.model.request.GenerateCodeRequest;
import com.form.approval.routing.model.request.TransportStatusReq;
import com.form.approval.routing.response.CommonResponseDTO;

public interface IRegistrationService {

	CommonResponseDTO sendFormEmail(GenerateCodeRequest userRegReq, TransportStatusReq transportStatusReq);

}
