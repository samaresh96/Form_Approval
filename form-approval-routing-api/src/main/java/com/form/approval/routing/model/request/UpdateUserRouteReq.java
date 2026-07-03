/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.model.request;

import java.util.List;

public class UpdateUserRouteReq {
	private long userRouteId;
	private long userId;
	private long routeId;
	private String routeName;
	private String routeType;
	private String indicator;
	private List<RouteDetailsXmlString> routeList;
	private String loggedInUserId;

	public UpdateUserRouteReq() {

	}

	public UpdateUserRouteReq(long userRouteId, long userId, long routeId, String routeName, String routeType,
			String indicator, List<RouteDetailsXmlString> routeList, String loggedInUserId) {

		this.userRouteId = userRouteId;
		this.userId = userId;
		this.routeId = routeId;
		this.routeName = routeName;
		this.routeType = routeType;
		this.indicator = indicator;
		this.routeList = routeList;
		this.loggedInUserId = loggedInUserId;
	}

	public long getUserRouteId() {
		return userRouteId;
	}

	public void setUserRouteId(long userRouteId) {
		this.userRouteId = userRouteId;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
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

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public List<RouteDetailsXmlString> getRouteList() {
		return routeList;
	}

	public void setRouteList(List<RouteDetailsXmlString> routeList) {
		this.routeList = routeList;
	}

	/**
	 * @return the loggedInUserId
	 */
	public String getLoggedInUserId() {
		return loggedInUserId;
	}

	/**
	 * @param loggedInUserId the loggedInUserId to set
	 */
	public void setLoggedInUserId(String loggedInUserId) {
		this.loggedInUserId = loggedInUserId;
	}

	@Override
	public String toString() {
		return "UpdateUserRouteReq [userRouteId=" + userRouteId + ", userId=" + userId + ", routeId=" + routeId
				+ ", routeName=" + routeName + ", routeType=" + routeType + ", indicator=" + indicator + ", routeList="
				+ routeList + ", loggedInUserId=" + loggedInUserId + "]";
	}

}
