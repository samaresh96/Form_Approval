/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class ExtracompSummaryReport {
	private String name;
	private String employeeId;
	private String position;
	private String locationCode;
	private String location;
	private String effectiveDate;
	private String salary;
	private String fundingSource;
	private String submittedBy;

	public ExtracompSummaryReport() {

	}

	public ExtracompSummaryReport(String name, String employeeId, String position, String locationCode, String location,
			String effectiveDate, String salary, String fundingSource, String submittedBy) {

		this.name = name;
		this.employeeId = employeeId;
		this.position = position;
		this.locationCode = locationCode;
		this.location = location;
		this.effectiveDate = effectiveDate;
		this.salary = salary;
		this.fundingSource = fundingSource;
		this.submittedBy = submittedBy;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public String getSalary() {
		return salary;
	}

	public void setSalary(String salary) {
		this.salary = salary;
	}

	public String getFundingSource() {
		return fundingSource;
	}

	public void setFundingSource(String fundingSource) {
		this.fundingSource = fundingSource;
	}

	public String getSubmittedBy() {
		return submittedBy;
	}

	public void setSubmittedBy(String submittedBy) {
		this.submittedBy = submittedBy;
	}

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	@Override
	public String toString() {
		return "ExtracompSummaryReport [name=" + name + ", employeeId=" + employeeId + ", position=" + position
				+ ", locationCode=" + locationCode + ", location=" + location + ", effectiveDate=" + effectiveDate
				+ ", salary=" + salary + ", fundingSource=" + fundingSource + ", submittedBy=" + submittedBy + "]";
	}

}
