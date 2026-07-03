/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.util.List;

import com.form.approval.routing.model.request.GetAllRouteReq;
import com.form.approval.routing.model.request.GetRouteInfoReq;
import com.form.approval.routing.model.request.GetUserRouteInfoReq;
import com.form.approval.routing.model.request.ReplaceRouteApprvrDetailsReq;
import com.form.approval.routing.model.request.UpdateUserRouteReq;
import com.form.approval.routing.response.AllRouteDetailsResp;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.GetUserRouteDetailsResp;
import com.form.approval.routing.response.RouteAprvDetailResp;
import com.form.approval.routing.response.RouteInfoResp;
import com.form.approval.routing.response.UpdateUserRouteDetailsResp;

public interface IRouteInfoServiceImpl {
	CommonResponseDTO getApproverRouteDetails(GetRouteInfoReq getRouteInfoReq);

	CommonResponseDTO replaceRouteApproverDetailsData(ReplaceRouteApprvrDetailsReq replaceRouteApprvrDetailsReq);

	RouteInfoResp getUserRouteInfo(GetUserRouteInfoReq getUserRouteInfoReq);

	GetUserRouteDetailsResp getUserRouteDetails(GetRouteInfoReq getRouteInfoReq);

	UpdateUserRouteDetailsResp updateUserRoute(List<UpdateUserRouteReq> userList);

	boolean updateUserRouteDetails(UpdateUserRouteReq updateUserRouteReq);

	AllRouteDetailsResp getAllRouteDetailsList(GetAllRouteReq getAllRouteReq);

	RouteAprvDetailResp getRouteAprvDetail(long routeId);
}
