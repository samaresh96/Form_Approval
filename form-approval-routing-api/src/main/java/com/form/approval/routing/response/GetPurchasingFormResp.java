/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetPurchasingFormResp {

	private long formNo;
	private long formId;
	private String formTitle;
	private String rationale;
	private String recommendation;
	private long routeId;
	private long organisedBy;
	private int locationId;
	private String resolutionType;
	private int initiatedBy;
	private String initiatedByName;
	private String intitiatedOn;
	private int currentHolder;
	private String formStatus;
	private String fundStatus;
	private String resubmittedStatus;
	private String updatedOn;

	public GetPurchasingFormResp() {
	}

	public GetPurchasingFormResp(long formNo, long formId, String formTitle, String rationale, String recommendation,
			long routeId, long organisedBy, int locationId, String resolutionType, int initiatedBy,
			String initiatedByName, String intitiatedOn, int currentHolder, String formStatus, String fundStatus,
			String resubmittedStatus, String updatedOn) {

		this.formNo = formNo;
		this.formId = formId;
		this.formTitle = formTitle;
		this.rationale = rationale;
		this.recommendation = recommendation;
		this.routeId = routeId;
		this.organisedBy = organisedBy;
		this.locationId = locationId;
		this.resolutionType = resolutionType;
		this.initiatedBy = initiatedBy;
		this.initiatedByName = initiatedByName;
		this.intitiatedOn = intitiatedOn;
		this.currentHolder = currentHolder;
		this.formStatus = formStatus;
		this.fundStatus = fundStatus;
		this.resubmittedStatus = resubmittedStatus;
		this.updatedOn = updatedOn;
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
	 * @return the rationale
	 */
	public String getRationale() {
		return rationale;
	}

	/**
	 * @param rationale the rationale to set
	 */
	public void setRationale(String rationale) {
		this.rationale = rationale;
	}

	/**
	 * @return the recommendation
	 */
	public String getRecommendation() {
		return recommendation;
	}

	/**
	 * @param recommendation the recommendation to set
	 */
	public void setRecommendation(String recommendation) {
		this.recommendation = recommendation;
	}

	/**
	 * @return the routeId
	 */
	public long getRouteId() {
		return routeId;
	}

	/**
	 * @param routeId the routeId to set
	 */
	public void setRouteId(long routeId) {
		this.routeId = routeId;
	}

	/**
	 * @return the organisedBy
	 */
	public long getOrganisedBy() {
		return organisedBy;
	}

	/**
	 * @param organisedBy the organisedBy to set
	 */
	public void setOrganisedBy(long organisedBy) {
		this.organisedBy = organisedBy;
	}

	/**
	 * @return the locationId
	 */
	public int getLocationId() {
		return locationId;
	}

	/**
	 * @param locationId the locationId to set
	 */
	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	/**
	 * @return the resolutionType
	 */
	public String getResolutionType() {
		return resolutionType;
	}

	/**
	 * @param resolutionType the resolutionType to set
	 */
	public void setResolutionType(String resolutionType) {
		this.resolutionType = resolutionType;
	}

	/**
	 * @return the initiatedBy
	 */
	public int getInitiatedBy() {
		return initiatedBy;
	}

	/**
	 * @param initiatedBy the initiatedBy to set
	 */
	public void setInitiatedBy(int initiatedBy) {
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
	 * @return the intitiatedOn
	 */
	public String getIntitiatedOn() {
		return intitiatedOn;
	}

	/**
	 * @param intitiatedOn the intitiatedOn to set
	 */
	public void setIntitiatedOn(String intitiatedOn) {
		this.intitiatedOn = intitiatedOn;
	}

	/**
	 * @return the currentHolder
	 */
	public int getCurrentHolder() {
		return currentHolder;
	}

	/**
	 * @param currentHolder the currentHolder to set
	 */
	public void setCurrentHolder(int currentHolder) {
		this.currentHolder = currentHolder;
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
	 * @return the fundStatus
	 */
	public String getFundStatus() {
		return fundStatus;
	}

	/**
	 * @param fundStatus the fundStatus to set
	 */
	public void setFundStatus(String fundStatus) {
		this.fundStatus = fundStatus;
	}

	/**
	 * @return the resubmittedStatus
	 */
	public String getResubmittedStatus() {
		return resubmittedStatus;
	}

	/**
	 * @param resubmittedStatus the resubmittedStatus to set
	 */
	public void setResubmittedStatus(String resubmittedStatus) {
		this.resubmittedStatus = resubmittedStatus;
	}

	/**
	 * @return the updatedOn
	 */
	public String getUpdatedOn() {
		return updatedOn;
	}

	/**
	 * @param updatedOn the updatedOn to set
	 */
	public void setUpdatedOn(String updatedOn) {
		this.updatedOn = updatedOn;
	}

	@Override
	public String toString() {
		return "GetPurchasingFormResp [formNo=" + formNo + ", formId=" + formId + ", formTitle=" + formTitle
				+ ", rationale=" + rationale + ", recommendation=" + recommendation + ", routeId=" + routeId
				+ ", organisedBy=" + organisedBy + ", locationId=" + locationId + ", resolutionType=" + resolutionType
				+ ", initiatedBy=" + initiatedBy + ", initiatedByName=" + initiatedByName + ", intitiatedOn="
				+ intitiatedOn + ", currentHolder=" + currentHolder + ", formStatus=" + formStatus + ", fundStatus="
				+ fundStatus + ", resubmittedStatus=" + resubmittedStatus + ", updatedOn=" + updatedOn + "]";
	}

}
