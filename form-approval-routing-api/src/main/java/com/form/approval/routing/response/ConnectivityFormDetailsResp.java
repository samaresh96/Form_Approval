/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class ConnectivityFormDetailsResp {
	private long formNo;
	private long formId;
	private long routeNo;
	private String formType;
	private String title;
	private String summary;
	private long initiatedBy;
	private String initiatedByName;
	private String statusAbbrev;
	private String status;
	private String submittedDatetime;
	private String previousReviewDatetime;
	private String receivedDatetime;
	private String finalizeDatetime;

	public ConnectivityFormDetailsResp() {
	}

	public ConnectivityFormDetailsResp(long formNo, long formId, long routeNo, String formType, String title,
			String summary, long initiatedBy, String initiatedByName, String statusAbbrev, String status,
			String submittedDatetime, String previousReviewDatetime, String receivedDatetime, String finalizeDatetime) {
		this.formNo = formNo;
		this.formId = formId;
		this.routeNo = routeNo;
		this.formType = formType;
		this.title = title;
		this.summary = summary;
		this.initiatedBy = initiatedBy;
		this.initiatedByName = initiatedByName;
		this.statusAbbrev = statusAbbrev;
		this.status = status;
		this.submittedDatetime = submittedDatetime;
		this.previousReviewDatetime = previousReviewDatetime;
		this.receivedDatetime = receivedDatetime;
		this.finalizeDatetime = finalizeDatetime;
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

	public long getRouteNo() {
		return routeNo;
	}

	public void setRouteNo(long routeNo) {
		this.routeNo = routeNo;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getSubmittedDatetime() {
		return submittedDatetime;
	}

	public void setSubmittedDatetime(String submittedDatetime) {
		this.submittedDatetime = submittedDatetime;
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

	public String getFinalizeDatetime() {
		return finalizeDatetime;
	}

	public void setFinalizeDatetime(String finalizeDatetime) {
		this.finalizeDatetime = finalizeDatetime;
	}

	@Override
	public String toString() {
		return "ConnectivityFormDetailsResp [formNo=" + formNo + ", formId=" + formId + ", routeNo=" + routeNo
				+ ", formType=" + formType + ", title=" + title + ", summary=" + summary + ", initiatedBy="
				+ initiatedBy + ", initiatedByName=" + initiatedByName + ", statusAbbrev=" + statusAbbrev + ", status="
				+ status + ", submittedDatetime=" + submittedDatetime + ", previousReviewDatetime="
				+ previousReviewDatetime + ", receivedDatetime=" + receivedDatetime + ", finalizeDatetime="
				+ finalizeDatetime + "]";
	}

}
