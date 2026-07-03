/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GetEmployeeInfoResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private List<EmployeeResp> employeeList;

	public GetEmployeeInfoResp() {

	}

	public GetEmployeeInfoResp(boolean success, String message, List<EmployeeResp> employeeList) {

		this.success = success;
		this.message = message;
		this.employeeList = employeeList;
	}

	/**
	 * @return the success
	 */
	public boolean isSuccess() {
		return success;
	}

	/**
	 * @param success the success to set
	 */
	public void setSuccess(boolean success) {
		this.success = success;
	}

	/**
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * @param message the message to set
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * @return the employeeList
	 */
	public List<EmployeeResp> getEmployeeList() {
		return employeeList;
	}

	/**
	 * @param employeeList the employeeList to set
	 */
	public void setEmployeeList(List<EmployeeResp> employeeList) {
		this.employeeList = employeeList;
	}

	@Override
	public String toString() {
		return "GetEmployeeInfoResp [success=" + success + ", message=" + message + ", employeeList=" + employeeList
				+ "]";
	}

}
