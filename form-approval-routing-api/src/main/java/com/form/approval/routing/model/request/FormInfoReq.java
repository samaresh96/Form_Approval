/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class FormInfoReq {
	private String formInfoType;
	private String configKeys;

	public FormInfoReq() {
	}

	public FormInfoReq(String formInfoType, String configKeys) {

		this.formInfoType = formInfoType;
		this.configKeys = configKeys;
	}

	/**
	 * @return the formInfoType
	 */
	public String getFormInfoType() {
		return formInfoType;
	}

	/**
	 * @param formInfoType the formInfoType to set
	 */
	public void setFormInfoType(String formInfoType) {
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

	@Override
	public String toString() {
		return "FormInfoReq [formInfoType=" + formInfoType + ", configKeys=" + configKeys + "]";
	}

}
