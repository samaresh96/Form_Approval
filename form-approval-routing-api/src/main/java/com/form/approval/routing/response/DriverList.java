/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class DriverList {

	private long trdId;
	private long driverId;
	private String driverName;
	private String driverAssigned;

	public DriverList() {
	}

	public DriverList(long trdId, long driverId, String driverName, String driverAssigned) {
		this.trdId = trdId;
		this.driverId = driverId;
		this.driverName = driverName;
		this.driverAssigned = driverAssigned;
	}

	public long getTrdId() {
		return trdId;
	}

	public void setTrdId(long trdId) {
		this.trdId = trdId;
	}

	public long getDriverId() {
		return driverId;
	}

	public void setDriverId(long driverId) {
		this.driverId = driverId;
	}

	public String getDriverName() {
		return driverName;
	}

	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}

	public String getDriverAssigned() {
		return driverAssigned;
	}

	public void setDriverAssigned(String driverAssigned) {
		this.driverAssigned = driverAssigned;
	}

	@Override
	public String toString() {
		return "DriverList [trdId=" + trdId + ", driverId=" + driverId + ", driverName=" + driverName
				+ ", driverAssigned=" + driverAssigned + "]";
	}

}
