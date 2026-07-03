/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class UpAssignReq {
	private long driverId;

	public UpAssignReq() {
	}

	public UpAssignReq(long driverId) {
		this.driverId = driverId;
	}

	public long getDriverId() {
		return driverId;
	}

	public void setDriverId(long driverId) {
		this.driverId = driverId;
	}

	@Override
	public String toString() {
		return "UpAssignReq [driverId=" + driverId + "]";
	}

}
