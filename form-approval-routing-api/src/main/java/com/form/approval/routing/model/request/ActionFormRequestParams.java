/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class ActionFormRequestParams {
	private long formNo;
	private int pageSize;
	private int pageNumber;
	private long userId;
	private String alternateApproverIds;
	private String callFrom;
	private long routeNo;
	private long formId;
	private String title;
	private long searchUserId;
	private String statusAbbrev;
	private String searchDateFor;
	private String startDate;
	private String endDate;
	private String bulkApproveUserType;
	private String lookupType;
	private String formInfoType;
	private long routedApproverId;

	private String configKeys;

	public ActionFormRequestParams() {

	}

	public ActionFormRequestParams(long formNo, int pageSize, int pageNumber, long userId, String alternateApproverIds,
			String callFrom, long routeNo, long formId, String title, long searchUserId, String statusAbbrev,
			String searchDateFor, String startDate, String endDate, String bulkApproveUserType, String lookupType,
			String formInfoType, long routedApproverId, String configKeys) {
		this.formNo = formNo;
		this.pageSize = pageSize;
		this.pageNumber = pageNumber;
		this.userId = userId;
		this.alternateApproverIds = alternateApproverIds;
		this.callFrom = callFrom;
		this.routeNo = routeNo;
		this.formId = formId;
		this.title = title;
		this.searchUserId = searchUserId;
		this.statusAbbrev = statusAbbrev;
		this.searchDateFor = searchDateFor;
		this.startDate = startDate;
		this.endDate = endDate;
		this.bulkApproveUserType = bulkApproveUserType;
		this.lookupType = lookupType;
		this.formInfoType = formInfoType;
		this.routedApproverId = routedApproverId;
		this.configKeys = configKeys;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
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

	public String getBulkApproveUserType() {
		return bulkApproveUserType;
	}

	public void setBulkApproveUserType(String bulkApproveUserType) {
		this.bulkApproveUserType = bulkApproveUserType;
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

	public String getAlternateApproverIds() {
		return alternateApproverIds;
	}

	public void setAlternateApproverIds(String alternateApproverIds) {
		this.alternateApproverIds = alternateApproverIds;
	}

	public long getRoutedApproverId() {
		return routedApproverId;
	}

	public void setRoutedApproverId(long routedApproverId) {
		this.routedApproverId = routedApproverId;
	}

	@Override
	public String toString() {
		return "ActionFormRequestParams [formNo=" + formNo + ", pageSize=" + pageSize + ", pageNumber=" + pageNumber
				+ ", userId=" + userId + ", alternateApproverIds=" + alternateApproverIds + ", callFrom=" + callFrom
				+ ", routeNo=" + routeNo + ", formId=" + formId + ", title=" + title + ", searchUserId=" + searchUserId
				+ ", statusAbbrev=" + statusAbbrev + ", searchDateFor=" + searchDateFor + ", startDate=" + startDate
				+ ", endDate=" + endDate + ", bulkApproveUserType=" + bulkApproveUserType + ", lookupType=" + lookupType
				+ ", formInfoType=" + formInfoType + ", routedApproverId=" + routedApproverId + ", configKeys="
				+ configKeys + "]";
	}

}
