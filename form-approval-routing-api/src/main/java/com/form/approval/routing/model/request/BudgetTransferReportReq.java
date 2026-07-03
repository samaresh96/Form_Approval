/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class BudgetTransferReportReq {
	private String formStatus;
	private long formId;
	private String startFinalizedDate;
	private String endFinalizedDate;
	private String formType;

	public BudgetTransferReportReq() {
	}

	public BudgetTransferReportReq(String formStatus, long formId, String startFinalizedDate, String endFinalizedDate,
			String formType) {
		this.formStatus = formStatus;
		this.formId = formId;
		this.startFinalizedDate = startFinalizedDate;
		this.endFinalizedDate = endFinalizedDate;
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

	/**
	 * @return the formId
	 */
	public long getFormId() {
		return formId;
	}

	/**
	 * @param formId the formId to set
	 */
	public void setFormId(long formId) {
		this.formId = formId;
	}

	/**
	 * @return the startFinalizedDate
	 */
	public String getStartFinalizedDate() {
		return startFinalizedDate;
	}

	/**
	 * @param startFinalizedDate the startFinalizedDate to set
	 */
	public void setStartFinalizedDate(String startFinalizedDate) {
		this.startFinalizedDate = startFinalizedDate;
	}

	/**
	 * @return the endFinalizedDate
	 */
	public String getEndFinalizedDate() {
		return endFinalizedDate;
	}

	/**
	 * @param endFinalizedDate the endFinalizedDate to set
	 */
	public void setEndFinalizedDate(String endFinalizedDate) {
		this.endFinalizedDate = endFinalizedDate;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	@Override
	public String toString() {
		return "BudgetTransferReportReq [formStatus=" + formStatus + ", formId=" + formId + ", startFinalizedDate="
				+ startFinalizedDate + ", endFinalizedDate=" + endFinalizedDate + ", formType=" + formType + "]";
	}

}
