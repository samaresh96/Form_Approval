/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class UserFormInfoResp {
	private long formInfoId;
	private String formName;
	private String formAbbreviation;
	private String formShortDescp;
	private String formType;

	public UserFormInfoResp() {

	}

	public UserFormInfoResp(long formInfoId, String formName, String formAbbreviation, String formShortDescp,
			String formType) {

		this.formInfoId = formInfoId;
		this.formName = formName;
		this.formAbbreviation = formAbbreviation;
		this.formShortDescp = formShortDescp;
		this.formType = formType;
	}

	public long getFormInfoId() {
		return formInfoId;
	}

	public void setFormInfoId(long formInfoId) {
		this.formInfoId = formInfoId;
	}

	public String getFormName() {
		return formName;
	}

	public void setFormName(String formName) {
		this.formName = formName;
	}

	public String getFormAbbreviation() {
		return formAbbreviation;
	}

	public void setFormAbbreviation(String formAbbreviation) {
		this.formAbbreviation = formAbbreviation;
	}

	public String getFormShortDescp() {
		return formShortDescp;
	}

	public void setFormShortDescp(String formShortDescp) {
		this.formShortDescp = formShortDescp;
	}

	public String getFormType() {
		return formType;
	}

	public void setFormType(String formType) {
		this.formType = formType;
	}

	@Override
	public String toString() {
		return "UserFormInfoResp [formInfoId=" + formInfoId + ", formName=" + formName + ", formAbbreviation="
				+ formAbbreviation + ", formShortDescp=" + formShortDescp + ", formType=" + formType + "]";
	}

}
