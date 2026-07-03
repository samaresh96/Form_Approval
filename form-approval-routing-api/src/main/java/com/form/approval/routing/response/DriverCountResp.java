/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class DriverCountResp {
	private long allDriverCount;
	private long activeDriverCount;

	public DriverCountResp() {
	}

	public DriverCountResp(long allDriverCount, long activeDriverCount) {
		this.allDriverCount = allDriverCount;
		this.activeDriverCount = activeDriverCount;
	}

	public long getAllDriverCount() {
		return allDriverCount;
	}

	public void setAllDriverCount(long allDriverCount) {
		this.allDriverCount = allDriverCount;
	}

	public long getActiveDriverCount() {
		return activeDriverCount;
	}

	public void setActiveDriverCount(long activeDriverCount) {
		this.activeDriverCount = activeDriverCount;
	}

	@Override
	public String toString() {
		return "DriverCountResp [allDriverCount=" + allDriverCount + ", activeDriverCount=" + activeDriverCount + "]";
	}

}
