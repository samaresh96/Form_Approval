/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class ConnectivityDocResp {
	private long id;
	private long formNo;
	private String originalFileName;
	private String originalFileExtn;
	private double originalFileSize;
	private String encryptedFileGuid;
	private String fileStorageInd;
	private String uploadedOn;
	private long uploadedBy;
	private String uploadedByName;

	public ConnectivityDocResp(long id, long formNo, String originalFileName, String originalFileExtn,
			double originalFileSize, String encryptedFileGuid, String fileStorageInd, String uploadedOn,
			long uploadedBy, String uploadedByName) {

		this.id = id;
		this.formNo = formNo;
		this.originalFileName = originalFileName;
		this.originalFileExtn = originalFileExtn;
		this.originalFileSize = originalFileSize;
		this.encryptedFileGuid = encryptedFileGuid;
		this.fileStorageInd = fileStorageInd;
		this.uploadedOn = uploadedOn;
		this.uploadedBy = uploadedBy;
		this.uploadedByName = uploadedByName;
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

	@Override
	public String toString() {
		return "ConnectivityDocResp [id=" + id + ", formNo=" + formNo + ", originalFileName=" + originalFileName
				+ ", originalFileExtn=" + originalFileExtn + ", originalFileSize=" + originalFileSize
				+ ", encryptedFileGuid=" + encryptedFileGuid + ", fileStorageInd=" + fileStorageInd + ", uploadedOn="
				+ uploadedOn + ", uploadedBy=" + uploadedBy + ", uploadedByName=" + uploadedByName + "]";
	}

}
