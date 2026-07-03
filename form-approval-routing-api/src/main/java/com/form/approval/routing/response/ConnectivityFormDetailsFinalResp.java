/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ConnectivityFormDetailsFinalResp {

	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private long totalCount;
	private List<ConnectivityFormDetailsResp> connectivityFormDetailsResp;
	private Map<?, ?> configList;
	private List<UserResponse> bulkApproveUserList;
	private List<LookupDetails> lookupList;
	private List<UserFormInfoResp> formList;

	public ConnectivityFormDetailsFinalResp() {
	}

	public ConnectivityFormDetailsFinalResp(boolean success, String message, String accessedOn, long totalCount,
			List<ConnectivityFormDetailsResp> connectivityFormDetailsResp, Map<?, ?> configList,
			List<UserResponse> bulkApproveUserList, List<LookupDetails> lookupList, List<UserFormInfoResp> formList) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.totalCount = totalCount;
		this.connectivityFormDetailsResp = connectivityFormDetailsResp;
		this.configList = configList;
		this.bulkApproveUserList = bulkApproveUserList;
		this.lookupList = lookupList;
		this.formList = formList;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getAccessedOn() {
		return accessedOn;
	}

	public void setAccessedOn(String accessedOn) {
		this.accessedOn = accessedOn;
	}

	public long getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(long totalCount) {
		this.totalCount = totalCount;
	}

	public List<ConnectivityFormDetailsResp> getConnectivityFormDetailsResp() {
		return connectivityFormDetailsResp;
	}

	public void setConnectivityFormDetailsResp(List<ConnectivityFormDetailsResp> connectivityFormDetailsResp) {
		this.connectivityFormDetailsResp = connectivityFormDetailsResp;
	}

	public Map<?, ?> getConfigList() {
		return configList;
	}

	public void setConfigList(Map<?, ?> configList) {
		this.configList = configList;
	}

	public List<UserResponse> getBulkApproveUserList() {
		return bulkApproveUserList;
	}

	public void setBulkApproveUserList(List<UserResponse> bulkApproveUserList) {
		this.bulkApproveUserList = bulkApproveUserList;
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

	@Override
	public String toString() {
		return "ConnectivityFormDetailsFinalResp [success=" + success + ", message=" + message + ", accessedOn="
				+ accessedOn + ", totalCount=" + totalCount + ", connectivityFormDetailsResp="
				+ connectivityFormDetailsResp + ", configList=" + configList + ", bulkApproveUserList="
				+ bulkApproveUserList + ", lookupList=" + lookupList + ", formList=" + formList + "]";
	}

}
