/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

public class UpdateActionFormReq {
	private long formNo;
	private long formId;
	private String loggedInUserId;

	private String indicator;
	private String fundStatus;
	private String comment;

	@JsonProperty
	private boolean isGetActionFormData;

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

	public UpdateActionFormReq() {
	}

	public UpdateActionFormReq(long formNo, long formId, String loggedInUserId, String indicator, String fundStatus,
			String comment, String formNos, boolean isGetActionFormData, int pageSize, int pageNumber, long userId, String callFrom) {
		this.formNo = formNo;
		this.formId = formId;
		this.loggedInUserId = loggedInUserId;
		this.indicator = indicator;
		this.fundStatus = fundStatus;
		this.comment = comment;
		this.formNos = formNos;
		this.isGetActionFormData = isGetActionFormData;
		this.pageSize = pageSize;
		this.pageNumber = pageNumber;
		this.userId = userId;
		this.callFrom = callFrom;
	}

	/**
	 * @return the formNo
	 */
	public long getFormNo() {
		return formNo;
	}

	/**
	 * @param formNo the formNo to set
	 */
	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	/**
	 * @return the formId
	 */
	public long getFormId() {
		return formId;
	}

	/**
	 * @param formId the formId to set
	 */
	public void setFormId(long formId) {
		this.formId = formId;
	}

	/**
	 * @return the loggedInUserId
	 */
	public String getLoggedInUserId() {
		return loggedInUserId;
	}

	/**
	 * @param loggedInUserId the loggedInUserId to set
	 */
	public void setLoggedInUserId(String loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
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

	public String getFormNos() {
		return formNos;
	}

	public void setFormNos(String formNos) {
		this.formNos = formNos;
	}

	public boolean isGetActionFormData() {
		return isGetActionFormData;
	}

	public void setGetActionFormData(boolean isGetActionFormData) {
		this.isGetActionFormData = isGetActionFormData;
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
		return "UpdateActionFormReq [formNo=" + formNo + ", formId=" + formId + ", loggedInUserId=" + loggedInUserId
				+ ", indicator=" + indicator + ", fundStatus=" + fundStatus + ", comment=" + comment
				+ ", isGetActionFormData=" + isGetActionFormData + ", formNos=" + formNos + ", pageSize=" + pageSize
				+ ", pageNumber=" + pageNumber + ", userId=" + userId + ", callFrom=" + callFrom + "]";
	}

}
