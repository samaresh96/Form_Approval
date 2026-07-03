/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class DashboardDetailsReq {
	private String startDate;
	private String endDate;
	private String configKeys;
	private String contractNo;
	private int pickupLocCode;
	private String destinationLoc;
	private String busType;
	private String driverName;
	private String lookupType;
	private String displayValue;

	public DashboardDetailsReq() {
	}

	public DashboardDetailsReq(String startDate, String endDate, String configKeys, String contractNo,
			int pickupLocCode, String destinationLoc, String busType, String driverName, String lookupType,
			String displayValue) {
		this.startDate = startDate;
		this.endDate = endDate;
		this.configKeys = configKeys;
		this.contractNo = contractNo;
		this.pickupLocCode = pickupLocCode;
		this.destinationLoc = destinationLoc;
		this.busType = busType;
		this.driverName = driverName;
		this.lookupType = lookupType;
		this.displayValue = displayValue;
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

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public int getPickupLocCode() {
		return pickupLocCode;
	}

	public void setPickupLocCode(int pickupLocCode) {
		this.pickupLocCode = pickupLocCode;
	}

	public String getDestinationLoc() {
		return destinationLoc;
	}

	public void setDestinationLoc(String destinationLoc) {
		this.destinationLoc = destinationLoc;
	}

	public String getBusType() {
		return busType;
	}

	public void setBusType(String busType) {
		this.busType = busType;
	}

	public String getDriverName() {
		return driverName;
	}

	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}

	public String getLookupType() {
		return lookupType;
	}

	public void setLookupType(String lookupType) {
		this.lookupType = lookupType;
	}

	public String getDisplayValue() {
		return displayValue;
	}

	public void setDisplayValue(String displayValue) {
		this.displayValue = displayValue;
	}

	@Override
	public String toString() {
		return "DashboardDetailsReq [startDate=" + startDate + ", endDate=" + endDate + ", configKeys=" + configKeys
				+ ", contractNo=" + contractNo + ", pickupLocCode=" + pickupLocCode + ", destinationLoc="
				+ destinationLoc + ", busType=" + busType + ", driverName=" + driverName + ", lookupType=" + lookupType
				+ ", displayValue=" + displayValue + "]";
	}

}
