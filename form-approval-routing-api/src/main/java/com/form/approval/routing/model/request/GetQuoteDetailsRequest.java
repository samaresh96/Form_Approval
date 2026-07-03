/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetQuoteDetailsRequest {

	private long organizationId;
	private int pageSize;
	private int pageNumber;
	private String configKeys;
	private String displayValue;
	private String userType;
	private String startDate;
	private String endDate;
	private String callFrom;
	private long pickupLocationId;
	private String destination;
	private long enteredbyId;

	public GetQuoteDetailsRequest() {

	}

	public GetQuoteDetailsRequest(long organizationId, int pageSize, int pageNumber, String configKeys,
			String displayValue, String userType, String startDate, String endDate, String callFrom,
			long pickupLocationId, String destination, long enteredbyId) {
	
		this.organizationId = organizationId;
		this.pageSize = pageSize;
		this.pageNumber = pageNumber;
		this.configKeys = configKeys;
		this.displayValue = displayValue;
		this.userType = userType;
		this.startDate = startDate;
		this.endDate = endDate;
		this.callFrom = callFrom;
		this.pickupLocationId = pickupLocationId;
		this.destination = destination;
		this.enteredbyId = enteredbyId;
	}

	public long getOrganizationId() {
		return organizationId;
	}

	public void setOrganizationId(long organizationId) {
		this.organizationId = organizationId;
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

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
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

	public String getCallFrom() {
		return callFrom;
	}

	public void setCallFrom(String callFrom) {
		this.callFrom = callFrom;
	}

	public long getPickupLocationId() {
		return pickupLocationId;
	}

	public void setPickupLocationId(long pickupLocationId) {
		this.pickupLocationId = pickupLocationId;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public long getEnteredbyId() {
		return enteredbyId;
	}

	public void setEnteredbyId(long enteredbyId) {
		this.enteredbyId = enteredbyId;
	}

	@Override
	public String toString() {
		return "GetQuoteDetailsRequest [organizationId=" + organizationId + ", pageSize=" + pageSize + ", pageNumber="
				+ pageNumber + ", configKeys=" + configKeys + ", displayValue=" + displayValue + ", userType="
				+ userType + ", startDate=" + startDate + ", endDate=" + endDate + ", callFrom=" + callFrom
				+ ", pickupLocationId=" + pickupLocationId + ", destination=" + destination + ", enteredbyId="
				+ enteredbyId + "]";
	}

}
