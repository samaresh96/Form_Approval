/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class VerifyUserEmailResp {

	private boolean status;
	private String employeeID;
	private String firstName;
	private String emailID;

	public VerifyUserEmailResp() {
	}

	public VerifyUserEmailResp(boolean status, String employeeID, String firstName, String emailID) {
		this.status = status;
		this.employeeID = employeeID;
		this.firstName = firstName;
		this.emailID = emailID;
	}

	public String getEmployeeID() {
		return employeeID;
	}

	public void setEmployeeID(String employeeID) {
		this.employeeID = employeeID;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getEmailID() {
		return emailID;
	}

	public void setEmailID(String emailID) {
		this.emailID = emailID;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "VerifyUserEmailResp [status=" + status + ", employeeID=" + employeeID + ", firstName=" + firstName
				+ ", emailID=" + emailID + "]";
	}

}
