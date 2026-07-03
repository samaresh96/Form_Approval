/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BudgetTransferInfoResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	List<UserRouteResponse> routeList;
	List<Locations> locationList;
	private List<GetBudgetTransferFormInfoResp> budgettransferFormInfoList;
	private List<GetBudgetTransferFormDetailResp> budgettransferFormDetailList;
	private List<BudgetTransferDocResp> budgettransferFormDocList;
	private List<GetBudgetApprovalStatusResp> approvalStatusList;
	private String formAbbrev;
	private List<FileDetails> documentList;

	public BudgetTransferInfoResp() {
	}

	public BudgetTransferInfoResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<UserRouteResponse> routeList, List<Locations> locationList,
			List<GetBudgetTransferFormInfoResp> budgettransferFormInfoList,
			List<GetBudgetTransferFormDetailResp> budgettransferFormDetailList,
			List<BudgetTransferDocResp> budgettransferFormDocList, List<GetBudgetApprovalStatusResp> approvalStatusList,
			String formAbbrev) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.routeList = routeList;
		this.locationList = locationList;
		this.budgettransferFormInfoList = budgettransferFormInfoList;
		this.budgettransferFormDetailList = budgettransferFormDetailList;
		this.budgettransferFormDocList = budgettransferFormDocList;
		this.approvalStatusList = approvalStatusList;
		this.formAbbrev = formAbbrev;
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
	 * @return the routeList
	 */
	public List<UserRouteResponse> getRouteList() {
		return routeList;
	}

	/**
	 * @param routeList the routeList to set
	 */
	public void setRouteList(List<UserRouteResponse> routeList) {
		this.routeList = routeList;
	}

	/**
	 * @return the locationList
	 */
	public List<Locations> getLocationList() {
		return locationList;
	}

	/**
	 * @param locationList the locationList to set
	 */
	public void setLocationList(List<Locations> locationList) {
		this.locationList = locationList;
	}

	public List<GetBudgetTransferFormInfoResp> getBudgettransferFormInfoList() {
		return budgettransferFormInfoList;
	}

	public void setBudgettransferFormInfoList(List<GetBudgetTransferFormInfoResp> budgettransferFormInfoList) {
		this.budgettransferFormInfoList = budgettransferFormInfoList;
	}

	public List<GetBudgetTransferFormDetailResp> getBudgettransferFormDetailList() {
		return budgettransferFormDetailList;
	}

	public void setBudgettransferFormDetailList(List<GetBudgetTransferFormDetailResp> budgettransferFormDetailList) {
		this.budgettransferFormDetailList = budgettransferFormDetailList;
	}

	/**
	 * @return the budgettransferFormDocList
	 */
	public List<BudgetTransferDocResp> getBudgettransferFormDocList() {
		return budgettransferFormDocList;
	}

	/**
	 * @param budgettransferFormDocList the budgettransferFormDocList to set
	 */
	public void setBudgettransferFormDocList(List<BudgetTransferDocResp> budgettransferFormDocList) {
		this.budgettransferFormDocList = budgettransferFormDocList;
	}

	public List<GetBudgetApprovalStatusResp> getApprovalStatusList() {
		return approvalStatusList;
	}

	public void setApprovalStatusList(List<GetBudgetApprovalStatusResp> approvalStatusList) {
		this.approvalStatusList = approvalStatusList;
	}

	public String getFormAbbrev() {
		return formAbbrev;
	}

	public void setFormAbbrev(String formAbbrev) {
		this.formAbbrev = formAbbrev;
	}

	public List<FileDetails> getDocumentList() {
		return documentList;
	}

	public void setDocumentList(List<FileDetails> documentList) {
		this.documentList = documentList;
	}

	@Override
	public String toString() {
		return "BudgetTransferInfoResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", routeList=" + routeList + ", locationList=" + locationList
				+ ", budgettransferFormInfoList=" + budgettransferFormInfoList + ", budgettransferFormDetailList="
				+ budgettransferFormDetailList + ", budgettransferFormDocList=" + budgettransferFormDocList
				+ ", approvalStatusList=" + approvalStatusList + ", formAbbrev=" + formAbbrev + ", documentList="
				+ documentList + "]";
	}

}
