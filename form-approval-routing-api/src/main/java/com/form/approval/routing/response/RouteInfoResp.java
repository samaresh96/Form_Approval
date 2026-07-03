/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RouteInfoResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<UserResponse> userList;
	private List<UserRouteListResponse> existingRouteList;
	private List<LookupDetails> lookupList;
	private List<UserRouteListResp> userRouteList;
	private List<UserRouteDetailListResp> allRouteList;
	private List<ApprvRouteListResp> apprvRouteList;

	public RouteInfoResp() {

	}

	public RouteInfoResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<UserResponse> userList, List<UserRouteListResponse> existingRouteList, List<LookupDetails> lookupList,
			List<UserRouteListResp> userRouteList, List<UserRouteDetailListResp> allRouteList,
			List<ApprvRouteListResp> apprvRouteList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.userList = userList;
		this.existingRouteList = existingRouteList;
		this.lookupList = lookupList;
		this.userRouteList = userRouteList;
		this.allRouteList = allRouteList;
		this.apprvRouteList = apprvRouteList;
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

	public Map<?, ?> getConfigList() {
		return configList;
	}

	public void setConfigList(Map<?, ?> configList) {
		this.configList = configList;
	}

	public List<UserResponse> getUserList() {
		return userList;
	}

	public void setUserList(List<UserResponse> userList) {
		this.userList = userList;
	}

	public List<UserRouteListResponse> getExistingRouteList() {
		return existingRouteList;
	}

	public void setxistingRouteList(List<UserRouteListResponse> existingRouteList) {
		this.existingRouteList = existingRouteList;
	}

	public List<LookupDetails> getLookupList() {
		return lookupList;
	}

	public void setLookupList(List<LookupDetails> lookupList) {
		this.lookupList = lookupList;
	}

	public List<UserRouteListResp> getUserRouteList() {
		return userRouteList;
	}

	public void setUserRouteList(List<UserRouteListResp> userRouteList) {
		this.userRouteList = userRouteList;
	}

	public List<UserRouteDetailListResp> getAllRouteList() {
		return allRouteList;
	}

	public void setAllRouteList(List<UserRouteDetailListResp> allRouteList) {
		this.allRouteList = allRouteList;
	}

	public List<ApprvRouteListResp> getApprvRouteList() {
		return apprvRouteList;
	}

	public void setApprvRouteList(List<ApprvRouteListResp> apprvRouteList) {
		this.apprvRouteList = apprvRouteList;
	}

	@Override
	public String toString() {
		return "RouteInfoResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", userList=" + userList + ", existingRouteList=" + existingRouteList
				+ ", lookupList=" + lookupList + ", userRouteList=" + userRouteList + ", allRouteList=" + allRouteList
				+ ", apprvRouteList=" + apprvRouteList + "]";
	}

}
