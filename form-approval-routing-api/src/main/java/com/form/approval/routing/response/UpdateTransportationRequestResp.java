/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.form.approval.routing.model.request.EmailPoolReq;

public class UpdateTransportationRequestResp {

	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private long id;
	@JsonIgnore
	private List<EmailPoolReq> emailPoolList;

	public UpdateTransportationRequestResp() {
	}

	public UpdateTransportationRequestResp(boolean success, String message, String accessedOn, long id) {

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

	public List<EmailPoolReq> getEmailPoolList() {
		return emailPoolList;
	}

	public void setEmailPoolList(List<EmailPoolReq> emailPoolList) {
		this.emailPoolList = emailPoolList;
	}

	@Override
	public String toString() {
		return "UpdateTransportationRequestResp [success=" + success + ", message=" + message + ", accessedOn="
				+ accessedOn + ", id=" + id + ", emailPoolList=" + emailPoolList + "]";
	}

}
