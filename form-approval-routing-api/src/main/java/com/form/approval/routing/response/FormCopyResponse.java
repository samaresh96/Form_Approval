/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class FormCopyResponse {
	private long formNo;
	private String formType;

	public FormCopyResponse() {
	}

	public FormCopyResponse(long formNo, String formType) {
		super();
		this.formNo = formNo;
		this.formType = formType;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	@Override
	public String toString() {
		return "FormCopyResponse [formNo=" + formNo + ", formType=" + formType + "]";
	}
}
