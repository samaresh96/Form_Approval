/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CopyTransportFormResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private long id;

	private TransportDetailResp transportDetailResp;

	public CopyTransportFormResp() {
	}

	public CopyTransportFormResp(boolean success, String message, String accessedOn, long id) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.id = id;
	}

	public CopyTransportFormResp(boolean success, String message, String accessedOn, long id,
			TransportDetailResp transportDetailResp) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.id = id;
		this.transportDetailResp = transportDetailResp;
	}

	/**
	 * @return the success
	 */
	public boolean isSuccess() {
		return success;
	}

	/**
	 * @param success the success to set
	 */
	public void setSuccess(boolean success) {
		this.success = success;
	}

	/**
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * @param message the message to set
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * @return the accessedOn
	 */
	public String getAccessedOn() {
		return accessedOn;
	}

	/**
	 * @param accessedOn the accessedOn to set
	 */
	public void setAccessedOn(String accessedOn) {
		this.accessedOn = accessedOn;
	}

	/**
	 * @return the id
	 */
	public long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(long id) {
		this.id = id;
	}

	public TransportDetailResp getTransportDetailResp() {
		return transportDetailResp;
	}

	public void setTransportDetailResp(TransportDetailResp transportDetailResp) {
		this.transportDetailResp = transportDetailResp;
	}

	@Override
	public String toString() {
		return "CopyTransportFormResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", id=" + id + ", transportDetailResp=" + transportDetailResp + "]";
	}

}
