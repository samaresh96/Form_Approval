/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class UpdateUserFormDetailsReq {

	private String indicator;
	private long userId;
	private String formType;
	private String loggedInUserId;

	public UpdateUserFormDetailsReq() {

	}

	public UpdateUserFormDetailsReq(String indicator, long userId, String formType, String loggedInUserId) {

		this.indicator = indicator;
		this.userId = userId;
		this.formType = formType;
		this.loggedInUserId = loggedInUserId;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	/**
	 * @return the loggedInUserId
	 */
	public String getLoggedInUserId() {
		return loggedInUserId;
	}

	/**
	 * @param loggedInUserId the loggedInUserId to set
	 */
	public void setLoggedInUserId(String loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	@Override
	public String toString() {
		return "UpdateUserFormDetailsReq [indicator=" + indicator + ", userId=" + userId + ", formType=" + formType
				+ ", loggedInUserId=" + loggedInUserId + "]";
	}

}
