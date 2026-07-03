/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.form.approval.routing.model.request.ConnectivityFormRequestParams;
import com.form.approval.routing.model.request.ConnectivityStatusReq;
import com.form.approval.routing.model.request.CopyConnectivityFormReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.GetConnectivityFormReq;
import com.form.approval.routing.model.request.UpdateConnectivityFormReq;
import com.form.approval.routing.response.ConnectivityFormDetailsFinalResp;
import com.form.approval.routing.response.ConnectivityFormInfoResp;
import com.form.approval.routing.response.CopyConnectivityForm;
import com.form.approval.routing.response.UpdateConnectivityResp;

public interface IConnectivityFormServiceImpl {

	ConnectivityFormDetailsFinalResp getConnectivityFormDetails(
			ConnectivityFormRequestParams connectivityFormRequestParams);

	ConnectivityFormInfoResp getConnectivityFormInfo(GetConnectivityFormReq getConnectivityFormReq);

	UpdateConnectivityResp updateConnectivityFormFormDetails(UpdateConnectivityFormReq updateConnectivityFormReq);

	CopyConnectivityForm updateConnectivityFormStatus(ConnectivityStatusReq connectivityStatus);

	CopyConnectivityForm copyConnectivityForm(CopyConnectivityFormReq copyConnectivityFormReq);

	boolean downloadConnectivityFormPdf(DownloadPdfReq downloadPdfReq, StringBuilder pdfFileLocRet,
			StringBuilder modifiedTemplateRet, StringBuilder mainHtmlRet, String subFolder);

	boolean printPageConectivity(ConnectivityFormRequestParams connectivityFormRequestParams,
			StringBuilder pdfFileLocRet, StringBuilder modifiedTemplateRet, StringBuilder mainHtmlRet, String subFolder);

}
