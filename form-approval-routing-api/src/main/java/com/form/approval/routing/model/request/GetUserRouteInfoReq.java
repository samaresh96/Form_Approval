/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetUserRouteInfoReq {
	private long userId;
	private long routeId;
	private String configKeys;
	private String lookupType;
	private String userType;
	private String routeType;

	public GetUserRouteInfoReq() {

	}

	public GetUserRouteInfoReq(long userId, long routeId, String configKeys, String lookupType, String userType,
			String routeType) {
		this.userId = userId;
		this.routeId = routeId;
		this.configKeys = configKeys;
		this.lookupType = lookupType;
		this.userType = userType;
		this.routeType = routeType;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public long getRouteId() {
		return routeId;
	}

	public void setRouteId(long routeId) {
		this.routeId = routeId;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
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

	public String getRouteType() {
		return routeType;
	}

	public void setRouteType(String routeType) {
		this.routeType = routeType;
	}

	@Override
	public String toString() {
		return "GetUserRouteInfoReq [userId=" + userId + ", routeId=" + routeId + ", configKeys=" + configKeys
				+ ", lookupType=" + lookupType + ", userType=" + userType + ", routeType=" + routeType + "]";
	}

}
