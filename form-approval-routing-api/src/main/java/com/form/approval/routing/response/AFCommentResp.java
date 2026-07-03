/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AFCommentResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<AFCommentDataResp> actionFormCmntList;

	public AFCommentResp() {
	}

	public AFCommentResp(boolean success, String message, String accessedOn,
			List<AFCommentDataResp> actionFormCmntList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.actionFormCmntList = actionFormCmntList;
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

	public List<AFCommentDataResp> getActionFormCmntList() {
		return actionFormCmntList;
	}

	public void setActionFormCmntList(List<AFCommentDataResp> actionFormCmntList) {
		this.actionFormCmntList = actionFormCmntList;
	}

	@Override
	public String toString() {
		return "AFCommentResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", actionFormCmntList=" + actionFormCmntList + "]";
	}

}
