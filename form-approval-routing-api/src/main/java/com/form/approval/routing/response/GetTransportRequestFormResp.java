/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetTransportRequestFormResp {

	private long tfNo;
	private long formId;
	private long routeId;
	private String formType;
	private String tfTitle;
	private String summary;
	private long initiatedBy;
	private String initiatedByName;
	private String status;
	private String submittedDatetime;
	private String previousReviewDatetime;
	private String receivedDatetime;
	private String finalizeDatetime;
	private String statusAbbrev;

	public GetTransportRequestFormResp() {
	}

	public GetTransportRequestFormResp(long tfNo, long formId, long routeId, String formType, String tfTitle,
			String summary, long initiatedBy, String initiatedByName, String status, String submittedDatetime,
			String previousReviewDatetime, String receivedDatetime, String finalizeDatetime, String statusAbbrev) {

		this.tfNo = tfNo;
		this.formId = formId;
		this.routeId = routeId;
		this.formType = formType;
		this.tfTitle = tfTitle;
		this.summary = summary;
		this.initiatedBy = initiatedBy;
		this.initiatedByName = initiatedByName;
		this.status = status;
		this.submittedDatetime = submittedDatetime;
		this.previousReviewDatetime = previousReviewDatetime;
		this.receivedDatetime = receivedDatetime;
		this.finalizeDatetime = finalizeDatetime;
		this.statusAbbrev = statusAbbrev;
	}

	public long getTfNo() {
		return tfNo;
	}

	public void setTfNo(long tfNo) {
		this.tfNo = tfNo;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	public long getRouteId() {
		return routeId;
	}

	public void setRouteId(long routeId) {
		this.routeId = routeId;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	public String getTfTitle() {
		return tfTitle;
	}

	public void setTfTitle(String tfTitle) {
		this.tfTitle = tfTitle;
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

	public String getStatusAbbrev() {
		return statusAbbrev;
	}

	public void setStatusAbbrev(String statusAbbrev) {
		this.statusAbbrev = statusAbbrev;
	}

	@Override
	public String toString() {
		return "GetTransportRequestFormResp [tfNo=" + tfNo + ", formId=" + formId + ", routeId=" + routeId
				+ ", formType=" + formType + ", tfTitle=" + tfTitle + ", summary=" + summary + ", initiatedBy="
				+ initiatedBy + ", initiatedByName=" + initiatedByName + ", status=" + status + ", submittedDatetime="
				+ submittedDatetime + ", previousReviewDatetime=" + previousReviewDatetime + ", receivedDatetime="
				+ receivedDatetime + ", finalizeDatetime=" + finalizeDatetime + ", statusAbbrev=" + statusAbbrev + "]";
	}

}
