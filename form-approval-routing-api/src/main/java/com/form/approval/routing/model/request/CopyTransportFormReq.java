/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class CopyTransportFormReq {
	private long formNo;
	private long formId;
	private long initiatedBy;
	private String userId;

	public CopyTransportFormReq() {
	}

	public CopyTransportFormReq(long formNo, long formId, long initiatedBy, String userId) {
		super();
		this.formNo = formNo;
		this.formId = formId;
		this.initiatedBy = initiatedBy;
		this.userId = userId;
	}

	/**
	 * @return the formNo
	 */
	public long getFormNo() {
		return formNo;
	}

	/**
	 * @param formNo the formNo to set
	 */
	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	/**
	 * @return the formId
	 */
	public long getFormId() {
		return formId;
	}

	/**
	 * @param formId the formId to set
	 */
	public void setFormId(long formId) {
		this.formId = formId;
	}

	/**
	 * @return the initiatedBy
	 */
	public long getInitiatedBy() {
		return initiatedBy;
	}

	/**
	 * @param initiatedBy the initiatedBy to set
	 */
	public void setInitiatedBy(long initiatedBy) {
		this.initiatedBy = initiatedBy;
	}

	/**
	 * @return the userId
	 */
	public String getUserId() {
		return userId;
	}

	/**
	 * @param userId the userId to set
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

	@Override
	public String toString() {
		return "CopyTransportFormReq [formNo=" + formNo + ", formId=" + formId + ", initiatedBy=" + initiatedBy
				+ ", userId=" + userId + "]";
	}

}
