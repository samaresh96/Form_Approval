/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.model.request.BudgetTransferStatusReq;
import com.form.approval.routing.model.request.CopyBudgetTransferFormReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.GetBudgetTransferFormReq;
import com.form.approval.routing.model.request.UpdateBudgetTransferFormReq;
import com.form.approval.routing.response.BudgetTransferDetailResp;
import com.form.approval.routing.response.BudgetTransferInfoResp;
import com.form.approval.routing.response.CopyBudgetTransferForm;
import com.form.approval.routing.response.UpdateBudgetTransferResp;

public interface IBudgetTransferFormServcImpl {
	BudgetTransferDetailResp getBudgetTransferFormDetails(GetBudgetTransferFormReq getBudgetTransferFormReq);

	BudgetTransferInfoResp getBudgetTransferFormInfo(GetBudgetTransferFormReq getBudgetTransferFormReq);

	UpdateBudgetTransferResp updateBudgetTransferFormDetails(UpdateBudgetTransferFormReq updateBudgetTransferFormReq)
			throws JsonProcessingException;

	CopyBudgetTransferForm copyBudgetTransferForm(CopyBudgetTransferFormReq copyBudgetTransferFormReq);

	CopyBudgetTransferForm updateBudgetTransferFormStatus(BudgetTransferStatusReq budgetTransferStatus);

	boolean downloadBudgetTransferPdf(DownloadPdfReq downloadPdfReq, StringBuilder pdfFileLoc,
			StringBuilder modifiedTemplate, StringBuilder mainHtml, String subFolder);

	boolean printBudgetTransfer(GetBudgetTransferFormReq getBudgetTransferFormReq, StringBuilder pdfFileLoc,
			StringBuilder modifiedTemplate, StringBuilder mainHtml, String string);

}
