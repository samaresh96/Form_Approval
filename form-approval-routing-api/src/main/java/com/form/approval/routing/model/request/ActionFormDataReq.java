/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class ActionFormDataReq {

	private String status;
	private String start;
	private String end;

	public ActionFormDataReq() {
	}

	public ActionFormDataReq(String status, String start, String end) {
		this.status = status;
		this.start = start;
		this.end = end;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStart() {
		return start;
	}

	public void setStart(String start) {
		this.start = start;
	}

	public String getEnd() {
		return end;
	}

	public void setEnd(String end) {
		this.end = end;
	}

	@Override
	public String toString() {
		return "ActionFormDataReq [status=" + status + ", start=" + start + ", end=" + end + "]";
	}

}
