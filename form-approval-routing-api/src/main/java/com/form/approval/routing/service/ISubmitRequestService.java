/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.form.approval.routing.model.request.SubmitRequest;
import com.form.approval.routing.response.CommonResponseDTO;

public interface ISubmitRequestService {
	
	public CommonResponseDTO processSubmitRequest(SubmitRequest submitReq);
	
}
