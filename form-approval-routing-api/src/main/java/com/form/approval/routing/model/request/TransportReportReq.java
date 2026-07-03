/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class TransportReportReq {
	
	private long formNo;
	private String filePdfName;
	
	public TransportReportReq() {
		
	}
	
	public TransportReportReq(long fromNo, String filePdfName) {
		this.formNo = fromNo;
		this.filePdfName = filePdfName;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public String getFilePdfName() {
		return filePdfName;
	}

	public void setFilePdfName(String filePdfName) {
		this.filePdfName = filePdfName;
	}

	@Override
	public String toString() {
		return "TransportReportReq [formNo=" + formNo + ", filePdfName=" + filePdfName + "]";
	}

}
