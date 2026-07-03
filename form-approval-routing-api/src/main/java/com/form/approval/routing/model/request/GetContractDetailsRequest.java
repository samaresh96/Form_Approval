/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetContractDetailsRequest {

	private String contractNo;
	private int pageSize;
	private int pageNumber;
	private String configKeys;
	private String quoteReference;
	private String job;
	private String confirmNo;
	private long pickupLocationId;
	private String destination;
	private long driverId;
	private String returnStartDate;
	private String returnEndDate;
	private String displayValue;

	public GetContractDetailsRequest() {

	}

	public GetContractDetailsRequest(String contractNo, int pageSize, int pageNumber, String configKeys,
			String quoteReference, String job, String confirmNo, long pickupLocationId, String destination,
			long driverId, String returnStartDate, String returnEndDate, String displayValue) {

		this.contractNo = contractNo;
		this.pageSize = pageSize;
		this.pageNumber = pageNumber;
		this.configKeys = configKeys;
		this.quoteReference = quoteReference;
		this.job = job;
		this.confirmNo = confirmNo;
		this.pickupLocationId = pickupLocationId;
		this.destination = destination;
		this.driverId = driverId;
		this.returnStartDate = returnStartDate;
		this.returnEndDate = returnEndDate;
		this.displayValue = displayValue;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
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

	public String getQuoteReference() {
		return quoteReference;
	}

	public void setQuoteReference(String quoteReference) {
		this.quoteReference = quoteReference;
	}

	public String getJob() {
		return job;
	}

	public void setJob(String job) {
		this.job = job;
	}

	public String getConfirmNo() {
		return confirmNo;
	}

	public void setConfirmNo(String confirmNo) {
		this.confirmNo = confirmNo;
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

	public long getDriverId() {
		return driverId;
	}

	public void setDriverId(long driverId) {
		this.driverId = driverId;
	}

	public String getReturnStartDate() {
		return returnStartDate;
	}

	public void setReturnStartDate(String returnStartDate) {
		this.returnStartDate = returnStartDate;
	}

	public String getReturnEndDate() {
		return returnEndDate;
	}

	public void setReturnEndDate(String returnEndDate) {
		this.returnEndDate = returnEndDate;
	}

	public String getDisplayValue() {
		return displayValue;
	}

	public void setDisplayValue(String displayValue) {
		this.displayValue = displayValue;
	}

	@Override
	public String toString() {
		return "GetContractDetailsRequest [contractNo=" + contractNo + ", pageSize=" + pageSize + ", pageNumber="
				+ pageNumber + ", configKeys=" + configKeys + ", quoteReference=" + quoteReference + ", job=" + job
				+ ", confirmNo=" + confirmNo + ", pickupLocationId=" + pickupLocationId + ", destination=" + destination
				+ ", driverId=" + driverId + ", returnStartDate=" + returnStartDate + ", returnEndDate=" + returnEndDate
				+ ", displayValue=" + displayValue + "]";
	}

}
