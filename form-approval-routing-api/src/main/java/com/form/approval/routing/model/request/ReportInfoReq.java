/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class ReportInfoReq {
	private String configKeys;
	private String lookupType;
	private String formInfoType;

	public ReportInfoReq() {
	}

	public ReportInfoReq(String configKeys, String lookupType, String formInfoType) {
		this.configKeys = configKeys;
		this.lookupType = lookupType;
		this.formInfoType = formInfoType;
	}

	/**
	 * @return the configKeys
	 */
	public String getConfigKeys() {
		return configKeys;
	}

	/**
	 * @param configKeys the configKeys to set
	 */
	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	/**
	 * @return the lookUpType
	 */
	public String getLookupType() {
		return lookupType;
	}

	/**
	 * @param lookUpType the lookUpType to set
	 */
	public void setLookupType(String lookupType) {
		this.lookupType = lookupType;
	}

	public String getFormInfoType() {
		return formInfoType;
	}

	public void setFormInfoType(String formInfoType) {
		this.formInfoType = formInfoType;
	}

	@Override
	public String toString() {
		return "ReportInfoReq [configKeys=" + configKeys + ", lookupType=" + lookupType + ", formInfoType=" + formInfoType + "]";
	}

}
