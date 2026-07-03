/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

public class ConnectivityStatusReq {
	private long formNo;
	private String loggedInUserId;
	private String fundStatus;
	private String comment;
	private String indicator;

	@JsonProperty
	private boolean isConnectivityFormData;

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

	private String initiatorType;

	public ConnectivityStatusReq() {
	}

	public ConnectivityStatusReq(long formNo, String loggedInUserId, String fundStatus, String comment,
			String indicator, boolean isConnectivityFormData, String formNos, int pageSize, int pageNumber, long userId,
			String callFrom) {
		this.formNo = formNo;
		this.loggedInUserId = loggedInUserId;
		this.fundStatus = fundStatus;
		this.comment = comment;
		this.indicator = indicator;
		this.isConnectivityFormData = isConnectivityFormData;
		this.formNos = formNos;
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

	public boolean isConnectivityFormData() {
		return isConnectivityFormData;
	}

	public void setConnectivityFormData(boolean isConnectivityFormData) {
		this.isConnectivityFormData = isConnectivityFormData;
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

	public String getInitiatorType() {
		return initiatorType;
	}

	public void setInitiatorType(String initiatorType) {
		this.initiatorType = initiatorType;
	}

	@Override
	public String toString() {
		return "ConnectivityStatusReq [formNo=" + formNo + ", loggedInUserId=" + loggedInUserId + ", fundStatus="
				+ fundStatus + ", comment=" + comment + ", indicator=" + indicator + ", isConnectivityFormData="
				+ isConnectivityFormData + ", formNos=" + formNos + ", pageSize=" + pageSize + ", pageNumber="
				+ pageNumber + ", userId=" + userId + ", callFrom=" + callFrom + ", initiatorType=" + initiatorType
				+ "]";
	}

}
