/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EmployeeList {

	private long employeeId;
	private String firstName;
	private String lastName;
	private String position;
	private String emailId;
	private boolean registered;
	@JsonProperty("isForgetLink")
	private boolean forgetLink;
	private String registeredEmail;

	public EmployeeList() {
	}

	public EmployeeList(long employeeId, String firstName, String lastName, String position, String emailId,
			boolean registered, boolean forgetLink, String registeredEmail) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.position = position;
		this.employeeId = employeeId;
		this.emailId = emailId;
		this.registered = registered;
		this.forgetLink = forgetLink;
		this.registeredEmail = registeredEmail;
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

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(long employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public boolean isRegistered() {
		return registered;
	}

	public void setRegistered(boolean registered) {
		this.registered = registered;
	}

	public boolean isForgetLink() {
		return forgetLink;
	}

	public void setForgetLink(boolean forgetLink) {
		this.forgetLink = forgetLink;
	}

	public String getRegisteredEmail() {
		return registeredEmail;
	}

	public void setRegisteredEmail(String registeredEmail) {
		this.registeredEmail = registeredEmail;
	}

	@Override
	public String toString() {
		return "EmployeeList [employeeId=" + employeeId + ", firstName=" + firstName + ", lastName=" + lastName
				+ ", position=" + position + ", emailId=" + emailId + ", registered=" + registered + ", forgetLink="
				+ forgetLink + ", registeredEmail=" + registeredEmail + "]";
	}

}
