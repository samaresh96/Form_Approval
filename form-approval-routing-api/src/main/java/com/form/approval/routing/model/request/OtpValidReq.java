/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class OtpValidReq {
	private long id;
	private String regCode;

	public OtpValidReq() {
		
	}

	public OtpValidReq(long id, String regCode) {

		this.id = id;
		this.regCode = regCode;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getRegCode() {
		return regCode;
	}

	public void setRegCode(String regCode) {
		this.regCode = regCode;
	}

	@Override
	public String toString() {
		return "OtpValidReq [id=" + id + ", regCode=" + regCode + "]";
	}

}
