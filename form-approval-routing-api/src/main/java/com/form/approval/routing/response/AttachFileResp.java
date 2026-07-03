/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.io.File;

public class AttachFileResp {
	private long id;
	private long formId;
	private long formNo;
	private String fileName;
	private String fileIndicator;
	private String fileExtn;
	private String fileGuid;
	private String renameFile;
	private File downloadedFile;
	private int documentType;

	public AttachFileResp() {

	}

	public AttachFileResp(String renameFile, File downloadedFile) {
		this.renameFile = renameFile;
		this.downloadedFile = downloadedFile;
	}

	public AttachFileResp(long id, long formId, long formNo, String fileName, String fileIndicator, String fileExtn,
			String fileGuid, String renameFile, int documentType) {

		this.id = id;
		this.formId = formId;
		this.formNo = formNo;
		this.fileName = fileName;
		this.fileIndicator = fileIndicator;
		this.fileExtn = fileExtn;
		this.fileGuid = fileGuid;
		this.renameFile = renameFile;
		this.documentType = documentType;
	}

	public String getFileExtn() {
		return fileExtn;
	}

	public void setFileExtn(String fileExtn) {
		this.fileExtn = fileExtn;
	}

	public String getFileGuid() {
		return fileGuid;
	}

	public void setFileGuid(String fileGuid) {
		this.fileGuid = fileGuid;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileIndicator() {
		return fileIndicator;
	}

	public void setFileIndicator(String fileIndicator) {
		this.fileIndicator = fileIndicator;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public File getDownloadedFile() {
		return downloadedFile;
	}

	public void setDownloadedFile(File downloadedFile) {
		this.downloadedFile = downloadedFile;
	}

	public String getRenameFile() {
		return renameFile;
	}

	public void setRenameFile(String renameFile) {
		this.renameFile = renameFile;
	}

	public int getDocumentType() {
		return documentType;
	}

	public void setDocumentType(int documentType) {
		this.documentType = documentType;
	}

	@Override
	public String toString() {
		return "AttachFileResp [id=" + id + ", formId=" + formId + ", formNo=" + formNo + ", fileName=" + fileName
				+ ", fileIndicator=" + fileIndicator + ", fileExtn=" + fileExtn + ", fileGuid=" + fileGuid
				+ ", renameFile=" + renameFile + ", downloadedFile=" + downloadedFile + ", documentType=" + documentType
				+ "]";
	}

}
