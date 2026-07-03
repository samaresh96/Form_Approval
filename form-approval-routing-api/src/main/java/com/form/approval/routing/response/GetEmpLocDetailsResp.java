/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetEmpLocDetailsResp {
	private long id;
	private String locationType;
	private String locationTypeName;

	public GetEmpLocDetailsResp() {
	}

	public GetEmpLocDetailsResp(long id, String locationType, String locationTypeName) {
		this.id = id;
		this.locationType = locationType;
		this.locationTypeName = locationTypeName;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getLocationType() {
		return locationType;
	}

	public void setLocationType(String locationType) {
		this.locationType = locationType;
	}

	public String getLocationTypeName() {
		return locationTypeName;
	}

	public void setLocationTypeName(String locationTypeName) {
		this.locationTypeName = locationTypeName;
	}

	@Override
	public String toString() {
		return "GetEmpLocDetailsResp [id=" + id + ", locationType=" + locationType + ", locationTypeName="
				+ locationTypeName + "]";
	}

}
