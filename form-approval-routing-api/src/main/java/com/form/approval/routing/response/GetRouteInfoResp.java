/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetRouteInfoResp {
	private long id;
	private long uId;
	private String approverId;
	private String userName;
	private String totalRoutes;

	public GetRouteInfoResp() {

	}

	public GetRouteInfoResp(long id, long uId, String approverId, String userName, String totalRoutes) {
		this.uId = uId;
		this.approverId = approverId;
		this.userName = userName;
		this.totalRoutes = totalRoutes;
		this.id = id;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getuId() {
		return uId;
	}

	public void setuId(long uId) {
		this.uId = uId;
	}

	public String getApproverId() {
		return approverId;
	}

	public void setApproverId(String approverId) {
		this.approverId = approverId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getTotalRoutes() {
		return totalRoutes;
	}

	public void setTotalRoutes(String totalRoutes) {
		this.totalRoutes = totalRoutes;
	}

	@Override
	public String toString() {
		return "GetRouteInfoResp [id=" + id + ", uId=" + uId + ", approverId=" + approverId + ", userName=" + userName
				+ ", totalRoutes=" + totalRoutes + "]";
	}

}
