/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class PurchasingFormInfoReq {
	private String configKeys;
	private String lookupTypes;
	private String userType;
	private String displayValue;
	private long formNumber;

	public PurchasingFormInfoReq() {
	}

	public PurchasingFormInfoReq(String configKeys, String lookupTypes, String userType, String displayValue,
			long formNumber) {
		this.configKeys = configKeys;
		this.lookupTypes = lookupTypes;
		this.userType = userType;
		this.displayValue = displayValue;
		this.formNumber = formNumber;
	}

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	public String getLookupTypes() {
		return lookupTypes;
	}

	public void setLookupTypes(String lookupTypes) {
		this.lookupTypes = lookupTypes;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getDisplayValue() {
		return displayValue;
	}

	public void setDisplayValue(String displayValue) {
		this.displayValue = displayValue;
	}

	public long getFormNumber() {
		return formNumber;
	}

	public void setFormNumber(long formNumber) {
		this.formNumber = formNumber;
	}

	@Override
	public String toString() {
		return "PurchasingFormInfoReq [configKeys=" + configKeys + ", lookupTypes=" + lookupTypes + ", userType="
				+ userType + ", displayValue=" + displayValue + ", formNumber=" + formNumber + "]";
	}

}
