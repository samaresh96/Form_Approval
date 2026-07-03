/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetBudgetApprovalStatusResp {
	private long id;
	private long formNo;
	private long routeDetailId;
	private long approverId;
	private String approverName;
	private int rank;
	private String approvalStatus;
	private String aprvStatusAbbrev;
	private String fundStatus;
	private int notification;
	private long formProgressApprover;
	private long formProgressAlternate;
	private int formProgressStatus;
	private String statusUpdatedOn;

	public GetBudgetApprovalStatusResp() {
	}

	public GetBudgetApprovalStatusResp(long id, long formNo, long routeDetailId, long approverId, String approverName, int rank,
			String approvalStatus, String aprvStatusAbbrev, String fundStatus, int notification, long formProgressApprover,
			long formProgressAlternate, int formProgressStatus, String statusUpdatedOn) {

		this.id = id;
		this.formNo = formNo;
		this.routeDetailId = routeDetailId;
		this.approverId = approverId;
		this.approverName = approverName;
		this.rank = rank;
		this.approvalStatus = approvalStatus;
		this.fundStatus = fundStatus;
		this.notification = notification;
		this.formProgressApprover = formProgressApprover;
		this.formProgressAlternate = formProgressAlternate;
		this.formProgressStatus = formProgressStatus;
		this.statusUpdatedOn = statusUpdatedOn;
		this.aprvStatusAbbrev = aprvStatusAbbrev;
	}

	/**
	 * @return the id
	 */
	public long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(long id) {
		this.id = id;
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
	 * @return the routeDetailId
	 */
	public long getRouteDetailId() {
		return routeDetailId;
	}

	/**
	 * @param routeDetailId the routeDetailId to set
	 */
	public void setRouteDetailId(long routeDetailId) {
		this.routeDetailId = routeDetailId;
	}

	/**
	 * @return the approverId
	 */
	public long getApproverId() {
		return approverId;
	}

	/**
	 * @param approverId the approverId to set
	 */
	public void setApproverId(long approverId) {
		this.approverId = approverId;
	}

	/**
	 * @return the approverName
	 */
	public String getApproverName() {
		return approverName;
	}

	/**
	 * @param approverName the approverName to set
	 */
	public void setApproverName(String approverName) {
		this.approverName = approverName;
	}

	/**
	 * @return the rank
	 */
	public int getRank() {
		return rank;
	}

	/**
	 * @param rank the rank to set
	 */
	public void setRank(int rank) {
		this.rank = rank;
	}

	/**
	 * @return the approvalStatus
	 */
	public String getApprovalStatus() {
		return approvalStatus;
	}

	/**
	 * @param approvalStatus the approvalStatus to set
	 */
	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}

	/**
	 * @return the fundStatus
	 */
	public String getFundStatus() {
		return fundStatus;
	}

	/**
	 * @param fundStatus the fundStatus to set
	 */
	public void setFundStatus(String fundStatus) {
		this.fundStatus = fundStatus;
	}

	/**
	 * @return the notification
	 */
	public int getNotification() {
		return notification;
	}

	/**
	 * @param notification the notification to set
	 */
	public void setNotification(int notification) {
		this.notification = notification;
	}

	/**
	 * @return the formProgressApprover
	 */
	public long getFormProgressApprover() {
		return formProgressApprover;
	}

	/**
	 * @param formProgressApprover the formProgressApprover to set
	 */
	public void setFormProgressApprover(long formProgressApprover) {
		this.formProgressApprover = formProgressApprover;
	}

	/**
	 * @return the formProgressAlternate
	 */
	public long getFormProgressAlternate() {
		return formProgressAlternate;
	}

	/**
	 * @param formProgressAlternate the formProgressAlternate to set
	 */
	public void setFormProgressAlternate(long formProgressAlternate) {
		this.formProgressAlternate = formProgressAlternate;
	}

	/**
	 * @return the formProgressStatus
	 */
	public int getFormProgressStatus() {
		return formProgressStatus;
	}

	/**
	 * @param formProgressStatus the formProgressStatus to set
	 */
	public void setFormProgressStatus(int formProgressStatus) {
		this.formProgressStatus = formProgressStatus;
	}

	/**
	 * @return the statusUpdatedOn
	 */
	public String getStatusUpdatedOn() {
		return statusUpdatedOn;
	}

	/**
	 * @param statusUpdatedOn the statusUpdatedOn to set
	 */
	public void setStatusUpdatedOn(String statusUpdatedOn) {
		this.statusUpdatedOn = statusUpdatedOn;
	}

	public String getAprvStatusAbbrev() {
		return aprvStatusAbbrev;
	}

	public void setAprvStatusAbbrev(String aprvStatusAbbrev) {
		this.aprvStatusAbbrev = aprvStatusAbbrev;
	}

	@Override
	public String toString() {
		return "GetBudgetApprovalStatusResp [id=" + id + ", formNo=" + formNo + ", routeDetailId=" + routeDetailId
				+ ", approverId=" + approverId + ", approverName=" + approverName + ", rank=" + rank
				+ ", approvalStatus=" + approvalStatus + ", aprvStatusAbbrev=" + aprvStatusAbbrev + ", fundStatus="
				+ fundStatus + ", notification=" + notification + ", formProgressApprover=" + formProgressApprover
				+ ", formProgressAlternate=" + formProgressAlternate + ", formProgressStatus=" + formProgressStatus
				+ ", statusUpdatedOn=" + statusUpdatedOn + "]";
	}

}
