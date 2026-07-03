/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class CopyConnectivityFormReq {
	private long formNo;
	private long formId;
	private long initiatedBy;
	private String initiatorType;

	public CopyConnectivityFormReq() {

	}

	public CopyConnectivityFormReq(long formNo, long formId, long initiatedBy, String initiatorType) {
		this.formNo = formNo;
		this.formId = formId;
		this.initiatedBy = initiatedBy;
		this.initiatorType = initiatorType;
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

	public long getInitiatedBy() {
		return initiatedBy;
	}

	public void setInitiatedBy(long initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	public String getInitiatorType() {
		return initiatorType;
	}

	public void setInitiatorType(String initiatorType) {
		this.initiatorType = initiatorType;
	}

	@Override
	public String toString() {
		return "CopyConnectivityFormReq [formNo=" + formNo + ", formId=" + formId + ", initiatedBy=" + initiatedBy
				+ ", initiatorType=" + initiatorType + "]";
	}

}
