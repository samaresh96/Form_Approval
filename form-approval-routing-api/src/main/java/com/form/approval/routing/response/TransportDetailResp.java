/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TransportDetailResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<GetTransportRequestFormResp> transportRequestFormList;
	private long totalCount;
	private List<LookupDetails> lookupList;
	private List<UserFormInfoResp> formList;
	private List<UserResponse> bulkApproveUserList;

	public TransportDetailResp() {
	}

	public TransportDetailResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<GetTransportRequestFormResp> transportRequestFormList, long totalCount, List<LookupDetails> lookupList,
			List<UserFormInfoResp> formList, List<UserResponse> bulkApproveUserList) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.transportRequestFormList = transportRequestFormList;
		this.totalCount = totalCount;
		this.lookupList = lookupList;
		this.formList = formList;
		this.bulkApproveUserList = bulkApproveUserList;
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
	 * @return the transportRequestForm
	 */
	public List<GetTransportRequestFormResp> getTransportRequestForm() {
		return transportRequestFormList;
	}

	/**
	 * @param transportRequestForm the transportRequestForm to set
	 */
	public void setTransportRequestForm(List<GetTransportRequestFormResp> transportRequestForm) {
		this.transportRequestFormList = transportRequestForm;
	}

	/**
	 * @return the totalCount
	 */
	public long getTotalCount() {
		return totalCount;
	}

	/**
	 * @param totalCount the totalCount to set
	 */
	public void setTotalCount(long totalCount) {
		this.totalCount = totalCount;
	}

	public List<LookupDetails> getLookupList() {
		return lookupList;
	}

	public void setLookupList(List<LookupDetails> lookupList) {
		this.lookupList = lookupList;
	}

	public List<UserFormInfoResp> getFormList() {
		return formList;
	}

	public void setFormList(List<UserFormInfoResp> formList) {
		this.formList = formList;
	}

	public List<GetTransportRequestFormResp> getTransportRequestFormList() {// NOSONAR
		return transportRequestFormList;
	}

	public void setTransportRequestFormList(List<GetTransportRequestFormResp> transportRequestFormList) {
		this.transportRequestFormList = transportRequestFormList;
	}

	public List<UserResponse> getBulkApproveUserList() {
		return bulkApproveUserList;
	}

	public void setBulkApproveUserList(List<UserResponse> bulkApproveUserList) {
		this.bulkApproveUserList = bulkApproveUserList;
	}

	@Override
	public String toString() {
		return "TransportDetailResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", transportRequestFormList=" + transportRequestFormList
				+ ", totalCount=" + totalCount + ", lookupList=" + lookupList + ", formList=" + formList
				+ ", bulkApproveUserList=" + bulkApproveUserList + "]";
	}

}
