/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetContractDetailsResp {

	private long id;
	private String contractNo;
	private String quoteReference;
	private String job;
	private String confirmNo;
	private String pickupLocation;
	private String destinationLocation;
	private String driverDetails;
	private String departureTime;
	private String returnDate;
	private String returnTime;

	public GetContractDetailsResp() {
	}

	public GetContractDetailsResp(long id, String contractNo, String quoteReference, String job, String confirmNo,
			String pickupLocation, String destinationLocation, String driverDetails, String departureTime,
			String returnDate, String returnTime) {

		this.id = id;
		this.contractNo = contractNo;
		this.quoteReference = quoteReference;
		this.job = job;
		this.confirmNo = confirmNo;
		this.pickupLocation = pickupLocation;
		this.destinationLocation = destinationLocation;
		this.driverDetails = driverDetails;
		this.departureTime = departureTime;
		this.returnDate = returnDate;
		this.returnTime = returnTime;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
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

	public String getPickupLocation() {
		return pickupLocation;
	}

	public void setPickupLocation(String pickupLocation) {
		this.pickupLocation = pickupLocation;
	}

	public String getDestinationLocation() {
		return destinationLocation;
	}

	public void setDestinationLocation(String destinationLocation) {
		this.destinationLocation = destinationLocation;
	}

	public String getDriverDetails() {
		return driverDetails;
	}

	public void setDriverDetails(String driverDetails) {
		this.driverDetails = driverDetails;
	}

	public String getDepartureTime() {
		return departureTime;
	}

	public void setDepartureTime(String departureTime) {
		this.departureTime = departureTime;
	}

	public String getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(String returnDate) {
		this.returnDate = returnDate;
	}

	public String getReturnTime() {
		return returnTime;
	}

	public void setReturnTime(String returnTime) {
		this.returnTime = returnTime;
	}

	@Override
	public String toString() {
		return "GetContractDetailsResp [id=" + id + ", contractNo=" + contractNo + ", quoteReference=" + quoteReference
				+ ", job=" + job + ", confirmNo=" + confirmNo + ", pickupLocation=" + pickupLocation
				+ ", destinationLocation=" + destinationLocation + ", driverDetails=" + driverDetails
				+ ", departureTime=" + departureTime + ", returnDate=" + returnDate + ", returnTime=" + returnTime
				+ "]";
	}
}
