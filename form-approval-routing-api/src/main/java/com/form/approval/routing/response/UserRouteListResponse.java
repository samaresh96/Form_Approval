/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class UserRouteListResponse {
	private long routeId;
	private long routeUserId;
	private String firstName;
	private String routeName;
	private String routeType;

	public UserRouteListResponse() {
	}

	public UserRouteListResponse(long routeId, long routeUserId, String firstName, String routeName, String routeType) {
		this.routeId = routeId;
		this.routeUserId = routeUserId;
		this.firstName = firstName;
		this.routeName = routeName;
		this.routeType = routeType;
	}

	public long getRouteId() {
		return routeId;
	}

	public void setRouteId(long routeId) {
		this.routeId = routeId;
	}

	public long getRouteUserId() {
		return routeUserId;
	}

	public void setRouteUserId(long routeUserId) {
		this.routeUserId = routeUserId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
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
		return "UserRouteListResponse [routeId=" + routeId + ", routeUserId=" + routeUserId + ", firstName=" + firstName
				+ ", routeName=" + routeName + ", routeType=" + routeType + "]";
	}

}
