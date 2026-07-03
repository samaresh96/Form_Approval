/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.controller;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.FileCopyUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.form.approval.routing.model.request.ActionFormRequestParams;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.response.AttachFileResp;
import com.form.approval.routing.service.EmailServiceImpl;
import com.form.approval.routing.service.IActionFormServiceImpl;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;
import com.form.approval.routing.utilities.Zip4jUtility;

@RestController
public class PdfController {

	private Utility utility;
	private Zip4jUtility zip4jUtility;
	private final Logger logger = LogManager.getLogger(PdfController.class);
	private IMessageService msgService;
	private EmailServiceImpl emailService;
	private IActionFormServiceImpl actionFormServiceImpl;

	@Autowired
	PdfController(Utility utility, Zip4jUtility zip4jUtility, IMessageService msgService, EmailServiceImpl emailService,
			IActionFormServiceImpl actionFormServiceImpl) {

		this.utility = utility;
		this.zip4jUtility = zip4jUtility;
		this.msgService = msgService;
		this.emailService = emailService;
		this.actionFormServiceImpl = actionFormServiceImpl;
	}

	@PostMapping(path = "/DownloadPdf", consumes = "application/json", produces = "application/json")
	ResponseEntity<String> downloadPdfReport(@RequestBody DownloadPdfReq downloadPdfReq, HttpServletResponse response) {
		try {
			msgService.getMessage(Constant.DEC_API);

			Resource resource = null;
			boolean processReturn = false;
			StringBuilder modifiedTemplate = new StringBuilder("");
			StringBuilder pdfFileLoc = new StringBuilder("");
			StringBuilder mainHtml = new StringBuilder("");

			processReturn = emailService.downloadPdfAndHtmlReport(downloadPdfReq, pdfFileLoc, modifiedTemplate,
					mainHtml, "");

			try {
				if (processReturn) {

					InputStream inputStream = null;
					String modifiedTemplateTemp = modifiedTemplate.toString();
					String pdfFileLocTemp = pdfFileLoc.toString();
					String mainHtmlTemp = mainHtml.toString();

					if (StringUtils.equalsIgnoreCase(downloadPdfReq.getReturnType(), "P")) {

						FileUtils.writeStringToFile(new File(modifiedTemplateTemp), mainHtmlTemp,
								StandardCharsets.UTF_8);
						utility.generatePDF(modifiedTemplateTemp, pdfFileLocTemp);
						FileUtils.deleteQuietly(new File(modifiedTemplateTemp));
						resource = new UrlResource(new File(pdfFileLocTemp).toURI());

						response.setContentType("application/octet-stream");
						response.setHeader("Content-Disposition", String.format("inline; filename=\"%s\"",
								StringUtils.replace(resource.getFilename(), "%20", " ")));
						response.setContentLength((int) resource.getFile().length());
						inputStream = resource.getInputStream();
						FileCopyUtils.copy(inputStream, response.getOutputStream());
						FileUtils.deleteQuietly(resource.getFile());

					} else if (StringUtils.equalsIgnoreCase(downloadPdfReq.getReturnType(), "H")) {
						return new ResponseEntity<String>(mainHtmlTemp, HttpStatus.OK);
					}

					try {
						IOUtils.close(inputStream);
						IOUtils.close(response.getOutputStream());
						if (resource != null) {
							utility.permitFileAndFolder(resource.getFile());
						}
					} catch (IOException e) {// NOSONAR
						logger.error("Exception occurred while closing resources or permitting file/folder {}",
								e.getMessage());
					}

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
			return null; // NOSONAR
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	@PostMapping(path = "/DownloadPdfMultiple", consumes = "application/json", produces = "application/json") // NOSONAR
	ResponseEntity<String> downloadPdfReportMultiple(@RequestBody DownloadPdfReq downloadPdfReq, // NOSONAR
			HttpServletResponse response) {// NOSONAR
		try {

			msgService.getMessage(Constant.DEC_API);

			Resource resource = null;
			boolean processReturn = false;
			StringBuilder modifiedTemplate = new StringBuilder("");
			StringBuilder pdfFileLoc = new StringBuilder("");
			StringBuilder mainHtml = new StringBuilder("");
			String modifiedTemplateTemp = "";
			InputStream inputStream = null;
			String pdfFileLocTemp = "";
			String mainHtmlTemp = "";
			String subFolder = "";
			boolean isPdfCreated = false;

			try {
				String guidName = UUID.randomUUID().toString().replaceAll("-", ""); // NOSONAR
				subFolder = guidName + File.separator;
				List<AttachFileResp> downloadableFiles = new ArrayList<>();

				String[] formNoList = downloadPdfReq.getMultipleFormNo().split(",");
				for (String FormNo : formNoList) {
					if (!StringUtils.isEmpty(FormNo)) {

						modifiedTemplate = new StringBuilder("");
						pdfFileLoc = new StringBuilder("");
						mainHtml = new StringBuilder("");

						downloadPdfReq.setFormNo(Long.parseLong(FormNo));
						processReturn = emailService.downloadPdfAndHtmlReport(downloadPdfReq, pdfFileLoc,
								modifiedTemplate, mainHtml, subFolder);

						if (processReturn) {
							modifiedTemplateTemp = modifiedTemplate.toString();
							pdfFileLocTemp = pdfFileLoc.toString();
							mainHtmlTemp = mainHtml.toString();
							FileUtils.writeStringToFile(new File(modifiedTemplateTemp), mainHtmlTemp,
									StandardCharsets.UTF_8);

							utility.generatePDF(modifiedTemplateTemp, pdfFileLocTemp);
							FileUtils.deleteQuietly(new File(modifiedTemplateTemp));

							AttachFileResp attachFileResp = new AttachFileResp();
							attachFileResp.setDownloadedFile(new File(pdfFileLocTemp));
							attachFileResp.setRenameFile(FilenameUtils.getName(pdfFileLocTemp));
							downloadableFiles.add(attachFileResp);
							isPdfCreated = true;
						}
					}
				}

				if (isPdfCreated) {
					Map<String, String> configList = utility.getConfigList(
							"ZIPF_NAME,ZIP_EXTRAC_FLDR,FILETMPL,ZIPF_NAME_MISCELLANEOUS,ZIPF_NAME_CONNECTIVITY");
					String zipfileName = "";
					if ("CNVF".equalsIgnoreCase(downloadPdfReq.getAbbreviation())) {
						zipfileName = configList.get("ZIPF_NAME_CONNECTIVITY");
					} else if ("CFRM".equalsIgnoreCase(downloadPdfReq.getAbbreviation())
							|| "TRRF".equalsIgnoreCase(downloadPdfReq.getAbbreviation())) {
						zipfileName = configList.get("ZIPF_NAME_MISCELLANEOUS");
					} else {
						zipfileName = configList.get("ZIPF_NAME");
					}
					File zipFile = zip4jUtility.zipMultipleFiles(downloadableFiles,
							configList.get("FILETMPL") + File.separator + subFolder, zipfileName,
							configList.get("ZIP_EXTRAC_FLDR"), configList);

					resource = new UrlResource(zipFile.toURI());

					response.setContentType("application/octet-stream");
					response.setHeader("Content-Disposition", String.format("inline; filename=\"%s\"",
							StringUtils.replace(resource.getFilename(), "%20", " ")));
					response.setContentLength((int) resource.getFile().length());
					inputStream = resource.getInputStream();
					FileCopyUtils.copy(inputStream, response.getOutputStream());

				} else {
					response.setContentType("application/octet-stream");
					response.setHeader("Content-Disposition",
							String.format("inline; filename=\"" + "Document_Not_Found.pdf" + "\""));
					ClassLoader classLoader = getClass().getClassLoader();
					InputStream is = classLoader.getResourceAsStream("Document_Not_Found.pdf");

					FileCopyUtils.copy(is, response.getOutputStream());

				}

				try {
					IOUtils.close(inputStream);
					IOUtils.close(response.getOutputStream());
					if (resource != null) {
						utility.permitFileAndFolder(resource.getFile());
					}
				} catch (IOException e) {// NOSONAR
					logger.error("Exception occurred while closing resources or permitting file/folder {}",
							e.getMessage());
				}

			} catch (

			IOException e) {
				logger.error("Exception occurred while closing resources or permitting file/folder", e);
			}
			return null; // NOSONAR
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	@PostMapping(path = "/PrintPage", consumes = "application/json", produces = "application/json")
	ResponseEntity<String> printPage(@RequestBody ActionFormRequestParams actionFormRequestParams,
			HttpServletResponse response) throws SQLException, IOException {
		try {

			msgService.getMessage(Constant.DEC_API);

			boolean processReturn = false;
			StringBuilder modifiedTemplate = new StringBuilder("");
			StringBuilder pdfFileLoc = new StringBuilder("");
			StringBuilder mainHtml = new StringBuilder("");

			processReturn = actionFormServiceImpl.printPage(actionFormRequestParams, pdfFileLoc, modifiedTemplate,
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

			} catch (IOException e) {
				logger.error("Exception occurred while closing resources or permitting file/folder", e);
			}
			return null; // NOSONAR
		} finally {
			Constant.getMessageMap().clear();
		}

	}

}
