/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import java.util.List;

public class UpdateTravelFormReq {
	private String indicator;
	private long formNo;
	private long formId;
	private String formTitle;
	private String rationale;
	private String recommendation;
	private long routeId;
	private String organisedBy;
	private int locationId;
	private String resolutionType;
	private String initiatedBy;
	private String formStatus;
	private List<UpdateTravelDetailsReq> travelFormDetails;

	public UpdateTravelFormReq() {

	}

	public UpdateTravelFormReq(String indicator, long formNo, long formId, String formTitle, String rationale,
			String recommendation, long routeId, String organisedBy, int locationId, String resolutionType,
			String initiatedBy, String formStatus, List<UpdateTravelDetailsReq> travelFormDetails) {

		this.indicator = indicator;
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
		this.formStatus = formStatus;
		this.travelFormDetails = travelFormDetails;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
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

	public String getFormTitle() {
		return formTitle;
	}

	public void setFormTitle(String formTitle) {
		this.formTitle = formTitle;
	}

	public String getRationale() {
		return rationale;
	}

	public void setRationale(String rationale) {
		this.rationale = rationale;
	}

	public String getRecommendation() {
		return recommendation;
	}

	public void setRecommendation(String recommendation) {
		this.recommendation = recommendation;
	}

	public long getRouteId() {
		return routeId;
	}

	public void setRouteId(long routeId) {
		this.routeId = routeId;
	}

	public String getOrganisedBy() {
		return organisedBy;
	}

	public void setOrganisedBy(String organisedBy) {
		this.organisedBy = organisedBy;
	}

	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	public String getResolutionType() {
		return resolutionType;
	}

	public void setResolutionType(String resolutionType) {
		this.resolutionType = resolutionType;
	}

	public String getInitiatedBy() {
		return initiatedBy;
	}

	public void setInitiatedBy(String initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	public String getFormStatus() {
		return formStatus;
	}

	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	public List<UpdateTravelDetailsReq> getTravelFormDetails() {
		return travelFormDetails;
	}

	public void setTravelFormDetails(List<UpdateTravelDetailsReq> travelFormDetails) {
		this.travelFormDetails = travelFormDetails;
	}

	@Override
	public String toString() {
		return "UpdateTravelFormReq [indicator=" + indicator + ", formNo=" + formNo + ", formId=" + formId
				+ ", formTitle=" + formTitle + ", rationale=" + rationale + ", recommendation=" + recommendation
				+ ", routeId=" + routeId + ", organisedBy=" + organisedBy + ", locationId=" + locationId
				+ ", resolutionType=" + resolutionType + ", initiatedBy=" + initiatedBy + ", formStatus=" + formStatus
				+ ", travelFormDetails=" + travelFormDetails + "]";
	}

}
