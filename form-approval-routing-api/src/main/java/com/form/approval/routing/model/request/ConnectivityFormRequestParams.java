/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class ConnectivityFormRequestParams {

	private long id;
	private long formNo;
	private int pageSize;
	private int pageNumber;
	private long userId;
	private String callFrom;
	private String configKeys;
	private String displayValue;
	private String routeType;
	private String loggedInUserId;
	private String alternateApproverIds;
	private long routeNo;
	private long formId;
	private String title;
	private long searchUserId;
	private String statusAbbrev;
	private long routedApproverId;
	private String searchDateFor;
	private String startDate;
	private String endDate;
	private String lookupType;
	private String formInfoType;
	private String bulkApproveUserType;

	public ConnectivityFormRequestParams() {
	}

	public ConnectivityFormRequestParams(long id, long formNo, int pageSize, int pageNumber, long userId,
			String callFrom, String configKeys, String displayValue, String routeType, String loggedInUserId,
			String alternateApproverIds, long routeNo, long formId, String title, long searchUserId,
			String statusAbbrev, long routedApproverId, String searchDateFor, String startDate, String endDate,
			String lookupType, String formInfoType, String bulkApproveUserType) {

		this.id = id;
		this.formNo = formNo;
		this.pageSize = pageSize;
		this.pageNumber = pageNumber;
		this.userId = userId;
		this.callFrom = callFrom;
		this.configKeys = configKeys;
		this.displayValue = displayValue;
		this.routeType = routeType;
		this.loggedInUserId = loggedInUserId;
		this.alternateApproverIds = alternateApproverIds;
		this.routeNo = routeNo;
		this.formId = formId;
		this.title = title;
		this.searchUserId = searchUserId;
		this.statusAbbrev = statusAbbrev;
		this.routedApproverId = routedApproverId;
		this.searchDateFor = searchDateFor;
		this.startDate = startDate;
		this.endDate = endDate;
		this.lookupType = lookupType;
		this.formInfoType = formInfoType;
		this.bulkApproveUserType = bulkApproveUserType;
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

	public int getPageSize() {
		return pageSize;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public int getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(int pageNumber) {
		this.pageNumber = pageNumber;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public String getCallFrom() {
		return callFrom;
	}

	public void setCallFrom(String callFrom) {
		this.callFrom = callFrom;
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

	public String getRouteType() {
		return routeType;
	}

	public void setRouteType(String routeType) {
		this.routeType = routeType;
	}

	public String getLoggedInUserId() {
		return loggedInUserId;
	}

	public void setLoggedInUserId(String loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	public String getAlternateApproverIds() {
		return alternateApproverIds;
	}

	public void setAlternateApproverIds(String alternateApproverIds) {
		this.alternateApproverIds = alternateApproverIds;
	}

	public long getRouteNo() {
		return routeNo;
	}

	public void setRouteNo(long routeNo) {
		this.routeNo = routeNo;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public long getSearchUserId() {
		return searchUserId;
	}

	public void setSearchUserId(long searchUserId) {
		this.searchUserId = searchUserId;
	}

	public String getStatusAbbrev() {
		return statusAbbrev;
	}

	public void setStatusAbbrev(String statusAbbrev) {
		this.statusAbbrev = statusAbbrev;
	}

	public long getRoutedApproverId() {
		return routedApproverId;
	}

	public void setRoutedApproverId(long routedApproverId) {
		this.routedApproverId = routedApproverId;
	}

	public String getSearchDateFor() {
		return searchDateFor;
	}

	public void setSearchDateFor(String searchDateFor) {
		this.searchDateFor = searchDateFor;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getLookupType() {
		return lookupType;
	}

	public void setLookupType(String lookupType) {
		this.lookupType = lookupType;
	}

	public String getFormInfoType() {
		return formInfoType;
	}

	public void setFormInfoType(String formInfoType) {
		this.formInfoType = formInfoType;
	}

	public String getBulkApproveUserType() {
		return bulkApproveUserType;
	}

	public void setBulkApproveUserType(String bulkApproveUserType) {
		this.bulkApproveUserType = bulkApproveUserType;
	}

	@Override
	public String toString() {
		return "ConnectivityFormRequestParams [id=" + id + ", formNo=" + formNo + ", pageSize=" + pageSize
				+ ", pageNumber=" + pageNumber + ", userId=" + userId + ", callFrom=" + callFrom + ", configKeys="
				+ configKeys + ", displayValue=" + displayValue + ", routeType=" + routeType + ", loggedInUserId="
				+ loggedInUserId + ", alternateApproverIds=" + alternateApproverIds + ", routeNo=" + routeNo
				+ ", formId=" + formId + ", title=" + title + ", searchUserId=" + searchUserId + ", statusAbbrev="
				+ statusAbbrev + ", routedApproverId=" + routedApproverId + ", searchDateFor=" + searchDateFor
				+ ", startDate=" + startDate + ", endDate=" + endDate + ", lookupType=" + lookupType + ", formInfoType="
				+ formInfoType + ", bulkApproveUserType=" + bulkApproveUserType + "]";
	}

	

}
