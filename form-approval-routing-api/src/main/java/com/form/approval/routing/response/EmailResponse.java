/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class EmailResponse {
	private String emailId;
	private String otpSendOn;

	public EmailResponse(String emailId, String otpSendOn) {
		this.emailId = emailId;
		this.otpSendOn = otpSendOn;
	}

	public EmailResponse() {
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getOtpSendOn() {
		return otpSendOn;
	}

	public void setOtpSendOn(String otpSendOn) {
		this.otpSendOn = otpSendOn;
	}

	@Override
	public String toString() {
		return "EmailResponse [emailId=" + emailId + ", otpSendOn=" + otpSendOn + "]";
	}

}
