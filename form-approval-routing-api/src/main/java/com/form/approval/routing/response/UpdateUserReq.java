/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class UpdateUserReq {
	private long id;
	private String userId;
	private long employeeId;
	private String firstName;
	private String lastName;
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
	private String configKeys;
	private String loggedInUserId;
	private String password;
	private String approverUserType;

	public UpdateUserReq() {

	}

	public UpdateUserReq(long id, String userId, long employeeId, String firstName, String lastName, String emailId,
			int locationCode, String userType, long alternateApproverId, String description, boolean isPrivilege,
			boolean isRoutedActionForm, boolean isGenerateReport, boolean isBudgetTransfer, boolean isReceivedEmail,
			boolean isActive, String indicator, String configKeys, String loggedInUserId, String password,
			String approverUserType) {

		this.id = id;
		this.userId = userId;
		this.employeeId = employeeId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.emailId = emailId;
		this.locationId = locationCode;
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
		this.configKeys = configKeys;
		this.loggedInUserId = loggedInUserId;
		this.password = password;
		this.approverUserType = approverUserType;
	}

	public long getId() {
		return id;
	}

	public String getUserId() {
		return userId;
	}

	public long getEmployeeId() {
		return employeeId;
	}

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getEmailId() {
		return emailId;
	}

	public String getUserType() {
		return userType;
	}

	public long getAlternateApproverId() {
		return alternateApproverId;
	}

	public String getDescription() {
		return description;
	}

	public boolean isPrivilege() {
		return isPrivilege;
	}

	public boolean isRoutedActionForm() {
		return isRoutedActionForm;
	}

	public boolean isGenerateReport() {
		return isGenerateReport;
	}

	public boolean isBudgetTransfer() {
		return isBudgetTransfer;
	}

	public boolean isReceivedEmail() {
		return isReceivedEmail;
	}

	public boolean isActive() {
		return isActive;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setId(long id) {
		this.id = id;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public void setEmployeeId(long employeeId) {
		this.employeeId = employeeId;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public void setAlternateApproverId(long alternateApproverId) {
		this.alternateApproverId = alternateApproverId;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setPrivilege(boolean isPrivilege) {
		this.isPrivilege = isPrivilege;
	}

	public void setRoutedActionForm(boolean isRoutedActionForm) {
		this.isRoutedActionForm = isRoutedActionForm;
	}

	public void setGenerateReport(boolean isGenerateReport) {
		this.isGenerateReport = isGenerateReport;
	}

	public void setBudgetTransfer(boolean isBudgetTransfer) {
		this.isBudgetTransfer = isBudgetTransfer;
	}

	public void setReceivedEmail(boolean isReceivedEmail) {
		this.isReceivedEmail = isReceivedEmail;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	/**
	 * @return the loggedInUserId
	 */
	public String getLoggedInUserId() {
		return loggedInUserId;
	}

	/**
	 * @param loggedInUserId the loggedInUserId to set
	 */
	public void setLoggedInUserId(String loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getApproverUserType() {
		return approverUserType;
	}

	public void setApproverUserType(String approverUserType) {
		this.approverUserType = approverUserType;
	}

	@Override
	public String toString() {
		return "UpdateUserReq [id=" + id + ", userId=" + userId + ", employeeId=" + employeeId + ", firstName="
				+ firstName + ", lastName=" + lastName + ", emailId=" + emailId + ", locationId=" + locationId
				+ ", userType=" + userType + ", alternateApproverId=" + alternateApproverId + ", description="
				+ description + ", isPrivilege=" + isPrivilege + ", isRoutedActionForm=" + isRoutedActionForm
				+ ", isGenerateReport=" + isGenerateReport + ", isBudgetTransfer=" + isBudgetTransfer
				+ ", isReceivedEmail=" + isReceivedEmail + ", isActive=" + isActive + ", indicator=" + indicator
				+ ", configKeys=" + configKeys + ", loggedInUserId=" + loggedInUserId + ", password=" + password
				+ ", approverUserType=" + approverUserType + "]";
	}

}
