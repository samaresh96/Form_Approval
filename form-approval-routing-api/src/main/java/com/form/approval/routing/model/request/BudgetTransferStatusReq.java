/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

public class BudgetTransferStatusReq {
	private long formNo;
	private long formId;
	private String loggedInUserId;
	private String fundStatus;
	private String comment;
	private String indicator;

	@JsonProperty
	private boolean isGetBudgetTransferFormData;

	@JsonInclude(Include.NON_EMPTY)
	private String formNos;
	@JsonInclude(Include.NON_NULL)
	private int pageSize;
	@JsonInclude(Include.NON_NULL)
	private int pageNumber;
	@JsonInclude(Include.NON_NULL)
	private long userId;
	@JsonInclude(Include.NON_EMPTY)
	private String callFrom;

	public BudgetTransferStatusReq() {
	}

	public BudgetTransferStatusReq(long formNo, long formId, String fundStatus, String loggedInUserId, String comment,
			String indicator, String formNos, boolean isGetBudgetTransferFormData, int pageSize, int pageNumber,
			long userId, String callFrom) {
		this.formNo = formNo;
		this.formId = formId;
		this.loggedInUserId = loggedInUserId;
		this.fundStatus = fundStatus;
		this.comment = comment;
		this.indicator = indicator;
		this.formNos = formNos;
		this.isGetBudgetTransferFormData = isGetBudgetTransferFormData;
		this.pageSize = pageSize;
		this.pageNumber = pageNumber;
		this.userId = userId;
		this.callFrom = callFrom;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public long getFormId() {
		return formId;
	}

	public void setFormId(long formId) {
		this.formId = formId;
	}

	public String getLoggedInUserId() {
		return loggedInUserId;
	}

	public void setLoggedInUserId(String loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	public String getFundStatus() {
		return fundStatus;
	}

	public void setFundStatus(String fundStatus) {
		this.fundStatus = fundStatus;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public boolean isGetBudgetTransferFormData() {
		return isGetBudgetTransferFormData;
	}

	public void setGetBudgetTransferFormData(boolean isGetBudgetTransferFormData) {
		this.isGetBudgetTransferFormData = isGetBudgetTransferFormData;
	}

	public String getFormNos() {
		return formNos;
	}

	public void setFormNos(String formNos) {
		this.formNos = formNos;
	}

	public int getPageSize() {
		return pageSize;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public int getPageNumber() {
		return pageNumber;
	}

	public void setPageNumber(int pageNumber) {
		this.pageNumber = pageNumber;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public String getCallFrom() {
		return callFrom;
	}

	public void setCallFrom(String callFrom) {
		this.callFrom = callFrom;
	}

	@Override
	public String toString() {
		return "BudgetTransferStatusReq [formNo=" + formNo + ", formId=" + formId + ", loggedInUserId=" + loggedInUserId
				+ ", fundStatus=" + fundStatus + ", comment=" + comment + ", indicator=" + indicator
				+ ", isGetBudgetTransferFormData=" + isGetBudgetTransferFormData + ", formNos=" + formNos
				+ ", pageSize=" + pageSize + ", pageNumber=" + pageNumber + ", userId=" + userId + ", callFrom="
				+ callFrom + "]";
	}

}
