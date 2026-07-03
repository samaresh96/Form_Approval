/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.GetAllRouteReq;
import com.form.approval.routing.model.request.GetRouteInfoReq;
import com.form.approval.routing.model.request.GetUserRouteInfoReq;
import com.form.approval.routing.model.request.ReplaceRouteApprvrDetailsReq;
import com.form.approval.routing.model.request.UpdateUserRouteReq;
import com.form.approval.routing.repo.RouteInfoRepo;
import com.form.approval.routing.response.AllRouteDetailsResp;
import com.form.approval.routing.response.AllRouteListResp;
import com.form.approval.routing.response.ApprvRouteListResp;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.GetRouteInfoResp;
import com.form.approval.routing.response.GetUserRouteDetailsResp;
import com.form.approval.routing.response.GetUserRouteResp;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.RouteAprvDetailResp;
import com.form.approval.routing.response.RouteAprvResp;
import com.form.approval.routing.response.RouteInfoResp;
import com.form.approval.routing.response.UpdateUserRouteDetailsResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.response.UserRouteDetailListResp;
import com.form.approval.routing.response.UserRouteListResp;
import com.form.approval.routing.response.UserRouteListResponse;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Service
public class RouteInfoServiceImpl implements IRouteInfoServiceImpl {
	private final Logger logger = LogManager.getLogger(RouteInfoServiceImpl.class);

	private Utility utility;
	private RouteInfoRepo routeInfoRepo;

	@Autowired
	RouteInfoServiceImpl(Utility utility, RouteInfoRepo routeInfoRepo) {
		this.utility = utility;
		this.routeInfoRepo = routeInfoRepo;
	}

	public CommonResponseDTO getApproverRouteDetails(GetRouteInfoReq getRouteInfoReq) {
		logger.debug("Request for getApproverRouteDetails: \n{}",
				utility.printJson(getRouteInfoReq) != null ? utility.printJson(getRouteInfoReq) : getRouteInfoReq);

		try {

			Map<String, String> configList = Collections.emptyMap();

			List<GetRouteInfoResp> routeApprList = routeInfoRepo.getApproverRouteDetails(getRouteInfoReq);
			List<Long> countList = routeInfoRepo.getRouteInfoCount(getRouteInfoReq.getUserId(),
					getRouteInfoReq.getUserName());
			if (StringUtils.isNotBlank(getRouteInfoReq.getConfigKeys())) {
				configList = utility.getConfigList(getRouteInfoReq.getConfigKeys());
			}
			CommonResponseDTO commonResponse = null;

			if (CollectionUtils.isNotEmpty(routeApprList)) {
				commonResponse = new CommonResponseDTO(true, Constant.getMessageMap().get(Constant.GARD_RFS),
						utility.responseDate(LocalDateTime.now()), configList, routeApprList);
				commonResponse.setCount(countList.get(0));
				logger.info("Record fetched successfully for ApproverRouteDetails. Total records: {}",
						routeApprList.size());
			} else {
				commonResponse = new CommonResponseDTO(true, Constant.getMessageMap().get(Constant.GARD_RNS),
						utility.responseDate(LocalDateTime.now()), configList, new ArrayList<>());
				commonResponse.setCount(countList.get(0));
				logger.info("No record found for ApproverRouteDetails.");
			}

			return commonResponse;

		} catch (

		SQLException e) {
			logger.error("Exception occured while calling getApproverRouteDetails: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public CommonResponseDTO replaceRouteApproverDetailsData(
			ReplaceRouteApprvrDetailsReq replaceRouteApprvrDetailsReq) {

		logger.debug("Request for replaceRouteApproverDetailsData: \n{}",
				utility.printJson(replaceRouteApprvrDetailsReq) != null
						? utility.printJson(replaceRouteApprvrDetailsReq)
						: replaceRouteApprvrDetailsReq);
		try {

			List<Long> routApprvDetailsList = routeInfoRepo.replaceRouteApproverDetails(replaceRouteApprvrDetailsReq);

			CommonResponseDTO commonResponse = null;

			if (CollectionUtils.isNotEmpty(routApprvDetailsList) && routApprvDetailsList.get(0) > 0) {

				commonResponse = new CommonResponseDTO(true, Constant.getMessageMap().get(Constant.RRAD_RUS),
						utility.responseDate(LocalDateTime.now()), null, routApprvDetailsList);
				logger.info("Route approver details replaced successfully. ApproverId: {}, RouteDetailIds: {}",
						replaceRouteApprvrDetailsReq.getApproverId(), replaceRouteApprvrDetailsReq.getRouteDetailIds());
			} else {

				commonResponse = new CommonResponseDTO(true, Constant.getMessageMap().get(Constant.RRAD_UUF),
						utility.responseDate(LocalDateTime.now()), null, new ArrayList<>());
				logger.info("No route approver details were updated. ApproverId: {}, RouteDetailIds: {}",
						replaceRouteApprvrDetailsReq.getApproverId(), replaceRouteApprvrDetailsReq.getRouteDetailIds());
			}
			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while calling replaceRouteApproverDetailsData : {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	@Override
	public RouteInfoResp getUserRouteInfo(GetUserRouteInfoReq getUserRouteInfoReq) {

		logger.debug("Request for getUserRouteInfo API: \n{}",
				utility.printJson(getUserRouteInfoReq) != null ? utility.printJson(getUserRouteInfoReq)
						: getUserRouteInfoReq);
		try {

			Map<String, String> configList = Collections.emptyMap();
			List<UserRouteListResp> userRouteList;
			if (StringUtils.isNotBlank(getUserRouteInfoReq.getConfigKeys())) {
				configList = utility.getConfigList(getUserRouteInfoReq.getConfigKeys());
			}

			List<UserResponse> userList = routeInfoRepo.getUserInfo(getUserRouteInfoReq.getUserType());

			List<UserRouteListResponse> existingRouteList = routeInfoRepo
					.getUserRouteInfoList(getUserRouteInfoReq.getRouteType());

			List<LookupDetails> lookupList = StringUtils.isBlank(getUserRouteInfoReq.getLookupType())
					? new ArrayList<>()
					: routeInfoRepo.getLookupValues(getUserRouteInfoReq.getLookupType());

			if (StringUtils.equalsIgnoreCase(getUserRouteInfoReq.getUserType(), "APRV")) {

				userRouteList = routeInfoRepo.getUserRouteList(getUserRouteInfoReq.getUserId(), true);
			} else {
				userRouteList = routeInfoRepo.getUserRouteList(getUserRouteInfoReq.getUserId(), false);
			}

			List<UserRouteDetailListResp> allRouteList = routeInfoRepo
					.getUserRouteDetailList(getUserRouteInfoReq.getRouteId());

			List<ApprvRouteListResp> apprvRouteList = routeInfoRepo.getApprvRouteList();
			logger.info(
					"User route info fetched successfully. UserId: {}, UserType: {}, RouteId: {}, RouteType: {}, UserCount: {}, ExistingRoutes: {}, UserRoutes: {}, RouteDetails: {}, ApproverRoutes: {}",
					getUserRouteInfoReq.getUserId(), getUserRouteInfoReq.getUserType(),
					getUserRouteInfoReq.getRouteId(), getUserRouteInfoReq.getRouteType(),
					userList != null ? userList.size() : 0, existingRouteList != null ? existingRouteList.size() : 0,
					userRouteList != null ? userRouteList.size() : 0, allRouteList != null ? allRouteList.size() : 0,
					apprvRouteList != null ? apprvRouteList.size() : 0);

			return new RouteInfoResp(true, Constant.getMessageMap().get(Constant.GURI_RFS),
					utility.responseDate(LocalDateTime.now()), configList, userList, existingRouteList, lookupList,
					userRouteList, allRouteList, apprvRouteList);

		} catch (SQLException e) {
			logger.error("Exception occured while calling getUserRouteInfo :  {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	public GetUserRouteDetailsResp getUserRouteDetails(GetRouteInfoReq getRouteInfoReq) {
		logger.debug("Request for getUserRouteDetails: \n{}",
				utility.printJson(getRouteInfoReq) != null ? utility.printJson(getRouteInfoReq) : getRouteInfoReq);

		try {

			Map<String, String> configList = Collections.emptyMap();

			List<GetUserRouteResp> userRouteList = routeInfoRepo.getUserRouteDetails(getRouteInfoReq);
			List<Long> countList = routeInfoRepo.getUserRouteCount(getRouteInfoReq.getUserId(),
					getRouteInfoReq.getUserName());
			if (StringUtils.isNotBlank(getRouteInfoReq.getConfigKeys())) {
				configList = utility.getConfigList(getRouteInfoReq.getConfigKeys());
			}
			GetUserRouteDetailsResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(userRouteList)) {
				commonResponse = new GetUserRouteDetailsResp(true, Constant.getMessageMap().get(Constant.GURD_RFS),
						utility.responseDate(LocalDateTime.now()), configList, userRouteList, countList.get(0));
				logger.info(
						"User route details fetched successfully. UserId: {}, UserName: {}, RecordsFetched: {}, TotalCount: {}",
						getRouteInfoReq.getUserId(), getRouteInfoReq.getUserName(), userRouteList.size(),
						countList.get(0));

			} else {
				commonResponse = new GetUserRouteDetailsResp(true, Constant.getMessageMap().get(Constant.GURD_RFS),
						utility.responseDate(LocalDateTime.now()), configList, new ArrayList<>(), countList.get(0));
				commonResponse.setCount(countList.get(0));
				logger.info("No user route details found. UserId: {}, UserName: {}, RecordsFetched: 0, TotalCount: {}",
						getRouteInfoReq.getUserId(), getRouteInfoReq.getUserName(), countList.get(0));
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while calling getUserRouteDetails : {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	public UpdateUserRouteDetailsResp updateUserRoute(List<UpdateUserRouteReq> userList) {

		logger.debug("Request for updateUserRoute: \n{}",
				utility.printJson(userList) != null ? utility.printJson(userList) : userList);
		UpdateUserRouteDetailsResp commonResponse = null;
		for (UpdateUserRouteReq updateUserRouteReq : userList) {
			if (updateUserRouteDetails(updateUserRouteReq)) {
				commonResponse = new UpdateUserRouteDetailsResp(true, Constant.getMessageMap().get(Constant.UURD_RUS));
			}
		}
		logger.info("User route update process completed.");
		return commonResponse;

	}

	public boolean updateUserRouteDetails(UpdateUserRouteReq updateUserRouteReq) {
		logger.debug("Request for updateUserRouteDetails: \n{}",
				utility.printJson(updateUserRouteReq) != null ? utility.printJson(updateUserRouteReq)
						: updateUserRouteReq);

		try {

			List<Long> userRouteDetailsList = routeInfoRepo.updateRoute(updateUserRouteReq);

			for (Long routeIds : userRouteDetailsList) {

				if (StringUtils.equalsIgnoreCase(updateUserRouteReq.getIndicator(), "E")) {
					updateUserRouteReq.setRouteId(updateUserRouteReq.getRouteId());
				} else {
					updateUserRouteReq.setRouteId(routeIds);
				}
				routeInfoRepo.updateUserRoute(updateUserRouteReq);
			}

			return CollectionUtils.isNotEmpty(userRouteDetailsList);

		} catch (SQLException e) {
			logger.error("Exception occured while fetching data:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public AllRouteDetailsResp getAllRouteDetailsList(GetAllRouteReq getAllRouteReq) {
		logger.debug("Request for getAllRouteDetails: \n{}",
				utility.printJson(getAllRouteReq) != null ? utility.printJson(getAllRouteReq) : getAllRouteReq);

		try {
			List<AllRouteListResp> allRouteList = routeInfoRepo.getAllRouteList(getAllRouteReq);

			List<Long> countList = routeInfoRepo.getAllRouteListCount(getAllRouteReq);

			AllRouteDetailsResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(allRouteList)) {
				commonResponse = new AllRouteDetailsResp(true, Constant.getMessageMap().get(Constant.GBTF_RFS),
						utility.responseDate(LocalDateTime.now()), allRouteList, countList.get(0));
				logger.info("route data found for route type: {}", getAllRouteReq.getRouteType());
			} else {
				commonResponse = new AllRouteDetailsResp(true, Constant.getMessageMap().get(Constant.GBTF_RNS),
						utility.responseDate(LocalDateTime.now()), new ArrayList<>(), 0);
				logger.info("No route data found for route type: {}", getAllRouteReq.getRouteType());
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching all route details data:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public RouteAprvDetailResp getRouteAprvDetail(long routeId) {
		logger.debug("Request for getRouteAprvDetail: {}", routeId);

		try {
			List<RouteAprvResp> routeAprvDetailList = routeInfoRepo.getRouteAprvDetailList(routeId);

			RouteAprvDetailResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(routeAprvDetailList)) {
				commonResponse = new RouteAprvDetailResp(true, Constant.getMessageMap().get(Constant.GBTF_RFS),
						utility.responseDate(LocalDateTime.now()), routeAprvDetailList);
				logger.info("route data found for route Id: {}", routeId);
			} else {
				commonResponse = new RouteAprvDetailResp(true, Constant.getMessageMap().get(Constant.GBTF_RNS),
						utility.responseDate(LocalDateTime.now()), new ArrayList<>());
				logger.info("No route data found for route Id: {}", routeId);
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching route approver details data:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

}
