/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetConnectivityFormResp {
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

	public GetConnectivityFormResp() {

	}

	public GetConnectivityFormResp(long formNo, long formId, long routingNo, String formType, String formTitle,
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
		this.previousReviewDatetime = previousReviewDatetime;
		this.receivedDatetime = receivedDatetime;
		this.finalizedDatetime = finalizedDatetime;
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

	public long getRoutingNo() {
		return routingNo;
	}

	public void setRoutingNo(long routingNo) {
		this.routingNo = routingNo;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	public String getFormTitle() {
		return formTitle;
	}

	public void setFormTitle(String formTitle) {
		this.formTitle = formTitle;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public long getInitiatedBy() {
		return initiatedBy;
	}

	public void setInitiatedBy(long initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	public String getInitiatedByName() {
		return initiatedByName;
	}

	public void setInitiatedByName(String initiatedByName) {
		this.initiatedByName = initiatedByName;
	}

	public String getStatusAbbrev() {
		return statusAbbrev;
	}

	public void setStatusAbbrev(String statusAbbrev) {
		this.statusAbbrev = statusAbbrev;
	}

	public String getFormStatus() {
		return formStatus;
	}

	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	public String getSubmittedDateTime() {
		return submittedDateTime;
	}

	public void setSubmittedDateTime(String submittedDateTime) {
		this.submittedDateTime = submittedDateTime;
	}

	public String getPreviousReviewDatetime() {
		return previousReviewDatetime;
	}

	public void setPreviousReviewDatetime(String previousReviewDatetime) {
		this.previousReviewDatetime = previousReviewDatetime;
	}

	public String getReceivedDatetime() {
		return receivedDatetime;
	}

	public void setReceivedDatetime(String receivedDatetime) {
		this.receivedDatetime = receivedDatetime;
	}

	public String getFinalizedDatetime() {
		return finalizedDatetime;
	}

	public void setFinalizedDatetime(String finalizedDatetime) {
		this.finalizedDatetime = finalizedDatetime;
	}

	@Override
	public String toString() {
		return "GetConnectivityFormResp [formNo=" + formNo + ", formId=" + formId + ", routingNo=" + routingNo
				+ ", formType=" + formType + ", formTitle=" + formTitle + ", summary=" + summary + ", initiatedBy="
				+ initiatedBy + ", initiatedByName=" + initiatedByName + ", statusAbbrev=" + statusAbbrev
				+ ", formStatus=" + formStatus + ", submittedDateTime=" + submittedDateTime
				+ ", previousReviewDatetime=" + previousReviewDatetime + ", receivedDatetime=" + receivedDatetime
				+ ", finalizedDatetime=" + finalizedDatetime + "]";
	}

}
