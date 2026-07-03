/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class CopyBudgetTransferFormReq {
	private long formNo;
	private long formId;
	private long initiatedBy;

	public CopyBudgetTransferFormReq() {
	}

	public CopyBudgetTransferFormReq(long formNo, long formId, long initiatedBy) {
		this.formNo = formNo;
		this.formId = formId;
		this.initiatedBy = initiatedBy;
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

	@Override
	public String toString() {
		return "CopyBudgetTransferFormReq [formNo=" + formNo + ", formId=" + formId + ", initiatedBy=" + initiatedBy
				+ "]";
	}

}
