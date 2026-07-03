/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class SubmitRequest {
	private long id;
	private boolean isConvicted;
	private String initials;
	private String phoneNumber;
	private String address;
	private String request;
	private String status;
	private String indicator;

	public SubmitRequest() {
	}

	public SubmitRequest(long id, boolean isConvicted, String initials, String phoneNumber, String address,
			String request, String status, String indicator) {
		this.id = id;
		this.isConvicted = isConvicted;
		this.initials = initials;
		this.phoneNumber = phoneNumber;
		this.address = address;
		this.request = request;
		this.status = status;
		this.indicator = indicator;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public boolean isConvicted() {
		return isConvicted;
	}

	public void setConvicted(boolean isConvicted) {
		this.isConvicted = isConvicted;
	}

	public String getInitials() {
		return initials;
	}

	public void setInitials(String initials) {
		this.initials = initials;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getRequest() {
		return request;
	}

	public void setRequest(String request) {
		this.request = request;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	@Override
	public String toString() {
		return "SubmitRequest [id=" + id + ", isConvicted=" + isConvicted + ", initials=" + initials + ", phoneNumber="
				+ phoneNumber + ", address=" + address + ", request=" + request + ", status=" + status + ", indicator="
				+ indicator + "]";
	}

}
