/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class UpdateActionFormStatus {
	private long tagId;
	private String result;

	public UpdateActionFormStatus() {

	}

	public UpdateActionFormStatus(long tagId, String result) {

		this.tagId = tagId;
		this.result = result;
	}

	public long getTagId() {
		return tagId;
	}

	public void setTagId(long tagId) {
		this.tagId = tagId;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	@Override
	public String toString() {
		return "UpdateActionFormStatus [tagId=" + tagId + ", result=" + result + "]";
	}

}
