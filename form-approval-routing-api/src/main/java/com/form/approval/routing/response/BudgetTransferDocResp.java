/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class BudgetTransferDocResp {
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

	public BudgetTransferDocResp() {
	}

	public BudgetTransferDocResp(long id, long formNo, String originalFileName, String originalFileExtn,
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

	/**
	 * @return the id
	 */
	public long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(long id) {
		this.id = id;
	}

	/**
	 * @return the formNo
	 */
	public long getFormNo() {
		return formNo;
	}

	/**
	 * @param formNo the formNo to set
	 */
	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	/**
	 * @return the originalFileName
	 */
	public String getOriginalFileName() {
		return originalFileName;
	}

	/**
	 * @param originalFileName the originalFileName to set
	 */
	public void setOriginalFileName(String originalFileName) {
		this.originalFileName = originalFileName;
	}

	/**
	 * @return the originalFileExtn
	 */
	public String getOriginalFileExtn() {
		return originalFileExtn;
	}

	/**
	 * @param originalFileExtn the originalFileExtn to set
	 */
	public void setOriginalFileExtn(String originalFileExtn) {
		this.originalFileExtn = originalFileExtn;
	}

	/**
	 * @return the originalFileSize
	 */
	public double getOriginalFileSize() {
		return originalFileSize;
	}

	/**
	 * @param originalFileSize the originalFileSize to set
	 */
	public void setOriginalFileSize(double originalFileSize) {
		this.originalFileSize = originalFileSize;
	}

	/**
	 * @return the encryptedFileGuid
	 */
	public String getEncryptedFileGuid() {
		return encryptedFileGuid;
	}

	/**
	 * @param encryptedFileGuid the encryptedFileGuid to set
	 */
	public void setEncryptedFileGuid(String encryptedFileGuid) {
		this.encryptedFileGuid = encryptedFileGuid;
	}

	/**
	 * @return the fileStorageInd
	 */
	public String getFileStorageInd() {
		return fileStorageInd;
	}

	/**
	 * @param fileStorageInd the fileStorageInd to set
	 */
	public void setFileStorageInd(String fileStorageInd) {
		this.fileStorageInd = fileStorageInd;
	}

	/**
	 * @return the uploadedOn
	 */
	public String getUploadedOn() {
		return uploadedOn;
	}

	/**
	 * @param uploadedOn the uploadedOn to set
	 */
	public void setUploadedOn(String uploadedOn) {
		this.uploadedOn = uploadedOn;
	}

	/**
	 * @return the uploadedBy
	 */
	public long getUploadedBy() {
		return uploadedBy;
	}

	/**
	 * @param uploadedBy the uploadedBy to set
	 */
	public void setUploadedBy(long uploadedBy) {
		this.uploadedBy = uploadedBy;
	}

	/**
	 * @return the uploadedByName
	 */
	public String getUploadedByName() {
		return uploadedByName;
	}

	/**
	 * @param uploadedByName the uploadedByName to set
	 */
	public void setUploadedByName(String uploadedByName) {
		this.uploadedByName = uploadedByName;
	}

	@Override
	public String toString() {
		return "BudgetTransferDocResp [id=" + id + ", formNo=" + formNo + ", originalFileName=" + originalFileName
				+ ", originalFileExtn=" + originalFileExtn + ", originalFileSize=" + originalFileSize
				+ ", encryptedFileGuid=" + encryptedFileGuid + ", fileStorageInd=" + fileStorageInd + ", uploadedOn="
				+ uploadedOn + ", uploadedBy=" + uploadedBy + ", uploadedByName=" + uploadedByName + "]";
	}

}
