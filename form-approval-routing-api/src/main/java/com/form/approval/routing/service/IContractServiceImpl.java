/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.form.approval.routing.model.request.GetCancelContractReq;
import com.form.approval.routing.model.request.GetContractDetailsRequest;
import com.form.approval.routing.response.CancelContractResp;
import com.form.approval.routing.response.ContractDetailResp;

public interface IContractServiceImpl {

	ContractDetailResp getGetContractDetails(GetContractDetailsRequest getContractDetailsRequest);

	CancelContractResp getCancelContractDetails(GetCancelContractReq getCancelContractReq);

}
