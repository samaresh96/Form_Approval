/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetLocSumryResp {
	private long locationId;
	private String address;
	private String city;
	private String state;
	private String zip;

	public GetLocSumryResp() {
	}

	public GetLocSumryResp(long locationId, String address, String city, String state, String zip) {
		this.locationId = locationId;
		this.address = address;
		this.city = city;
		this.state = state;
		this.zip = zip;
	}

	public long getLocationId() {
		return locationId;
	}

	public void setLocationId(long locationId) {
		this.locationId = locationId;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getZip() {
		return zip;
	}

	public void setZip(String zip) {
		this.zip = zip;
	}

	@Override
	public String toString() {
		return "GetLocSumryResp [locationId=" + locationId + ", address=" + address + ", city=" + city + ", state="
				+ state + ", zip=" + zip + "]";
	}

}
