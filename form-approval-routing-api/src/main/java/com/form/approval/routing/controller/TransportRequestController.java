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
import com.form.approval.routing.model.request.CopyTransportFormReq;
import com.form.approval.routing.model.request.DashboardDetailsReq;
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
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.service.ITransportRequestImpl;
import com.form.approval.routing.utilities.Constant;

@RestController
public class TransportRequestController {

	private ITransportRequestImpl iTransportRequestImpl;
	private IMessageService msgService;
	private final Logger logger = LogManager.getLogger(TransportRequestController.class);

	@Autowired
	TransportRequestController(ITransportRequestImpl iTransportRequestImpl, IMessageService msgService) {
		this.iTransportRequestImpl = iTransportRequestImpl;
		this.msgService = msgService;
	}

	@PostMapping(path = "/GetTransportFormInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<TransportRequestResp> getTransportFormInfo(@RequestBody GetTransportRequest getTransportRequest) {
		try {
			msgService.getMessage(Constant.TRF_GTRFI);

			TransportRequestResp response = iTransportRequestImpl.getTransportInfoRequest(getTransportRequest);

			return new ResponseEntity<TransportRequestResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/GetTransportFormDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<TransportDetailResp> getTransportFormDetails(@RequestBody GetTransportRequest getTransportRequest) {
		try {
			msgService.getMessage(Constant.TRF_GTFD);

			TransportDetailResp response = iTransportRequestImpl.getGetTransportFormDetails(getTransportRequest);

			return new ResponseEntity<TransportDetailResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/UpdateTransportFormDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<UpdateTransportationRequestResp> updateTransportFormDetails(
			@RequestBody UpdateTransportRequestFormReq updateTransportRequestFormReq) throws JsonProcessingException {
		try {
			msgService.getMessage(Constant.TRF_UTRFD);

			UpdateTransportationRequestResp response = iTransportRequestImpl
					.updateTransportFormDetails(updateTransportRequestFormReq);

			return new ResponseEntity<UpdateTransportationRequestResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/GetDriverInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<DriverInfoResp> getDriverInfo(@RequestBody GetDriverInfoRequest getDriverInfoRequest) {
		try {
			msgService.getMessage(Constant.TRF_GDI);

			DriverInfoResp response = iTransportRequestImpl.getDriverInfo(getDriverInfoRequest);

			return new ResponseEntity<DriverInfoResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/GetDriverDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<DriverDetailsResp> getDriverDetails(@RequestBody GetDriverInfoRequest getDriverInfoRequest) {
		try {
			msgService.getMessage(Constant.TRF_GDD);

			DriverDetailsResp response = iTransportRequestImpl.getDriverDetails(getDriverInfoRequest);

			return new ResponseEntity<DriverDetailsResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/UpdateDriverDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<UpdateDriverDetailsResp> updateDriverDetailsResp(
			@RequestBody UpdateDriverDetailRequest updateDriverDetailRequest) throws JsonProcessingException {
		try {
			msgService.getMessage(Constant.TRF_UDD);

			UpdateDriverDetailsResp response = iTransportRequestImpl.updateDriverDetails(updateDriverDetailRequest);

			return new ResponseEntity<UpdateDriverDetailsResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/CopyTransportForm", consumes = "application/json", produces = "application/json")
	ResponseEntity<CopyTransportFormResp> copyTransportForm(@RequestBody CopyTransportFormReq copyTransportFormReq) {
		try {
			msgService.getMessage(Constant.TRF_CTF);

			CopyTransportFormResp response = iTransportRequestImpl.copyTransportForm(copyTransportFormReq);

			return new ResponseEntity<CopyTransportFormResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/UpdateTransportFormStatus", consumes = "application/json", produces = "application/json")
	ResponseEntity<CopyTransportFormResp> updateTransportFormStatus(
			@RequestBody TransportStatusReq transportStatusReq) {
		try {
			msgService.getMessage(Constant.TRF_UTFS);

			CopyTransportFormResp response = iTransportRequestImpl.updateTransportFormStatus(transportStatusReq);

			return new ResponseEntity<CopyTransportFormResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/Userlogin", consumes = "application/json", produces = "application/json")
	public ResponseEntity<LoginResponse> userlogin(@RequestBody UserLogin logInReq) {
		try {
			msgService.getMessage(Constant.ULG_API);

			LoginResponse response = iTransportRequestImpl.logInService(logInReq);

			return ResponseEntity.ok(response);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/GetDashboardDetails", consumes = "application/json", produces = "application/json")
	public ResponseEntity<DashboardDetailsResp> getDashboardDetails(
			@RequestBody DashboardDetailsReq dashboardDetailsReq) {
		try {
			msgService.getMessage(Constant.TRF_GDD);

			DashboardDetailsResp response = iTransportRequestImpl.getDashboardDetails(dashboardDetailsReq);

			return new ResponseEntity<DashboardDetailsResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/GetUpcomingAssignments", consumes = "application/json", produces = "application/json")
	public ResponseEntity<UpAssignResp> getUpcomingAssignments(@RequestBody UpAssignReq upAssignReq) {
		try {
			msgService.getMessage(Constant.TRF_GDD);

			UpAssignResp response = iTransportRequestImpl.getUpcomingAssignments(upAssignReq);

			return new ResponseEntity<UpAssignResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/PrintPageTransport", consumes = "application/json", produces = "application/json")
	ResponseEntity<String> printPage(@RequestBody GetTransportRequest getTransportRequest,
			HttpServletResponse response) {
		try {
			msgService.getMessage(Constant.DEC_API);

			boolean processReturn = false;
			StringBuilder modifiedTemplate = new StringBuilder("");
			StringBuilder pdfFileLoc = new StringBuilder("");
			StringBuilder mainHtml = new StringBuilder("");

			processReturn = iTransportRequestImpl.printPageTransport(getTransportRequest, pdfFileLoc, modifiedTemplate,
					mainHtml, "");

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
