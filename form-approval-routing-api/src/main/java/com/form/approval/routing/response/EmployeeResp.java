/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class EmployeeResp {
	private long employeeId;
	private String employeeName;

	public EmployeeResp() {

	}

	public EmployeeResp(long employeeId, String employeeName) {

		this.employeeId = employeeId;
		this.employeeName = employeeName;
	}

	public long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(long employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	@Override
	public String toString() {
		return "EmployeeResp [employeeId=" + employeeId + ", employeeName=" + employeeName + "]";
	}

}
