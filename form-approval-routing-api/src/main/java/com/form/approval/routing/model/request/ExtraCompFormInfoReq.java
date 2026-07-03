/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class ExtraCompFormInfoReq {
	
	private long formNo;
	private String userType;
	private String lookupTypes;
	private String configKeys;
	private String formInfoType;
	private String displayValue;
	
	public ExtraCompFormInfoReq() {}
	
	public ExtraCompFormInfoReq(long formNo, String userType, String lookupTypes, String configKeys, String formType, String displayValue) {
		this.userType = userType;
		this.lookupTypes = lookupTypes;
		this.configKeys = configKeys;
		this.formInfoType = formType;
		this.formNo = formNo;
		this.displayValue = displayValue;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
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

	public String getFormInfoType() {
		return formInfoType;
	}

	public void setFormInfoType(String formInfoType) {
		this.formInfoType = formInfoType;
	}

	public String getDisplayValue() {
		return displayValue;
	}

	public void setDisplayValue(String displayValue) {
		this.displayValue = displayValue;
	}
	
	@Override
	public String toString() {
		return "ExtraCompFormInfoReq [userType=" + userType + ", lookupTypes=" + lookupTypes + ", configKeys="
				+ configKeys + ", formInfoType=" + formInfoType
				+ ", formNo=" + formNo + ", displayValue=" + displayValue + "]";
	}

}
