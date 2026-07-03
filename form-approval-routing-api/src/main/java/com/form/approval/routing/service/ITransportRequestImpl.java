/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.model.request.CopyTransportFormReq;
import com.form.approval.routing.model.request.DashboardDetailsReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.GetDriverInfoRequest;
import com.form.approval.routing.model.request.GetTransportRequest;
import com.form.approval.routing.model.request.TransportStatusReq;
import com.form.approval.routing.model.request.UpAssignReq;
import com.form.approval.routing.model.request.UpdateDriverDetailRequest;
import com.form.approval.routing.model.request.UpdateTransportRequestFormReq;
import com.form.approval.routing.model.request.UserLogin;
import com.form.approval.routing.response.CopyTransportFormResp;
import com.form.approval.routing.response.DashboardDetailsResp;
import com.form.approval.routing.response.DriverDetailsResp;
import com.form.approval.routing.response.DriverInfoResp;
import com.form.approval.routing.response.LoginResponse;
import com.form.approval.routing.response.TransportDetailResp;
import com.form.approval.routing.response.TransportRequestResp;
import com.form.approval.routing.response.UpAssignResp;
import com.form.approval.routing.response.UpdateDriverDetailsResp;
import com.form.approval.routing.response.UpdateTransportationRequestResp;

public interface ITransportRequestImpl {

	TransportDetailResp getGetTransportFormDetails(GetTransportRequest getTransportRequest);

	UpdateTransportationRequestResp updateTransportFormDetails(
			UpdateTransportRequestFormReq updateTransportRequestFormReq) throws JsonProcessingException;

	DriverInfoResp getDriverInfo(GetDriverInfoRequest getDriverInfoRequest);

	DriverDetailsResp getDriverDetails(GetDriverInfoRequest getDriverInfoRequest);

	CopyTransportFormResp copyTransportForm(CopyTransportFormReq copyTransportFormReq);

	UpdateDriverDetailsResp updateDriverDetails(UpdateDriverDetailRequest updateDriverDetailRequest)
			throws JsonProcessingException;

	TransportRequestResp getTransportInfoRequest(GetTransportRequest getTransportRequest);

	CopyTransportFormResp updateTransportFormStatus(TransportStatusReq transportStatusReq);

	boolean downloadTransportReport(DownloadPdfReq downloadPdfReq, StringBuilder pdfFileLoc,
			StringBuilder modifiedTemplate, StringBuilder mainHtml, String subFolder);

	LoginResponse logInService(UserLogin logInReq);

	DashboardDetailsResp getDashboardDetails(DashboardDetailsReq dashboardDetailsReq);
	
	UpAssignResp getUpcomingAssignments(UpAssignReq upAssignReq);

	boolean printPageTransport(GetTransportRequest getTransportRequest, StringBuilder pdfFileLoc,
			StringBuilder modifiedTemplate, StringBuilder mainHtml, String string);

}
