/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EmployeeInfoResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<EmployeeList> emmployeeList;

	@JsonProperty("isRegistered")
	private boolean registered;

	@JsonProperty("isForgetLink")
	private boolean forgetLink;

	public EmployeeInfoResp(boolean success, String message, String accessedOn, List<EmployeeList> emmployeeList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.emmployeeList = emmployeeList;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getAccessedOn() {
		return accessedOn;
	}

	public void setAccessedOn(String accessedOn) {
		this.accessedOn = accessedOn;
	}

	public List<EmployeeList> getEmmployeeList() {
		return emmployeeList;
	}

	public void setEmmployeeList(List<EmployeeList> emmployeeList) {
		this.emmployeeList = emmployeeList;
	}

	public boolean isRegistered() {
		return registered;
	}

	public void setRegistered(boolean registered) {
		this.registered = registered;
	}

	public boolean isForgetLink() {
		return forgetLink;
	}

	public void setForgetLink(boolean forgetLink) {
		this.forgetLink = forgetLink;
	}

	@Override
	public String toString() {
		return "EmployeeInfoResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", emmployeeList=" + emmployeeList + ", registered=" + registered + ", forgetLink=" + forgetLink
				+ "]";
	}

}
