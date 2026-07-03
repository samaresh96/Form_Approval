/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LoginResp {

	private boolean valid;
	private int statusCode;
	@JsonProperty("loggedInUserId")
	private int loggedInUserId;
	@JsonProperty("loggedInUserName")
	private String loggedInUserName;
	@JsonProperty("loggedInUserType")
	private String loggedInUserType;
	@JsonProperty("loggedInUserUserID")
	private String loggedInUserUserId;
	@JsonProperty("loggedInUserTypeName")
	private String loggedInUserTypeName;
	@JsonProperty("loggedInUserEmail")
	private String loggedInUserEmail;
	@JsonProperty("loggedInPassword")
	private String loggedInPassword;
	private String alternateApproverIds;
	private String effectiveStartDate;
	private String effectiveEndDate;

	public LoginResp() {

	}

	public LoginResp(boolean valid, int statusCode, int loggedInUserId, String loggedInUserName,
			String loggedInUserType, String loggedInUserUserId, String loggedInUserTypeName, String loggedInUserEmail,
			String loggedInPassword, String alternateApproverIds, String effectiveStartDate, String effectiveEndDate) {

		this.valid = valid;
		this.statusCode = statusCode;
		this.loggedInUserId = loggedInUserId;
		this.loggedInUserName = loggedInUserName;
		this.loggedInUserType = loggedInUserType;
		this.loggedInUserUserId = loggedInUserUserId;
		this.loggedInUserTypeName = loggedInUserTypeName;
		this.loggedInUserEmail = loggedInUserEmail;
		this.loggedInPassword = loggedInPassword;
		this.alternateApproverIds = alternateApproverIds;
		this.effectiveStartDate = effectiveStartDate;
		this.effectiveEndDate = effectiveEndDate;

	}

	public boolean isValid() {
		return valid;
	}

	public int getStatusCode() {
		return statusCode;
	}

	public void setValid(boolean valid) {
		this.valid = valid;
	}

	public void setStatusCode(int statusCode) {
		this.statusCode = statusCode;
	}

	public int getLoggedInUserId() {
		return loggedInUserId;
	}

	public void setLoggedInUserId(int loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	public String getLoggedInUserName() {
		return loggedInUserName;
	}

	public void setLoggedInUserName(String loggedInUserName) {
		this.loggedInUserName = loggedInUserName;
	}

	public String getLoggedInUserType() {
		return loggedInUserType;
	}

	public void setLoggedInUserType(String loggedInUserType) {
		this.loggedInUserType = loggedInUserType;
	}

	public String getLoggedInUserUserId() {
		return loggedInUserUserId;
	}

	public void setLoggedInUserUserId(String loggedInUserUserId) {
		this.loggedInUserUserId = loggedInUserUserId;
	}

	public String getLoggedInUserTypeName() {
		return loggedInUserTypeName;
	}

	public void setLoggedInUserTypeName(String loggedInUserTypeName) {
		this.loggedInUserTypeName = loggedInUserTypeName;
	}

	public String getLoggedInUserEmail() {
		return loggedInUserEmail;
	}

	public void setLoggedInUserEmail(String loggedInUserEmail) {
		this.loggedInUserEmail = loggedInUserEmail;
	}

	public String getLoggedInPassword() {
		return loggedInPassword;
	}

	public void setLoggedInPassword(String loggedInPassword) {
		this.loggedInPassword = loggedInPassword;
	}

	public String getAlternateApproverIds() {
		return alternateApproverIds;
	}

	public void setAlternateApproverIds(String alternateApproverIds) {
		this.alternateApproverIds = alternateApproverIds;
	}

	public String getEffectiveStartDate() {
		return effectiveStartDate;
	}

	public void setEffectiveStartDate(String effectiveStartDate) {
		this.effectiveStartDate = effectiveStartDate;
	}

	public String getEffectiveEndDate() {
		return effectiveEndDate;
	}

	public void setEffectiveEndDate(String effectiveEndDate) {
		this.effectiveEndDate = effectiveEndDate;
	}

	@Override
	public String toString() {
		return "LoginResp [valid=" + valid + ", statusCode=" + statusCode + ", loggedInUserId=" + loggedInUserId
				+ ", loggedInUserName=" + loggedInUserName + ", loggedInUserType=" + loggedInUserType
				+ ", loggedInUserUserId=" + loggedInUserUserId + ", loggedInUserTypeName=" + loggedInUserTypeName
				+ ", loggedInUserEmail=" + loggedInUserEmail + ", loggedInPassword=" + loggedInPassword
				+ ", alternateApproverIds=" + alternateApproverIds + ", effectiveStartDate=" + effectiveStartDate
				+ ", effectiveEndDate=" + effectiveEndDate + "]";
	}

}
