/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class ClerkAccessReq {
	private long clerkAccessID;
	private String indicator;
	private String accessType;

	public ClerkAccessReq() {
	}

	public ClerkAccessReq(long clerkAccessID, String indicator, String accessType) {
		this.clerkAccessID = clerkAccessID;
		this.indicator = indicator;
		this.accessType = accessType;

	}

	public long getClerkAccessID() {
		return clerkAccessID;
	}

	public void setClerkAccessID(long clerkAccessID) {
		this.clerkAccessID = clerkAccessID;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public String getAccessType() {
		return accessType;
	}

	public void setAccessType(String accessType) {
		this.accessType = accessType;
	}

	@Override
	public String toString() {
		return "ClerkAccessReq [ClerkAccessID=" + clerkAccessID + ", indicator=" + indicator + ", accessType="
				+ accessType + "]";
	}

}
