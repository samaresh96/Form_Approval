/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

public class ActionFormWrapper {

	private boolean status;
	private List<ActionFormData> data;
	private String message;
	public ActionFormWrapper() {

	}

	public ActionFormWrapper(boolean status, List<ActionFormData> data) {
		this.status = status;
		this.data = data;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public List<ActionFormData> getData() {
		return data;
	}

	public void setData(List<ActionFormData> data) {
		this.data = data;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public String toString() {
		return "ActionFormWrapper [status=" + status + ", data=" + data + ", message=" + message + "]";
	}

	
}
