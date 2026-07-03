/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetUserDetailsReq {
	private long id;
	private String userId;
	private int locationId;
	private boolean privilege;
	private boolean routedActionForm;
	private boolean generateReport;
	private boolean budgetTransfer;
	private boolean reciveEmail;
	private int pageSize;
	private int pageNumber;
	private String userType;
	private String lookupType;
	private String configKeys;
	private String displayValue;
	private String userName;
	private String emailId;

	public GetUserDetailsReq() {

	}

	public GetUserDetailsReq(long id, String userId, int locationId, boolean privilege, boolean routedActionForm,
			boolean generateReport, boolean budgetTransfer, boolean reciveEmail, int pageSize, int pageNumber,
			String userType, String lookupType, String configKeys, String displayValue, String userName,
			String emailId) {
		this.id = id;
		this.userId = userId;
		this.locationId = locationId;
		this.privilege = privilege;
		this.routedActionForm = routedActionForm;
		this.generateReport = generateReport;
		this.budgetTransfer = budgetTransfer;
		this.reciveEmail = reciveEmail;
		this.pageSize = pageSize;
		this.pageNumber = pageNumber;
		this.userType = userType;
		this.lookupType = lookupType;
		this.configKeys = configKeys;
		this.displayValue = displayValue;
		this.userName = userName;
		this.emailId = emailId;
	}

	public String getLookupType() {
		return lookupType;
	}

	public void setLookupType(String lookupType) {
		this.lookupType = lookupType;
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

	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	public boolean isPrivilege() {
		return privilege;
	}

	public void setPrivilege(boolean privilege) {
		this.privilege = privilege;
	}

	public boolean isRoutedActionForm() {
		return routedActionForm;
	}

	public void setRoutedActionForm(boolean routedActionForm) {
		this.routedActionForm = routedActionForm;
	}

	public boolean isGenerateReport() {
		return generateReport;
	}

	public void setGenerateReport(boolean generateReport) {
		this.generateReport = generateReport;
	}

	public boolean isBudgetTransfer() {
		return budgetTransfer;
	}

	public void setBudgetTransfer(boolean budgetTransfer) {
		this.budgetTransfer = budgetTransfer;
	}

	public boolean isReciveEmail() {
		return reciveEmail;
	}

	public void setReciveEmail(boolean reciveEmail) {
		this.reciveEmail = reciveEmail;
	}

	public int getPageSize() {
		return pageSize;
	}

	public int getPageNumber() {
		return pageNumber;
	}

	public String getUserType() {
		return userType;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public void setPageNumber(int pageNumber) {
		this.pageNumber = pageNumber;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	public String getDisplayValue() {
		return displayValue;
	}

	public void setDisplayValue(String displayValue) {
		this.displayValue = displayValue;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	@Override
	public String toString() {
		return "GetUserDetailsReq [id=" + id + ", userId=" + userId + ", locationId=" + locationId + ", privilege="
				+ privilege + ", routedActionForm=" + routedActionForm + ", generateReport=" + generateReport
				+ ", budgetTransfer=" + budgetTransfer + ", reciveEmail=" + reciveEmail + ", pageSize=" + pageSize
				+ ", pageNumber=" + pageNumber + ", userType=" + userType + ", lookupType=" + lookupType
				+ ", configKeys=" + configKeys + ", displayValue=" + displayValue + ", userName=" + userName
				+ ", emailId=" + emailId + "]";
	}
}
