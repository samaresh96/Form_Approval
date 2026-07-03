/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.sql.SQLException;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import com.form.approval.routing.model.request.DeleteDocumentReq;
import com.form.approval.routing.model.request.FormDocumentReq;
import com.form.approval.routing.response.DeleteDocResponse;

public interface IFileUploadService {
	FormDocumentReq uploadAndParseFile(MultipartFile file, FormDocumentReq regnDocument);

	DeleteDocResponse deleteDocumentData(int studentRegnDocId, String fileGuid, String fileStorageInd, String docType,
			String attachFileName, String form, boolean isDeleteFromDB, String abbreviation);

	Resource getFilesForDownload(long id, long formNo, String formAbbreviation) throws SQLException;

	DeleteDocResponse deleteFormDocument(DeleteDocumentReq deleteDocumentReq);
}
