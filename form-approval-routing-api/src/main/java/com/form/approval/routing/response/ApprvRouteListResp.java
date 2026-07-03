/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class ApprvRouteListResp {
	private String routeDetailIds;
	private String approver;
	private String approverId;

	public ApprvRouteListResp() {

	}

	public ApprvRouteListResp(String routeDetailIds, String approver, String approverId) {
		this.routeDetailIds = routeDetailIds;
		this.approver = approver;
		this.approverId = approverId;
	}

	public String getRouteDetailIds() {
		return routeDetailIds;
	}

	public void setRouteDetailIds(String routeDetailIds) {
		this.routeDetailIds = routeDetailIds;
	}

	public String getApprover() {
		return approver;
	}

	public void setApprover(String approver) {
		this.approver = approver;
	}

	public String getApproverId() {
		return approverId;
	}

	public void setApproverId(String approverId) {
		this.approverId = approverId;
	}

	@Override
	public String toString() {
		return "ApprvRouteListResp [routeDetailIds=" + routeDetailIds + ", approver=" + approver + ", approverId="
				+ approverId + "]";
	}

}
