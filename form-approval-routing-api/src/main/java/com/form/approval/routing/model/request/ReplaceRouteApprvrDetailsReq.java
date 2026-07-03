/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class ReplaceRouteApprvrDetailsReq {
	private String routeDetailIds;
	private long approverId;

	public ReplaceRouteApprvrDetailsReq() {

	}

	public ReplaceRouteApprvrDetailsReq(String routeDetailIds, long approverId) {
		this.routeDetailIds = routeDetailIds;
		this.approverId = approverId;
	}

	public String getRouteDetailIds() {
		return routeDetailIds;
	}

	public void setRouteDetailIds(String routeDetailIds) {
		this.routeDetailIds = routeDetailIds;
	}

	public long getApproverId() {
		return approverId;
	}

	public void setApproverId(long approverId) {
		this.approverId = approverId;
	}

	@Override
	public String toString() {
		return "ReplaceRouteApprvrDetailsReq [routeDetailIds=" + routeDetailIds + ", approverId=" + approverId + "]";
	}

}
