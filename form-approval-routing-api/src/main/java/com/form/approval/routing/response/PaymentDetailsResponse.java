/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class PaymentDetailsResponse {

	private int busQty;
	private String busType;
	private String busTypeName;
	private double noOfHour;
	private double costRate;
	private double totalAmt;

	public PaymentDetailsResponse() {
	}

	public PaymentDetailsResponse(int busQty, String busType, String busTypeName, double noOfHour, double costRate,
			double totalAmt) {

		this.busQty = busQty;
		this.busType = busType;
		this.busTypeName = busTypeName;
		this.noOfHour = noOfHour;
		this.costRate = costRate;
		this.totalAmt = totalAmt;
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

	public double getNoOfHour() {
		return noOfHour;
	}

	public void setNoOfHour(double noOfHour) {
		this.noOfHour = noOfHour;
	}

	public double getCostRate() {
		return costRate;
	}

	public void setCostRate(double costRate) {
		this.costRate = costRate;
	}

	public double getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(double totalAmt) {
		this.totalAmt = totalAmt;
	}

	public String getBusTypeName() {
		return busTypeName;
	}

	public void setBusTypeName(String busTypeName) {
		this.busTypeName = busTypeName;
	}

	@Override
	public String toString() {
		return "PaymentDetailsResponse [busQty=" + busQty + ", busType=" + busType + ", busTypeName=" + busTypeName
				+ ", noOfHour=" + noOfHour + ", costRate=" + costRate + ", totalAmt=" + totalAmt + "]";
	}

}
