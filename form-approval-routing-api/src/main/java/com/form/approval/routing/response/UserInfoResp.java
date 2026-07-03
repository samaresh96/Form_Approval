/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserInfoResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<UserResponse> userList;
	private List<GetUserDetailsResp> userDetails;
	private List<LookupDetails> lookupList;
	private List<Locations> locationList;
	private Map<?, ?> configList;

	public UserInfoResp() {

	}

	public UserInfoResp(boolean success, String message, String accessedOn, List<UserResponse> userList,
			List<GetUserDetailsResp> userDetails, List<LookupDetails> lookupList, List<Locations> locationList,
			Map<?, ?> configList) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.userList = userList;
		this.userDetails = userDetails;
		this.lookupList = lookupList;
		this.locationList = locationList;
		this.configList = configList;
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

	public List<UserResponse> getUserList() {
		return userList;
	}

	public void setUserList(List<UserResponse> userList) {
		this.userList = userList;
	}

	public List<GetUserDetailsResp> getUserDetails() {
		return userDetails;
	}

	public void setUserDetails(List<GetUserDetailsResp> userDetails) {
		this.userDetails = userDetails;
	}

	public List<LookupDetails> getLookupList() {
		return lookupList;
	}

	public void setLookupList(List<LookupDetails> lookupList) {
		this.lookupList = lookupList;
	}

	public List<Locations> getLocationList() {
		return locationList;
	}

	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
	}

	public Map<?, ?> getConfigList() {
		return configList;
	}

	public void setConfigList(Map<?, ?> configList) {
		this.configList = configList;
	}

	@Override
	public String toString() {
		return "UserInfoResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", userList=" + userList + ", userDetails=" + userDetails + ", lookupList=" + lookupList
				+ ", locationList=" + locationList + ", configList=" + configList + "]";
	}

}
