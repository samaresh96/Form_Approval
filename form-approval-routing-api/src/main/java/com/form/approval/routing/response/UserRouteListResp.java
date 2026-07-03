/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

public class UserRouteListResp {
	private long id;
	private long routeId;
	private String userId;
	private String userName;
	private String routeName;
	private String routeType;
	private long userRouteId;

	public UserRouteListResp() {

	}

	public UserRouteListResp(long id, long routeId, String userId, String userName, String routeName, String routeType,
			long userRouteId) {
		this.id = id;
		this.routeId = routeId;
		this.userId = userId;
		this.userName = userName;
		this.routeName = routeName;
		this.routeType = routeType;
		this.userRouteId = userRouteId;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getRouteId() {
		return routeId;
	}

	public void setRouteId(long routeId) {
		this.routeId = routeId;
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

	/**
	 * @return the userRouteId
	 */
	public long getUserRouteId() {
		return userRouteId;
	}

	/**
	 * @param userRouteId the userRouteId to set
	 */
	public void setUserRouteId(long userRouteId) {
		this.userRouteId = userRouteId;
	}

	@Override
	public String toString() {
		return "UserRouteListResp [id=" + id + ", routeId=" + routeId + ", userId=" + userId + ", userName=" + userName
				+ ", routeName=" + routeName + ", routeType=" + routeType + ", userRouteId=" + userRouteId + "]";
	}

}
