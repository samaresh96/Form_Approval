/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class EmployeeLocationDetailReq {

	private long employeeLocationID;
	private String indicator;
	private String locationType;

	public EmployeeLocationDetailReq() {
	}

	public EmployeeLocationDetailReq(long employeeLocationID, String indicator, String locationType) {
		this.employeeLocationID = employeeLocationID;
		this.indicator = indicator;
		this.locationType = locationType;

	}

	public long getEmployeeLocationID() {
		return employeeLocationID;
	}

	public void setEmployeeLocationID(long employeeLocationID) {
		this.employeeLocationID = employeeLocationID;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public String getLocationType() {
		return locationType;
	}

	public void setLocationType(String locationType) {
		this.locationType = locationType;
	}

	@Override
	public String toString() {
		return "employeeLocationDetailReq [employeeLocationID=" + employeeLocationID + ", indicator=" + indicator
				+ ", locationType=" + locationType + "]";
	}

}
