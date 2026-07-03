/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetRouteInfoReq {
	private long uId;
	private String userId;
	private int pageSize;
	private int pageNumber;
	private String configKeys;
	private String userName;

	public GetRouteInfoReq() {

	}

	public GetRouteInfoReq(long uId, String userId, int pageSize, int pageNumber, String configKeys, String userName) {
		this.uId = uId;
		this.userId = userId;
		this.pageSize = pageSize;
		this.pageNumber = pageNumber;
		this.configKeys = configKeys;
		this.userName = userName;
	}

	public long getuId() {
		return uId;
	}

	public void setuId(long uId) {
		this.uId = uId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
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

	public String getConfigKeys() {
		return configKeys;
	}

	public void setConfigKeys(String configKeys) {
		this.configKeys = configKeys;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	@Override
	public String toString() {
		return "GetRouteInfoReq [uId=" + uId + ", userId=" + userId + ", pageSize=" + pageSize + ", pageNumber="
				+ pageNumber + ", configKeys=" + configKeys + ", userName=" + userName + "]";
	}

}
