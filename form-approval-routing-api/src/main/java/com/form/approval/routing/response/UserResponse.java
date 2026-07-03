/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class UserResponse {
	private long id;
	private String userId;
	private String userName;
	private String displayValue;
	private String usertype;
	private String description;

	public UserResponse() {

	}

	public UserResponse(long id, String userId, String userName, String displayValue, String usertype,
			String description) {

		this.id = id;
		this.userId = userId;
		this.userName = userName;
		this.displayValue = displayValue;
		this.usertype = usertype;
		this.description = description;
	}

	public long getId() {
		return id;
	}

	public String getUserId() {
		return userId;
	}

	public String getUserName() {
		return userName;
	}

	public String getDisplayValue() {
		return displayValue;
	}

	public void setDisplayValue(String displayValue) {
		this.displayValue = displayValue;
	}

	public void setId(long id) {
		this.id = id;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUsertype() {
		return usertype;
	}

	public void setUsertype(String usertype) {
		this.usertype = usertype;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "UserResponse [id=" + id + ", userId=" + userId + ", userName=" + userName + ", displayValue="
				+ displayValue + ", usertype=" + usertype + ", description=" + description + "]";
	}

}
