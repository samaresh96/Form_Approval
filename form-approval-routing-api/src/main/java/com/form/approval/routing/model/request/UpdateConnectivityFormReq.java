/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import java.util.List;

public class UpdateConnectivityFormReq {

	private String indicator;
	private long formNumber;
	private long formId;
	private String formTitle;
	private long routeId;
	private String requestType;
	private String employeeName;
	private long employeeId;
	private String employeeEmail;
	private long initiatedBy;
	private String formStatus;
	private String titleType;
	private String previousTitleType;
	private String newTitleType;
	private String previousLocation;
	private String otherTitle;
	private String systemAccess;
	private String additionalAccess;
	private String homeroomprogram;
	private String rationale;
	private String loggedInUserId;
	private List<EmployeeLocationDetailReq> employeeLocationDetailList;
	private List<NurseAccessReq> nurseAccessList;
	private List<ClerkAccessReq> clerkAccessList;
	private List<AdditionalAccessReq> additionalAccessList;
	private long approverId;
	private long alternateApproverId;
	private String initiatorType;

	public UpdateConnectivityFormReq() {
	}

	public UpdateConnectivityFormReq(String indicator, long formNumber, long formId, String formTitle, long routeId,
			String requestType, String employeeName, long employeeId, String employeeEmail, long initiatedBy,
			String formStatus, String titleType, String previousTitleType, String newTitleType, String previousLocation,
			String otherTitle, String systemAccess, String additionalAccess, String homeroomprogram, String rationale,
			List<EmployeeLocationDetailReq> employeeLocationDetailList, List<NurseAccessReq> nurseAccessList,
			List<ClerkAccessReq> clerkAccessList, List<AdditionalAccessReq> additionalAccessList, String loggedInUserId,
			long approverId, long alternateApproverId) {
		this.indicator = indicator;
		this.formNumber = formNumber;
		this.formId = formId;
		this.formTitle = formTitle;
		this.routeId = routeId;
		this.requestType = requestType;
		this.employeeName = employeeName;
		this.employeeId = employeeId;
		this.employeeEmail = employeeEmail;
		this.initiatedBy = initiatedBy;
		this.formStatus = formStatus;
		this.titleType = titleType;
		this.previousTitleType = previousTitleType;
		this.newTitleType = newTitleType;
		this.previousLocation = previousLocation;
		this.otherTitle = otherTitle;
		this.systemAccess = systemAccess;
		this.additionalAccess = additionalAccess;
		this.homeroomprogram = homeroomprogram;
		this.rationale = rationale;
		this.employeeLocationDetailList = employeeLocationDetailList;
		this.nurseAccessList = nurseAccessList;
		this.clerkAccessList = clerkAccessList;
		this.additionalAccessList = additionalAccessList;
		this.loggedInUserId = loggedInUserId;
		this.approverId = approverId;
		this.alternateApproverId = alternateApproverId;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public long getFormNumber() {
		return formNumber;
	}

	public void setFormNumber(long formNumber) {
		this.formNumber = formNumber;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	public String getFormTitle() {
		return formTitle;
	}

	public void setFormTitle(String formTitle) {
		this.formTitle = formTitle;
	}

	public long getRouteId() {
		return routeId;
	}

	public void setRouteId(long routeId) {
		this.routeId = routeId;
	}

	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(long employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeEmail() {
		return employeeEmail;
	}

	public void setEmployeeEmail(String employeeEmail) {
		this.employeeEmail = employeeEmail;
	}

	public long getInitiatedBy() {
		return initiatedBy;
	}

	public void setInitiatedBy(long initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	public String getFormStatus() {
		return formStatus;
	}

	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	public String getTitleType() {
		return titleType;
	}

	public void setTitleType(String titleType) {
		this.titleType = titleType;
	}

	public String getPreviousTitleType() {
		return previousTitleType;
	}

	public void setPreviousTitleType(String previousTitleType) {
		this.previousTitleType = previousTitleType;
	}

	public String getNewTitleType() {
		return newTitleType;
	}

	public void setNewTitleType(String newTitleType) {
		this.newTitleType = newTitleType;
	}

	public String getPreviousLocation() {
		return previousLocation;
	}

	public void setPreviousLocation(String previousLocation) {
		this.previousLocation = previousLocation;
	}

	public String getOtherTitle() {
		return otherTitle;
	}

	public void setOtherTitle(String otherTitle) {
		this.otherTitle = otherTitle;
	}

	public String getSystemAccess() {
		return systemAccess;
	}

	public void setSystemAccess(String systemAccess) {
		this.systemAccess = systemAccess;
	}

	public String getAdditionalAccess() {
		return additionalAccess;
	}

	public void setAdditionalAccess(String additionalAccess) {
		this.additionalAccess = additionalAccess;
	}

	public String getHomeroomprogram() {
		return homeroomprogram;
	}

	public void setHomeroomprogram(String homeroomprogram) {
		this.homeroomprogram = homeroomprogram;
	}

	public String getRationale() {
		return rationale;
	}

	public void setRationale(String rationale) {
		this.rationale = rationale;
	}

	public List<EmployeeLocationDetailReq> getEmployeeLocationDetailList() {
		return employeeLocationDetailList;
	}

	public void setEmployeeLocationDetailList(List<EmployeeLocationDetailReq> employeeLocationDetailList) {
		this.employeeLocationDetailList = employeeLocationDetailList;
	}

	public List<NurseAccessReq> getNurseAccessList() {
		return nurseAccessList;
	}

	public void setNurseAccessList(List<NurseAccessReq> nurseAccessList) {
		this.nurseAccessList = nurseAccessList;
	}

	public List<ClerkAccessReq> getClerkAccessList() {
		return clerkAccessList;
	}

	public void setClerkAccessList(List<ClerkAccessReq> clerkAccessList) {
		this.clerkAccessList = clerkAccessList;
	}

	public List<AdditionalAccessReq> getAdditionalAccessList() {
		return additionalAccessList;
	}

	public void setAdditionalAccessList(List<AdditionalAccessReq> additionalAccessList) {
		this.additionalAccessList = additionalAccessList;
	}

	public String getLoggedInUserId() {
		return loggedInUserId;
	}

	public void setLoggedInUserId(String loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	public long getApproverId() {
		return approverId;
	}

	public void setApproverId(long approverId) {
		this.approverId = approverId;
	}

	public long getAlternateApproverId() {
		return alternateApproverId;
	}

	public void setAlternateApproverId(long alternateApproverId) {
		this.alternateApproverId = alternateApproverId;
	}

	public String getInitiatorType() {
		return initiatorType;
	}

	public void setInitiatorType(String initiatorType) {
		this.initiatorType = initiatorType;
	}

	@Override
	public String toString() {
		return "UpdateConnectivityFormReq [indicator=" + indicator + ", formNumber=" + formNumber + ", formId=" + formId
				+ ", formTitle=" + formTitle + ", routeId=" + routeId + ", requestType=" + requestType
				+ ", employeeName=" + employeeName + ", employeeId=" + employeeId + ", employeeEmail=" + employeeEmail
				+ ", initiatedBy=" + initiatedBy + ", formStatus=" + formStatus + ", titleType=" + titleType
				+ ", previousTitleType=" + previousTitleType + ", newTitleType=" + newTitleType + ", previousLocation="
				+ previousLocation + ", otherTitle=" + otherTitle + ", systemAccess=" + systemAccess
				+ ", additionalAccess=" + additionalAccess + ", homeroomprogram=" + homeroomprogram + ", rationale="
				+ rationale + ", loggedInUserId=" + loggedInUserId + ", employeeLocationDetailList="
				+ employeeLocationDetailList + ", nurseAccessList=" + nurseAccessList + ", clerkAccessList="
				+ clerkAccessList + ", additionalAccessList=" + additionalAccessList + ", approverId=" + approverId
				+ ", alternateApproverId=" + alternateApproverId + ", initiatorType=" + initiatorType + "]";
	}

}
