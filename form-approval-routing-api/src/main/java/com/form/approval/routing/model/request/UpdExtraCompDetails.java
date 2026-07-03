/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdExtraCompDetails {
	private long id;
	@JsonProperty("setsAfRefData")
	private long setsAfRefData;

	public UpdExtraCompDetails() {
	}

	public UpdExtraCompDetails(long id, long setsAfRefData) {
		this.id = id;
		this.setsAfRefData = setsAfRefData;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getSetsAfRefData() {
		return setsAfRefData;
	}

	public void setSetsAfRefData(long setsAfRefData) {
		this.setsAfRefData = setsAfRefData;
	}

	@Override
	public String toString() {
		return "UpdExtraCompDetails [id=" + id + ", setsAfRefData=" + setsAfRefData + "]";
	}

}
