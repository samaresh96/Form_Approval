/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

public class DownloadPdfReq {

	private long formNo;
	private String abbreviation;
	private String returnType;
	@JsonInclude(Include.NON_EMPTY)
	private String multipleFormNo;
	@JsonInclude(Include.NON_EMPTY)
	private String calledFrom;

	public DownloadPdfReq() {

	}

	public DownloadPdfReq(long fromNo, String abbreviation, String returnType, String multipleFormNo,
			String calledFrom) {
		this.formNo = fromNo;
		this.abbreviation = abbreviation;
		this.returnType = returnType;
		this.multipleFormNo = multipleFormNo;
		this.calledFrom = calledFrom;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public String getAbbreviation() {
		return abbreviation;
	}

	public void setAbbreviation(String abbreviation) {
		this.abbreviation = abbreviation;
	}

	public String getReturnType() {
		return returnType;
	}

	public void setReturnType(String returnType) {
		this.returnType = returnType;
	}

	public String getMultipleFormNo() {
		return multipleFormNo;
	}

	public void setMultipleFormNo(String multipleFormNo) {
		this.multipleFormNo = multipleFormNo;
	}

	public String getCalledFrom() {
		return calledFrom;
	}

	public void setCalledFrom(String calledFrom) {
		this.calledFrom = calledFrom;
	}

	@Override
	public String toString() {
		return "DownloadPdfReq [formNo=" + formNo + ", abbreviation=" + abbreviation + ", returnType=" + returnType
				+ ", multipleFormNo=" + multipleFormNo + ", calledFrom = " + calledFrom + "]";
	}

}
