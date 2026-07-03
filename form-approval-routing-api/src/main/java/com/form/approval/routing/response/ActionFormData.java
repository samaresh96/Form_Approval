/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.opencsv.bean.CsvBindByName;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonPropertyOrder({ "Action Form #", "Type of Compensation", "Last Name", "First Name", "Employee ID", "Position",
		"Location", "Effective Date Start", "Effective Date End", "Hours", "Hourly Compensation/ Stipend Amount",
		"Total Compensation", "Funding Source (Full Account Number)", "Program Name", "Submitter Name" })
public class ActionFormData {
	@CsvBindByName(column = "Type of Compensation")
	@JsonProperty("Type of Compensation")
	private String compensationType;
	@CsvBindByName(column = "Last Name")
	@JsonProperty("Last Name")
	private String lastName;
	@CsvBindByName(column = "First Name")
	@JsonProperty("First Name")
	private String firstName;
	@CsvBindByName(column = "Employee ID")
	@JsonProperty("Employee ID")
	private String employeeId;
	@CsvBindByName(column = "Position")
	@JsonProperty("Position")
	private String postition;
	@CsvBindByName(column = "Location")
	@JsonProperty("Location")
	private String location;
	@CsvBindByName(column = "Effective Date Start")
	@JsonProperty("Effective Date Start")
	private String effectiveDate;
	@CsvBindByName(column = "Effective Date End")
	@JsonProperty("Effective Date End")
	private String endDate;
	@CsvBindByName(column = "Hours\n(For Stipends,  Enter 1)")
	@JsonProperty("Hours")
	private String hour;
	@CsvBindByName(column = "Hourly Compensation/ Stipend Amount")
	@JsonProperty("Hourly Compensation/ Stipend Amount")
	private String hourlyCompensation;
	@CsvBindByName(column = "Total Compensation")
	@JsonProperty("Total Compensation")
	private String totalCompenstation;
	@CsvBindByName(column = "Funding Source\n(Full Account Number)")
	@JsonProperty("Funding Source (Full Account Number)")
	private String accountNumber;
	@CsvBindByName(column = "Activity Name")
	@JsonProperty("Program Name")
	private String program;

	@JsonProperty("actionFormID")
	private long actionFormId;

	@CsvBindByName(column = "Action Form #")
	@JsonProperty("Action Form #")
	private String actionForm;

	@JsonProperty("Submitter Name")
	private String submitterName;

	@JsonProperty("id")
	private long id;

	public ActionFormData() {
	}

	public ActionFormData(String compensationType, String lastName, String firstName, String employeeId,
			String postition, String location, String effectiveDate, String endDate, String hour,
			String hourlyCompensation, String totalCompenstation, String accountNumber, String program,
			long actionFormId, String actionForm, String submitterName, long id) {

		this.compensationType = compensationType;
		this.lastName = lastName;
		this.firstName = firstName;
		this.employeeId = employeeId;
		this.postition = postition;
		this.location = location;
		this.effectiveDate = effectiveDate;
		this.endDate = endDate;
		this.hour = hour;
		this.hourlyCompensation = hourlyCompensation;
		this.totalCompenstation = totalCompenstation;
		this.accountNumber = accountNumber;
		this.program = program;
		this.actionFormId = actionFormId;
		this.actionForm = actionForm;
		this.submitterName = submitterName;
		this.id = id;
	}

	public String getCompensationType() {
		return compensationType;
	}

	public void setCompensationType(String compensationType) {
		this.compensationType = compensationType;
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

	public String getPostition() {
		return postition;
	}

	public void setPostition(String postition) {
		this.postition = postition;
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

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getHour() {
		return hour;
	}

	public void setHour(String hour) {
		this.hour = hour;
	}

	public String getHourlyCompensation() {
		return hourlyCompensation;
	}

	public void setHourlyCompensation(String hourlyCompensation) {
		this.hourlyCompensation = hourlyCompensation;
	}

	public String getTotalCompenstation() {
		return totalCompenstation;
	}

	public void setTotalCompenstation(String totalCompenstation) {
		this.totalCompenstation = totalCompenstation;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getProgram() {
		return program;
	}

	public void setProgram(String program) {
		this.program = program;
	}

	public long getActionFormId() {
		return actionFormId;
	}

	public void setActionFormId(long actionFormId) {
		this.actionFormId = actionFormId;
	}

	public String getActionForm() {
		return actionForm;
	}

	public void setActionForm(String actionForm) {
		this.actionForm = actionForm;
	}

	public String getSubmitterName() {
		return submitterName;
	}

	public void setSubmitterName(String submitterName) {
		this.submitterName = submitterName;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "ActionFormData [compensationType=" + compensationType + ", lastName=" + lastName + ", firstName="
				+ firstName + ", employeeId=" + employeeId + ", postition=" + postition + ", location=" + location
				+ ", effectiveDate=" + effectiveDate + ", endDate=" + endDate + ", hour=" + hour
				+ ", hourlyCompensation=" + hourlyCompensation + ", totalCompenstation=" + totalCompenstation
				+ ", accountNumber=" + accountNumber + ", program=" + program + ", actionFormId=" + actionFormId
				+ ", actionForm=" + actionForm + ", submitterName=" + submitterName + ", id=" + id + "]";
	}

}
