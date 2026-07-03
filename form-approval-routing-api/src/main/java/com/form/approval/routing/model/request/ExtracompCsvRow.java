/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ExtracompCsvRow {
	private String compType;
	private String lastName;
	private String firstName;
	private String empId;
	private String position;
	private String locationId;
	@JsonProperty("effStartDt")
	private String effStartDt;
	@JsonProperty("effEndDt")
	private String effEndDt;
	private String hour;
	private String hourlyComp;
	private String totalComp;
	private String fundingSource;
	private String programName;

	public ExtracompCsvRow() {
	}

	public ExtracompCsvRow(String compType, String lastName, String firstName, String empId, String position,
			String locationId, String effStartDt, String effEndDt, String hour, String hourlyComp, String totalComp,
			String fundingSource, String programName) {
		this.compType = compType;
		this.lastName = lastName;
		this.firstName = firstName;
		this.empId = empId;
		this.position = position;
		this.locationId = locationId;
		this.effStartDt = effStartDt;
		this.effEndDt = effEndDt;
		this.hour = hour;
		this.hourlyComp = hourlyComp;
		this.totalComp = totalComp;
		this.fundingSource = fundingSource;
		this.programName = programName;
	}

	public String getCompType() {
		return compType;
	}

	public void setCompType(String compType) {
		this.compType = compType;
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

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	public String getEffStartDt() {
		return effStartDt;
	}

	public void setEffStartDt(String effStartDt) {
		this.effStartDt = effStartDt;
	}

	public String getEffEndDt() {
		return effEndDt;
	}

	public void setEffEndDt(String effEndDt) {
		this.effEndDt = effEndDt;
	}

	public String getHour() {
		return hour;
	}

	public void setHour(String hour) {
		this.hour = hour;
	}

	public String getHourlyComp() {
		return hourlyComp;
	}

	public void setHourlyComp(String hourlyComp) {
		this.hourlyComp = hourlyComp;
	}

	public String getTotalComp() {
		return totalComp;
	}

	public void setTotalComp(String totalComp) {
		this.totalComp = totalComp;
	}

	public String getFundingSource() {
		return fundingSource;
	}

	public void setFundingSource(String fundingSource) {
		this.fundingSource = fundingSource;
	}

	public String getProgramName() {
		return programName;
	}

	public void setProgramName(String programName) {
		this.programName = programName;
	}

	@Override
	public String toString() {
		return "ExtracompCsvRow [compType=" + compType + ", lastName=" + lastName + ", firstName=" + firstName
				+ ", empId=" + empId + ", position=" + position + ", locationId=" + locationId + ", effStartDt="
				+ effStartDt + ", effEndDt=" + effEndDt + ", hour=" + hour + ", hourlyComp=" + hourlyComp
				+ ", totalComp=" + totalComp + ", fundingSource=" + fundingSource + ", programName=" + programName
				+ "]";
	}

}
