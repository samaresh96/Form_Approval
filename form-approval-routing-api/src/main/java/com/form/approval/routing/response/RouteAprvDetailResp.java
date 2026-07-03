/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RouteAprvDetailResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<RouteAprvResp> routeAprvList;

	public RouteAprvDetailResp() {
	}

	public RouteAprvDetailResp(boolean success, String message, String accessedOn, List<RouteAprvResp> routeAprvList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.routeAprvList = routeAprvList;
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

	public List<RouteAprvResp> getRouteAprvList() {
		return routeAprvList;
	}

	public void setRouteAprvList(List<RouteAprvResp> routeAprvList) {
		this.routeAprvList = routeAprvList;
	}

	@Override
	public String toString() {
		return "RouteAprvDetailResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", routeAprvList=" + routeAprvList + "]";
	}

}
