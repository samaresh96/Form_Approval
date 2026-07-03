/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class DeleteDocumentReq {

	private int actionFormDocId;
	private String abbreviation;
	private long formNo;

	public DeleteDocumentReq() {
	}

	public DeleteDocumentReq(int actionFormDocId, String abbreviation, long formNo) {
		this.actionFormDocId = actionFormDocId;
		this.abbreviation = abbreviation;
		this.formNo = formNo;
	}

	public int getActionFormDocId() {
		return actionFormDocId;
	}

	public void setActionFormDocId(int actionFormDocId) {
		this.actionFormDocId = actionFormDocId;
	}

	public String getAbbreviation() {
		return abbreviation;
	}

	public void setAbbreviation(String abbreviation) {
		this.abbreviation = abbreviation;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	@Override
	public String toString() {
		return "DeleteDocumentReq [actionFormDocId=" + actionFormDocId + ", abbreviation=" + abbreviation + ", formNo="
				+ formNo + "]";
	}
}
