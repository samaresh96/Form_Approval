/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class ExtraCompReportReq {
	private String formStatus;
	private String startDate;
	private String endDate;
	private String reportType;
	@JsonIgnore
	private long formNumber;

	public ExtraCompReportReq() {
	}

	public ExtraCompReportReq(String formStatus, String startDate, String endDate, String reportType, long formNumber) {
		this.formStatus = formStatus;
		this.startDate = startDate;
		this.endDate = endDate;
		this.reportType = reportType;
		this.formNumber = formNumber;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getFormStatus() {
		return formStatus;
	}

	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	public long getFormNumber() {
		return formNumber;
	}

	public void setFormNumber(long formNumber) {
		this.formNumber = formNumber;
	}

	public String getReportType() {
		return reportType;
	}

	public void setReportType(String reportType) {
		this.reportType = reportType;
	}

	@Override
	public String toString() {
		return "ExtraCompReportReq [formStatus=" + formStatus + ", startDate=" + startDate + ", endDate=" + endDate
				+ ", reportType=" + reportType + ", formNumber=" + formNumber + "]";
	}

}
