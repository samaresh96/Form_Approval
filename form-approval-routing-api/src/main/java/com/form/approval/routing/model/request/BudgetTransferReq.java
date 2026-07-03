/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class BudgetTransferReq {

	private long formNo;

	public BudgetTransferReq() {

	}

	public BudgetTransferReq(long fromNo) {
		this.formNo = fromNo;

	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	@Override
	public String toString() {
		return "BudgetTransferReq [formNo=" + formNo + "]";
	}

}
