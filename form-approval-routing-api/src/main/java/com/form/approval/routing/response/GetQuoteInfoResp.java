/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetQuoteInfoResp {

	private long quoteId;
	private long formNo;
	private long paymentId;
	private String accountNo;
	private int organizationId;
	private String organization;
	private String quoteNo;
	private String dateTime;
	private String contractNo;
	private String jobId;
	private String firstName;
	private String lastName;
	private String tripType;
	private String workNo;
	private String workEmail;
	private String pickupDate;
	private String pickupTime;
	private int pickupLocation;
	private String pickupLocationName;
	private String pickupAddress;
	private String pickupCity;
	private String pickupState;
	private String pickupZip;
	private String returnDate;
	private String returnTime;
	private String destinationLocation;
	private String destinationAddress;
	private String destinationCity;
	private String destinationState;
	private int qty;
	private String busType;
	private double hours;
	private double cost;
	private double total;
	double totalPay;
	private String enteredBy;
	private String viewing;
	private int totalBus;
	private String specialInfo;
	private String driverId;
	private String confirmNo;
	private long formId;

	public GetQuoteInfoResp() {
	}

	public GetQuoteInfoResp(long quoteId, long formNo, long formId, long paymentId, String accountNo, int organizationId,
			String organization, String quoteNo, String dateTime, String contractNo, String jobId, String firstName,
			String lastName, String tripType, String workNo, String workEmail, String pickupDate, String pickupTime,
			int pickupLocation, String pickupLocationName, String pickupAddress, String pickupCity, String pickupState,
			String pickupZip, String returnDate, String returnTime, String destinationLocation,
			String destinationAddress, String destinationCity, String destinationState, int qty, String busType,
			double hours, double cost, double total, double totalPay, String enteredBy, String viewing, int totalBus,
			String specialInfo, String driverId, String confirmNo) {

		this.quoteId = quoteId;
		this.formNo = formNo;
		this.formId = formId;
		this.paymentId = paymentId;
		this.accountNo = accountNo;
		this.organizationId = organizationId;
		this.organization = organization;
		this.quoteNo = quoteNo;
		this.dateTime = dateTime;
		this.contractNo = contractNo;
		this.jobId = jobId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.tripType = tripType;
		this.workNo = workNo;
		this.workEmail = workEmail;
		this.pickupDate = pickupDate;
		this.pickupTime = pickupTime;
		this.pickupLocation = pickupLocation;
		this.pickupLocationName = pickupLocationName;
		this.pickupAddress = pickupAddress;
		this.pickupCity = pickupCity;
		this.pickupState = pickupState;
		this.pickupZip = pickupZip;
		this.returnDate = returnDate;
		this.returnTime = returnTime;
		this.destinationLocation = destinationLocation;
		this.destinationAddress = destinationAddress;
		this.destinationCity = destinationCity;
		this.destinationState = destinationState;
		this.qty = qty;
		this.busType = busType;
		this.hours = hours;
		this.cost = cost;
		this.total = total;
		this.totalPay = totalPay;
		this.enteredBy = enteredBy;
		this.viewing = viewing;
		this.totalBus = totalBus;
		this.specialInfo = specialInfo;
		this.driverId = driverId;
		this.confirmNo = confirmNo;
	}

	public double getTotalPay() {
		return totalPay;
	}

	public void setTotalPay(double totalPay) {
		this.totalPay = totalPay;
	}

	public long getQuoteId() {
		return quoteId;
	}

	public void setQuoteId(long quoteId) {
		this.quoteId = quoteId;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public long getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(long paymentId) {
		this.paymentId = paymentId;
	}

	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	public int getOrganizationId() {
		return organizationId;
	}

	public void setOrganizationId(int organizationId) {
		this.organizationId = organizationId;
	}

	public String getOrganization() {
		return organization;
	}

	public void setOrganization(String organization) {
		this.organization = organization;
	}

	public String getQuoteNo() {
		return quoteNo;
	}

	public void setQuoteNo(String quoteNo) {
		this.quoteNo = quoteNo;
	}

	public String getDateTime() {
		return dateTime;
	}

	public void setDateTime(String dateTime) {
		this.dateTime = dateTime;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public String getJobId() {
		return jobId;
	}

	public void setJobId(String jobId) {
		this.jobId = jobId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getTripType() {
		return tripType;
	}

	public void setTripType(String tripType) {
		this.tripType = tripType;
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

	public int getTotalBus() {
		return totalBus;
	}

	public void setTotalBus(int totalBus) {
		this.totalBus = totalBus;
	}

	public String getBusType() {
		return busType;
	}

	public void setBusType(String busType) {
		this.busType = busType;
	}

	public String getEnteredBy() {
		return enteredBy;
	}

	public void setEnteredBy(String enteredBy) {
		this.enteredBy = enteredBy;
	}

	public String getViewing() {
		return viewing;
	}

	public void setViewing(String viewing) {
		this.viewing = viewing;
	}

	public double getHours() {
		return hours;
	}

	public void setHours(double hours) {
		this.hours = hours;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public int getPickupLocation() {
		return pickupLocation;
	}

	public void setPickupLocation(int pickupLocation) {
		this.pickupLocation = pickupLocation;
	}

	public String getPickupLocationName() {
		return pickupLocationName;
	}

	public void setPickupLocationName(String pickupLocationName) {
		this.pickupLocationName = pickupLocationName;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public String getSpecialInfo() {
		return specialInfo;
	}

	public void setSpecialInfo(String specialInfo) {
		this.specialInfo = specialInfo;
	}

	public String getDriverId() {
		return driverId;
	}

	public void setDriverId(String driverId) {
		this.driverId = driverId;
	}

	public String getConfirmNo() {
		return confirmNo;
	}

	public void setConfirmNo(String confirmNo) {
		this.confirmNo = confirmNo;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	@Override
	public String toString() {
		return "GetQuoteInfoResp [quoteId=" + quoteId + ", formNo=" + formNo + ", paymentId=" + paymentId
				+ ", accountNo=" + accountNo + ", organizationId=" + organizationId + ", organization=" + organization
				+ ", quoteNo=" + quoteNo + ", dateTime=" + dateTime + ", contractNo=" + contractNo + ", jobId=" + jobId
				+ ", firstName=" + firstName + ", lastName=" + lastName + ", tripType=" + tripType + ", workNo="
				+ workNo + ", workEmail=" + workEmail + ", pickupDate=" + pickupDate + ", pickupTime=" + pickupTime
				+ ", pickupLocation=" + pickupLocation + ", pickupLocationName=" + pickupLocationName
				+ ", pickupAddress=" + pickupAddress + ", pickupCity=" + pickupCity + ", pickupState=" + pickupState
				+ ", pickupZip=" + pickupZip + ", returnDate=" + returnDate + ", returnTime=" + returnTime
				+ ", destinationLocation=" + destinationLocation + ", destinationAddress=" + destinationAddress
				+ ", destinationCity=" + destinationCity + ", destinationState=" + destinationState + ", qty=" + qty
				+ ", busType=" + busType + ", hours=" + hours + ", cost=" + cost + ", total=" + total + ", totalPay="
				+ totalPay + ", enteredBy=" + enteredBy + ", viewing=" + viewing + ", totalBus=" + totalBus
				+ ", specialInfo=" + specialInfo + ", driverId=" + driverId + ", confirmNo=" + confirmNo + ", formId=" + formId + "]";
	}

}
