/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ExtracompDetail {
	private long id;
	private long formNo;
	private String compType;
	private String empId;
	private String lastName;
	private String firstName;
	private String position;
	private int locationId;
	@JsonProperty("effStartDt")
	private String effStartDt;
	@JsonProperty("effEndDt")
	private String effEndDt;
	private double exHour;
	private double hourlyComp;
	private double totalComp;
	private String fundingSource;
	private String programName;
	private String indicator;
	private String locationCode;
	private String compTypeName;

	public ExtracompDetail() {

	}

	public ExtracompDetail(long id, long formNo, String compType, String empId, String lastName, String firstName,
			String position, int locationId, String locationCode, String effStartDt, String effEndDt, double exHour, double hourlyComp,
			double totalComp, String fundingSource, String programName,String compTypeName) {

		this.id = id;
		this.formNo = formNo;
		this.compType = compType;
		this.empId = empId;
		this.lastName = lastName;
		this.firstName = firstName;
		this.position = position;
		this.locationId = locationId;
		this.locationCode = locationCode;
		this.effStartDt = effStartDt;
		this.effEndDt = effEndDt;
		this.exHour = exHour;
		this.hourlyComp = hourlyComp;
		this.totalComp = totalComp;
		this.fundingSource = fundingSource;
		this.programName = programName;
		this.compTypeName = compTypeName;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public String getCompType() {
		return compType;
	}

	public void setCompType(String compType) {
		this.compType = compType;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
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

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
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

	public double getExHour() {
		return exHour;
	}

	public void setExHour(double exHour) {
		this.exHour = exHour;
	}

	public double getHourlyComp() {
		return hourlyComp;
	}

	public void setHourlyComp(double hourlyComp) {
		this.hourlyComp = hourlyComp;
	}

	public double getTotalComp() {
		return totalComp;
	}

	public void setTotalComp(double totalComp) {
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

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	public String getCompTypeName() {
		return compTypeName;
	}

	public void setCompTypeName(String compTypeName) {
		this.compTypeName = compTypeName;
	}

	@Override
	public String toString() {
		return "ExtracompDetail [id=" + id + ", formNo=" + formNo + ", compType=" + compType + ", empId=" + empId
				+ ", lastName=" + lastName + ", firstName=" + firstName + ", position=" + position + ", locationId="
				+ locationId + ", effStartDt=" + effStartDt + ", effEndDt=" + effEndDt + ", exHour=" + exHour
				+ ", hourlyComp=" + hourlyComp + ", totalComp=" + totalComp + ", fundingSource=" + fundingSource
				+ ", programName=" + programName + ", indicator=" + indicator + ", locationCode=" + locationCode
				+ ", compTypeName=" + compTypeName + "]";
	}


}
