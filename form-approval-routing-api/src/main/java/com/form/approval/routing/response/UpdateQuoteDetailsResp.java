/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateQuoteDetailsResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private long paymentId;
	private long quoteId;
	
	public UpdateQuoteDetailsResp() {
	}

	public UpdateQuoteDetailsResp(boolean success, String message, String accessedOn, long paymentId, long quoteId) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.paymentId = paymentId;
		this.quoteId = quoteId;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getAccessedOn() {
		return accessedOn;
	}

	public void setAccessedOn(String accessedOn) {
		this.accessedOn = accessedOn;
	}
	
	public long getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(long paymentId) {
		this.paymentId = paymentId;
	}

	public long getQuoteId() {
		return quoteId;
	}

	public void setQuoteId(long quoteId) {
		this.quoteId = quoteId;
	}

	@Override
	public String toString() {
		return "UpdateDriverDetailsResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", paymentId=" + paymentId + ", quoteId=" + quoteId + "]";
	}

}
