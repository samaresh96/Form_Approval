/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetBudgetTransferFormInfoResp {
	private long formNo;
	private long routingNo;
	private long formId;
	private String formType;
	private String formAbbrev;
	private String formTitle;
	private long routingId;
	private String routeName;
	private String budgetTransferDatetime;
	private int contCenter;
	private String locationName;
	private String requestor;
	private String justification;
	private long initiatedBy;
	private String initiatedByName;
	private String initiatedOn;
	private long currentHolder;
	private String formStatus;
	private String formStatusName;
	private String fundStatus;
	private String fundStatusName;
	private String resubmittedStatus;
	private String updatedOn;
	private String previousReviewDatetime;
	private String receivedDatetime;
	private String finalizedDatetime;
	private String rejectionReason;

	public GetBudgetTransferFormInfoResp() {
	}

	public GetBudgetTransferFormInfoResp(long formNo, long routingNo, long formId, String formType, String formAbbrev,
			String formTitle, long routingId, String routeName, String budgetTransferDatetime, int contCenter,
			String locationName, String requestor, String justification, long initiatedBy, String initiatedByName,
			String initiatedOn, long currentHolder, String formStatus, String formStatusName, String fundStatus,
			String fundStatusName, String resubmittedStatus, String updatedOn, String previousReviewDatetime,
			String receivedDatetime, String finalizedDatetime, String rejectionReason) {
		this.formNo = formNo;
		this.formId = formId;
		this.routingNo = routingNo;
		this.formType = formType;
		this.formAbbrev = formAbbrev;
		this.formTitle = formTitle;
		this.routingId = routingId;
		this.routeName = routeName;
		this.budgetTransferDatetime = budgetTransferDatetime;
		this.contCenter = contCenter;
		this.locationName = locationName;
		this.requestor = requestor;
		this.justification = justification;
		this.initiatedBy = initiatedBy;
		this.initiatedByName = initiatedByName;
		this.initiatedOn = initiatedOn;
		this.currentHolder = currentHolder;
		this.formStatus = formStatus;
		this.formStatusName = formStatusName;
		this.fundStatus = fundStatus;
		this.fundStatusName = fundStatusName;
		this.resubmittedStatus = resubmittedStatus;
		this.updatedOn = updatedOn;
		this.finalizedDatetime = finalizedDatetime;
		this.previousReviewDatetime = previousReviewDatetime;
		this.receivedDatetime = receivedDatetime;
		this.rejectionReason = rejectionReason;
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

	public String getFormStatusName() {
		return formStatusName;
	}

	public void setFormStatusName(String formStatusName) {
		this.formStatusName = formStatusName;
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

	public long getRoutingId() {
		return routingId;
	}

	public void setRoutingId(long routingId) {
		this.routingId = routingId;
	}

	public String getRouteName() {
		return routeName;
	}

	public void setRouteName(String routeName) {
		this.routeName = routeName;
	}

	public String getBudgetTransferDatetime() {
		return budgetTransferDatetime;
	}

	public void setBudgetTransferDatetime(String budgetTransferDatetime) {
		this.budgetTransferDatetime = budgetTransferDatetime;
	}

	public int getContCenter() {
		return contCenter;
	}

	public void setContCenter(int contCenter) {
		this.contCenter = contCenter;
	}

	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public String getRequestor() {
		return requestor;
	}

	public void setRequestor(String requestor) {
		this.requestor = requestor;
	}

	public String getJustification() {
		return justification;
	}

	public void setJustification(String justification) {
		this.justification = justification;
	}

	public String getInitiatedOn() {
		return initiatedOn;
	}

	public void setInitiatedOn(String initiatedOn) {
		this.initiatedOn = initiatedOn;
	}

	public long getCurrentHolder() {
		return currentHolder;
	}

	public void setCurrentHolder(long currentHolder) {
		this.currentHolder = currentHolder;
	}

	public String getFundStatus() {
		return fundStatus;
	}

	public void setFundStatus(String fundStatus) {
		this.fundStatus = fundStatus;
	}

	public String getResubmittedStatus() {
		return resubmittedStatus;
	}

	public void setResubmittedStatus(String resubmittedStatus) {
		this.resubmittedStatus = resubmittedStatus;
	}

	public String getUpdatedOn() {
		return updatedOn;
	}

	public void setUpdatedOn(String updatedOn) {
		this.updatedOn = updatedOn;
	}

	public String getFormAbbrev() {
		return formAbbrev;
	}

	public void setFormAbbrev(String formAbbrev) {
		this.formAbbrev = formAbbrev;
	}

	public String getFundStatusName() {
		return fundStatusName;
	}

	public void setFundStatusName(String fundStatusName) {
		this.fundStatusName = fundStatusName;
	}

	public String getRejectionReason() {
		return rejectionReason;
	}

	public void setRejectionReason(String rejectionReason) {
		this.rejectionReason = rejectionReason;
	}

	@Override
	public String toString() {
		return "GetBudgetTransferFormInfoResp [formNo=" + formNo + ", routingNo=" + routingNo + ", formId=" + formId
				+ ", formType=" + formType + ", formAbbrev=" + formAbbrev + ", formTitle=" + formTitle + ", routingId="
				+ routingId + ", routeName=" + routeName + ", budgetTransferDatetime=" + budgetTransferDatetime
				+ ", contCenter=" + contCenter + ", locationName=" + locationName + ", requestor=" + requestor
				+ ", justification=" + justification + ", initiatedBy=" + initiatedBy + ", initiatedByName="
				+ initiatedByName + ", initiatedOn=" + initiatedOn + ", currentHolder=" + currentHolder
				+ ", formStatus=" + formStatus + ", formStatusName=" + formStatusName + ", fundStatus=" + fundStatus
				+ ", fundStatusName=" + fundStatusName + ", resubmittedStatus=" + resubmittedStatus + ", updatedOn="
				+ updatedOn + ", previousReviewDatetime=" + previousReviewDatetime + ", receivedDatetime="
				+ receivedDatetime + ", finalizedDatetime=" + finalizedDatetime + ", rejectionReason=" + rejectionReason
				+ "]";
	}

}
