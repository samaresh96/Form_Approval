/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class AllAttchFileReq {

	private String formStatus;
	private String startFinalizedDate;
	private String endFinalizedDate;
	private String formAbbvr;
	@JsonIgnore
	private long formNo;
	@JsonIgnore
	private long formId;
	@JsonIgnore
	private String zipFileName;
	@JsonIgnore
	private String zipsubFolderName;

	public AllAttchFileReq(String formStatus, String startFinalizedDate, String endFinalizedDate, String formAbbvr,
			long formNo, long formId, String zipFileName, String zipsubFolderName) {

		this.formStatus = formStatus;
		this.startFinalizedDate = startFinalizedDate;
		this.endFinalizedDate = endFinalizedDate;
		this.formAbbvr = formAbbvr;
		this.formNo = formNo;
		this.formId = formId;
		this.zipFileName = zipFileName;
		this.zipsubFolderName = zipsubFolderName;

	}

	public AllAttchFileReq() {

	}

	public String getFormStatus() {
		return formStatus;
	}

	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	public String getStartFinalizedDate() {
		return startFinalizedDate;
	}

	public void setStartFinalizedDate(String startFinalizedDate) {
		this.startFinalizedDate = startFinalizedDate;
	}

	public String getEndFinalizedDate() {
		return endFinalizedDate;
	}

	public void setEndFinalizedDate(String endFinalizedDate) {
		this.endFinalizedDate = endFinalizedDate;
	}

	public String getFormAbbvr() {
		return formAbbvr;
	}

	public void setFormAbbvr(String formAbbvr) {
		this.formAbbvr = formAbbvr;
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

	public String getZipFileName() {
		return zipFileName;
	}

	public void setZipFileName(String zipFileName) {
		this.zipFileName = zipFileName;
	}

	public String getZipsubFolderName() {
		return zipsubFolderName;
	}

	public void setZipsubFolderName(String zipsubFolderName) {
		this.zipsubFolderName = zipsubFolderName;
	}

	@Override
	public String toString() {
		return "AllAttchFileReq [formStatus=" + formStatus + ", startFinalizedDate=" + startFinalizedDate
				+ ", endFinalizedDate=" + endFinalizedDate + ", formAbbvr=" + formAbbvr + ", formNo=" + formNo
				+ ", formId=" + formId + ", zipFileName=" + zipFileName + ", zipsubFolderName=" + zipsubFolderName
				+ "]";
	}

}
