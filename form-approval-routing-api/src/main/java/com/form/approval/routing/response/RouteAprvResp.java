/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class RouteAprvResp {
	private long id;
	private int rank;
	private long approverId;
	private String approverEmpId;
	private String approverName;
	private String description;
	private String alternateApproverName;
	private long routeId;

	public RouteAprvResp() {
	}

	public RouteAprvResp(long id, int rank, long approverId, String approverEmpId, String approverName,
			String description, String alternateApproverName, long routeId) {
		this.id = id;
		this.rank = rank;
		this.approverId = approverId;
		this.approverEmpId = approverEmpId;
		this.approverName = approverName;
		this.description = description;
		this.alternateApproverName = alternateApproverName;
		this.routeId = routeId;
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

	public String getAlternateApproverName() {
		return alternateApproverName;
	}

	public void setAlternateApproverName(String alternateApproverName) {
		this.alternateApproverName = alternateApproverName;
	}

	public long getRouteId() {
		return routeId;
	}

	public void setRouteId(long routeId) {
		this.routeId = routeId;
	}

	@Override
	public String toString() {
		return "RouteAprvResp [id=" + id + ", rank=" + rank + ", approverId=" + approverId + ", approverEmpId="
				+ approverEmpId + ", approverName=" + approverName + ", description=" + description
				+ ", alternateApproverName=" + alternateApproverName + ", routeId=" + routeId + "]";
	}

}
