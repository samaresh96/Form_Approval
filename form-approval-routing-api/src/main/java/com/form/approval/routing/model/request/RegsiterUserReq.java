/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RegsiterUserReq {
	private String userType;
	private String userId;
	private String firstName;
	private String lastName;
	private int applicationId;
	private String email;
	private String indicator;
	private String otp;
	private String password;
	@JsonProperty("isReRegistered")
	private boolean reRegistered;

	public RegsiterUserReq() {

	}

	public RegsiterUserReq(String userType, String userId, String firstName, String lastName, int applicationId,
			String email, String indicator, String otp, String password) {
		this.userType = userType;
		this.userId = userId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.applicationId = applicationId;
		this.email = email;
		this.indicator = indicator;
		this.otp = otp;
		this.password = password;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public int getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(int applicationId) {
		this.applicationId = applicationId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public boolean isReRegistered() {
		return reRegistered;
	}

	public void setReRegistered(boolean reRegistered) {
		this.reRegistered = reRegistered;
	}

	@Override
	public String toString() {
		return "RegsiterUserReq [userType=" + userType + ", userId=" + userId + ", firstName=" + firstName
				+ ", lastName=" + lastName + ", applicationId=" + applicationId + ", email=" + email + ", indicator="
				+ indicator + ", otp=" + otp + ", password=" + password + ", reRegistered=" + reRegistered + "]";
	}

}
