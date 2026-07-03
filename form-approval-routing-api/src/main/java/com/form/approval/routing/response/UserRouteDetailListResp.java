/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class UserRouteDetailListResp {
	private long id;
	private int rank;
	private long approverId;
	private String approverEmpId;
	private String approverName;
	private String description;
	private String alternateApproverName;

	public UserRouteDetailListResp() {

	}

	public UserRouteDetailListResp(long id, int rank, long approverId, String approverEmpId, String approverName,
			String description, String alternateApproverName) {

		this.id = id;
		this.rank = rank;
		this.approverId = approverId;
		this.approverEmpId = approverEmpId;
		this.approverName = approverName;
		this.description = description;
		this.alternateApproverName = alternateApproverName;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public long getApproverId() {
		return approverId;
	}

	public void setApproverId(long approverId) {
		this.approverId = approverId;
	}

	public String getApproverEmpId() {
		return approverEmpId;
	}

	public void setApproverEmpId(String approverEmpId) {
		this.approverEmpId = approverEmpId;
	}

	public String getApproverName() {
		return approverName;
	}

	public void setApproverName(String approverName) {
		this.approverName = approverName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * @return the alternateApproverName
	 */
	public String getAlternateApproverName() {
		return alternateApproverName;
	}

	/**
	 * @param alternateApproverName the alternateApproverName to set
	 */
	public void setAlternateApproverName(String alternateApproverName) {
		this.alternateApproverName = alternateApproverName;
	}

	@Override
	public String toString() {
		return "UserRouteDetailListResp [id=" + id + ", rank=" + rank + ", approverId=" + approverId
				+ ", approverEmpId=" + approverEmpId + ", approverName=" + approverName + ", description=" + description
				+ ", alternateApproverName=" + alternateApproverName + "]";
	}

}
