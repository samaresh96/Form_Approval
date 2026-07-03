/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class PersonalFormReq {
	private long id;
	private String userId;
	private String userType;
	private String lookupType;
	private String configKeys;
	private String displayValue;
	private long formNo;
	private String routeType;
	private String loggedInUserId;

	public PersonalFormReq() {

	}

	public PersonalFormReq(long id, String userId, String userType, String lookupType, String configKeys,
			String displayValue, long formNo, String routeType, String loggedInUserId) {

		this.id = id;
		this.userId = userId;
		this.userType = userType;
		this.lookupType = lookupType;
		this.configKeys = configKeys;
		this.displayValue = displayValue;
		this.formNo = formNo;
		this.routeType = routeType;
		this.loggedInUserId = loggedInUserId;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getLookupType() {
		return lookupType;
	}

	public void setLookupType(String lookupType) {
		this.lookupType = lookupType;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	public String getDisplayValue() {
		return displayValue;
	}

	public void setDisplayValue(String displayValue) {
		this.displayValue = displayValue;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public String getRouteType() {
		return routeType;
	}

	public void setRouteType(String routeType) {
		this.routeType = routeType;
	}

	public String getLoggedInUserId() {
		return loggedInUserId;
	}

	public void setLoggedInUserId(String loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	@Override
	public String toString() {
		return "PersonalFormReq [id=" + id + ", userId=" + userId + ", userType=" + userType + ", lookupType="
				+ lookupType + ", configKeys=" + configKeys + ", displayValue=" + displayValue + ", formNo=" + formNo
				+ ", routeType=" + routeType + ", loggedInUserId=" + loggedInUserId + "]";
	}

}
