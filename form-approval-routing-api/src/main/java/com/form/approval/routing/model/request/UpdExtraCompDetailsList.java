/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import java.util.List;

public class UpdExtraCompDetailsList {
	private List<UpdExtraCompDetails> updExtraCompDetails;

	public UpdExtraCompDetailsList() {
	}

	public UpdExtraCompDetailsList(List<UpdExtraCompDetails> updExtraCompDetails) {
		this.updExtraCompDetails = updExtraCompDetails;
	}

	public List<UpdExtraCompDetails> getUpdExtraCompDetailsList() {
		return updExtraCompDetails;
	}

	public void setUpdExtraCompDetailsList(List<UpdExtraCompDetails> updExtraCompDetailsList) {
		this.updExtraCompDetails = updExtraCompDetailsList;
	}

	@Override
	public String toString() {
		return "UpdExtraCompDetailsList [updExtraCompDetailsList=" + updExtraCompDetails + "]";
	}

}
