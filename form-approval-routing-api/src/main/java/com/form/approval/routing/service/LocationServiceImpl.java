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
import com.form.approval.routing.model.request.LocSumryReq;
import com.form.approval.routing.model.request.LocationInfoReq;
import com.form.approval.routing.model.request.UpdateLocationReq;
import com.form.approval.routing.repo.LocationRepo;
import com.form.approval.routing.response.GetLocSumryResp;
import com.form.approval.routing.response.GetLocationResp;
import com.form.approval.routing.response.LocSumryResp;
import com.form.approval.routing.response.LocationDetailResp;
import com.form.approval.routing.response.LocationInfoResp;
import com.form.approval.routing.response.UpdateLocationResp;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Service
public class LocationServiceImpl implements ILocationServiceImpl {
	private final Logger logger = LogManager.getLogger(LocationServiceImpl.class);

	private Utility utility;
	private LocationRepo locationRepo;

	@Autowired
	LocationServiceImpl(Utility utility, LocationRepo locationRepo) {
		this.utility = utility;
		this.locationRepo = locationRepo;
	}

	public LocationInfoResp getLocationInfo(LocationInfoReq locationInfoReq) {
		logger.debug("Request for getLocationInfo: \n{}",
				utility.printJson(locationInfoReq) != null ? utility.printJson(locationInfoReq) : locationInfoReq);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(locationInfoReq.getConfigKeys())) {
				configList = utility.getConfigList(locationInfoReq.getConfigKeys());
			}
			List<GetLocationResp> locationList = locationRepo.getLocationList(locationInfoReq.getLocationId(),
					locationInfoReq.getLocationName(), locationInfoReq.getLocationCode(), locationInfoReq.getPagesize(),
					locationInfoReq.getPagenumber());

			LocationInfoResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(locationList)) {
				commonResponse = new LocationInfoResp(true, Constant.getMessageMap().get(Constant.GBTF_RFS),
						utility.responseDate(LocalDateTime.now()), configList, locationList);
				logger.info("Location data found for given locationID: {}.", locationInfoReq.getLocationId());
			} else {
				commonResponse = new LocationInfoResp(true, Constant.getMessageMap().get(Constant.GBTF_RNS),
						utility.responseDate(LocalDateTime.now()), configList, new ArrayList<>());
				logger.info(
						"No location data found for given filters. locationId: {}, locationName: {}, locationCode: {}",
						locationInfoReq.getLocationId(), locationInfoReq.getLocationName(),
						locationInfoReq.getLocationCode());
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching location data:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

	public LocationDetailResp getLocationDetails(LocationInfoReq locationInfoReq) {
		logger.debug("Request for getLocationDetails: \n{}",
				utility.printJson(locationInfoReq) != null ? utility.printJson(locationInfoReq) : locationInfoReq);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(locationInfoReq.getConfigKeys())) {
				configList = utility.getConfigList(locationInfoReq.getConfigKeys());
			}

			List<GetLocationResp> locationList = locationRepo.getLocationList(locationInfoReq.getLocationId(),
					locationInfoReq.getLocationName(), locationInfoReq.getLocationCode(), locationInfoReq.getPagesize(),
					locationInfoReq.getPagenumber());

			List<Long> locationCountList = locationRepo.getLocationCount(locationInfoReq.getLocationId(),
					locationInfoReq.getLocationName(), locationInfoReq.getLocationCode());

			LocationDetailResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(locationList)) {
				commonResponse = new LocationDetailResp(true, Constant.getMessageMap().get(Constant.GBTF_RFS),
						utility.responseDate(LocalDateTime.now()), configList, locationList, locationCountList.get(0));
				logger.info("Location data found for given locationID: {}.", locationInfoReq.getLocationId());
			} else {
				commonResponse = new LocationDetailResp(true, Constant.getMessageMap().get(Constant.GBTF_RNS),
						utility.responseDate(LocalDateTime.now()), configList, new ArrayList<>(), 0);
				logger.info(
						"No location data found for given filters. locationId: {}, locationName: {}, locationCode: {}",
						locationInfoReq.getLocationId(), locationInfoReq.getLocationName(),
						locationInfoReq.getLocationCode());
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching location details data:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

	public UpdateLocationResp updateLocationDetails(UpdateLocationReq updateLocationReq) {
		logger.debug("Request for updateLocationDetails: \n{}",
				utility.printJson(updateLocationReq) != null ? utility.printJson(updateLocationReq)
						: updateLocationReq);
		try {
			UpdateLocationResp updateLocationResp = null;

			List<Long> respList = locationRepo.updateLocation(updateLocationReq);
			if (CollectionUtils.isNotEmpty(respList) && respList.get(0) > 0) {
				updateLocationResp = new UpdateLocationResp(true, Constant.getMessageMap().get(Constant.ULD_RUS),
						utility.responseDate(LocalDateTime.now()), respList.get(0));
				logger.info("Location updated successfully for locationId: {}", updateLocationReq.getLocationId());
				return updateLocationResp;
			} else if (CollectionUtils.isNotEmpty(respList) && respList.get(0) == -1) {
				updateLocationResp = new UpdateLocationResp(false, Constant.getMessageMap().get(Constant.ULD_LAE),
						utility.responseDate(LocalDateTime.now()), respList.get(0));
				logger.info("Location already exists. locationId: {}, locationCode: {}",
						updateLocationReq.getLocationId(), updateLocationReq.getLocationCode());

				return updateLocationResp;
			} else {
				updateLocationResp = new UpdateLocationResp(false, Constant.getMessageMap().get(Constant.ULD_UTU),
						utility.responseDate(LocalDateTime.now()), respList.get(0));
				logger.info("Location update failed for locationId: {}", updateLocationReq.getLocationId());
				return updateLocationResp;
			}

		} catch (SQLException e) {
			logger.error("Exception occured while updating location: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	public LocSumryResp getLocationSummery(LocSumryReq locSumryReq) {
		logger.debug("Request for getLocationSummery: \n{}",
				utility.printJson(locSumryReq) != null ? utility.printJson(locSumryReq) : locSumryReq);

		try {

			List<GetLocSumryResp> locationList = locationRepo.getLocationSummry(locSumryReq.getLocationId());

			LocSumryResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(locationList)) {
				logger.info("Location summary data found for locationId: {}", locSumryReq.getLocationId());
				commonResponse = new LocSumryResp(true, Constant.getMessageMap().get(Constant.GBTF_RFS),
						utility.responseDate(LocalDateTime.now()), locationList);
			} else {
				logger.info("No location summary data found for locationId: {}", locSumryReq.getLocationId());
				commonResponse = new LocSumryResp(true, Constant.getMessageMap().get(Constant.GBTF_RNS),
						utility.responseDate(LocalDateTime.now()), new ArrayList<>());
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching location summary:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}
}
