/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserInfoByIdResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<UserList> userList;
	@JsonProperty("isForgetLink")
	private boolean forgetLink;

	public UserInfoByIdResp() {
	}

	public UserInfoByIdResp(boolean success, String message, String accessedOn, List<UserList> userList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.userList = userList;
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

	public List<UserList> getUserList() {
		return userList;
	}

	public void setUserList(List<UserList> userList) {
		this.userList = userList;
	}

	public boolean isForgetLink() {
		return forgetLink;
	}

	public void setForgetLink(boolean forgetLink) {
		this.forgetLink = forgetLink;
	}

	@Override
	public String toString() {
		return "UserInfoByIdResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", userList=" + userList + ", forgetLink=" + forgetLink + "]";
	}

}
