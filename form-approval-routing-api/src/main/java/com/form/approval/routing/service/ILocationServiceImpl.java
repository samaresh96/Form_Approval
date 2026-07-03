/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.form.approval.routing.model.request.LocSumryReq;
import com.form.approval.routing.model.request.LocationInfoReq;
import com.form.approval.routing.model.request.UpdateLocationReq;
import com.form.approval.routing.response.LocSumryResp;
import com.form.approval.routing.response.LocationDetailResp;
import com.form.approval.routing.response.LocationInfoResp;
import com.form.approval.routing.response.UpdateLocationResp;

public interface ILocationServiceImpl {
	LocationInfoResp getLocationInfo(LocationInfoReq locationInfoReq);

	LocationDetailResp getLocationDetails(LocationInfoReq locationInfoReq);

	UpdateLocationResp updateLocationDetails(UpdateLocationReq updateLocationReq);

	LocSumryResp getLocationSummery(LocSumryReq locSumryReq);
}
