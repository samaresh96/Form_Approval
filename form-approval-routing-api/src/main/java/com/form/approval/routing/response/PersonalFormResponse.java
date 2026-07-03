/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PersonalFormResponse {
	private String indicator;
	private long formNo;
	private long formId;
	private long routeNo;
	private String formTitle;
	private String pdfHeader;
	private String formAbbrev;
	private String rationale;
	private String recommendation;
	private long routeId;
	private String routeName;
	private long organisedBy;
	private String organisedByName;
	private int locationId;
	private String locationName;
	private String resolutionType;
	private String resolutionTypeName;
	private String pFormType;
	private String pFormTypeName;
	private String actionItem;
	private String actionItemName;
	private String empName;
	private String empId;
	private String empIitle;
	private String empPositionNo;
	private String empAddr;
	private int pFormMonth;
	private String pFormStep;
	private String pFormStepName;
	private String oldAccNo;
	private String newAccNo;
	private String oldUpc;
	private String newUpc;
	private String salary;
	private String longevity;
	private String oldLocation;
	private String newLocation;
	private String payLocation;
	private String jobCode;
	private String effectiveDt;
	private long initiatedBy;
	private String initiatedByName;
	private String intitiatedOn;
	private long currentHolder;
	private String formStatus;
	private String formStatusName;
	private String fundStatus;
	private String resubmittedStatus;
	private String updatedOn;
	private String approvedComment;

	@JsonProperty("loggedInUserID")
	private String loggedInUserId;

	public PersonalFormResponse() {

	}

	public PersonalFormResponse(long formNo, long formId, long routeNo, String formTitle, String pdfHeader,
			String formAbbrev, String rationale, String recommendation, long routeId, String routeName,
			long organisedBy, String organisedByName, int locationId, String locationName, String resolutionType,
			String resolutionTypeName, String pFormType, String pFormTypeName, String actionItem, String actionItemName,
			String empName, String empId, String empIitle, String empPositionNo, String empAddr, int pFormMonth,
			String pFormStep, String pFormStepName, String oldAccNo, String newAccNo, String oldUpc, String newUpc,
			String salary, String longevity, String oldLocation, String newLocation, String payLocation, String jobCode,
			String effectiveDt, long initiatedBy, String initiatedByName, String intitiatedOn, long currentHolder,
			String formStatus, String formStatusName, String fundStatus, String resubmittedStatus, String updatedOn,
			String approvedComment) {

		this.formNo = formNo;
		this.formId = formId;
		this.routeNo = routeNo;
		this.formTitle = formTitle;
		this.rationale = rationale;
		this.recommendation = recommendation;
		this.routeId = routeId;
		this.routeName = routeName;
		this.organisedBy = organisedBy;
		this.locationId = locationId;
		this.locationName = locationName;
		this.resolutionType = resolutionType;
		this.resolutionTypeName = resolutionTypeName;
		this.pFormType = pFormType;
		this.pFormTypeName = pFormTypeName;
		this.actionItem = actionItem;
		this.actionItemName = actionItemName;
		this.empName = empName;
		this.empId = empId;
		this.empIitle = empIitle;
		this.empPositionNo = empPositionNo;
		this.empAddr = empAddr;
		this.pFormMonth = pFormMonth;
		this.pFormStep = pFormStep;
		this.pFormStepName = pFormStepName;
		this.oldAccNo = oldAccNo;
		this.newAccNo = newAccNo;
		this.oldUpc = oldUpc;
		this.newUpc = newUpc;
		this.salary = salary;
		this.longevity = longevity;
		this.oldLocation = oldLocation;
		this.newLocation = newLocation;
		this.payLocation = payLocation;
		this.jobCode = jobCode;
		this.effectiveDt = effectiveDt;
		this.initiatedBy = initiatedBy;
		this.initiatedByName = initiatedByName;
		this.intitiatedOn = intitiatedOn;
		this.currentHolder = currentHolder;
		this.formStatus = formStatus;
		this.formStatusName = formStatusName;
		this.fundStatus = fundStatus;
		this.resubmittedStatus = resubmittedStatus;
		this.updatedOn = updatedOn;
		this.pdfHeader = pdfHeader;
		this.organisedByName = organisedByName;
		this.formAbbrev = formAbbrev;
		this.approvedComment = approvedComment;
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

	public long getRouteNo() {
		return routeNo;
	}

	public void setRouteNo(long routeNo) {
		this.routeNo = routeNo;
	}

	public String getFormTitle() {
		return formTitle;
	}

	public void setFormTitle(String formTitle) {
		this.formTitle = formTitle;
	}

	public String getRationale() {
		return rationale;
	}

	public void setRationale(String rationale) {
		this.rationale = rationale;
	}

	public String getRecommendation() {
		return recommendation;
	}

	public void setRecommendation(String recommendation) {
		this.recommendation = recommendation;
	}

	public long getRouteId() {
		return routeId;
	}

	public void setRouteId(long routeId) {
		this.routeId = routeId;
	}

	/**
	 * @return the routeName
	 */
	public String getRouteName() {
		return routeName;
	}

	/**
	 * @param routeName the routeName to set
	 */
	public void setRouteName(String routeName) {
		this.routeName = routeName;
	}

	public long getOrganisedBy() {
		return organisedBy;
	}

	public void setOrganisedBy(long organisedBy) {
		this.organisedBy = organisedBy;
	}

	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	/**
	 * @return the locationName
	 */
	public String getLocationName() {
		return locationName;
	}

	/**
	 * @param locationName the locationName to set
	 */
	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public String getResolutionType() {
		return resolutionType;
	}

	public void setResolutionType(String resolutionType) {
		this.resolutionType = resolutionType;
	}

	/**
	 * @return the resolutionTypeName
	 */
	public String getResolutionTypeName() {
		return resolutionTypeName;
	}

	/**
	 * @param resolutionTypeName the resolutionTypeName to set
	 */
	public void setResolutionTypeName(String resolutionTypeName) {
		this.resolutionTypeName = resolutionTypeName;
	}

	public String getpFormType() {
		return pFormType;
	}

	public void setpFormType(String pFormType) {
		this.pFormType = pFormType;
	}

	public String getpFormTypeName() {
		return pFormTypeName;
	}

	public void setpFormTypeName(String pFormTypeName) {
		this.pFormTypeName = pFormTypeName;
	}

	public String getActionItem() {
		return actionItem;
	}

	public void setActionItem(String actionItem) {
		this.actionItem = actionItem;
	}

	public String getActionItemName() {
		return actionItemName;
	}

	public void setActionItemName(String actionItemName) {
		this.actionItemName = actionItemName;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getEmpIitle() {
		return empIitle;
	}

	public void setEmpIitle(String empIitle) {
		this.empIitle = empIitle;
	}

	public String getEmpPositionNo() {
		return empPositionNo;
	}

	public void setEmpPositionNo(String empPositionNo) {
		this.empPositionNo = empPositionNo;
	}

	public String getEmpAddr() {
		return empAddr;
	}

	public void setEmpAddr(String empAddr) {
		this.empAddr = empAddr;
	}

	public int getpFormMonth() {
		return pFormMonth;
	}

	public void setpFormMonth(int pFormMonth) {
		this.pFormMonth = pFormMonth;
	}

	public String getpFormStep() {
		return pFormStep;
	}

	public void setpFormStep(String pFormStep) {
		this.pFormStep = pFormStep;
	}

	public String getpFormStepName() {
		return pFormStepName;
	}

	public void setpFormStepName(String pFormStepName) {
		this.pFormStepName = pFormStepName;
	}

	public String getOldAccNo() {
		return oldAccNo;
	}

	public void setOldAccNo(String oldAccNo) {
		this.oldAccNo = oldAccNo;
	}

	public String getNewAccNo() {
		return newAccNo;
	}

	public void setNewAccNo(String newAccNo) {
		this.newAccNo = newAccNo;
	}

	public String getOldUpc() {
		return oldUpc;
	}

	public void setOldUpc(String oldUpc) {
		this.oldUpc = oldUpc;
	}

	public String getNewUpc() {
		return newUpc;
	}

	public void setNewUpc(String newUpc) {
		this.newUpc = newUpc;
	}

	public String getSalary() {
		return salary;
	}

	public void setSalary(String salary) {
		this.salary = salary;
	}

	public String getLongevity() {
		return longevity;
	}

	public void setLongevity(String longevity) {
		this.longevity = longevity;
	}

	public String getOldLocation() {
		return oldLocation;
	}

	public void setOldLocation(String oldLocation) {
		this.oldLocation = oldLocation;
	}

	public String getNewLocation() {
		return newLocation;
	}

	public void setNewLocation(String newLocation) {
		this.newLocation = newLocation;
	}

	public String getPayLocation() {
		return payLocation;
	}

	public void setPayLocation(String payLocation) {
		this.payLocation = payLocation;
	}

	public String getJobCode() {
		return jobCode;
	}

	public void setJobCode(String jobCode) {
		this.jobCode = jobCode;
	}

	public String getEffectiveDt() {
		return effectiveDt;
	}

	public void setEffectiveDt(String effectiveDt) {
		this.effectiveDt = effectiveDt;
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

	public String getIntitiatedOn() {
		return intitiatedOn;
	}

	public void setIntitiatedOn(String intitiatedOn) {
		this.intitiatedOn = intitiatedOn;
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

	/**
	 * @return the formStatusName
	 */
	public String getFormStatusName() {
		return formStatusName;
	}

	/**
	 * @param formStatusName the formStatusName to set
	 */
	public void setFormStatusName(String formStatusName) {
		this.formStatusName = formStatusName;
	}

	public String getFundStatus() {
		return fundStatus;
	}

	public void setFundStatus(String fundStatus) {
		this.fundStatus = fundStatus;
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

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public String getLoggedInUserId() {
		return loggedInUserId;
	}

	public void setLoggedInUserId(String loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	public String getPdfHeader() {
		return pdfHeader;
	}

	public void setPdfHeader(String pdfHeader) {
		this.pdfHeader = pdfHeader;
	}

	public String getOrganisedByName() {
		return organisedByName;
	}

	public void setOrganisedByName(String organisedByName) {
		this.organisedByName = organisedByName;
	}

	public String getFormAbbrev() {
		return formAbbrev;
	}

	public void setFormAbbrev(String formAbbrev) {
		this.formAbbrev = formAbbrev;
	}

	public String getApprovedComment() {
		return approvedComment;
	}

	public void setApprovedComment(String approvedComment) {
		this.approvedComment = approvedComment;
	}

	@Override
	public String toString() {
		return "PersonalFormResponse [indicator=" + indicator + ", formNo=" + formNo + ", formId=" + formId
				+ ", routeNo=" + routeNo + ", formTitle=" + formTitle + ", pdfHeader=" + pdfHeader + ", formAbbrev="
				+ formAbbrev + ", rationale=" + rationale + ", recommendation=" + recommendation + ", routeId="
				+ routeId + ", routeName=" + routeName + ", organisedBy=" + organisedBy + ", organisedByName="
				+ organisedByName + ", locationId=" + locationId + ", locationName=" + locationName
				+ ", resolutionType=" + resolutionType + ", resolutionTypeName=" + resolutionTypeName + ", pFormType="
				+ pFormType + ", pFormTypeName=" + pFormTypeName + ", actionItem=" + actionItem + ", actionItemName="
				+ actionItemName + ", empName=" + empName + ", empId=" + empId + ", empIitle=" + empIitle
				+ ", empPositionNo=" + empPositionNo + ", empAddr=" + empAddr + ", pFormMonth=" + pFormMonth
				+ ", pFormStep=" + pFormStep + ", pFormStepName=" + pFormStepName + ", oldAccNo=" + oldAccNo
				+ ", newAccNo=" + newAccNo + ", oldUpc=" + oldUpc + ", newUpc=" + newUpc + ", salary=" + salary
				+ ", longevity=" + longevity + ", oldLocation=" + oldLocation + ", newLocation=" + newLocation
				+ ", payLocation=" + payLocation + ", jobCode=" + jobCode + ", effectiveDt=" + effectiveDt
				+ ", initiatedBy=" + initiatedBy + ", initiatedByName=" + initiatedByName + ", intitiatedOn="
				+ intitiatedOn + ", currentHolder=" + currentHolder + ", formStatus=" + formStatus + ", formStatusName="
				+ formStatusName + ", fundStatus=" + fundStatus + ", resubmittedStatus=" + resubmittedStatus
				+ ", updatedOn=" + updatedOn + ", loggedInUserId=" + loggedInUserId + ", approvedComment="
				+ approvedComment + "]";
	}

}
