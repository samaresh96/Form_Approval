/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ActionFormDetailsFinalResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private long count;
	private List<ActionFormDetailsResp> actionFormDetailsList;
	private Map<?, ?> configList;
	private List<UserResponse> bulkApproveUserList;
	private List<LookupDetails> lookupList;
	private List<UserFormInfoResp> formList;

	public ActionFormDetailsFinalResp() {

	}

	public ActionFormDetailsFinalResp(boolean success, String message, String accessedOn, long count,
			List<ActionFormDetailsResp> actionFormDetailsList, Map<?, ?> configList,
			List<UserResponse> bulkApproveUserList, List<LookupDetails> lookupList, List<UserFormInfoResp> formList) {

		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.count = count;
		this.actionFormDetailsList = actionFormDetailsList;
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

	public long getCount() {
		return count;
	}

	public void setCount(long count) {
		this.count = count;
	}

	public List<ActionFormDetailsResp> getActionFormDetailsList() {
		return actionFormDetailsList;
	}

	public void setActionFormDetailsList(List<ActionFormDetailsResp> actionFormDetailsList) {
		this.actionFormDetailsList = actionFormDetailsList;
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
		return "ActionFormDetailsFinalResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", count=" + count + ", actionFormDetailsList=" + actionFormDetailsList + ", configList=" + configList
				+ ",bulkApproveUserList=" + bulkApproveUserList + ", lookupList=" + lookupList + ", formList=" + formList + "]";
	}

}
