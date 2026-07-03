/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetConnectivityFormInfoResp {

	private long formNo;
	private long formId;
	private String formName;
	private String formType;
	private String formAbbrev;
	private long rId;
	private String formTitle;
	private long routeId;
	private String routeName;
	private String requestType;
	private String requestTypeName;
	private long initiatedBy;
	private String initiatedByName;
	private String initiatedOn;
	private long currentHolder;
	private String formStatus;
	private String formStatusName;
	private String finalizedOn;
	private String resubmittedStatus;
	private String updatedOn;
	private String employeeName;
	private long employeeId;
	private String employeeEmail;
	private String titleType;
	private String titleTypeName;
	private String previousTitleType;
	private String previousTitleTypeName;
	private String newTitleType;
	private String newTitleTypeName;
	private String previousLocation;
	private String otherTitle;
	private String systemAccess;
	private String systemAccessName;
	private String additionalAccess;
	private String additionalAccessName;
	private String homeroomProgram;
	private String rationale;
	private long approverId;
	private long alternateApproverId;

	public GetConnectivityFormInfoResp() {
	}

	public GetConnectivityFormInfoResp(long formNo, long formId, String formName, String formType, String formAbbrev,
			long rId, String formTitle, long routeId, String routeName, String requestType, String requestTypeName,
			long initiatedBy, String initiatedByName, String initiatedOn, long currentHolder, String formStatus,
			String formStatusName, String finalizedOn, String resubmittedStatus, String updatedOn, String employeeName,
			long employeeId, String employeeEmail, String titleType, String titleTypeName, String previousTitleType,
			String previousTitleTypeName, String newTitleType, String newTitleTypeName, String previousLocation,
			String otherTitle, String systemAccess, String systemAccessName, String additionalAccess,
			String additionalAccessName, String homeroomProgram, String rationale, long approverId,
			long alternateApproverId) {
		this.formNo = formNo;
		this.formId = formId;
		this.formName = formName;
		this.formType = formType;
		this.formAbbrev = formAbbrev;
		this.rId = rId;
		this.formTitle = formTitle;
		this.routeId = routeId;
		this.routeName = routeName;
		this.requestType = requestType;
		this.requestTypeName = requestTypeName;
		this.initiatedBy = initiatedBy;
		this.initiatedByName = initiatedByName;
		this.initiatedOn = initiatedOn;
		this.currentHolder = currentHolder;
		this.formStatus = formStatus;
		this.formStatusName = formStatusName;
		this.finalizedOn = finalizedOn;
		this.resubmittedStatus = resubmittedStatus;
		this.updatedOn = updatedOn;
		this.employeeName = employeeName;
		this.employeeId = employeeId;
		this.employeeEmail = employeeEmail;
		this.titleType = titleType;
		this.titleTypeName = titleTypeName;
		this.previousTitleType = previousTitleType;
		this.previousTitleTypeName = previousTitleTypeName;
		this.newTitleType = newTitleType;
		this.newTitleTypeName = newTitleTypeName;
		this.previousLocation = previousLocation;
		this.otherTitle = otherTitle;
		this.systemAccess = systemAccess;
		this.systemAccessName = systemAccessName;
		this.additionalAccess = additionalAccess;
		this.additionalAccessName = additionalAccessName;
		this.homeroomProgram = homeroomProgram;
		this.rationale = rationale;
		this.approverId = approverId;
		this.alternateApproverId = alternateApproverId;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	public String getFormName() {
		return formName;
	}

	public void setFormName(String formName) {
		this.formName = formName;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	public String getFormAbbrev() {
		return formAbbrev;
	}

	public void setFormAbbrev(String formAbbrev) {
		this.formAbbrev = formAbbrev;
	}

	public long getrId() {
		return rId;
	}

	public void setrId(long rId) {
		this.rId = rId;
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

	public String getRouteName() {
		return routeName;
	}

	public void setRouteName(String routeName) {
		this.routeName = routeName;
	}

	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public String getRequestTypeName() {
		return requestTypeName;
	}

	public void setRequestTypeName(String requestTypeName) {
		this.requestTypeName = requestTypeName;
	}

	public long getInitiatedBy() {
		return initiatedBy;
	}

	public void setInitiatedBy(long initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	public String getInitiatedByName() {
		return initiatedByName;
	}

	public void setInitiatedByName(String initiatedByName) {
		this.initiatedByName = initiatedByName;
	}

	public String getInitiatedOn() {
		return initiatedOn;
	}

	public void setInitiatedOn(String initiatedOn) {
		this.initiatedOn = initiatedOn;
	}

	public long getCurrentHolder() {
		return currentHolder;
	}

	public void setCurrentHolder(long currentHolder) {
		this.currentHolder = currentHolder;
	}

	public String getFormStatus() {
		return formStatus;
	}

	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	public String getFormStatusName() {
		return formStatusName;
	}

	public void setFormStatusName(String formStatusName) {
		this.formStatusName = formStatusName;
	}

	public String getFinalizedOn() {
		return finalizedOn;
	}

	public void setFinalizedOn(String finalizedOn) {
		this.finalizedOn = finalizedOn;
	}

	public String getResubmittedStatus() {
		return resubmittedStatus;
	}

	public void setResubmittedStatus(String resubmittedStatus) {
		this.resubmittedStatus = resubmittedStatus;
	}

	public String getUpdatedOn() {
		return updatedOn;
	}

	public void setUpdatedOn(String updatedOn) {
		this.updatedOn = updatedOn;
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

	public String getTitleType() {
		return titleType;
	}

	public void setTitleType(String titleType) {
		this.titleType = titleType;
	}

	public String getTitleTypeName() {
		return titleTypeName;
	}

	public void setTitleTypeName(String titleTypeName) {
		this.titleTypeName = titleTypeName;
	}

	public String getPreviousTitleType() {
		return previousTitleType;
	}

	public void setPreviousTitleType(String previousTitleType) {
		this.previousTitleType = previousTitleType;
	}

	public String getPreviousTitleTypeName() {
		return previousTitleTypeName;
	}

	public void setPreviousTitleTypeName(String previousTitleTypeName) {
		this.previousTitleTypeName = previousTitleTypeName;
	}

	public String getNewTitleType() {
		return newTitleType;
	}

	public void setNewTitleType(String newTitleType) {
		this.newTitleType = newTitleType;
	}

	public String getNewTitleTypeName() {
		return newTitleTypeName;
	}

	public void setNewTitleTypeName(String newTitleTypeName) {
		this.newTitleTypeName = newTitleTypeName;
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

	public String getSystemAccessName() {
		return systemAccessName;
	}

	public void setSystemAccessName(String systemAccessName) {
		this.systemAccessName = systemAccessName;
	}

	public String getAdditionalAccess() {
		return additionalAccess;
	}

	public void setAdditionalAccess(String additionalAccess) {
		this.additionalAccess = additionalAccess;
	}

	public String getAdditionalAccessName() {
		return additionalAccessName;
	}

	public void setAdditionalAccessName(String additionalAccessName) {
		this.additionalAccessName = additionalAccessName;
	}

	public String getHomeroomProgram() {
		return homeroomProgram;
	}

	public void setHomeroomProgram(String homeroomProgram) {
		this.homeroomProgram = homeroomProgram;
	}

	public String getRationale() {
		return rationale;
	}

	public void setRationale(String rationale) {
		this.rationale = rationale;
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

	@Override
	public String toString() {
		return "GetConnectivityFormInfoResp [formNo=" + formNo + ", formId=" + formId + ", formName=" + formName
				+ ", formType=" + formType + ", formAbbrev=" + formAbbrev + ", rId=" + rId + ", formTitle=" + formTitle
				+ ", routeId=" + routeId + ", routeName=" + routeName + ", requestType=" + requestType
				+ ", requestTypeName=" + requestTypeName + ", initiatedBy=" + initiatedBy + ", initiatedByName="
				+ initiatedByName + ", initiatedOn=" + initiatedOn + ", currentHolder=" + currentHolder
				+ ", formStatus=" + formStatus + ", formStatusName=" + formStatusName + ", finalizedOn=" + finalizedOn
				+ ", resubmittedStatus=" + resubmittedStatus + ", updatedOn=" + updatedOn + ", employeeName="
				+ employeeName + ", employeeId=" + employeeId + ", employeeEmail=" + employeeEmail + ", titleType="
				+ titleType + ", titleTypeName=" + titleTypeName + ", previousTitleType=" + previousTitleType
				+ ", previousTitleTypeName=" + previousTitleTypeName + ", newTitleType=" + newTitleType
				+ ", newTitleTypeName=" + newTitleTypeName + ", previousLocation=" + previousLocation + ", otherTitle="
				+ otherTitle + ", systemAccess=" + systemAccess + ", systemAccessName=" + systemAccessName
				+ ", additionalAccess=" + additionalAccess + ", additionalAccessName=" + additionalAccessName
				+ ", homeroomProgram=" + homeroomProgram + ", rationale=" + rationale + ", approverId=" + approverId
				+ ", alternateApproverId=" + alternateApproverId + "]";
	}

}
