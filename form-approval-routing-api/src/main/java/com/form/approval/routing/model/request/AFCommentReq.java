/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class AFCommentReq {
	long formNo;

	public AFCommentReq() {
	}

	public AFCommentReq(long formNo) {
		this.formNo = formNo;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	@Override
	public String toString() {
		return "AFCommentReq [formNo=" + formNo + "]";
	}

}
