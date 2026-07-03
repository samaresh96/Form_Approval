/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

public class TransportStatusReq {
	private long formNo;
	private long formId;
	private String loggedInUserId;
	private String fundStatus;
	private String comment;
	private String indicator;
	@JsonIgnore
	private List<EmailPoolReq> emailPoolList;
	@JsonIgnore
	private boolean poolPresent;

	@JsonProperty
	private boolean isTransportRequestFormData;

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

	public TransportStatusReq() {
	}

	public TransportStatusReq(long formNo, long formId, String loggedInUserId, String fundStatus, String comment,
			String indicator, String formNos, boolean isTransportRequestFormData, int pageSize, int pageNumber,
			long userId, String callFrom) {
		this.formNo = formNo;
		this.formId = formId;
		this.loggedInUserId = loggedInUserId;
		this.fundStatus = fundStatus;
		this.comment = comment;
		this.indicator = indicator;
		this.formNos = formNos;
		this.isTransportRequestFormData = isTransportRequestFormData;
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

	public List<EmailPoolReq> getEmailPoolList() {
		return emailPoolList;
	}

	public void setEmailPoolList(List<EmailPoolReq> emailPoolList) {
		this.emailPoolList = emailPoolList;
	}

	public boolean isPoolPresent() {
		return poolPresent;
	}

	public void setPoolPresent(boolean poolPresent) {
		this.poolPresent = poolPresent;
	}

	public boolean isTransportRequestFormData() {
		return isTransportRequestFormData;
	}

	public void setTransportRequestFormData(boolean isTransportRequestFormData) {
		this.isTransportRequestFormData = isTransportRequestFormData;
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
		return "TransportStatusReq [formNo=" + formNo + ", formId=" + formId + ", loggedInUserId=" + loggedInUserId
				+ ", fundStatus=" + fundStatus + ", comment=" + comment + ", indicator=" + indicator
				+ ", emailPoolList=" + emailPoolList + ", poolPresent=" + poolPresent + ", isTransportRequestFormData="
				+ isTransportRequestFormData + ", formNos=" + formNos + ", pageSize=" + pageSize + ", pageNumber="
				+ pageNumber + ", userId=" + userId + ", callFrom=" + callFrom + "]";
	}

}
