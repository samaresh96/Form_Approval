/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AllRouteDetailsResp {

	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<AllRouteListResp> allRouteList;
	private long totalCount;

	public AllRouteDetailsResp() {
	}

	public AllRouteDetailsResp(boolean success, String message, String accessedOn, List<AllRouteListResp> allRouteList,
			long totalCount) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.allRouteList = allRouteList;
		this.totalCount = totalCount;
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

	public List<AllRouteListResp> getAllRouteList() {
		return allRouteList;
	}

	public void setAllRouteList(List<AllRouteListResp> allRouteList) {
		this.allRouteList = allRouteList;
	}

	public long getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(long totalCount) {
		this.totalCount = totalCount;
	}

	@Override
	public String toString() {
		return "AllRouteDetailsResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", allRouteList=" + allRouteList + ", totalCount=" + totalCount + "]";
	}

}
