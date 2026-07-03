/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetQuoteDetailsResp {

	private long id;
	private String organization;
	private String pickupDate;
	private String pickupTime;
	private String returnDate;
	private String returnTime;
	private String pickupLocation;
	private String destinationLocation;
	private String enteredBy;

	public GetQuoteDetailsResp() {
	}

	public GetQuoteDetailsResp(
			long id,
			String organization,
			String pickupDate,
			String pickupTime,
			String returnDate,
			String returnTime,
			String pickupLocation,
			String destinationLocation,
			String enteredBy) {

		this.id = id;
		this.organization = organization;
		this.pickupDate = pickupDate;
		this.pickupTime = pickupTime;
		this.returnDate = returnDate;
		this.returnTime = returnTime;
		this.pickupLocation = pickupLocation;
		this.destinationLocation = destinationLocation;
		this.enteredBy = enteredBy;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getOrganization() {
		return organization;
	}

	public void setOrganization(String organization) {
		this.organization = organization;
	}

	public String getPickupDate() {
		return pickupDate;
	}

	public void setPickupDate(String pickupDate) {
		this.pickupDate = pickupDate;
	}

	public String getPickupTime() {
		return pickupTime;
	}

	public void setPickupTime(String pickupTime) {
		this.pickupTime = pickupTime;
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

	public String getEnteredBy() {
		return enteredBy;
	}

	public void setEnteredBy(String enteredBy) {
		this.enteredBy = enteredBy;
	}

	@Override
	public String toString() {
		return "GetQuoteDetailsResp [id=" + id +
				", organization=" + organization +
				", pickupDate=" + pickupDate +
				", pickupTime=" + pickupTime +
				", returnDate=" + returnDate +
				", returnTime=" + returnTime +
				", pickupLocation=" + pickupLocation +
				", destinationLocation=" + destinationLocation +
				", enteredBy=" + enteredBy + "]";
	}
}
