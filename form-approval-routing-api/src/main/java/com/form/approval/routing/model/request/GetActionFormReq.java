/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GetActionFormReq {
	private long formId;
	private long formNo;
	private String userType;
	private String lookupTypes;
	private String configKeys;
	private String formInfoType;
	private String displayValue;

	@JsonProperty("isLocationList")
	private boolean locationList;
	@JsonProperty("isFormInfo")
	private boolean formInfo;
	@JsonProperty("isDetailList")
	private boolean details;
	private String routeType;
	@JsonProperty("loggedInUserId")
	private String loggedInUser;// input parameter

	public GetActionFormReq() {

	}

	public GetActionFormReq(long formId, long formNo, String userType, String lookupTypes, String configKeys,
			String formInfoType, String displayValue, boolean details, String routeType, String loggedInUser) {

		this.formId = formId;
		this.formNo = formNo;
		this.userType = userType;
		this.lookupTypes = lookupTypes;
		this.configKeys = configKeys;
		this.formInfoType = formInfoType;
		this.displayValue = displayValue;
		this.details = details;
		this.routeType = routeType;
		this.loggedInUser = loggedInUser;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getLookupTypes() {
		return lookupTypes;
	}

	public void setLookupTypes(String lookupTypes) {
		this.lookupTypes = lookupTypes;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	public String getFormInfoType() {
		return formInfoType;
	}

	public void setFormInfoType(String formInfoType) {
		this.formInfoType = formInfoType;
	}

	public String getDisplayValue() {
		return displayValue;
	}

	public void setDisplayValue(String displayValue) {
		this.displayValue = displayValue;
	}

	public boolean isDetails() {
		return details;
	}

	public void setDetails(boolean details) {
		this.details = details;
	}

	public boolean isLocationList() {
		return locationList;
	}

	public void setLocationList(boolean locationList) {
		this.locationList = locationList;
	}

	public boolean isFormInfo() {
		return formInfo;
	}

	public void setFormInfo(boolean formInfo) {
		this.formInfo = formInfo;
	}

	public String getRouteType() {
		return routeType;
	}

	public void setRouteType(String routeType) {
		this.routeType = routeType;
	}

	public String getLoggedInUser() {
		return loggedInUser;
	}

	public void setLoggedInUser(String loggedInUser) {
		this.loggedInUser = loggedInUser;
	}

	@Override
	public String toString() {
		return "GetActionFormReq [formId=" + formId + ", formNo=" + formNo + ", userType=" + userType + ", lookupTypes="
				+ lookupTypes + ", configKeys=" + configKeys + ", formInfoType=" + formInfoType + ", displayValue="
				+ displayValue + ", locationList=" + locationList + ", formInfo=" + formInfo + ", details=" + details
				+ ", routeType=" + routeType + ", loggedInUser=" + loggedInUser + "]";
	}

}
