/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetBudgetTransferFormReq {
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

	public GetBudgetTransferFormReq() {
	}

	public GetBudgetTransferFormReq(long id, long formNo, int pageSize, int pageNumber, long userId, String callFrom,
			String configKeys, String displayValue, String routeType, String loggedInUserId,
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

	/**
	 * @return the id
	 */
	public long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(long id) {
		this.id = id;
	}

	/**
	 * @return the formNo
	 */
	public long getFormNo() {
		return formNo;
	}

	/**
	 * @param formNo the formNo to set
	 */
	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	/**
	 * @return the pageSize
	 */
	public int getPageSize() {
		return pageSize;
	}

	/**
	 * @param pageSize the pageSize to set
	 */
	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	/**
	 * @return the pageNumber
	 */
	public int getPageNumber() {
		return pageNumber;
	}

	/**
	 * @param pageNumber the pageNumber to set
	 */
	public void setPageNumber(int pageNumber) {
		this.pageNumber = pageNumber;
	}

	/**
	 * @return the userId
	 */
	public long getUserId() {
		return userId;
	}

	/**
	 * @param userId the userId to set
	 */
	public void setUserId(long userId) {
		this.userId = userId;
	}

	/**
	 * @return the callFrom
	 */
	public String getCallFrom() {
		return callFrom;
	}

	/**
	 * @param callFrom the callFrom to set
	 */
	public void setCallFrom(String callFrom) {
		this.callFrom = callFrom;
	}

	/**
	 * @return the configKeys
	 */
	public String getConfigKeys() {
		return configKeys;
	}

	/**
	 * @param configKeys the configKeys to set
	 */
	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	/**
	 * @return the displayValue
	 */
	public String getDisplayValue() {
		return displayValue;
	}

	/**
	 * @param displayValue the displayValue to set
	 */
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

	public long getRoutedApproverId() {
		return routedApproverId;
	}

	public void setRoutedApproverId(long routedApproverId) {
		this.routedApproverId = routedApproverId;
	}

	public String getBulkApproveUserType() {
		return bulkApproveUserType;
	}

	public void setBulkApproveUserType(String bulkApproveUserType) {
		this.bulkApproveUserType = bulkApproveUserType;
	}

	@Override
	public String toString() {
		return "GetBudgetTransferFormReq [id=" + id + ", formNo=" + formNo + ", pageSize=" + pageSize + ", pageNumber="
				+ pageNumber + ", userId=" + userId + ", callFrom=" + callFrom + ", configKeys=" + configKeys
				+ ", displayValue=" + displayValue + ", routeType=" + routeType + ", loggedInUserId=" + loggedInUserId
				+ ", alternateApproverIds=" + alternateApproverIds + ", routeNo=" + routeNo + ", formId=" + formId
				+ ", title=" + title + ", searchUserId=" + searchUserId + ", statusAbbrev=" + statusAbbrev
				+ ", routedApproverId=" + routedApproverId + ", searchDateFor=" + searchDateFor + ", startDate="
				+ startDate + ", endDate=" + endDate + ", lookupType=" + lookupType + ", formInfoType=" + formInfoType
				+ ", bulkApproveUserType=" + bulkApproveUserType + "]";
	}

}
