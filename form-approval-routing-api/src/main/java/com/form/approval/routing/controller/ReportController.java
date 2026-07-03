/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.controller;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.ActionFormReportReq;
import com.form.approval.routing.model.request.AllAttchFileReq;
import com.form.approval.routing.model.request.BudgetTransferReportReq;
import com.form.approval.routing.model.request.ExtraCompReportReq;
import com.form.approval.routing.model.request.PersonnelReportReq;
import com.form.approval.routing.model.request.ReportInfoReq;
import com.form.approval.routing.response.ReportInfoResp;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.service.IReportServiceImpl;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@RestController
public class ReportController {
	private IReportServiceImpl reportServiceImpl;
	private IMessageService msgService;
	private Utility utility;
	private final Logger logger = LogManager.getLogger(ReportController.class);

	@Autowired
	ReportController(IReportServiceImpl reportServiceImpl, IMessageService msgService, Utility utility) {
		this.reportServiceImpl = reportServiceImpl;
		this.msgService = msgService;
		this.utility = utility;
	}

	/*
	 * 
	 * Date: 30-Jan-2026 Method: GetReportInfo Purpose:
	 * 
	 */
	@PostMapping(path = "/GetReportInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<ReportInfoResp> getReportInfo(@RequestBody ReportInfoReq reportInfoReq) {
		try {
			msgService.getMessage(Constant.RPC_GRI);

			ReportInfoResp response = reportServiceImpl.getReportInfo(reportInfoReq);

			return new ResponseEntity<ReportInfoResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 30-Jan-2026 Method: GetReportInfo Purpose:
	 * 
	 */
	@PostMapping(path = "/DownloadPersonnelReport", consumes = "application/json", produces = "application/json")
	ResponseEntity<Resource> downloadPersonnelReport(@RequestBody PersonnelReportReq personnelReportReq,
			HttpServletResponse response) throws MalformedURLException {

		Resource resource = reportServiceImpl.downloadPersonnelReport(personnelReportReq);

		try {

			if (resource != null) {

				response.setContentType("application/octet-stream");
				response.setHeader("Content-Disposition", String.format("inline; filename=\"%s\"",
						StringUtils.replace(resource.getFilename(), "%20", " ")));

				response.setContentLength((int) resource.getFile().length());

				InputStream inputStream = resource.getInputStream();

				FileCopyUtils.copy(inputStream, response.getOutputStream());

				try {
					IOUtils.close(inputStream);
					IOUtils.close(response.getOutputStream());
					utility.permitFileAndFolder(resource.getFile());
				} catch (Exception e) {// NOSONAR
					logger.error("Exception occurred while closing resources or permitting file/folder {}",
							e.getMessage());
				}

				FileUtils.deleteQuietly(resource.getFile());

				return null;// NOSONAR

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

		} catch (IOException e) {
			logger.error("Exception occurred while closing resources or permitting file/folder", e);
		}
		return null;

	}

	/*
	 * 
	 * Date: 30-Jan-2026 Method: DownloadActionFormReport Purpose:
	 * 
	 */
	@PostMapping(path = "/DownloadActionFormReport", consumes = "application/json", produces = "application/json")
	ResponseEntity<String> downloadActionFormReport(@RequestBody ActionFormReportReq actionFormReportReq,
			HttpServletResponse response) throws IOException {
		try {
			msgService.getMessage(Constant.RPC_GRI);

			Resource resource = reportServiceImpl.downloadActionFormReport(actionFormReportReq);

			try {

				if (resource != null) {

					response.setContentType("application/octet-stream");
					response.setHeader("Content-Disposition", String.format("inline; filename=\"%s\"",
							StringUtils.replace(resource.getFilename(), "%20", " ")));

					response.setContentLength((int) resource.getFile().length());

					InputStream inputStream = resource.getInputStream();

					FileCopyUtils.copy(inputStream, response.getOutputStream());

					try {
						IOUtils.close(inputStream);
						IOUtils.close(response.getOutputStream());
						utility.permitFileAndFolder(resource.getFile());
					} catch (Exception e) {// NOSONAR
						logger.error("Exception occurred while closing resources or permitting file/folder", e);
					}

					FileUtils.deleteQuietly(resource.getFile());

					return null;// NOSONAR

				} else {
					response.setContentType("application/octet-stream");
					response.setHeader("Content-Disposition",
							String.format("inline; filename=\"" + "Document_Not_Found.csv" + "\""));
					ClassLoader classLoader = getClass().getClassLoader();
					InputStream is = classLoader.getResourceAsStream("Document_Not_Found.csv");

					FileCopyUtils.copy(is, response.getOutputStream());

					try {
						IOUtils.close(is);
						IOUtils.close(response.getOutputStream());
					} catch (Exception e1) {// NOSONAR
						logger.error("Exception occurred while closing resources or permitting file/folder", e1);
					}
				}

			} catch (MalformedURLException e) {

				logger.error("Exception occurred while closing resources or permitting file/folder", e);
			}
			return null;
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 31-Jan-2026 Method: DownloadBudgetTransferReport Purpose:
	 * 
	 */
	@PostMapping(path = "/DownloadBudgetTransferReport", consumes = "application/json", produces = "application/json")
	ResponseEntity<String> downloadBudgetTransferReport(@RequestBody BudgetTransferReportReq budgetTransferReportReq,
			HttpServletResponse response) throws IOException {
		try {
			msgService.getMessage(Constant.RPC_GRI);

			Resource resource = reportServiceImpl.downloadBudgetTransferReport(budgetTransferReportReq);

			try {

				if (resource != null) {

					response.setContentType("application/octet-stream");
					response.setHeader("Content-Disposition", String.format("inline; filename=\"%s\"",
							StringUtils.replace(resource.getFilename(), "%20", " ")));

					response.setContentLength((int) resource.getFile().length());

					InputStream inputStream = resource.getInputStream();

					FileCopyUtils.copy(inputStream, response.getOutputStream());

					try {
						IOUtils.close(inputStream);
						IOUtils.close(response.getOutputStream());
						utility.permitFileAndFolder(resource.getFile());
					} catch (Exception e) {// NOSONAR
						logger.error("Exception occurred while closing resources or permitting file/folder", e);
					}

					FileUtils.deleteQuietly(resource.getFile());

					return null;// NOSONAR

				} else {
					response.setContentType("application/octet-stream");
					response.setHeader("Content-Disposition",
							String.format("inline; filename=\"" + "Document_Not_Found.csv" + "\""));
					ClassLoader classLoader = getClass().getClassLoader();
					InputStream is = classLoader.getResourceAsStream("Document_Not_Found.csv");

					FileCopyUtils.copy(is, response.getOutputStream());

					try {
						IOUtils.close(is);
						IOUtils.close(response.getOutputStream());
					} catch (Exception e1) {// NOSONAR
						logger.error("Exception occurred while closing resources or permitting file/folder", e1);
					}
				}

			} catch (MalformedURLException e) {

				logger.error("Exception occurred while closing resources or permitting file/folder", e);
			}
			return null;
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 31-Jan-2026 Method: DownloadBudgetTransferReport Purpose: API ref : DEC
	 */
	@PostMapping(path = "/DownloadExtraCompReport", consumes = "application/json", produces = "application/json")
	ResponseEntity<String> downloadExtraCompReport(@RequestBody ExtraCompReportReq extraCompReportReq,
			HttpServletResponse response) throws IOException {
		try {
			msgService.getMessage(Constant.DEC_API);

			Resource resource = reportServiceImpl.downloadExtraCompReport(extraCompReportReq);

			try {

				if (resource != null) {

					response.setContentType("application/octet-stream");
					response.setHeader("Content-Disposition", String.format("inline; filename=\"%s\"",
							StringUtils.replace(resource.getFilename(), "%20", " ")));

					response.setContentLength((int) resource.getFile().length());

					InputStream inputStream = resource.getInputStream();

					FileCopyUtils.copy(inputStream, response.getOutputStream());

					try {
						IOUtils.close(inputStream);
						IOUtils.close(response.getOutputStream());
						utility.permitFileAndFolder(resource.getFile());
					} catch (Exception e) {// NOSONAR
						logger.error("Exception occurred while closing resources or permitting file/folder", e);
					}

					FileUtils.deleteQuietly(resource.getFile());

					return null;// NOSONAR

				} else {
					/**
					 * response.setContentType("application/octet-stream");
					 * response.setHeader("Content-Disposition", String.format("inline; filename=\""
					 * + "Document_Not_Found.csv" + "\"")); ClassLoader classLoader =
					 * getClass().getClassLoader(); InputStream is =
					 * classLoader.getResourceAsStream("Document_Not_Found.csv");
					 * 
					 * FileCopyUtils.copy(is, response.getOutputStream());
					 * 
					 * try { IOUtils.close(is); IOUtils.close(response.getOutputStream()); } catch
					 * (Exception e1) {// NOSONAR logger. error("Exception occurred while closing
					 * resources or permitting file/folder", e1); }
					 */

					return new ResponseEntity<>("", HttpStatus.ACCEPTED);
				}

			} catch (MalformedURLException e) {

				logger.error("Exception occurred while closing resources or permitting file/folder", e);
			}
			return null;
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/GenarateAllAttachment", produces = "application/json")
	public ResponseEntity<String> getAllAttachmentFormDocument(@RequestBody AllAttchFileReq allAttchFileReq,
			HttpServletResponse response) {

		try {
			Resource resource = reportServiceImpl.getAllFileAttachment(allAttchFileReq);

			if (resource != null) {

				response.setContentType("application/octet-stream");
				response.setHeader("Content-Disposition", String.format("inline; filename=\"%s\"",
						StringUtils.replace(resource.getFilename(), "%20", " ")));

				response.setContentLength((int) resource.getFile().length());

				InputStream inputStream = resource.getInputStream();

				FileCopyUtils.copy(inputStream, response.getOutputStream());

				try {
					IOUtils.close(inputStream);
					IOUtils.close(response.getOutputStream());
					utility.permitFileAndFolder(resource.getFile());
				} catch (Exception e) {// NOSONAR
					logger.error("Exception occurred while closing resources or permitting file/folder", e);
				}

				FileUtils.deleteQuietly(resource.getFile());

//				return null;// NOSONAR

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

			return null;// NOSONAR

		} catch (Exception e) {// NOSONAR
			throw new FormApprovalException(e.getMessage(), "Internal server error", e);
		}
	}

}
