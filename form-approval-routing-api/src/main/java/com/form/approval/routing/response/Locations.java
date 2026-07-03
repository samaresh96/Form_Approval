/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Locations {

	private long locationId;
	@JsonProperty("locationCode")
	private String locationCode;
	private String location;

	public Locations() {

	}

	public Locations(long locationId, String locationCode, String location) {

		this.locationId = locationId;
		this.locationCode = locationCode;
		this.location = location;

	}

	public long getLocationId() {
		return locationId;
	}

	public void setLocationId(long locationId) {
		this.locationId = locationId;
	}

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	@Override
	public String toString() {
		return "Locations [locationId=" + locationId + ", locationCode=" + locationCode + ", location=" + location
				+ "]";
	}

}
