/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class UserRouteResponse {
	private long routeId;
	private String routeName;
	private String routeType;

	public UserRouteResponse() {

	}

	public UserRouteResponse(long routeId, String routeName, String routeType) {
		this.routeId = routeId;
		this.routeName = routeName;
		this.routeType = routeType;
	}

	public long getRouteId() {
		return routeId;
	}

	public void setRouteId(long routeId) {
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

	@Override
	public String toString() {
		return "UserRouteResponse [routeId=" + routeId + ", routeName=" + routeName + ", routeType=" + routeType + "]";
	}

}
