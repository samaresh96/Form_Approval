/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class QuoteInfoReq {
	
	private String lookupTypes;
	private String configKeys;
	private String displayValue;
	private long formNo;
	
public QuoteInfoReq() {}
	
	public QuoteInfoReq(long formNo, String lookupTypes, String configKeys, String displayValue) {
		this.lookupTypes = lookupTypes;
		this.configKeys = configKeys;
		this.displayValue = displayValue;
		this.formNo = formNo;
	}

	public String getLookupTypes() {
		return lookupTypes;
	}

	public void setLookupTypes(String lookupTypes) {
		this.lookupTypes = lookupTypes;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	public String getDisplayValue() {
		return displayValue;
	}

	public void setDisplayValue(String displayValue) {
		this.displayValue = displayValue;
	}
	
	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	@Override
	public String toString() {
		return "QuoteInfoReq [lookupTypes=" + lookupTypes + ", configKeys="
				+ configKeys + ", formNo=" + formNo + ", displayValue=" + displayValue + "]";
	}

}
