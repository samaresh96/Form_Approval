/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class GetUserRouteResp {
	private long uId;
	private long slNo;
	private String userId;
	private String userName;
	private String totalRoutes;

	public GetUserRouteResp() {

	}

	public GetUserRouteResp(long uId, long slNo, String userId, String userName, String totalRoutes) {
		this.uId = uId;
		this.slNo = slNo;
		this.userId = userId;
		this.userName = userName;
		this.totalRoutes = totalRoutes;
	}

	public long getuId() {
		return uId;
	}

	public void setuId(long uId) {
		this.uId = uId;
	}

	public long getSlNo() {
		return slNo;
	}

	public void setSlNo(long slNo) {
		this.slNo = slNo;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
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
		return "GetUserRouteResp [uId=" + uId + ", slNo=" + slNo + ", userId=" + userId + ", userName=" + userName
				+ ", totalRoutes=" + totalRoutes + "]";
	}

}
