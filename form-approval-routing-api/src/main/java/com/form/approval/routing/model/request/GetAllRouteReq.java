/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

public class GetAllRouteReq {
	private int pageSize;
	private int pageNumber;
	private String routeName;
	private String routeType;
	private Long initiatorId;

	public GetAllRouteReq() {
	}

	public GetAllRouteReq(int pageSize, int pageNumber, String routeName, String routeType, Long initiatorId) {
		this.pageSize = pageSize;
		this.pageNumber = pageNumber;
		this.routeName = routeName;
		this.routeType = routeType;
		this.initiatorId = initiatorId;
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

	public String getRouteName() {
		return routeName;
	}

	public void setRouteName(String routeName) {
		this.routeName = routeName;
	}

	public String getRouteType() {
		return routeType;
	}

	public void setRouteType(String routeType) {
		this.routeType = routeType;
	}

	public Long getInitiatorId() {
		return initiatorId;
	}

	public void setInitiatorId(Long initiatorId) {
		this.initiatorId = initiatorId;
	}

	@Override
	public String toString() {
		return "GetAllRouteReq [pageSize=" + pageSize + ", pageNumber=" + pageNumber + ", routeName=" + routeName
				+ ", routeType=" + routeType + ", initiatorId=" + initiatorId + "]";
	}

}
