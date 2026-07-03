/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateExtraCompFormDetailsResp {
	
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private List<Long> updateId;
	
	public UpdateExtraCompFormDetailsResp() {
		
	}
	
	public UpdateExtraCompFormDetailsResp(boolean success, String message, List<Long> updateId) {
		this.success = success;
		this.message = message;
		this.updateId = updateId;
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
	public List<Long> getUpdateId() {
		return updateId;
	}
	public void setUpdateId(List<Long> updateId) {
		this.updateId = updateId;
	}
	
	@Override
	public String toString() {
		return "UpdateExtraCompFormDetailsResp [success=" + success + ", message=" + message + ", updateId=" + updateId
				+ "]";
	}

}
