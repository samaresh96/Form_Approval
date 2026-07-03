/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

public class FormDocumentReq {

	private long id;

	private long formNo; // input parameter
	private long formId;// input parameter
	private int documentType;// input parameter
	private String originalFileName;// input parameter
	private String abbreviation; // input parameter

	private String loggedInUser;// input parameter

	@JsonIgnore
	private String originalFileSize;
	@JsonIgnore
	private String originalFileExtn;
	@JsonIgnore
	private String encryptedFileGuid;
	@JsonIgnore
	private String fileStorageInd;
	@JsonIgnore
	private String uploadedOn;

	@JsonProperty("isSuccess")
	private boolean isSuccess;

	private String message;

	private String indicator;

	public FormDocumentReq() {

	}

	public FormDocumentReq(boolean isSuccess, String message) {
		this.isSuccess = isSuccess;
		this.message = message;
	}

	public FormDocumentReq(long formNo, long formId, int documentType, String originalFileName, String loggedInUser, String abbreviation) {
		this.formNo = formNo;
		this.formId = formId;
		this.documentType = documentType;
		this.originalFileName = originalFileName;
		this.loggedInUser = loggedInUser;
		this.abbreviation = abbreviation;
	}

	public FormDocumentReq(long id, long formNo, long formId, String originalFileName, String originalFileExtn,
			String originalFileSize, String encryptedFileGuid, String fileStorageInd, String uploadedOn,
			String loggedInUser, boolean isSuccess, String message) {

		this.id = id;
		this.formNo = formNo;
		this.formId = formId;
		this.originalFileName = originalFileName;
		this.originalFileExtn = originalFileExtn;
		this.originalFileSize = originalFileSize;
		this.encryptedFileGuid = encryptedFileGuid;
		this.fileStorageInd = fileStorageInd;
		this.uploadedOn = uploadedOn;
		this.loggedInUser = loggedInUser;
		this.isSuccess = isSuccess;
		this.message = message;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	public String getOriginalFileName() {
		return originalFileName;
	}

	public void setOriginalFileName(String originalFileName) {
		this.originalFileName = originalFileName;
	}

	public String getOriginalFileExtn() {
		return originalFileExtn;
	}

	public void setOriginalFileExtn(String originalFileExtn) {
		this.originalFileExtn = originalFileExtn;
	}

	public String getOriginalFileSize() {
		return originalFileSize;
	}

	public void setOriginalFileSize(String originalFileSize) {
		this.originalFileSize = originalFileSize;
	}

	public String getEncryptedFileGuid() {
		return encryptedFileGuid;
	}

	public void setEncryptedFileGuid(String encryptedFileGuid) {
		this.encryptedFileGuid = encryptedFileGuid;
	}

	public String getFileStorageInd() {
		return fileStorageInd;
	}

	public void setFileStorageInd(String fileStorageInd) {
		this.fileStorageInd = fileStorageInd;
	}

	public String getUploadedOn() {
		return uploadedOn;
	}

	public void setUploadedOn(String uploadedOn) {
		this.uploadedOn = uploadedOn;
	}

	public String getLoggedInUser() {
		return loggedInUser;
	}

	public void setLoggedInUser(String loggedInUser) {
		this.loggedInUser = loggedInUser;
	}

	public boolean isSuccess() {
		return isSuccess;
	}

	public void setSuccess(boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public int getDocumentType() {
		return documentType;
	}

	public void setDocumentType(int documentType) {
		this.documentType = documentType;
	}

	public String getAbbreviation() {
		return abbreviation;
	}

	public void setAbbreviation(String abbreviation) {
		this.abbreviation = abbreviation;
	}

	@Override
	public String toString() {
		return "FormDocumentReq [id=" + id + ", formNo=" + formNo + ", formId=" + formId + ", documentType="
				+ documentType + ", originalFileName=" + originalFileName + ", loggedInUser=" + loggedInUser
				+ ", originalFileSize=" + originalFileSize + ", originalFileExtn=" + originalFileExtn
				+ ", encryptedFileGuid=" + encryptedFileGuid + ", fileStorageInd=" + fileStorageInd + ", uploadedOn="
				+ uploadedOn + ", isSuccess=" + isSuccess + ", message=" + message + ", indicator=" + indicator + ", abbreviation=" + abbreviation + "]";
	}

}
