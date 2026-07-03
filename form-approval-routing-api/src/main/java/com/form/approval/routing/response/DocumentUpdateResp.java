/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class DocumentUpdateResp {
	private long id;
	private String updatedOn;

	public DocumentUpdateResp() {

	}

	public DocumentUpdateResp(long id, String updatedOn) {

		this.id = id;
		this.updatedOn = updatedOn;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getUpdatedOn() {
		return updatedOn;
	}

	public void setUpdatedOn(String updatedOn) {
		this.updatedOn = updatedOn;
	}

	@Override
	public String toString() {
		return "DocumentUpdateResp [id=" + id + ", updatedOn=" + updatedOn + "]";
	}

}
