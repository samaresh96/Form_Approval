/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ConnectivityFormInfoResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<UserRouteResponse> routeList;
	private List<GetConnectivityFormInfoResp> connectivityFormInfo;
	private List<LookupDetails> lookupList;
	private List<GetNurseAccessDetailsResp> nurseAccessList;
	private List<GetClerkAccessDetailsResp> clerkAccessList;
	private List<GetAdditionalAccessDetailsResp> additionalAccessList;
	private List<GetEmpLocDetailsResp> empLocList;
	private List<GetConnectivityApprovalStatusResp> approvalStatusList;
	private List<UserResponse> userList;
	private long defaultApproverId;

	public ConnectivityFormInfoResp() {
	}

	public ConnectivityFormInfoResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<UserRouteResponse> routeList, List<GetConnectivityFormInfoResp> connectivityFormInfo,
			List<LookupDetails> lookupList, List<GetNurseAccessDetailsResp> nurseAccessList,
			List<GetClerkAccessDetailsResp> clerkAccessList, List<GetAdditionalAccessDetailsResp> additionalAccessList,
			List<GetEmpLocDetailsResp> empLocList, List<GetConnectivityApprovalStatusResp> approvalStatusList,
			List<UserResponse> userList, long defaultApproverId) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.routeList = routeList;
		this.connectivityFormInfo = connectivityFormInfo;
		this.lookupList = lookupList;
		this.nurseAccessList = nurseAccessList;
		this.clerkAccessList = clerkAccessList;
		this.additionalAccessList = additionalAccessList;
		this.empLocList = empLocList;
		this.approvalStatusList = approvalStatusList;
		this.userList = userList;
		this.defaultApproverId = defaultApproverId;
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

	public List<UserRouteResponse> getRouteList() {
		return routeList;
	}

	public void setRouteList(List<UserRouteResponse> routeList) {
		this.routeList = routeList;
	}

	public List<GetConnectivityFormInfoResp> getConnectivityFormInfo() {
		return connectivityFormInfo;
	}

	public void setConnectivityFormInfo(List<GetConnectivityFormInfoResp> connectivityFormInfo) {
		this.connectivityFormInfo = connectivityFormInfo;
	}

	public List<LookupDetails> getLookupList() {
		return lookupList;
	}

	public void setLookupList(List<LookupDetails> lookupList) {
		this.lookupList = lookupList;
	}

	public List<GetNurseAccessDetailsResp> getNurseAccessList() {
		return nurseAccessList;
	}

	public void setNurseAccessList(List<GetNurseAccessDetailsResp> nurseAccessList) {
		this.nurseAccessList = nurseAccessList;
	}

	public List<GetClerkAccessDetailsResp> getClerkAccessList() {
		return clerkAccessList;
	}

	public void setClerkAccessList(List<GetClerkAccessDetailsResp> clerkAccessList) {
		this.clerkAccessList = clerkAccessList;
	}

	public List<GetAdditionalAccessDetailsResp> getAdditionalAccessList() {
		return additionalAccessList;
	}

	public void setAdditionalAccessList(List<GetAdditionalAccessDetailsResp> additionalAccessList) {
		this.additionalAccessList = additionalAccessList;
	}

	public List<GetEmpLocDetailsResp> getEmpLocList() {
		return empLocList;
	}

	public void setEmpLocList(List<GetEmpLocDetailsResp> empLocList) {
		this.empLocList = empLocList;
	}

	public List<GetConnectivityApprovalStatusResp> getApprovalStatusList() {
		return approvalStatusList;
	}

	public void setApprovalStatusList(List<GetConnectivityApprovalStatusResp> approvalStatusList) {
		this.approvalStatusList = approvalStatusList;
	}

	public List<UserResponse> getUserList() {
		return userList;
	}

	public void setUserList(List<UserResponse> userList) {
		this.userList = userList;
	}

	public long getDefaultApproverId() {
		return defaultApproverId;
	}

	public void setDefaultApproverId(long defaultApproverId) {
		this.defaultApproverId = defaultApproverId;
	}

	@Override
	public String toString() {
		return "ConnectivityFormInfoResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", routeList=" + routeList + ", connectivityFormInfo="
				+ connectivityFormInfo + ", lookupList=" + lookupList + ", nurseAccessList=" + nurseAccessList
				+ ", clerkAccessList=" + clerkAccessList + ", additionalAccessList=" + additionalAccessList
				+ ", empLocList=" + empLocList + ", approvalStatusList=" + approvalStatusList + ", userList=" + userList
				+ ", defaultApproverId=" + defaultApproverId + "]";
	}

}
