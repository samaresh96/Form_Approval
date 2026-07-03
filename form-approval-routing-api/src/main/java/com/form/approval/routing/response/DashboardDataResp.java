/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class DashboardDataResp {
	private String slNo;
	private long id;
	private String contractNo;
	private String pickupLocation;
	private String destinationLocation;
	private String busType;
	private String driverName;
	private String totalDuration;
	private String totalCost;

	public DashboardDataResp() {
	}

	public DashboardDataResp(String slNo, long id, String contractNo, String pickupLocation, String destinationLocation,
			String busType, String driverName, String totalDuration, String totalCost) {
		this.slNo = slNo;
		this.id = id;
		this.contractNo = contractNo;
		this.pickupLocation = pickupLocation;
		this.destinationLocation = destinationLocation;
		this.busType = busType;
		this.driverName = driverName;
		this.totalDuration = totalDuration;
		this.totalCost = totalCost;
	}

	public String getSlNo() {
		return slNo;
	}

	public void setSlNo(String slNo) {
		this.slNo = slNo;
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

	public String getTotalDuration() {
		return totalDuration;
	}

	public void setTotalDuration(String totalDuration) {
		this.totalDuration = totalDuration;
	}

	public String getTotalCost() {
		return totalCost;
	}

	public void setTotalCost(String totalCost) {
		this.totalCost = totalCost;
	}

	@Override
	public String toString() {
		return "DashboardDataResp [slNo=" + slNo + ", id=" + id + ", contractNo=" + contractNo + ", pickupLocation="
				+ pickupLocation + ", destinationLocation=" + destinationLocation + ", busType=" + busType
				+ ", driverName=" + driverName + ", totalDuration=" + totalDuration + ", totalCost=" + totalCost + "]";
	}

}
