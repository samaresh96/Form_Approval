/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DeleteDocResponse implements Serializable {

	private static final long serialVersionUID = -9178689987701243049L;

	@JsonProperty("isSuccess")
	private boolean isSuccess;
	private String message;

	public DeleteDocResponse() {
	}

	public DeleteDocResponse(boolean isSuccess, String message) {
		this.isSuccess = isSuccess;
		this.message = message;
	}

	public boolean isSuccess() {
		return isSuccess;
	}

	public void setSuccess(boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public String toString() {
		return "DeleteDocResponse [isSuccess=" + isSuccess + ", message=" + message + "]";
	}

}
