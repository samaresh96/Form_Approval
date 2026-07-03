/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.net.MalformedURLException;
import java.sql.SQLException;
import java.util.List;

import org.springframework.core.io.Resource;

import com.form.approval.routing.model.request.ActionFormReportReq;
import com.form.approval.routing.model.request.AllAttchFileReq;
import com.form.approval.routing.model.request.BudgetTransferReportReq;
import com.form.approval.routing.model.request.ExtraCompReportReq;
import com.form.approval.routing.model.request.PersonnelReportReq;
import com.form.approval.routing.model.request.ReportInfoReq;
import com.form.approval.routing.response.ActionFormReportResp;
import com.form.approval.routing.response.BudgetTransferRespReportResp;
import com.form.approval.routing.response.ReportInfoResp;

public interface IReportServiceImpl {

	ReportInfoResp getReportInfo(ReportInfoReq reportInfoReq);

	Resource downloadActionFormReport(ActionFormReportReq actionFormReportReq) throws MalformedURLException;

	void writeToCsvBT(String csvFilePath, List<BudgetTransferRespReportResp> items);

	void writeToCsvAF(String csvFilePath, List<ActionFormReportResp> items);

	Resource downloadPersonnelReport(PersonnelReportReq personnelReportReq) throws MalformedURLException;

	Resource downloadBudgetTransferReport(BudgetTransferReportReq budgetTransferReportReq) throws MalformedURLException;

	Resource downloadExtraCompReport(ExtraCompReportReq extraCompReportReq) throws MalformedURLException;

	Resource getAllFileAttachment(AllAttchFileReq allAttchFileReq) throws SQLException;

}
