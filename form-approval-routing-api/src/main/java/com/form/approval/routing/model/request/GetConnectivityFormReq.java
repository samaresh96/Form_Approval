/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetConnectivityFormReq {

	private long formNo;
	private String configKeys;
	private String routeType;
	private String loggedInUserId;
	private String lookupType;
	private String userType;

	public GetConnectivityFormReq() {
	}

	public GetConnectivityFormReq(long formNo, String configKeys, String routeType, String loggedInUserId,
			String lookupType, String userType) {
		this.formNo = formNo;
		this.configKeys = configKeys;
		this.routeType = routeType;
		this.loggedInUserId = loggedInUserId;
		this.lookupType = lookupType;
		this.userType = userType;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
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

	public String getLookupType() {
		return lookupType;
	}

	public void setLookupType(String lookupType) {
		this.lookupType = lookupType;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	@Override
	public String toString() {
		return "GetConnectivityFormReq [formNo=" + formNo + ", configKeys=" + configKeys + ", routeType=" + routeType
				+ ", loggedInUserId=" + loggedInUserId + ", lookupType=" + lookupType + ", userType=" + userType + "]";
	}

}
