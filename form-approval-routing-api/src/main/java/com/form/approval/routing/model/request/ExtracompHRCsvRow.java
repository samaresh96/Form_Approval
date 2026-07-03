/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class ExtracompHRCsvRow {
	private String name;
	private String position;
	private String location;
	private String effDate;
	private String salary;
	private String fundingSource;

	public ExtracompHRCsvRow() {
	}

	public ExtracompHRCsvRow(String name, String position, String location, String effDate, String salary,
			String fundingSource) {
		this.name = name;
		this.position = position;
		this.location = location;
		this.effDate = effDate;
		this.salary = salary;
		this.fundingSource = fundingSource;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public String getEffDate() {
		return effDate;
	}

	public void setEffDate(String effDate) {
		this.effDate = effDate;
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

	@Override
	public String toString() {
		return "ExtracompCsvRow [name=" + name + ", position=" + position + ", location=" + location + ", effDate="
				+ effDate + ", salary=" + salary + ", fundingSource=" + fundingSource + "]";
	}

}
