/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import java.math.BigDecimal;

public class UpdateQuoteDetailsRequest {

	private long formNo;
	private int organisation;
	private String workNo;
	private String workEmail;
	private String pickupDt;
	private String pickupTime;
	private int pickupLocation;
	private String pickupAddr;
	private String pickupCity;
	private String pickupState;
	private String pickupZip;
	private String destLocation;
	private String destAddr;
	private String destCity;
	private String destState;
	private String returnDt;
	private String returnTime;
	private long userId;

	private String paymentIndicator;
	private long paymentId;
	private int busQty;
	private String busType;
	private BigDecimal noOfHour;
	private BigDecimal costRate;
	private BigDecimal totalAmt;
	private BigDecimal totalPay;

	private String quoteIndicator;
	private long quoteId;
	private String driverId;

	private String tripType;
	private String specialInfo;
	private int totalBus;
	private String callform;
	private String firstName;
	private String lastName;
	private long formId;

	public UpdateQuoteDetailsRequest() {
	}

	public UpdateQuoteDetailsRequest(long formNo, int organisation, String workNo, String workEmail, String pickupDt,
			String pickupTime, int pickupLocation, String pickupAddr, String pickupCity, String pickupState,
			String pickupZip, String destLocation, String destAddr, String destCity, String destState, String returnDt,
			String returnTime, long userId, String paymentIndicator, long paymentId, int busQty, String busType,
			BigDecimal noOfHour, BigDecimal costRate, BigDecimal totalAmt, BigDecimal totalPay, String quoteIndicator,
			long quoteId, String driverId, String tripType, String specialInfo, int totalBus, String callform,
			String firstName, String lastName) {

		this.formNo = formNo;
		this.organisation = organisation;
		this.workNo = workNo;
		this.workEmail = workEmail;
		this.pickupDt = pickupDt;
		this.pickupTime = pickupTime;
		this.pickupLocation = pickupLocation;
		this.pickupAddr = pickupAddr;
		this.pickupCity = pickupCity;
		this.pickupState = pickupState;
		this.pickupZip = pickupZip;
		this.destLocation = destLocation;
		this.destAddr = destAddr;
		this.destCity = destCity;
		this.destState = destState;
		this.returnDt = returnDt;
		this.returnTime = returnTime;
		this.userId = userId;

		this.paymentIndicator = paymentIndicator;
		this.paymentId = paymentId;
		this.busQty = busQty;
		this.busType = busType;
		this.noOfHour = noOfHour;
		this.costRate = costRate;
		this.totalAmt = totalAmt;
		this.totalPay = totalPay;

		this.quoteIndicator = quoteIndicator;
		this.quoteId = quoteId;
		this.driverId = driverId;

		this.tripType = tripType;
		this.specialInfo = specialInfo;
		this.totalBus = totalBus;
		this.callform = callform;
		this.firstName = firstName;
		this.lastName = lastName;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public int getOrganisation() {
		return organisation;
	}

	public void setOrganisation(int organisation) {
		this.organisation = organisation;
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

	public String getPickupDt() {
		return pickupDt;
	}

	public void setPickupDt(String pickupDt) {
		this.pickupDt = pickupDt;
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

	public String getPickupAddr() {
		return pickupAddr;
	}

	public void setPickupAddr(String pickupAddr) {
		this.pickupAddr = pickupAddr;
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

	public String getDestLocation() {
		return destLocation;
	}

	public void setDestLocation(String destLocation) {
		this.destLocation = destLocation;
	}

	public String getDestAddr() {
		return destAddr;
	}

	public void setDestAddr(String destAddr) {
		this.destAddr = destAddr;
	}

	public String getDestCity() {
		return destCity;
	}

	public void setDestCity(String destCity) {
		this.destCity = destCity;
	}

	public String getDestState() {
		return destState;
	}

	public void setDestState(String destState) {
		this.destState = destState;
	}

	public String getReturnDt() {
		return returnDt;
	}

	public void setReturnDt(String returnDt) {
		this.returnDt = returnDt;
	}

	public String getReturnTime() {
		return returnTime;
	}

	public void setReturnTime(String returnTime) {
		this.returnTime = returnTime;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public String getPaymentIndicator() {
		return paymentIndicator;
	}

	public void setPaymentIndicator(String paymentIndicator) {
		this.paymentIndicator = paymentIndicator;
	}

	public long getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(long paymentId) {
		this.paymentId = paymentId;
	}

	public int getBusQty() {
		return busQty;
	}

	public void setBusQty(int busQty) {
		this.busQty = busQty;
	}

	public String getBusType() {
		return busType;
	}

	public void setBusType(String busType) {
		this.busType = busType;
	}

	public BigDecimal getNoOfHour() {
		return noOfHour;
	}

	public void setNoOfHour(BigDecimal noOfHour) {
		this.noOfHour = noOfHour;
	}

	public BigDecimal getCostRate() {
		return costRate;
	}

	public void setCostRate(BigDecimal costRate) {
		this.costRate = costRate;
	}

	public BigDecimal getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(BigDecimal totalAmt) {
		this.totalAmt = totalAmt;
	}

	public BigDecimal getTotalPay() {
		return totalPay;
	}

	public void setTotalPay(BigDecimal totalPay) {
		this.totalPay = totalPay;
	}

	public String getQuoteIndicator() {
		return quoteIndicator;
	}

	public void setQuoteIndicator(String quoteIndicator) {
		this.quoteIndicator = quoteIndicator;
	}

	public long getQuoteId() {
		return quoteId;
	}

	public void setQuoteId(long quoteId) {
		this.quoteId = quoteId;
	}

	public String getDriverId() {
		return driverId;
	}

	public void setDriverId(String driverId) {
		this.driverId = driverId;
	}

	public String getTripType() {
		return tripType;
	}

	public void setTripType(String tripType) {
		this.tripType = tripType;
	}

	public String getSpecialInfo() {
		return specialInfo;
	}

	public void setSpecialInfo(String specialInfo) {
		this.specialInfo = specialInfo;
	}

	public int getTotalBus() {
		return totalBus;
	}

	public void setTotalBus(int totalBus) {
		this.totalBus = totalBus;
	}

	public String getCallform() {
		return callform;
	}

	public void setCallform(String callform) {
		this.callform = callform;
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

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	@Override
	public String toString() {
		return "UpdateQuoteDetailsRequest [formNo=" + formNo + ", organisation=" + organisation + ", workNo=" + workNo
				+ ", workEmail=" + workEmail + ", pickupDt=" + pickupDt + ", pickupTime=" + pickupTime
				+ ", pickupLocation=" + pickupLocation + ", pickupAddr=" + pickupAddr + ", pickupCity=" + pickupCity
				+ ", pickupState=" + pickupState + ", pickupZip=" + pickupZip + ", destLocation=" + destLocation
				+ ", destAddr=" + destAddr + ", destCity=" + destCity + ", destState=" + destState + ", returnDt="
				+ returnDt + ", returnTime=" + returnTime + ", userId=" + userId + ", paymentIndicator="
				+ paymentIndicator + ", paymentId=" + paymentId + ", busQty=" + busQty + ", busType=" + busType
				+ ", noOfHour=" + noOfHour + ", costRate=" + costRate + ", totalAmt=" + totalAmt + ", totalPay="
				+ totalPay + ", quoteIndicator=" + quoteIndicator + ", quoteId=" + quoteId + ", driverId=" + driverId
				+ ", tripType=" + tripType + ", specialInfo=" + specialInfo + ", totalBus=" + totalBus + ", callform="
				+ callform + ", firstName=" + firstName + ", lastName=" + lastName + ", formId=" + formId + "]";
	}

	
}
