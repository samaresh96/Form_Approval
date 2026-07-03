/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetBudgetTransferFormResp {
	private long formNo;
	private long formId;
	private long routingNo;
	private String formType;
	private String formTitle;
	private String summary;
	private long initiatedBy;
	private String initiatedByName;
	private String statusAbbrev;
	private String formStatus;
	private String submittedDateTime;
	private String previousReviewDatetime;
	private String receivedDatetime;
	private String finalizedDatetime;

	public GetBudgetTransferFormResp() {
	}

	public GetBudgetTransferFormResp(long formNo, long formId, long routingNo, String formType, String formTitle,
			String summary, long initiatedBy, String initiatedByName, String statusAbbrev, String formStatus,
			String submittedDateTime, String previousReviewDatetime, String receivedDatetime,
			String finalizedDatetime) {
		this.formNo = formNo;
		this.formId = formId;
		this.routingNo = routingNo;
		this.formType = formType;
		this.formTitle = formTitle;
		this.summary = summary;
		this.initiatedBy = initiatedBy;
		this.initiatedByName = initiatedByName;
		this.statusAbbrev = statusAbbrev;
		this.formStatus = formStatus;
		this.submittedDateTime = submittedDateTime;
		this.finalizedDatetime = finalizedDatetime;
		this.previousReviewDatetime = previousReviewDatetime;
		this.receivedDatetime = receivedDatetime;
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
	 * @return the routingNo
	 */
	public long getRoutingNo() {
		return routingNo;
	}

	/**
	 * @param routingNo the routingNo to set
	 */
	public void setRoutingNo(long routingNo) {
		this.routingNo = routingNo;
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
	 * @return the formTitle
	 */
	public String getFormTitle() {
		return formTitle;
	}

	/**
	 * @param formTitle the formTitle to set
	 */
	public void setFormTitle(String formTitle) {
		this.formTitle = formTitle;
	}

	/**
	 * @return the initiatedBy
	 */
	public long getInitiatedBy() {
		return initiatedBy;
	}

	/**
	 * @param initiatedBy the initiatedBy to set
	 */
	public void setInitiatedBy(long initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	/**
	 * @return the initiatedByName
	 */
	public String getInitiatedByName() {
		return initiatedByName;
	}

	/**
	 * @param initiatedByName the initiatedByName to set
	 */
	public void setInitiatedByName(String initiatedByName) {
		this.initiatedByName = initiatedByName;
	}

	public String getStatusAbbrev() {
		return statusAbbrev;
	}

	public void setStatusAbbrev(String statusAbbrev) {
		this.statusAbbrev = statusAbbrev;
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
	 * @return the finalizedDatetime
	 */
	public String getFinalizedDatetime() {
		return finalizedDatetime;
	}

	/**
	 * @param finalizedDatetime the finalizedDatetime to set
	 */
	public void setFinalizedDatetime(String finalizedDatetime) {
		this.finalizedDatetime = finalizedDatetime;
	}

	/**
	 * @return the previousReviewDatetime
	 */
	public String getPreviousReviewDatetime() {
		return previousReviewDatetime;
	}

	/**
	 * @param previousReviewDatetime the previousReviewDatetime to set
	 */
	public void setPreviousReviewDatetime(String previousReviewDatetime) {
		this.previousReviewDatetime = previousReviewDatetime;
	}

	/**
	 * @return the receivedDatetime
	 */
	public String getReceivedDatetime() {
		return receivedDatetime;
	}

	/**
	 * @param receivedDatetime the receivedDatetime to set
	 */
	public void setReceivedDatetime(String receivedDatetime) {
		this.receivedDatetime = receivedDatetime;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public String getSubmittedDateTime() {
		return submittedDateTime;
	}

	public void setSubmittedDateTime(String submittedDateTime) {
		this.submittedDateTime = submittedDateTime;
	}

	@Override
	public String toString() {
		return "GetBudgetTransferFormResp [formNo=" + formNo + ", formId=" + formId + ", routingNo=" + routingNo
				+ ", formType=" + formType + ", formTitle=" + formTitle + ", summary=" + summary + ", initiatedBy="
				+ initiatedBy + ", initiatedByName=" + initiatedByName + ", statusAbbrev=" + statusAbbrev
				+ ", formStatus=" + formStatus + ", submittedDateTime=" + submittedDateTime
				+ ", previousReviewDatetime=" + previousReviewDatetime + ", receivedDatetime=" + receivedDatetime
				+ ", finalizedDatetime=" + finalizedDatetime + "]";
	}

}
