/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserListResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<UserResponse> userList;
	private Map<?, ?> configList;

	public UserListResp() {
	}

	public UserListResp(boolean success, String message, String accessedOn, List<UserResponse> userList,
			Map<?, ?> configList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.userList = userList;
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

	public Map<?, ?> getConfigList() {
		return configList;
	}

	public void setConfigList(Map<?, ?> configList) {
		this.configList = configList;
	}

	@Override
	public String toString() {
		return "UserListResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", userList=" + userList + ", configList=" + configList + "]";
	}

}
