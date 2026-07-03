/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class UpcAssngResp {
	private long id;
	private String upcomingDate;
	private String contractNo;
	private String quoteId;
	private String pickupLocation;
	private String destinationocation;

	public UpcAssngResp() {
	}

	public UpcAssngResp(long id, String upcomingDate, String contractNo, String quoteId, String pickupLocation,
			String destinationocation) {
		this.id = id;
		this.upcomingDate = upcomingDate;
		this.contractNo = contractNo;
		this.quoteId = quoteId;
		this.pickupLocation = pickupLocation;
		this.destinationocation = destinationocation;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getUpcomingDate() {
		return upcomingDate;
	}

	public void setUpcomingDate(String upcomingDate) {
		this.upcomingDate = upcomingDate;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public String getQuoteId() {
		return quoteId;
	}

	public void setQuoteId(String quoteId) {
		this.quoteId = quoteId;
	}

	public String getPickupLocation() {
		return pickupLocation;
	}

	public void setPickupLocation(String pickupLocation) {
		this.pickupLocation = pickupLocation;
	}

	public String getDestinationocation() {
		return destinationocation;
	}

	public void setDestinationocation(String destinationocation) {
		this.destinationocation = destinationocation;
	}

	@Override
	public String toString() {
		return "UpcAssngResp [id=" + id + ", upcomingDate=" + upcomingDate + ", contractNo=" + contractNo + ", quoteId="
				+ quoteId + ", pickupLocation=" + pickupLocation + ", destinationocation=" + destinationocation + "]";
	}

}
