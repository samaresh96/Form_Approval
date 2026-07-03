/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class LocSumryReq {
	private int locationId;

	public LocSumryReq() {
	}

	public LocSumryReq(int locationId) {
		this.locationId = locationId;
	}

	public int getLocationId() {
		return locationId;
	}

	public void setLocationId(int locationId) {
		this.locationId = locationId;
	}

	@Override
	public String toString() {
		return "LocSumryReq [locationId=" + locationId + "]";
	}

}
