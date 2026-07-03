/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class ForgetPswReq {

	private String employeeId;
	private String firstName;
	private String emailId;
	private String configKeys;
	private String indicator;
	private String password;
	private String loginType;

	public ForgetPswReq() {

	}

	public ForgetPswReq(String employeeId, String firstName, String emailId, String configKeys, String indicator,
			String password, String loginType) {

		this.employeeId = employeeId;
		this.firstName = firstName;
		this.emailId = emailId;
		this.configKeys = configKeys;
		this.indicator = indicator;
		this.password = password;
		this.loginType = loginType;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getLoginType() {
		return loginType;
	}

	public void setLoginType(String loginType) {
		this.loginType = loginType;
	}

	@Override
	public String toString() {
		return "ForgetPswReq [employeeId=" + employeeId + ", firstName=" + firstName + ", emailId=" + emailId
				+ ", configKeys=" + configKeys + ", indicator=" + indicator + ", password=" + password + ", loginType="
				+ loginType + "]";
	}

}
