/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.io.IOException;
import java.sql.SQLException;

import com.form.approval.routing.model.request.AFCommentReq;
import com.form.approval.routing.model.request.ActionFormRequestParams;
import com.form.approval.routing.model.request.CopyActionFormReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.FormInfoReq;
import com.form.approval.routing.model.request.GetActionFormReq;
import com.form.approval.routing.model.request.PersonalFormReq;
import com.form.approval.routing.model.request.UpdExtraCompDetailsList;
import com.form.approval.routing.model.request.UpdateActionFormReq;
import com.form.approval.routing.response.AFCommentResp;
import com.form.approval.routing.response.ActionForm;
import com.form.approval.routing.response.ActionFormDetailsFinalResp;
import com.form.approval.routing.response.ActionFormWrapper;
import com.form.approval.routing.response.CopyActionFormResp;
import com.form.approval.routing.response.FormInfoListResp;
import com.form.approval.routing.response.PersonalFormResp;
import com.form.approval.routing.response.PersonalFormResponse;
import com.form.approval.routing.response.UpdateTravelResp;

public interface IActionFormServiceImpl {

	PersonalFormResp getPersonalFormInfo(PersonalFormReq personalFormReq);

	UpdateTravelResp updatePersonnelFormDetails(PersonalFormResponse personalFormReq);

	FormInfoListResp getFormInfo(FormInfoReq formInfoReq);

	ActionForm getActionForm(GetActionFormReq getActionFormReq);

	ActionForm updateActionForm(ActionForm updateActionForm);

	ActionFormDetailsFinalResp getActionFormDetails(ActionFormRequestParams actionFormRequestParams);

	CopyActionFormResp copyActionForm(CopyActionFormReq copyActionFormReq);

	CopyActionFormResp updateActionFormStatus(UpdateActionFormReq updateActionFormReq);

	boolean downloadActionFormPdf(DownloadPdfReq downloadPdfReq, StringBuilder pdfFileLoc,
			StringBuilder modifiedTemplate, StringBuilder mainHtml, String subFolder);

	AFCommentResp getActionFormComment(AFCommentReq afCommentReq);

	boolean printPage(ActionFormRequestParams actionFormRequestParams, StringBuilder pdfFileLoc,
			StringBuilder modifiedTemplate, StringBuilder mainHtml, String subFolder) throws SQLException, IOException;

	ActionFormWrapper getActionFormReport(String status, String start, String end);

	CopyActionFormResp updateExtraCompDetails(UpdExtraCompDetailsList updExtraCompDetailsList);

}
