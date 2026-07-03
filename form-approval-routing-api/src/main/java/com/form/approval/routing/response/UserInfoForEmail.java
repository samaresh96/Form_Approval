/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class UserInfoForEmail {
	private long id;
	private String userId;
	private String userName;
	private String email;

	public UserInfoForEmail() {

	}

	public UserInfoForEmail(long id, String userId, String userName, String email) {

		this.id = id;
		this.userId = userId;
		this.userName = userName;
		this.email = email;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "UserInfoForEmail [id=" + id + ", userId=" + userId + ", userName=" + userName + ", email=" + email
				+ "]";
	}

}
