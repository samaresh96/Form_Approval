/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserList {

	private long id;
	private String userId;
	private long employeeId;
	private String firstName;
	private String lastName;
	private String emailId;
	@JsonProperty("isForgetLink")
	private boolean forgetLink;

	public UserList() {
	}

	public UserList(long id, String userId, long employeeId, String firstName, String lastName, String emailId,
			boolean forgetLink) {
		this.id = id;
		this.userId = userId;
		this.employeeId = employeeId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.emailId = emailId;
		this.forgetLink = forgetLink;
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

	public long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(long employeeId) {
		this.employeeId = employeeId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public boolean isForgetLink() {
		return forgetLink;
	}

	public void setForgetLink(boolean forgetLink) {
		this.forgetLink = forgetLink;
	}

	@Override
	public String toString() {
		return "UserList [id=" + id + ", userId=" + userId + ", employeeId=" + employeeId + ", firstName=" + firstName
				+ ", lastName=" + lastName + ", emailId=" + emailId + ", forgetLink=" + forgetLink + "]";
	}

}
