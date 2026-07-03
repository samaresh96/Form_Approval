/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class PersonnelReportReq {
	private String formStatus;
	private String reportType;
	private String startDate;
	private String endDate;
	private boolean finalized;

	public PersonnelReportReq() {
	}

	public PersonnelReportReq(String formStatus, String reportType, String startDate, String endDate,
			boolean finalized) {
		this.formStatus = formStatus;
		this.reportType = reportType;
		this.startDate = startDate;
		this.endDate = endDate;
		this.finalized = finalized;
	}

	/**
	 * @return the formStatus
	 */
	public String getFormStatus() {
		return formStatus;
	}

	/**
	 * @param formStatus the formStatus to set
	 */
	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	/**
	 * @return the selectType
	 */
	public String getReportType() {
		return reportType;
	}

	/**
	 * @param selectType the selectType to set
	 */
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}

	/**
	 * @return the startDate
	 */
	public String getStartDate() {
		return startDate;
	}

	/**
	 * @param startDate the startDate to set
	 */
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	/**
	 * @return the endDate
	 */
	public String getEndDate() {
		return endDate;
	}

	/**
	 * @param endDate the endDate to set
	 */
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	/**
	 * @return the finalized
	 */
	public boolean isFinalized() {
		return finalized;
	}

	/**
	 * @param finalized the finalized to set
	 */
	public void setFinalized(boolean finalized) {
		this.finalized = finalized;
	}

	@Override
	public String toString() {
		return "PersonnelReportReq [formStatus=" + formStatus + ", reportType=" + reportType + ", startDate="
				+ startDate + ", endDate=" + endDate + ", finalized=" + finalized + "]";
	}

}
