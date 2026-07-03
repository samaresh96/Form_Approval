/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class ExtracompReportFormNo {
	private long formNo;
	private String locationId;

	public ExtracompReportFormNo() {

	}

	public ExtracompReportFormNo(long formNo, String locationId) {
		this.formNo = formNo;
		this.locationId = locationId;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	

	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	@Override
	public String toString() {
		return "ExtracompReportFormNo [formNo=" + formNo + ", locationId=" + locationId + "]";
	}

}
