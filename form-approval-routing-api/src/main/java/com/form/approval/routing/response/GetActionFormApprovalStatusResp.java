/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetActionFormApprovalStatusResp {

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

	public GetActionFormApprovalStatusResp() {

	}

	public GetActionFormApprovalStatusResp(long id, long formNo, long routeDetailId, long approverId,
			String approverName, int rank, String approvalStatus, String aprvStatusAbbrev, String fundStatus,
			int notification, long formProgressApprover, long formProgressAlternate, int formProgressStatus,
			String statusUpdatedOn) {
		this.id = id;
		this.formNo = formNo;
		this.routeDetailId = routeDetailId;
		this.approverId = approverId;
		this.approverName = approverName;
		this.rank = rank;
		this.approvalStatus = approvalStatus;
		this.aprvStatusAbbrev = aprvStatusAbbrev;
		this.fundStatus = fundStatus;
		this.notification = notification;
		this.formProgressApprover = formProgressApprover;
		this.formProgressAlternate = formProgressAlternate;
		this.formProgressStatus = formProgressStatus;
		this.statusUpdatedOn = statusUpdatedOn;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getFormNo() {
		return formNo;
	}

	public void setFormNo(long formNo) {
		this.formNo = formNo;
	}

	public long getRouteDetailId() {
		return routeDetailId;
	}

	public void setRouteDetailId(long routeDetailId) {
		this.routeDetailId = routeDetailId;
	}

	public long getApproverId() {
		return approverId;
	}

	public void setApproverId(long approverId) {
		this.approverId = approverId;
	}

	public String getApproverName() {
		return approverName;
	}

	public void setApproverName(String approverName) {
		this.approverName = approverName;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public String getApprovalStatus() {
		return approvalStatus;
	}

	public void setApprovalStatus(String approvalStatus) {
		this.approvalStatus = approvalStatus;
	}

	public String getAprvStatusAbbrev() {
		return aprvStatusAbbrev;
	}

	public void setAprvStatusAbbrev(String aprvStatusAbbrev) {
		this.aprvStatusAbbrev = aprvStatusAbbrev;
	}

	public String getFundStatus() {
		return fundStatus;
	}

	public void setFundStatus(String fundStatus) {
		this.fundStatus = fundStatus;
	}

	public int getNotification() {
		return notification;
	}

	public void setNotification(int notification) {
		this.notification = notification;
	}

	public long getFormProgressApprover() {
		return formProgressApprover;
	}

	public void setFormProgressApprover(long formProgressApprover) {
		this.formProgressApprover = formProgressApprover;
	}

	public long getFormProgressAlternate() {
		return formProgressAlternate;
	}

	public void setFormProgressAlternate(long formProgressAlternate) {
		this.formProgressAlternate = formProgressAlternate;
	}

	public int getFormProgressStatus() {
		return formProgressStatus;
	}

	public void setFormProgressStatus(int formProgressStatus) {
		this.formProgressStatus = formProgressStatus;
	}

	public String getStatusUpdatedOn() {
		return statusUpdatedOn;
	}

	public void setStatusUpdatedOn(String statusUpdatedOn) {
		this.statusUpdatedOn = statusUpdatedOn;
	}

	@Override
	public String toString() {
		return "GetActionFormApprovalStatusResp [id=" + id + ", formNo=" + formNo + ", routeDetailId=" + routeDetailId
				+ ", approverId=" + approverId + ", approverName=" + approverName + ", rank=" + rank
				+ ", approvalStatus=" + approvalStatus + ", aprvStatusAbbrev=" + aprvStatusAbbrev + ", fundStatus="
				+ fundStatus + ", notification=" + notification + ", formProgressApprover=" + formProgressApprover
				+ ", formProgressAlternate=" + formProgressAlternate + ", formProgressStatus=" + formProgressStatus
				+ ", statusUpdatedOn=" + statusUpdatedOn + "]";
	}
}
