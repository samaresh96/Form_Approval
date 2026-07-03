/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetDriverInfoResp {

	private long id;
	private long driverId;
	private String driverName;
	private boolean status;

	public GetDriverInfoResp() {
	}

	public GetDriverInfoResp(long id, long driverId, String driverName, boolean status) {

		this.id = id;
		this.driverId = driverId;
		this.driverName = driverName;
		this.status = status;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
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

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "GetDriverInfoResp [id=" + id + ", driverId=" + driverId + ", driverName=" + driverName + ", status=" + status + "]";
	}

}
