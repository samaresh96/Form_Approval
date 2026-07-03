/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 
 * 
 * Date: 31-December-2025 Class: LoginResponse.java Purpose:LoginResponse model
 *
 */
public class LoginResponse {
	@JsonProperty("isSuccess")
	private boolean isValid;
	private int resultCode;
	private String message;
	private String userName;
	@JsonProperty("loggedInUserID")
	private long loggedInUserId;
	private Map<String, String> configList;

	public LoginResponse() {
	}

	public LoginResponse(boolean isValid, int resultCode, String message, String userName, long loggedInUserId,
			Map<String, String> configList) {
		this.isValid = isValid;
		this.resultCode = resultCode;
		this.message = message;
		this.userName = userName;
		this.loggedInUserId = loggedInUserId;

		this.configList = configList;
	}

	public boolean isValid() {
		return isValid;
	}

	public void setValid(boolean valid) {
		isValid = valid;
	}

	public int getResultCode() {
		return resultCode;
	}

	public void setResultCode(int resultCode) {
		this.resultCode = resultCode;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public long getLoggedInUserId() {
		return loggedInUserId;
	}

	public void setLoggedInUserId(long loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	public Map<String, String> getConfigList() {
		return configList;
	}

	public void setConfigList(Map<String, String> configList) {
		this.configList = configList;
	}

	@Override
	public String toString() {
		return "LoginResponse [isValid=" + isValid + ", resultCode=" + resultCode + ", message=" + message
				+ ", userName=" + userName + ", loggedInUserId=" + loggedInUserId + ", configList=" + configList + "]";
	}

}
