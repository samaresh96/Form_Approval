/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CopyConnectivityForm {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private long id;

	private ConnectivityFormDetailsFinalResp connectivityFormDetailsResp;

	public CopyConnectivityForm() {
	}

	public CopyConnectivityForm(boolean success, String message, String accessedOn, long id) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.id = id;
	}

	public CopyConnectivityForm(boolean success, String message, String accessedOn, long id,
			ConnectivityFormDetailsFinalResp connectivityFormDetailsResp) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.id = id;
		this.connectivityFormDetailsResp = connectivityFormDetailsResp;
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

	public ConnectivityFormDetailsFinalResp getConnectivityFormDetailsResp() {
		return connectivityFormDetailsResp;
	}

	public void setConnectivityFormDetailsResp(ConnectivityFormDetailsFinalResp connectivityFormDetailsResp) {
		this.connectivityFormDetailsResp = connectivityFormDetailsResp;
	}

	@Override
	public String toString() {
		return "CopyConnectivityForm [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", id=" + id + ", connectivityFormDetailsResp=" + connectivityFormDetailsResp + "]";
	}

}
