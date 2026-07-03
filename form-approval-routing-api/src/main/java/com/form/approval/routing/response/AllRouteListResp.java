/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class AllRouteListResp {

	private Long routeId;
	private String routeName;
	private String routeType;
	private Long approverCount;
	private Long serialNumber;
	private String initiatorName;
	private Boolean routeStatus;

	public AllRouteListResp() {
	}

	public AllRouteListResp(Long serialNumber, Long routeId, String routeName, String routeType, Long approverCount,
			String initiatorName, Boolean routeStatus) {
		this.serialNumber = serialNumber;
		this.routeId = routeId;
		this.routeName = routeName;
		this.routeType = routeType;
		this.approverCount = approverCount;
		this.initiatorName = initiatorName;
		this.routeStatus = routeStatus;
	}

	public Long getRouteId() {
		return routeId;
	}

	public void setRouteId(Long routeId) {
		this.routeId = routeId;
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

	public Long getApproverCount() {
		return approverCount;
	}

	public void setApproverCount(Long approverCount) {
		this.approverCount = approverCount;
	}

	public Long getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(Long serialNumber) {
		this.serialNumber = serialNumber;
	}

	public String getInitiatorName() {
		return initiatorName;
	}

	public void setInitiatorName(String initiatorName) {
		this.initiatorName = initiatorName;
	}

	public Boolean getRouteStatus() {
		return routeStatus;
	}

	public void setRouteStatus(Boolean routeStatus) {
		this.routeStatus = routeStatus;
	}

	@Override
	public String toString() {
		return "AllRouteListResp [routeId=" + routeId + ", routeName=" + routeName + ", routeType=" + routeType
				+ ", approverCount=" + approverCount + ", serialNumber=" + serialNumber + ", initiatorName="
				+ initiatorName + ", routeStatus=" + routeStatus + "]";
	}

}
