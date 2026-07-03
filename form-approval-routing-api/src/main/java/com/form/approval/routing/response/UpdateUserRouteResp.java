/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.response;

import java.util.List;

import com.form.approval.routing.model.request.UpdateUserRouteReq;

public class UpdateUserRouteResp {
	List<UpdateUserRouteReq> userRouteList;

	public UpdateUserRouteResp(List<UpdateUserRouteReq> userRouteList) {

		this.userRouteList = userRouteList;
	}

	public List<UpdateUserRouteReq> getUserRouteList() {
		return userRouteList;
	}

	public void setUserRouteList(List<UpdateUserRouteReq> userRouteList) {
		this.userRouteList = userRouteList;
	}

	@Override
	public String toString() {
		return "UpdateUserRouteResp [userRouteList=" + userRouteList + "]";
	}

}
