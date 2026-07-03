/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.controller;

import java.io.InputStream;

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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.DeleteDocumentReq;
import com.form.approval.routing.model.request.FormDocumentReq;
import com.form.approval.routing.response.DeleteDocResponse;
import com.form.approval.routing.service.IFileUploadService;
import com.form.approval.routing.service.MessageServiceImpl;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@RestController
public class FileUploadController {

	private final Logger logger = LogManager.getLogger(FileUploadController.class);
	private IFileUploadService uploadService;
	private MessageServiceImpl messageService;
	private Utility utility;

	@Autowired
	public FileUploadController(IFileUploadService uploadService, MessageServiceImpl messageService, Utility utility) {
		this.uploadService = uploadService;
		this.messageService = messageService;
		this.utility = utility;
	}

	@PostMapping(path = "/UploadFormDocument", produces = "application/json")
	public ResponseEntity<FormDocumentReq> fileUpload(@RequestParam("file") MultipartFile file,
			@RequestParam("formNo") long formNo, @RequestParam("formId") long formId, // FormId of form table
			@RequestParam("documentType") int documentType, // documentype of form table
			@RequestParam("fileOriginalName") String fileOriginalName,
			@RequestParam(name = "loggedInUserId", required = false) String loggedInuserId,
			@RequestParam("documentSize") String documentSize,
			@RequestParam(name = "abbreviation", required = false) String abbreviation) {
		try {
			messageService.getMessage(Constant.FUA_API);

			FormDocumentReq formDocReq = new FormDocumentReq(formNo, formId, documentType, fileOriginalName,
					loggedInuserId, abbreviation);

			FormDocumentReq response = uploadService.uploadAndParseFile(file, formDocReq);

			return new ResponseEntity<FormDocumentReq>(response, HttpStatus.OK);

		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@GetMapping(path = "/GetFormDocument", produces = "application/json")
	public ResponseEntity<String> downloadFile(@RequestParam(name = "id", required = false) Long id,
			@RequestParam(name = "formNo", required = false) Long formNo,
			@RequestParam(name = "formAbbreviation", required = false) String formAbbreviation,
			HttpServletResponse response) {

		try {
			Resource resource = uploadService.getFilesForDownload(id, formNo, formAbbreviation);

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

	@PostMapping(path = "/DeleteFormDocument", consumes = "application/json", produces = "application/json")
	public ResponseEntity<DeleteDocResponse> deleteFormDocument(@RequestBody DeleteDocumentReq deleteDocumentReq) {
		try {
			messageService.getMessage(Constant.FUA_API);

			DeleteDocResponse response = uploadService.deleteFormDocument(deleteDocumentReq);

			return new ResponseEntity<>(response, HttpStatus.OK);

		} finally {
			Constant.getMessageMap().clear();
		}
	}

}
