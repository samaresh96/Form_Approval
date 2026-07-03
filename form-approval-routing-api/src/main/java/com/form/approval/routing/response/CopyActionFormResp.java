/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CopyActionFormResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private long id;

	private ActionFormDetailsFinalResp actionFormDetailsFinalResp;

	public CopyActionFormResp() {
	}

	public CopyActionFormResp(boolean success, String message, String accessedOn, long id) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.id = id;
	}

	public CopyActionFormResp(boolean success, String message, String accessedOn, long id,
			ActionFormDetailsFinalResp actionFormDetailsFinalResp) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.id = id;
		this.actionFormDetailsFinalResp = actionFormDetailsFinalResp;
	}

	/**
	 * @return the success
	 */
	public boolean isSuccess() {
		return success;
	}

	/**
	 * @param success the success to set
	 */
	public void setSuccess(boolean success) {
		this.success = success;
	}

	/**
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * @param message the message to set
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * @return the accessedOn
	 */
	public String getAccessedOn() {
		return accessedOn;
	}

	/**
	 * @param accessedOn the accessedOn to set
	 */
	public void setAccessedOn(String accessedOn) {
		this.accessedOn = accessedOn;
	}

	/**
	 * @return the id
	 */
	public long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(long id) {
		this.id = id;
	}

	public ActionFormDetailsFinalResp getActionFormDetailsFinalResp() {
		return actionFormDetailsFinalResp;
	}

	public void setActionFormDetailsFinalResp(ActionFormDetailsFinalResp actionFormDetailsFinalResp) {
		this.actionFormDetailsFinalResp = actionFormDetailsFinalResp;
	}

	@Override
	public String toString() {
		return "CopyActionFormResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", id=" + id + ", actionFormDetailsFinalResp=" + actionFormDetailsFinalResp + "]";
	}

}
