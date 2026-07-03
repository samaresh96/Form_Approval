/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class CopyActionFormReq {
	private long formNo;
	private long formId;
	private long initiatedBy;
	private long organisedBy;

	public CopyActionFormReq() {
	}

	public CopyActionFormReq(long formNo, long formId, long initiatedBy, long organisedBy) {
		this.formNo = formNo;
		this.formId = formId;
		this.initiatedBy = initiatedBy;
		this.organisedBy = organisedBy;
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
	 * @return the organisedBy
	 */
	public long getOrganisedBy() {
		return organisedBy;
	}

	/**
	 * @param organisedBy the organisedBy to set
	 */
	public void setOrganisedBy(long organisedBy) {
		this.organisedBy = organisedBy;
	}

	@Override
	public String toString() {
		return "CopyActionFormReq [formNo=" + formNo + ", formId=" + formId + ", initiatedBy=" + initiatedBy
				+ ", organisedBy=" + organisedBy + "]";
	}

}
