/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetEmployeeInfoReq {

	private long employeeId;
	private String calledForm;

	public GetEmployeeInfoReq() {
	}

	public GetEmployeeInfoReq(long employeeId) {
		this.employeeId = employeeId;
	}

	public long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(long employeeId) {
		this.employeeId = employeeId;
	}

	public String getCalledForm() {
		return calledForm;
	}

	public void setCalledForm(String calledForm) {
		this.calledForm = calledForm;
	}

	@Override
	public String toString() {
		return "GetEmployeeInfoReq [employeeId=" + employeeId + ", calledForm=" + calledForm + "]";
	}

}
