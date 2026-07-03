/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.service.IRouteInfoServiceImpl;
import com.form.approval.routing.utilities.Constant;

/*
 * 
 * Date: 14-January-2026
 * Class: RouteInfoController.java
 * Purpose: Fetch record for Route Info screen
 *
 */
@RestController
public class RouteInfoController {
	private IRouteInfoServiceImpl iRouteInfoServiceImpl;
	private IMessageService msgService;

	@Autowired
	RouteInfoController(IRouteInfoServiceImpl iRouteInfoServiceImpl, IMessageService msgService) {
		this.iRouteInfoServiceImpl = iRouteInfoServiceImpl;
		this.msgService = msgService;
	}

	/*
	 * 
	 * Date: 14-January-2026 Method: getApproverRouteDetails Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetApproverRouteDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<CommonResponseDTO> getApproverRouteDetails(@RequestBody GetRouteInfoReq getRouteInfoReq) {
		try {
			msgService.getMessage(Constant.RIFO_GARD);

			CommonResponseDTO response = iRouteInfoServiceImpl.getApproverRouteDetails(getRouteInfoReq);

			return new ResponseEntity<CommonResponseDTO>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 14-January-2026 Method: replaceRouteApproverDetails Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/ReplaceRouteApproverDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<CommonResponseDTO> replaceRouteApproverDetails(
			@RequestBody ReplaceRouteApprvrDetailsReq replaceRouteApprvrDetailsReq) {
		try {
			msgService.getMessage(Constant.RIFO_RRAD);

			CommonResponseDTO response = iRouteInfoServiceImpl
					.replaceRouteApproverDetailsData(replaceRouteApprvrDetailsReq);

			return new ResponseEntity<CommonResponseDTO>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 15-January-2026 Method: getUserRouteInfo Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetUserRouteInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<RouteInfoResp> getUserRouteInfo(@RequestBody GetUserRouteInfoReq getUserRouteInfoReq) {
		try {
			msgService.getMessage(Constant.RIFO_GURI);

			RouteInfoResp response = iRouteInfoServiceImpl.getUserRouteInfo(getUserRouteInfoReq);

			return new ResponseEntity<RouteInfoResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 15-January-2026 Method: getUserRouteInfo Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetUserRouteDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<GetUserRouteDetailsResp> getUserRouteDetails(@RequestBody GetRouteInfoReq getRouteInfoReq) {
		try {
			msgService.getMessage(Constant.RIFO_GURD);

			GetUserRouteDetailsResp response = iRouteInfoServiceImpl.getUserRouteDetails(getRouteInfoReq);

			return new ResponseEntity<GetUserRouteDetailsResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 15-January-2026 Method: getUserRouteInfo Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/UpdateUserRouteDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<UpdateUserRouteDetailsResp> updateUserRouteDetails(@RequestBody List<UpdateUserRouteReq> userList) {
		try {
			msgService.getMessage(Constant.RIFO_UURD);

			UpdateUserRouteDetailsResp response = iRouteInfoServiceImpl.updateUserRoute(userList);

			return new ResponseEntity<UpdateUserRouteDetailsResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/GetAllRouteList", consumes = "application/json", produces = "application/json")
	ResponseEntity<AllRouteDetailsResp> getAllRouteList(@RequestBody GetAllRouteReq getAllRouteReq) {
		try {
			msgService.getMessage(Constant.RIFO_GURD);

			AllRouteDetailsResp response = iRouteInfoServiceImpl.getAllRouteDetailsList(getAllRouteReq);

			return new ResponseEntity<AllRouteDetailsResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/GetRouteAprvDetail", produces = "application/json")
	ResponseEntity<RouteAprvDetailResp> getRouteAprvDetail(@RequestParam("routeId") long routeId) {
		try {
			msgService.getMessage(Constant.RIFO_GURD);

			RouteAprvDetailResp response = iRouteInfoServiceImpl.getRouteAprvDetail(routeId);

			return new ResponseEntity<RouteAprvDetailResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}
}
