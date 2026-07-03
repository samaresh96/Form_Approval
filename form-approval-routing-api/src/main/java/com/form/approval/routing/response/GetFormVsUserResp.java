/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GetFormVsUserResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	List<FormVsUserResp> formVsUserList;

	public GetFormVsUserResp() {
	}

	public GetFormVsUserResp(boolean success, String message, String accessedOn, List<FormVsUserResp> formVsUserList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.formVsUserList = formVsUserList;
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

	public List<FormVsUserResp> getFormVsUserList() {
		return formVsUserList;
	}

	public void setFormVsUserList(List<FormVsUserResp> formVsUserList) {
		this.formVsUserList = formVsUserList;
	}

	@Override
	public String toString() {
		return "GetFormVsUserResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", formVsUserList=" + formVsUserList + "]";
	}

}
