/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class PersonnelReportResp {
	private String name;
	private String empPosition;
	private String location;
	private String effectiveDate;
	private String salary;
	private String fundingSource;
	private String actionItem;

	public PersonnelReportResp() {
	}

	public PersonnelReportResp(String name, String empPosition, String location, String effectiveDate, String salary,
			String fundingSource, String actionItem) {
		this.name = name;
		this.empPosition = empPosition;
		this.location = location;
		this.effectiveDate = effectiveDate;
		this.salary = salary;
		this.fundingSource = fundingSource;
		this.actionItem = actionItem;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * @return the empPosition
	 */
	public String getEmpPosition() {
		return empPosition;
	}

	/**
	 * @param empPosition the empPosition to set
	 */
	public void setEmpPosition(String empPosition) {
		this.empPosition = empPosition;
	}

	/**
	 * @return the location
	 */
	public String getLocation() {
		return location;
	}

	/**
	 * @param location the location to set
	 */
	public void setLocation(String location) {
		this.location = location;
	}

	/**
	 * @return the effectiveDate
	 */
	public String getEffectiveDate() {
		return effectiveDate;
	}

	/**
	 * @param effectiveDate the effectiveDate to set
	 */
	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	/**
	 * @return the salary
	 */

	/**
	 * @return the fundingSource
	 */
	public String getFundingSource() {
		return fundingSource;
	}

	public String getSalary() {
		return salary;
	}

	public void setSalary(String salary) {
		this.salary = salary;
	}

	/**
	 * @param fundingSource the fundingSource to set
	 */
	public void setFundingSource(String fundingSource) {
		this.fundingSource = fundingSource;
	}

	/**
	 * @return the actionItem
	 */
	public String getActionItem() {
		return actionItem;
	}

	/**
	 * @param actionItem the actionItem to set
	 */
	public void setActionItem(String actionItem) {
		this.actionItem = actionItem;
	}

	@Override
	public String toString() {
		return "PersonnelReportResp [name=" + name + ", empPosition=" + empPosition + ", location=" + location
				+ ", effectiveDate=" + effectiveDate + ", salary=" + salary + ", fundingSource=" + fundingSource
				+ ", actionItem=" + actionItem + "]";
	}

}
