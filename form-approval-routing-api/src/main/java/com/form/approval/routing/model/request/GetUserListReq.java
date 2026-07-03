/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetUserListReq {
	private String configKeys;
	private String userType;

	public GetUserListReq() {
	}

	public GetUserListReq(String configKeys, String userType) {
		this.configKeys = configKeys;
		this.userType = userType;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	@Override
	public String toString() {
		return "GetUserListReq [configKeys=" + configKeys + ", userType=" + userType + "]";
	}

}
