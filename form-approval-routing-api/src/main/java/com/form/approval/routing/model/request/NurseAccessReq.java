/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class NurseAccessReq {
	private long nurseAccessID;
	private String indicator;
	private String accessType;

	public NurseAccessReq() {
	}

	public NurseAccessReq(long nurseAccessID, String indicator, String accessType) {

		this.nurseAccessID = nurseAccessID;
		this.indicator = indicator;
		this.accessType = accessType;

	}

	public long getNurseAccessID() {
		return nurseAccessID;
	}

	public void setNurseAccessID(long nurseAccessID) {
		this.nurseAccessID = nurseAccessID;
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
		return "NurseAccessReq [NurseAccessID=" + nurseAccessID + ", indicator=" + indicator + ", accessType="
				+ accessType + "]";
	}

}
