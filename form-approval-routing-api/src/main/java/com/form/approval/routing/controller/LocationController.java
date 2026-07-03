/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.form.approval.routing.model.request.LocSumryReq;
import com.form.approval.routing.model.request.LocationInfoReq;
import com.form.approval.routing.model.request.UpdateLocationReq;
import com.form.approval.routing.response.LocSumryResp;
import com.form.approval.routing.response.LocationDetailResp;
import com.form.approval.routing.response.LocationInfoResp;
import com.form.approval.routing.response.UpdateLocationResp;
import com.form.approval.routing.service.ILocationServiceImpl;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.utilities.Constant;

@RestController
public class LocationController {
	private ILocationServiceImpl locationServiceImpl;
	private IMessageService msgService;

	@Autowired
	LocationController(ILocationServiceImpl locationServiceImpl, IMessageService msgService) {
		this.locationServiceImpl = locationServiceImpl;
		this.msgService = msgService;
	}

	/*
	 * 
	 * Date: 22-January-2026 Method: getLocationInfo Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetLocationInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<LocationInfoResp> getLocationInfo(@RequestBody LocationInfoReq locationInfoReq) {
		try {
			msgService.getMessage(Constant.LC_GLI);

			LocationInfoResp response = locationServiceImpl.getLocationInfo(locationInfoReq);

			return new ResponseEntity<LocationInfoResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 22-January-2026 Method: getLocationDetails Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetLocationDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<LocationDetailResp> getLocationDetails(@RequestBody LocationInfoReq locationInfoReq) {
		try {

			msgService.getMessage(Constant.LC_GLD);

			LocationDetailResp response = locationServiceImpl.getLocationDetails(locationInfoReq);

			return new ResponseEntity<LocationDetailResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 22-January-2026 Method: getLocationDetails Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/UpdateLocationDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<UpdateLocationResp> updateLocationDetails(@RequestBody UpdateLocationReq updateLocationReq) {
		try {
			msgService.getMessage(Constant.LC_ULD);

			UpdateLocationResp response = locationServiceImpl.updateLocationDetails(updateLocationReq);

			return new ResponseEntity<UpdateLocationResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 16-Feb-2026 Method: GetLocationSummery Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetLocationSummery", consumes = "application/json", produces = "application/json")
	ResponseEntity<LocSumryResp> getLocationSummery(@RequestBody LocSumryReq locSumryReq) {
		try {
			msgService.getMessage(Constant.LC_GLI);

			LocSumryResp response = locationServiceImpl.getLocationSummery(locSumryReq);

			return new ResponseEntity<LocSumryResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

}
