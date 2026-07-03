/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UpAssignResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<UpcAssngResp> assignmentList;

	public UpAssignResp() {
	}

	public UpAssignResp(boolean success, String message, String accessedOn, List<UpcAssngResp> assignmentList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.assignmentList = assignmentList;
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

	public List<UpcAssngResp> getAssignmentList() {
		return assignmentList;
	}

	public void setAssignmentList(List<UpcAssngResp> assignmentList) {
		this.assignmentList = assignmentList;
	}

	@Override
	public String toString() {
		return "UpAssignResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", assingList=" + assignmentList + "]";
	}

}
