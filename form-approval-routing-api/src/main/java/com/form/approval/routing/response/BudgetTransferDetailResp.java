/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BudgetTransferDetailResp {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private Map<?, ?> configList;
	private List<GetBudgetTransferFormResp> budgettransferFormList;
	private long totalCount;
	private List<LookupDetails> lookupList;
	private List<UserFormInfoResp> formList;
	private List<UserResponse> bulkApproveUserList;

	public BudgetTransferDetailResp() {
	}

	public BudgetTransferDetailResp(boolean success, String message, String accessedOn, Map<?, ?> configList,
			List<GetBudgetTransferFormResp> budgettransferFormList, long totalCount, List<LookupDetails> lookupList,
			List<UserFormInfoResp> formList, List<UserResponse> bulkApproveUserList) {
		super();
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.configList = configList;
		this.budgettransferFormList = budgettransferFormList;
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
	 * @return the budgettransferFormList
	 */
	public List<GetBudgetTransferFormResp> getBudgettransferFormList() {
		return budgettransferFormList;
	}

	/**
	 * @param budgettransferFormList the budgettransferFormList to set
	 */
	public void setBudgettransferFormList(List<GetBudgetTransferFormResp> budgettransferFormList) {
		this.budgettransferFormList = budgettransferFormList;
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

	public List<UserResponse> getBulkApproveUserList() {
		return bulkApproveUserList;
	}

	public void setBulkApproveUserList(List<UserResponse> bulkApproveUserList) {
		this.bulkApproveUserList = bulkApproveUserList;
	}

	@Override
	public String toString() {
		return "BudgetTransferDetailResp [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", configList=" + configList + ", budgettransferFormList=" + budgettransferFormList + ", totalCount="
				+ totalCount + ", lookupList=" + lookupList + ", formList=" + formList + ", bulkApproveUserList="
				+ bulkApproveUserList + "]";
	}

}
