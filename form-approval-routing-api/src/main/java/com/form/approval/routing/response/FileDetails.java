/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class FileDetails {

	private long id;
	private long formNo;
	private long formId;
	private int documentType;
	private String originalFileName;
	private String originalFileExtn;
	private double originalFileSize;
	private String encryptedFileGuid;
	private String fileStorageInd;
	private String uploadedOn;
	private long uploadedBy;
	private String uploadedByName;
	private String subfolder;

	public FileDetails() {
	}

	public FileDetails(long id, long formNo, long formId, int documentType, String originalFileName,
			String originalFileExtn, double originalFileSize, String encryptedFileGuid, String fileStorageInd,
			String uploadedOn, long uploadedBy, String uploadedByName,String subfolder) {
		this.id = id;
		this.formNo = formNo;
		this.formId = formId;
		this.documentType = documentType;
		this.originalFileName = originalFileName;
		this.originalFileExtn = originalFileExtn;
		this.originalFileSize = originalFileSize;
		this.encryptedFileGuid = encryptedFileGuid;
		this.fileStorageInd = fileStorageInd;
		this.uploadedOn = uploadedOn;
		this.uploadedBy = uploadedBy;
		this.uploadedByName = uploadedByName;
		this.subfolder = subfolder;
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

	public double getOriginalFileSize() {
		return originalFileSize;
	}

	public void setOriginalFileSize(double originalFileSize) {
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

	public String getUploadedByName() {
		return uploadedByName;
	}

	public void setUploadedByName(String uploadedByName) {
		this.uploadedByName = uploadedByName;
	}

	public int getDocumentType() {
		return documentType;
	}

	public void setDocumentType(int documentType) {
		this.documentType = documentType;
	}

	public String getSubfolder() {
		return subfolder;
	}

	public void setSubfolder(String subfolder) {
		this.subfolder = subfolder;
	}

	@Override
	public String toString() {
		return "FileDetails [id=" + id + ", formNo=" + formNo + ", formId=" + formId + ", documentType=" + documentType
				+ ", originalFileName=" + originalFileName + ", originalFileExtn=" + originalFileExtn
				+ ", originalFileSize=" + originalFileSize + ", encryptedFileGuid=" + encryptedFileGuid
				+ ", fileStorageInd=" + fileStorageInd + ", uploadedOn=" + uploadedOn + ", uploadedBy=" + uploadedBy
				+ ", uploadedByName=" + uploadedByName + ", subfolder=" + subfolder + "]";
	}



}
