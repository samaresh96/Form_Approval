/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class LocationInfoReq {
	private String configKeys;
	private int locationId;
	private int pagesize;
	private int pagenumber;
	private String locationName;
	private String locationCode;

	public LocationInfoReq() {
	}

	public LocationInfoReq(String configKeys, int locationId, int pagesize, int pagenumber, String locationName,
			String locationCode) {
		this.configKeys = configKeys;
		this.locationId = locationId;
		this.pagesize = pagesize;
		this.pagenumber = pagenumber;
		this.locationName = locationName;
		this.locationCode = locationCode;
	}

	/**
	 * @return the configKeys
	 */
	public String getConfigKeys() {
		return configKeys;
	}

	/**
	 * @param configKeys the configKeys to set
	 */
	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	/**
	 * @return the locationId
	 */
	public int getLocationId() {
		return locationId;
	}

	/**
	 * @param locationId the locationId to set
	 */
	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	/**
	 * @return the pagesize
	 */
	public int getPagesize() {
		return pagesize;
	}

	/**
	 * @param pagesize the pagesize to set
	 */
	public void setPagesize(int pagesize) {
		this.pagesize = pagesize;
	}

	/**
	 * @return the pagenumber
	 */
	public int getPagenumber() {
		return pagenumber;
	}

	/**
	 * @param pagenumber the pagenumber to set
	 */
	public void setPagenumber(int pagenumber) {
		this.pagenumber = pagenumber;
	}

	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	@Override
	public String toString() {
		return "LocationInfoReq [configKeys=" + configKeys + ", locationId=" + locationId + ", pagesize=" + pagesize
				+ ", pagenumber=" + pagenumber + ", locationName=" + locationName + ", locationCode=" + locationCode
				+ "]";
	}

}
