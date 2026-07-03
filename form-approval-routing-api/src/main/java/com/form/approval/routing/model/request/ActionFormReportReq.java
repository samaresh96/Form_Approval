/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class ActionFormReportReq {
	private String formStatus;
	private long formId;
	private String startDate;
	private String endDate;
	private String formType;
	private String description;

	public ActionFormReportReq() {
	}

	public ActionFormReportReq(String formStatus, long formId, String startDate, String endDate, String formType) {
		this.formStatus = formStatus;
		this.formId = formId;
		this.startDate = startDate;
		this.endDate = endDate;
		this.formType = formType;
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

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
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

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "ActionFormReportReq [formStatus=" + formStatus + ", formId=" + formId + ", startDate=" + startDate
				+ ", endDate=" + endDate + ", formType=" + formType + ", description=" + description + "]";
	}

}
