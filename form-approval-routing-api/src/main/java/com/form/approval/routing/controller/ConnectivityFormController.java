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

import com.form.approval.routing.model.request.ConnectivityFormRequestParams;
import com.form.approval.routing.model.request.ConnectivityStatusReq;
import com.form.approval.routing.model.request.CopyConnectivityFormReq;
import com.form.approval.routing.model.request.GetConnectivityFormReq;
import com.form.approval.routing.model.request.UpdateConnectivityFormReq;
import com.form.approval.routing.response.ConnectivityFormDetailsFinalResp;
import com.form.approval.routing.response.ConnectivityFormInfoResp;
import com.form.approval.routing.response.CopyConnectivityForm;
import com.form.approval.routing.response.UpdateConnectivityResp;
import com.form.approval.routing.service.IConnectivityFormServiceImpl;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.utilities.Constant;

@RestController
public class ConnectivityFormController {
	private IConnectivityFormServiceImpl connectivityFormServiceImpl;
	private IMessageService msgService;
	private final Logger logger = LogManager.getLogger(ConnectivityFormController.class);

	@Autowired
	ConnectivityFormController(IConnectivityFormServiceImpl connectivityFormServiceImpl, IMessageService msgService) {
		this.connectivityFormServiceImpl = connectivityFormServiceImpl;
		this.msgService = msgService;
	}

	@PostMapping(path = "/GetConnectivityFormDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<ConnectivityFormDetailsFinalResp> getConnectivityFormDetails(
			@RequestBody ConnectivityFormRequestParams connectivityFormRequestParams) {
		try {
			msgService.getMessage(Constant.CFCO_GCFD);

			ConnectivityFormDetailsFinalResp response = connectivityFormServiceImpl
					.getConnectivityFormDetails(connectivityFormRequestParams);

			return new ResponseEntity<ConnectivityFormDetailsFinalResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	@PostMapping(path = "/GetConnectivityFormInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<ConnectivityFormInfoResp> getConnectivityFormInfo(
			@RequestBody GetConnectivityFormReq getConnectivityFormReq) {
		try {
			msgService.getMessage(Constant.CFCO_GCI);

			ConnectivityFormInfoResp response = connectivityFormServiceImpl
					.getConnectivityFormInfo(getConnectivityFormReq);

			return new ResponseEntity<ConnectivityFormInfoResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/UpdateConnectivityFormDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<UpdateConnectivityResp> updateConnectivityFormDetails(
			@RequestBody UpdateConnectivityFormReq updateConnectivityFormReq) {
		try {
			msgService.getMessage(Constant.CFCO_UCF);

			UpdateConnectivityResp response = connectivityFormServiceImpl
					.updateConnectivityFormFormDetails(updateConnectivityFormReq);

			return new ResponseEntity<UpdateConnectivityResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/UpdateConnectivityFormStatus", consumes = "application/json", produces = "application/json")
	ResponseEntity<CopyConnectivityForm> updateConnectivityFormStatus(
			@RequestBody ConnectivityStatusReq connectivityStatus) {
		try {
			msgService.getMessage(Constant.CFCO_UCFS);

			CopyConnectivityForm response = connectivityFormServiceImpl
					.updateConnectivityFormStatus(connectivityStatus);

			return new ResponseEntity<CopyConnectivityForm>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/CopyConnectivityForm", consumes = "application/json", produces = "application/json")
	ResponseEntity<CopyConnectivityForm> copyConnectivityForm(
			@RequestBody CopyConnectivityFormReq copyConnectivityFormReq) {
		try {
			msgService.getMessage(Constant.CFCO_CCF);

			CopyConnectivityForm response = connectivityFormServiceImpl.copyConnectivityForm(copyConnectivityFormReq);

			return new ResponseEntity<CopyConnectivityForm>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/PrintPageConnectivity", consumes = "application/json", produces = "application/json")
	ResponseEntity<String> printPage(@RequestBody ConnectivityFormRequestParams connectivityFormRequestParams,
			HttpServletResponse response) {
		try {
			msgService.getMessage(Constant.DEC_API);

			boolean processReturn = false;
			StringBuilder modifiedTemplate = new StringBuilder("");
			StringBuilder pdfFileLoc = new StringBuilder("");
			StringBuilder mainHtml = new StringBuilder("");

			processReturn = connectivityFormServiceImpl.printPageConectivity(connectivityFormRequestParams, pdfFileLoc,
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
