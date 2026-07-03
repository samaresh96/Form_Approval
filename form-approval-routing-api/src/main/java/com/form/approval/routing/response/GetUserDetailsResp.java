/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetUserDetailsResp {
	private long id;
	private String userId;
	private String password;
	private long employeeId;
	private String name;
	private String emailId;
	private int locationId;
	private String userType;
	private long alternateApproverId;
	private String description;

	private boolean isPrivilege;
	private boolean isRoutedActionForm;
	private boolean isGenerateReport;
	private boolean isBudgetTransfer;
	private boolean isReceivedEmail;
	private boolean isActive;
	private String indicator;

	public GetUserDetailsResp() {

	}

	public GetUserDetailsResp(long id, String userId, String password, long employeeId, String name, String emailId,
			int locationId, String userType, long alternateApproverId, String description, boolean isPrivilege,
			boolean isRoutedActionForm, boolean isGenerateReport, boolean isBudgetTransfer, boolean isReceivedEmail,
			boolean isActive, String indicator) {
		
		this.id = id;
		this.userId = userId;
		this.password = password;
		this.employeeId = employeeId;
		this.name = name;
		this.emailId = emailId;
		this.locationId = locationId;
		this.userType = userType;
		this.alternateApproverId = alternateApproverId;
		this.description = description;
		this.isPrivilege = isPrivilege;
		this.isRoutedActionForm = isRoutedActionForm;
		this.isGenerateReport = isGenerateReport;
		this.isBudgetTransfer = isBudgetTransfer;
		this.isReceivedEmail = isReceivedEmail;
		this.isActive = isActive;
		this.indicator = indicator;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(long employeeId) {
		this.employeeId = employeeId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	
	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public long getAlternateApproverId() {
		return alternateApproverId;
	}

	public void setAlternateApproverId(long alternateApproverId) {
		this.alternateApproverId = alternateApproverId;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean isPrivilege() {
		return isPrivilege;
	}

	public void setPrivilege(boolean isPrivilege) {
		this.isPrivilege = isPrivilege;
	}

	public boolean isRoutedActionForm() {
		return isRoutedActionForm;
	}

	public void setRoutedActionForm(boolean isRoutedActionForm) {
		this.isRoutedActionForm = isRoutedActionForm;
	}

	public boolean isGenerateReport() {
		return isGenerateReport;
	}

	public void setGenerateReport(boolean isGenerateReport) {
		this.isGenerateReport = isGenerateReport;
	}

	public boolean isBudgetTransfer() {
		return isBudgetTransfer;
	}

	public void setBudgetTransfer(boolean isBudgetTransfer) {
		this.isBudgetTransfer = isBudgetTransfer;
	}

	public boolean isReceivedEmail() {
		return isReceivedEmail;
	}

	public void setReceivedEmail(boolean isReceivedEmail) {
		this.isReceivedEmail = isReceivedEmail;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	@Override
	public String toString() {
		return "GetUserDetailsResp [id=" + id + ", userId=" + userId + ", password=" + password + ", employeeId="
				+ employeeId + ", name=" + name + ", emailId=" + emailId + ", locationId=" + locationId + ", userType="
				+ userType + ", alternateApproverId=" + alternateApproverId + ", description=" + description
				+ ", isPrivilege=" + isPrivilege + ", isRoutedActionForm=" + isRoutedActionForm + ", isGenerateReport="
				+ isGenerateReport + ", isBudgetTransfer=" + isBudgetTransfer + ", isReceivedEmail=" + isReceivedEmail
				+ ", isActive=" + isActive + ", indicator=" + indicator + "]";
	}

	

}
