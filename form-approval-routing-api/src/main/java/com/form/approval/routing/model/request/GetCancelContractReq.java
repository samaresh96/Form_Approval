/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetCancelContractReq {
	private long formNo;
	private long formId;
	private String loggedInUserId;

	public GetCancelContractReq() {
	}

	public GetCancelContractReq(long formNo, long formId, String loggedInUserId) {

		this.formNo = formNo;
		this.formId = formId;
		this.loggedInUserId = loggedInUserId;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	public String getLoggedInUserId() {
		return loggedInUserId;
	}

	public void setLoggedInUserId(String loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	@Override
	public String toString() {
		return "GetCancelContractReq [formNo=" + formNo + ", formId=" + formId + ", loggedInUserId=" + loggedInUserId
				+ "]";
	}

}
