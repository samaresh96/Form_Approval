/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ReportInfoResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<LookupDetails> lookupList;
	private List<UserFormInfoResp> formList;

	public ReportInfoResp() {
	}

	public ReportInfoResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<LookupDetails> lookupList, List<UserFormInfoResp> formList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.lookupList = lookupList;
		this.formList = formList;
	}

	/**
	 * @return the success
	 */
	public boolean isSuccess() {
		return success;
	}

	/**
	 * @param success the success to set
	 */
	public void setSuccess(boolean success) {
		this.success = success;
	}

	/**
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * @param message the message to set
	 */
	public void setMessage(String message) {
		this.message = message;
	}

	/**
	 * @return the accessedOn
	 */
	public String getAccessedOn() {
		return accessedOn;
	}

	/**
	 * @param accessedOn the accessedOn to set
	 */
	public void setAccessedOn(String accessedOn) {
		this.accessedOn = accessedOn;
	}

	/**
	 * @return the configList
	 */
	public Map<?, ?> getConfigList() {
		return configList;
	}

	/**
	 * @param configList the configList to set
	 */
	public void setConfigList(Map<?, ?> configList) {
		this.configList = configList;
	}

	/**
	 * @return the lookupList
	 */
	public List<LookupDetails> getLookupList() {
		return lookupList;
	}

	/**
	 * @param lookupList the lookupList to set
	 */
	public void setLookupList(List<LookupDetails> lookupList) {
		this.lookupList = lookupList;
	}

	public List<UserFormInfoResp> getFormList() {
		return formList;
	}

	public void setFormList(List<UserFormInfoResp> formList) {
		this.formList = formList;
	}

	@Override
	public String toString() {
		return "ReportInfoResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", lookupList=" + lookupList + ", formList=" + formList + "]";
	}

}
