/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class PageLoadRequest {
	private String configKeys;

	public PageLoadRequest() {

	}

	public PageLoadRequest(String configKeys) {

		this.configKeys = configKeys;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	@Override
	public String toString() {
		return "PageLoadRequest [configKeys=" + configKeys + "]";
	}

}
