/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetDriverInfoRequest {
	private long driverId;
	private int pageSize;
	private int pageNumber;
	private String configKeys;
	private String driverName;

	public GetDriverInfoRequest() {

	}

	public GetDriverInfoRequest(long driverId, int pageSize, int pageNumber, String configKeys, String driverName) {
		this.driverId = driverId;
		this.pageSize = pageSize;
		this.pageNumber = pageNumber;
		this.configKeys = configKeys;
		this.driverName = driverName;
	}

	public long getDriverId() {
		return driverId;
	}

	public void setDriverId(long driverId) {
		this.driverId = driverId;
	}

	public int getPageSize() {
		return pageSize;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public int getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(int pageNumber) {
		this.pageNumber = pageNumber;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	public String getDriverName() {
		return driverName;
	}

	public void setDriverName(String driverName) {
		this.driverName = driverName;
	}

	@Override
	public String toString() {
		return "GetDriverInfoRequest [driverId=" + driverId + ", pageSize=" + pageSize + ", pageNumber=" + pageNumber
				+ ", configKeys=" + configKeys + ", driverName=" + driverName + "]";
	}

}
