/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LogInReq {
	private String userId;
	private String password;
	private String configKeys;
	@JsonProperty("impersonateUserID")
	private String impersonateUserId;
	private String lookupType;
	private String formInfoType;
	private String loginType;

	public LogInReq() {

	}

	public LogInReq(String userId, String password, String configKeys, String impersonateUserId, String lookupType,
			String formInfoType) {
		this.userId = userId;
		this.password = password;
		this.configKeys = configKeys;
		this.impersonateUserId = impersonateUserId;
		this.lookupType = lookupType;
		this.formInfoType = formInfoType;
	}

	public String getUserId() {
		return userId;
	}

	public String getPassword() {
		return password;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	public String getImpersonateUserId() {
		return impersonateUserId;
	}

	public void setImpersonateUserId(String impersonateUserId) {
		this.impersonateUserId = impersonateUserId;
	}

	public String getLookupType() {
		return lookupType;
	}

	public void setLookupType(String lookupType) {
		this.lookupType = lookupType;
	}

	public String getFormInfoType() {
		return formInfoType;
	}

	public void setFormInfoType(String formInfoType) {
		this.formInfoType = formInfoType;
	}

	public String getLoginType() {
		return loginType;
	}

	public void setLoginType(String loginType) {
		this.loginType = loginType;
	}

	@Override
	public String toString() {
		return "LogInReq [userId=" + userId + ", password=" + password + ", configKeys=" + configKeys
				+ ", impersonateUserId=" + impersonateUserId + ", lookupType=" + lookupType + ", formInfoType="
				+ formInfoType + ", loginType=" + loginType + "]";
	}

	
}
