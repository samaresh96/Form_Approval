/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.controller;

import java.io.InputStream;

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.model.request.BudgetTransferStatusReq;
import com.form.approval.routing.model.request.CopyBudgetTransferFormReq;
import com.form.approval.routing.model.request.GetBudgetTransferFormReq;
import com.form.approval.routing.model.request.UpdateBudgetTransferFormReq;
import com.form.approval.routing.response.BudgetTransferDetailResp;
import com.form.approval.routing.response.BudgetTransferInfoResp;
import com.form.approval.routing.response.CopyBudgetTransferForm;
import com.form.approval.routing.response.UpdateBudgetTransferResp;
import com.form.approval.routing.service.IBudgetTransferFormServcImpl;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.utilities.Constant;

@RestController
public class BudgetTransferController {
	private IBudgetTransferFormServcImpl budgetTransferFormServcImpl;
	private IMessageService msgService;
	private final Logger logger = LogManager.getLogger(BudgetTransferController.class);

	@Autowired
	BudgetTransferController(IBudgetTransferFormServcImpl budgetTransferFormServcImpl, IMessageService msgService) {
		this.budgetTransferFormServcImpl = budgetTransferFormServcImpl;
		this.msgService = msgService;
	}

	/*
	 * 
	 * Date: 21-January-2026 Method: getBudgetTransferFormDetails Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetBudgetTransferFormDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<BudgetTransferDetailResp> getBudgetTransferFormDetails(
			@RequestBody GetBudgetTransferFormReq getBudgetTransferFormReq) {
		try {
			msgService.getMessage(Constant.BTF_GBTF);

			BudgetTransferDetailResp response = budgetTransferFormServcImpl
					.getBudgetTransferFormDetails(getBudgetTransferFormReq);

			return new ResponseEntity<BudgetTransferDetailResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	/*
	 * 
	 * Date: 21-January-2026 Method: getBudgetTransferFormInfo Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetBudgetTransferFormInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<BudgetTransferInfoResp> getBudgetTransferFormInfo(
			@RequestBody GetBudgetTransferFormReq getBudgetTransferFormReq) {
		try {
			msgService.getMessage(Constant.BTF_GBTI);

			BudgetTransferInfoResp response = budgetTransferFormServcImpl
					.getBudgetTransferFormInfo(getBudgetTransferFormReq);

			return new ResponseEntity<BudgetTransferInfoResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	/*
	 * 
	 * Date: 21-January-2026 Method: getBudgetTransferFormInfo Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/UpdateBudgetTransferFormDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<UpdateBudgetTransferResp> updateBudgetTransferFormDetails(
			@RequestBody UpdateBudgetTransferFormReq updateBudgetTransferFormReq) throws JsonProcessingException {
		try {
			msgService.getMessage(Constant.BTF_UBF);

			UpdateBudgetTransferResp response = budgetTransferFormServcImpl
					.updateBudgetTransferFormDetails(updateBudgetTransferFormReq);

			return new ResponseEntity<UpdateBudgetTransferResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	/*
	 * 
	 * Date: 24-January-2026 Method: copyBudgetTransferForm Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/CopyBudgetTransferForm", consumes = "application/json", produces = "application/json")
	ResponseEntity<CopyBudgetTransferForm> copyBudgetTransferForm(
			@RequestBody CopyBudgetTransferFormReq copyBudgetTransferFormReq) {
		try {
			msgService.getMessage(Constant.BTF_CBF);

			CopyBudgetTransferForm response = budgetTransferFormServcImpl
					.copyBudgetTransferForm(copyBudgetTransferFormReq);

			return new ResponseEntity<CopyBudgetTransferForm>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	/*
	 * 
	 * Date: 29-January-2026 Method: updateBudgetTransferFormStatus Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/UpdateBudgetTransferFormStatus", consumes = "application/json", produces = "application/json")
	ResponseEntity<CopyBudgetTransferForm> updateBudgetTransferFormStatus(
			@RequestBody BudgetTransferStatusReq budgetTransferStatus) {
		try {
			msgService.getMessage(Constant.BTF_UBTF);

			CopyBudgetTransferForm response = budgetTransferFormServcImpl
					.updateBudgetTransferFormStatus(budgetTransferStatus);

			return new ResponseEntity<CopyBudgetTransferForm>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	@PostMapping(path = "/PrintPageBudgetTransfer", consumes = "application/json", produces = "application/json")
	ResponseEntity<String> printPage(@RequestBody GetBudgetTransferFormReq getBudgetTransferFormReq,
			HttpServletResponse response) {
		try {
			msgService.getMessage(Constant.DEC_API);

			boolean processReturn = false;
			StringBuilder modifiedTemplate = new StringBuilder("");
			StringBuilder pdfFileLoc = new StringBuilder("");
			StringBuilder mainHtml = new StringBuilder("");

			processReturn = budgetTransferFormServcImpl.printBudgetTransfer(getBudgetTransferFormReq, pdfFileLoc,
					modifiedTemplate, mainHtml, "");

			try {
				if (processReturn) {
					String mainHtmlTemp = mainHtml.toString();
					return new ResponseEntity<String>(mainHtmlTemp, HttpStatus.OK);

				} else {
					response.setContentType("application/octet-stream");
					response.setHeader("Content-Disposition",
							String.format("inline; filename=\"" + "Document_Not_Found.pdf" + "\""));
					ClassLoader classLoader = getClass().getClassLoader();
					InputStream is = classLoader.getResourceAsStream("Document_Not_Found.pdf");

					FileCopyUtils.copy(is, response.getOutputStream());

					try {
						IOUtils.close(is);
						IOUtils.close(response.getOutputStream());
					} catch (Exception e1) {// NOSONAR
						logger.error("Exception occurred while closing resources or permitting file/folder", e1);
					}
				}

			} catch (Exception e) { // NOSONAR
				logger.error("Exception occurred while closing resources or permitting file/folder", e);
			}
			return null; // NOSONAR
		} finally {
			Constant.getMessageMap().clear();
		}
	}

}
