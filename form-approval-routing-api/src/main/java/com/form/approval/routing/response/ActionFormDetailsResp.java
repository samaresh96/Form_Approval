/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class ActionFormDetailsResp {
	private long afNo;
	private long routingNo;
	private long formId;
	private String afType;
	private String afAbbrev;
	private String afTitle;
	private String afInitiator;
	private String afStatus;
	private String submittedDatetime;
	private String finalizedDatetime;
	private String receivedDatetime;
	private long currentHolder;
	private long initiatedBy;
	private String afStatusAbbrev;
	private String previousReviewedDatetime;

	public ActionFormDetailsResp() {

	}

	public ActionFormDetailsResp(long afNo, long routingNo, long formId, String afType, String afAbbrev, String afTitle,
			String afInitiator, String afStatus, String submittedDatetime, String finalizedDatetime,
			String previousReviewedDatetime, String receivedDatetime, long currentHolder, long initiatedBy,
			String afStatusAbbrev) {

		this.afNo = afNo;
		this.routingNo = routingNo;
		this.formId = formId;
		this.afType = afType;
		this.afAbbrev = afAbbrev;
		this.afTitle = afTitle;
		this.afInitiator = afInitiator;
		this.afStatus = afStatus;
		this.submittedDatetime = submittedDatetime;
		this.finalizedDatetime = finalizedDatetime;
		this.receivedDatetime = receivedDatetime;
		this.currentHolder = currentHolder;
		this.initiatedBy = initiatedBy;
		this.afStatusAbbrev = afStatusAbbrev;
		this.previousReviewedDatetime = previousReviewedDatetime;
	}

	public long getAfNo() {
		return afNo;
	}

	public void setAfNo(long afNo) {
		this.afNo = afNo;
	}

	public long getRoutingNo() {
		return routingNo;
	}

	public void setRoutingNo(long routingNo) {
		this.routingNo = routingNo;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	public String getAfType() {
		return afType;
	}

	public void setAfType(String afType) {
		this.afType = afType;
	}

	public String getAfAbbrev() {
		return afAbbrev;
	}

	public void setAfAbbrev(String afAbbrev) {
		this.afAbbrev = afAbbrev;
	}

	public String getAfTitle() {
		return afTitle;
	}

	public void setAfTitle(String afTitle) {
		this.afTitle = afTitle;
	}

	public String getAfInitiator() {
		return afInitiator;
	}

	public void setAfInitiator(String afInitiator) {
		this.afInitiator = afInitiator;
	}

	public String getAfStatus() {
		return afStatus;
	}

	public void setAfStatus(String afStatus) {
		this.afStatus = afStatus;
	}

	public String getSubmittedDatetime() {
		return submittedDatetime;
	}

	public void setSubmittedDatetime(String submittedDatetime) {
		this.submittedDatetime = submittedDatetime;
	}

	public String getFinalizedDatetime() {
		return finalizedDatetime;
	}

	public void setFinalizedDatetime(String finalizedDatetime) {
		this.finalizedDatetime = finalizedDatetime;
	}

	public String getReceivedDatetime() {
		return receivedDatetime;
	}

	public void setReceivedDatetime(String receivedDatetime) {
		this.receivedDatetime = receivedDatetime;
	}

	public long getCurrentHolder() {
		return currentHolder;
	}

	public void setCurrentHolder(long currentHolder) {
		this.currentHolder = currentHolder;
	}

	public long getInitiatedBy() {
		return initiatedBy;
	}

	public void setInitiatedBy(long initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	public String getAfStatusAbbrev() {
		return afStatusAbbrev;
	}

	public void setAfStatusAbbrev(String afStatusAbbrev) {
		this.afStatusAbbrev = afStatusAbbrev;
	}

	public String getPreviousReviewedDatetime() {
		return previousReviewedDatetime;
	}

	public void setPreviousReviewedDatetime(String previousReviewedDatetime) {
		this.previousReviewedDatetime = previousReviewedDatetime;
	}

	@Override
	public String toString() {
		return "ActionFormDetailsResp [afNo=" + afNo + ", routingNo=" + routingNo + ", formId=" + formId + ", afType="
				+ afType + ", afAbbrev=" + afAbbrev + ", afTitle=" + afTitle + ", afInitiator=" + afInitiator
				+ ", afStatus=" + afStatus + ", submittedDatetime=" + submittedDatetime + ", finalizedDatetime="
				+ finalizedDatetime + ", receivedDatetime=" + receivedDatetime + ", currentHolder=" + currentHolder
				+ ", initiatedBy=" + initiatedBy + ", afStatusAbbrev=" + afStatusAbbrev + ", previousReviewedDatetime="
				+ previousReviewedDatetime + "]";
	}

}
