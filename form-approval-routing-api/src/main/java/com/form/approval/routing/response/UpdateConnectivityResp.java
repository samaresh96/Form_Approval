/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateConnectivityResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private long id;

	public UpdateConnectivityResp() {
	}

	public UpdateConnectivityResp(boolean success, String message, String accessedOn, long id) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.id = id;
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

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "UpdateConnectivityResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", id=" + id + "]";
	}

}
