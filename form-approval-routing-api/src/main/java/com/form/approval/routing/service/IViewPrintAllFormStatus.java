/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.form.approval.routing.model.request.ActionFormRequestParams;
import com.form.approval.routing.model.request.CopyActionFormReq;
import com.form.approval.routing.response.ActionFormDetailsFinalResp;
import com.form.approval.routing.response.CopyActionFormResp;

public interface IViewPrintAllFormStatus {

	public ActionFormDetailsFinalResp getActionFormDetails(ActionFormRequestParams actionFormRequestParams);

	public CopyActionFormResp copyActionForm(CopyActionFormReq copyActionFormReq);

}
