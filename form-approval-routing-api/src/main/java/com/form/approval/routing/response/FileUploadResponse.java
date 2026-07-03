/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "isSuccess", "message", "guid", "uploadLocation" })
public class FileUploadResponse implements Serializable {

	private static final long serialVersionUID = -3587805073120950000L;

	private boolean isSuccess;
	private String message;

	private long id;
	private long formNo;
	private long formId;
	private String originalFileName;
	private String originalFileExtn;
	private Double originalFileSize;
	private String encryptedFileGuid;
	private String fileStorageInd;
	private String uploadedOn;
	private long uploadedBy;

	public FileUploadResponse() {

	}

	public FileUploadResponse(boolean isSuccess, String message) {

		this.isSuccess = isSuccess;
		this.message = message;
	}

	public FileUploadResponse(boolean isSuccess, String message, long id, long formNo, long formId,
			String originalFileName, String originalFileExtn, Double originalFileSize, String encryptedFileGuid,
			String fileStorageInd, String uploadedOn, long uploadedBy) {

		this.isSuccess = isSuccess;
		this.message = message;
		this.id = id;
		this.formNo = formNo;
		this.formId = formId;
		this.originalFileName = originalFileName;
		this.originalFileExtn = originalFileExtn;
		this.originalFileSize = originalFileSize;
		this.encryptedFileGuid = encryptedFileGuid;
		this.fileStorageInd = fileStorageInd;
		this.uploadedOn = uploadedOn;
		this.uploadedBy = uploadedBy;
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

	public Double getOriginalFileSize() {
		return originalFileSize;
	}

	public void setOriginalFileSize(Double originalFileSize) {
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

	public long getUploadedBy() {
		return uploadedBy;
	}

	public void setUploadedBy(long uploadedBy) {
		this.uploadedBy = uploadedBy;
	}

	@Override
	public String toString() {
		return "FileUploadResponse [isSuccess=" + isSuccess + ", message=" + message + ", id=" + id + ", formNo="
				+ formNo + ", formId=" + formId + ", originalFileName=" + originalFileName + ", originalFileExtn="
				+ originalFileExtn + ", originalFileSize=" + originalFileSize + ", encryptedFileGuid="
				+ encryptedFileGuid + ", fileStorageInd=" + fileStorageInd + ", uploadedOn=" + uploadedOn
				+ ", uploadedBy=" + uploadedBy + "]";
	}

}
