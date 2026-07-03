/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class DownloadActionFormReq {
	private long formNo;
	private String abbreviation;

	public DownloadActionFormReq() {
	}

	public DownloadActionFormReq(long formNo, String abbreviation) {
		this.formNo = formNo;
		this.abbreviation = abbreviation;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public String getAbbreviation() {
		return abbreviation;
	}

	public void setAbbreviation(String abbreviation) {
		this.abbreviation = abbreviation;
	}

	@Override
	public String toString() {
		return "DownloadActionFormReq [formNo=" + formNo + ", abbreviation=" + abbreviation + "]";
	}

}
