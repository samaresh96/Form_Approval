/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ConnectivityDetailResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<GetConnectivityFormResp> connectivityFormResp;
	private long totalCount;
	private List<LookupDetails> lookupList;
	private List<UserFormInfoResp> formList;
	private List<UserResponse> bulkApproveUserList;

	public ConnectivityDetailResp() {
	}

	public ConnectivityDetailResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<GetConnectivityFormResp> connectivityFormResp, long totalCount, List<LookupDetails> lookupList,
			List<UserFormInfoResp> formList, List<UserResponse> bulkApproveUserList) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.connectivityFormResp = connectivityFormResp;
		this.totalCount = totalCount;
		this.lookupList = lookupList;
		this.formList = formList;
		this.bulkApproveUserList = bulkApproveUserList;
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

	public Map<?, ?> getConfigList() {
		return configList;
	}

	public void setConfigList(Map<?, ?> configList) {
		this.configList = configList;
	}

	public List<GetConnectivityFormResp> getConnectivityFormResp() {
		return connectivityFormResp;
	}

	public void setConnectivityFormResp(List<GetConnectivityFormResp> connectivityFormResp) {
		this.connectivityFormResp = connectivityFormResp;
	}

	public long getTotalCount() {
		return totalCount;
	}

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

	public List<UserResponse> getBulkApproveUserList() {
		return bulkApproveUserList;
	}

	public void setBulkApproveUserList(List<UserResponse> bulkApproveUserList) {
		this.bulkApproveUserList = bulkApproveUserList;
	}

	@Override
	public String toString() {
		return "ConnectivityDetailResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", ConnectivityFormResp=" + connectivityFormResp + ", totalCount="
				+ totalCount + ", lookupList=" + lookupList + ", formList=" + formList + ", bulkApproveUserList="
				+ bulkApproveUserList + "]";
	}

}
