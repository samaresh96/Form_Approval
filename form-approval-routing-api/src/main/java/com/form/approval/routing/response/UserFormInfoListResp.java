/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserFormInfoListResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<LookupDetails> lookupList;
	private List<AssignInfoForm> assignInfoFormList;
	private List<UserResponse> userList;
	List<UserFormInfoResp> formList;
	
	public UserFormInfoListResp() {

	}

	

	public UserFormInfoListResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<LookupDetails> lookupList, List<AssignInfoForm> assignInfoFormList, List<UserResponse> userList,
			List<UserFormInfoResp> formList) {
		
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.lookupList = lookupList;
		this.assignInfoFormList = assignInfoFormList;
		this.userList = userList;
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

	public Map<?, ?> getConfigList() {
		return configList;
	}

	public void setConfigList(Map<?, ?> configList) {
		this.configList = configList;
	}

	public List<LookupDetails> getLookupList() {
		return lookupList;
	}

	public void setLookupList(List<LookupDetails> lookupList) {
		this.lookupList = lookupList;
	}

	public List<AssignInfoForm> getAssignInfoFormList() {
		return assignInfoFormList;
	}

	public void setAssignInfoFormList(List<AssignInfoForm> assignInfoFormList) {
		this.assignInfoFormList = assignInfoFormList;
	}

	public List<UserResponse> getUserList() {
		return userList;
	}

	public void setUserList(List<UserResponse> userList) {
		this.userList = userList;
	}



	public List<UserFormInfoResp> getFormList() {
		return formList;
	}



	public void setFormList(List<UserFormInfoResp> formList) {
		this.formList = formList;
	}



	@Override
	public String toString() {
		return "UserFormInfoListResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", lookupList=" + lookupList + ", assignInfoFormList="
				+ assignInfoFormList + ", userList=" + userList + ", formList=" + formList + "]";
	}

	

}
