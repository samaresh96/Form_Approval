/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * 
 * 
 * Date: 09-Dec-2022 Class: MailSendProcessResponse.java Purpose:Use only for
 * sending mail from common utility service
 *
 */
@JsonPropertyOrder({ "isSuccess", "message", "mailData" })
public class MailSendProcessResponse implements Serializable {

	private static final long serialVersionUID = 5400798815163858522L;

	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private MailSendData mailData;

	public MailSendProcessResponse() {
	}

	public MailSendProcessResponse(boolean success, String message, MailSendData mailData) {
		this.success = success;
		this.message = message;
		this.mailData = mailData;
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

	public MailSendData getMailData() {
		return mailData;
	}

	public void setMailData(MailSendData mailData) {
		this.mailData = mailData;
	}

	@Override
	public String toString() {
		return "MailSendProcessResponse [success=" + success + ", message=" + message + ", mailData=" + mailData + "]";
	}

}
