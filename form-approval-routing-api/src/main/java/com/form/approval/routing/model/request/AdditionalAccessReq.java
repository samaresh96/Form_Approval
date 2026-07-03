/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class AdditionalAccessReq {
	private long additionalAccessID;
	private String indicator;
	private String accessType;

	public AdditionalAccessReq() {
	}

	public AdditionalAccessReq(long additionalAccessID, String indicator, String accessType) {

		this.additionalAccessID = additionalAccessID;
		this.indicator = indicator;
		this.accessType = accessType;
	}

	public long getAdditionalAccessID() {
		return additionalAccessID;
	}

	public void setAdditionalAccessID(long additionalAccessID) {
		this.additionalAccessID = additionalAccessID;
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
		return "AdditionalAccessReq [additionalAccessID=" + additionalAccessID + ", indicator=" + indicator
				+ ", accessType=" + accessType + "]";
	}

}
