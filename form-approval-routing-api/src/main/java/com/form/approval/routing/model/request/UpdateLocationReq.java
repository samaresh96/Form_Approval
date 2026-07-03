/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class UpdateLocationReq {
	private String indicator;
	private int locationId;
	private String locationCode;
	private String shortName;
	private String loggedInUserId;

	public UpdateLocationReq() {
	}

	public UpdateLocationReq(String indicator, int locationId, String locationCode, String shortName) {
		this.indicator = indicator;
		this.locationId = locationId;
		this.locationCode = locationCode;
		this.shortName = shortName;
	}

	/**
	 * @return the indicator
	 */
	public String getIndicator() {
		return indicator;
	}

	/**
	 * @param indicator the indicator to set
	 */
	public void setIndicator(String indicator) {
		this.indicator = indicator;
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
	 * @return the locationCode
	 */
	public String getLocationCode() {
		return locationCode;
	}

	/**
	 * @param locationCode the locationCode to set
	 */
	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	/**
	 * @return the shortName
	 */
	public String getShortName() {
		return shortName;
	}

	/**
	 * @param shortName the shortName to set
	 */
	public void setShortName(String shortName) {
		this.shortName = shortName;
	}

	public String getLoggedInUserId() {
		return loggedInUserId;
	}

	public void setLoggedInUserId(String loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	@Override
	public String toString() {
		return "UpdateLocationReq [indicator=" + indicator + ", locationId=" + locationId + ", locationCode="
				+ locationCode + ", shortName=" + shortName + ", loggedInUserId=" + loggedInUserId + "]";
	}

}
