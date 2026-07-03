/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class UpdateTransportRequestFormReq {

	private String indicator;
	private long formNumber;
	private long formId;
	private String tripType;
	private String formTitle;
	private int organisation;
	private String requestorFirstName;
	private String requestorLastName;
	private String workNo;
	private String workEmail;
	private String accountNo;
	private int studentCount;
	private int noOfBus;
	private String pickupDate;
	private String pickupTime;
	private int pickupLocation;
	private String pickupAddress;
	private String pickupCity;
	private String pickupState;
	private String pickupZip;
	private String destinationLocation;
	private String destinationAddress;
	private String destinationCity;
	private String destinationState;
	private String returnDate;
	private String returnTime;
	private String specialInfo;
	private long routeId;
	private long initiatedBy;
	private String formStatus;
	private long userId;

	public UpdateTransportRequestFormReq() {
	}

	public UpdateTransportRequestFormReq(String indicator, long formNumber, long formId, String tripType,
			String formTitle, int organisation, String requestorFirstName, String requestorLastName, String workNo,
			String workEmail, String accountNo, int studentCount, int noOfBus, String pickupDate, String pickupTime,
			int pickupLocation, String pickupAddress, String pickupCity, String pickupState, String pickupZip,
			String destinationLocation, String destinationAddress, String destinationCity, String destinationState,
			String returnDate, String returnTime, String specialInfo, long routeId, long initiatedBy, String formStatus,
			long userId) {

		this.indicator = indicator;
		this.formNumber = formNumber;
		this.formId = formId;
		this.tripType = tripType;
		this.formTitle = formTitle;
		this.organisation = organisation;
		this.requestorFirstName = requestorFirstName;
		this.requestorLastName = requestorLastName;
		this.workNo = workNo;
		this.workEmail = workEmail;
		this.accountNo = accountNo;
		this.studentCount = studentCount;
		this.noOfBus = noOfBus;
		this.pickupDate = pickupDate;
		this.pickupTime = pickupTime;
		this.pickupLocation = pickupLocation;
		this.pickupAddress = pickupAddress;
		this.pickupCity = pickupCity;
		this.pickupState = pickupState;
		this.pickupZip = pickupZip;
		this.destinationLocation = destinationLocation;
		this.destinationAddress = destinationAddress;
		this.destinationCity = destinationCity;
		this.destinationState = destinationState;
		this.returnDate = returnDate;
		this.returnTime = returnTime;
		this.specialInfo = specialInfo;
		this.routeId = routeId;
		this.initiatedBy = initiatedBy;
		this.formStatus = formStatus;
		this.userId = userId;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public long getFormNumber() {
		return formNumber;
	}

	public void setFormNumber(long formNumber) {
		this.formNumber = formNumber;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	public String getTripType() {
		return tripType;
	}

	public void setTripType(String tripType) {
		this.tripType = tripType;
	}

	public String getFormTitle() {
		return formTitle;
	}

	public void setFormTitle(String formTitle) {
		this.formTitle = formTitle;
	}

	public int getOrganisation() {
		return organisation;
	}

	public void setOrganisation(int organisation) {
		this.organisation = organisation;
	}

	public String getRequestorFirstName() {
		return requestorFirstName;
	}

	public void setRequestorFirstName(String requestorFirstName) {
		this.requestorFirstName = requestorFirstName;
	}

	public String getRequestorLastName() {
		return requestorLastName;
	}

	public void setRequestorLastName(String requestorLastName) {
		this.requestorLastName = requestorLastName;
	}

	public String getWorkNo() {
		return workNo;
	}

	public void setWorkNo(String workNo) {
		this.workNo = workNo;
	}

	public String getWorkEmail() {
		return workEmail;
	}

	public void setWorkEmail(String workEmail) {
		this.workEmail = workEmail;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public int getStudentCount() {
		return studentCount;
	}

	public void setStudentCount(int studentCount) {
		this.studentCount = studentCount;
	}

	public int getNoOfBus() {
		return noOfBus;
	}

	public void setNoOfBus(int noOfBus) {
		this.noOfBus = noOfBus;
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

	public int getPickupLocation() {
		return pickupLocation;
	}

	public void setPickupLocation(int pickupLocation) {
		this.pickupLocation = pickupLocation;
	}

	public String getPickupAddress() {
		return pickupAddress;
	}

	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
	}

	public String getPickupCity() {
		return pickupCity;
	}

	public void setPickupCity(String pickupCity) {
		this.pickupCity = pickupCity;
	}

	public String getPickupState() {
		return pickupState;
	}

	public void setPickupState(String pickupState) {
		this.pickupState = pickupState;
	}

	public String getPickupZip() {
		return pickupZip;
	}

	public void setPickupZip(String pickupZip) {
		this.pickupZip = pickupZip;
	}

	public String getDestinationLocation() {
		return destinationLocation;
	}

	public void setDestinationLocation(String destinationLocation) {
		this.destinationLocation = destinationLocation;
	}

	public String getDestinationAddress() {
		return destinationAddress;
	}

	public void setDestinationAddress(String destinationAddress) {
		this.destinationAddress = destinationAddress;
	}

	public String getDestinationCity() {
		return destinationCity;
	}

	public void setDestinationCity(String destinationCity) {
		this.destinationCity = destinationCity;
	}

	public String getDestinationState() {
		return destinationState;
	}

	public void setDestinationState(String destinationState) {
		this.destinationState = destinationState;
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

	public String getSpecialInfo() {
		return specialInfo;
	}

	public void setSpecialInfo(String specialInfo) {
		this.specialInfo = specialInfo;
	}

	public long getRouteId() {
		return routeId;
	}

	public void setRouteId(long routeId) {
		this.routeId = routeId;
	}

	public long getInitiatedBy() {
		return initiatedBy;
	}

	public void setInitiatedBy(long initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	public String getFormStatus() {
		return formStatus;
	}

	public void setFormStatus(String formStatus) {
		this.formStatus = formStatus;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	@Override
	public String toString() {
		return "UpdateTransportRequestFormReq [indicator=" + indicator + ", formNumber=" + formNumber + ", formId="
				+ formId + ", tripType=" + tripType + ", formTitle=" + formTitle + ", organisation=" + organisation
				+ ", requestorFirstName=" + requestorFirstName + ", requestorLastName=" + requestorLastName
				+ ", workNo=" + workNo + ", workEmail=" + workEmail + ", accountNo=" + accountNo + ", studentCount="
				+ studentCount + ", noOfBus=" + noOfBus + ", pickupDate=" + pickupDate + ", pickupTime=" + pickupTime
				+ ", pickupLocation=" + pickupLocation + ", pickupAddress=" + pickupAddress + ", pickupCity="
				+ pickupCity + ", pickupState=" + pickupState + ", pickupZip=" + pickupZip + ", destinationLocation="
				+ destinationLocation + ", destinationAddress=" + destinationAddress + ", destinationCity="
				+ destinationCity + ", destinationState=" + destinationState + ", returnDate=" + returnDate
				+ ", returnTime=" + returnTime + ", specialInfo=" + specialInfo + ", routeId=" + routeId
				+ ", initiatedBy=" + initiatedBy + ", formStatus=" + formStatus + ", userId=" + userId + "]";
	}
}
