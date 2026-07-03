/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class ExtraCompReportResp {
	private String formNo;
	private String typeOfCompensation;
	private String lastName;
	private String firstName;
	private String employeeId;
	private String position;
	private String location;
	private String effectiveDateStart;
	private String effectiveDateEnd;
	private String hours;
	private String hourlyCompensation;
	private String totalCompensation;
	private String fundingsource;
	private String programName;
	private String status;
	private String finalizedDatetime;
	private String submittedby;

	public ExtraCompReportResp() {
	}

	public ExtraCompReportResp(String formNo, String typeOfCompensation, String lastName, String firstName,
			String employeeId, String position, String location, String effectiveDateStart, String effectiveDateEnd,
			String hours, String hourlyCompensation, String totalCompensation, String fundingsource, String programName,
			String status, String finalizedDatetime, String submittedby) {
		super();
		this.formNo = formNo;
		this.typeOfCompensation = typeOfCompensation;
		this.lastName = lastName;
		this.firstName = firstName;
		this.employeeId = employeeId;
		this.position = position;
		this.location = location;
		this.effectiveDateStart = effectiveDateStart;
		this.effectiveDateEnd = effectiveDateEnd;
		this.hours = hours;
		this.hourlyCompensation = hourlyCompensation;
		this.totalCompensation = totalCompensation;
		this.fundingsource = fundingsource;
		this.programName = programName;
		this.status = status;
		this.finalizedDatetime = finalizedDatetime;
		this.submittedby = submittedby;
	}

	public String getFormNo() {
		return formNo;
	}

	public void setFormNo(String formNo) {
		this.formNo = formNo;
	}

	public String getTypeOfCompensation() {
		return typeOfCompensation;
	}

	public void setTypeOfCompensation(String typeOfCompensation) {
		this.typeOfCompensation = typeOfCompensation;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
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

	public String getEffectiveDateStart() {
		return effectiveDateStart;
	}

	public void setEffectiveDateStart(String effectiveDateStart) {
		this.effectiveDateStart = effectiveDateStart;
	}

	public String getEffectiveDateEnd() {
		return effectiveDateEnd;
	}

	public void setEffectiveDateEnd(String effectiveDateEnd) {
		this.effectiveDateEnd = effectiveDateEnd;
	}

	public String getHours() {
		return hours;
	}

	public void setHours(String hours) {
		this.hours = hours;
	}

	public String getHourlyCompensation() {
		return hourlyCompensation;
	}

	public void setHourlyCompensation(String hourlyCompensation) {
		this.hourlyCompensation = hourlyCompensation;
	}

	public String getTotalCompensation() {
		return totalCompensation;
	}

	public void setTotalCompensation(String totalCompensation) {
		this.totalCompensation = totalCompensation;
	}

	public String getFundingsource() {
		return fundingsource;
	}

	public void setFundingsource(String fundingsource) {
		this.fundingsource = fundingsource;
	}

	public String getProgramName() {
		return programName;
	}

	public void setProgramName(String programName) {
		this.programName = programName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getFinalizedDatetime() {
		return finalizedDatetime;
	}

	public void setFinalizedDatetime(String finalizedDatetime) {
		this.finalizedDatetime = finalizedDatetime;
	}

	public String getSubmittedby() {
		return submittedby;
	}

	public void setSubmittedby(String submittedby) {
		this.submittedby = submittedby;
	}

	@Override
	public String toString() {
		return "ExtraCompReportResp [formNo=" + formNo + ", typeOfCompensation=" + typeOfCompensation + ", lastName="
				+ lastName + ", firstName=" + firstName + ", employeeId=" + employeeId + ", position=" + position
				+ ", location=" + location + ", effectiveDateStart=" + effectiveDateStart + ", effectiveDateEnd="
				+ effectiveDateEnd + ", hours=" + hours + ", hourlyCompensation=" + hourlyCompensation
				+ ", totalCompensation=" + totalCompensation + ", fundingsource=" + fundingsource + ", programName="
				+ programName + ", status=" + status + ", finalizedDatetime=" + finalizedDatetime + ", submittedby="
				+ submittedby + "]";
	}

}
