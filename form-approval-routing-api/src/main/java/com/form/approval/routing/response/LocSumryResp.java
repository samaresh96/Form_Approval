/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LocSumryResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<GetLocSumryResp> locationList;

	public LocSumryResp() {
	}

	public LocSumryResp(boolean success, String message, String accessedOn, List<GetLocSumryResp> locationList) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.locationList = locationList;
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

	public List<GetLocSumryResp> getLocationList() {
		return locationList;
	}

	public void setLocationList(List<GetLocSumryResp> locationList) {
		this.locationList = locationList;
	}

	@Override
	public String toString() {
		return "LocSumryResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", locationList=" + locationList + "]";
	}

}
