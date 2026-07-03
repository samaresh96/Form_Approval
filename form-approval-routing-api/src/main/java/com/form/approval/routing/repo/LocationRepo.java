/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.repo;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.form.approval.routing.model.request.UpdateLocationReq;
import com.form.approval.routing.response.GetLocSumryResp;
import com.form.approval.routing.response.GetLocationResp;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;

@Repository
public class LocationRepo {
	private final Logger logger = LogManager.getLogger(LocationRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	public LocationRepo(final NamedParameterJdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public List<GetLocationResp> getLocationList(int locationId, String locationName, String locationCode, int pageSize,
			int pageNumber) throws SQLException {
		logger.debug("Calling db function fn_get_location.");

		final String query = "SELECT * FROM fn_get_location(:p_location_id,:p_location_name,:p_location_code,:p_pagesize,:p_pagenumber)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_location_id", locationId);
		params.put("p_location_name", locationName);
		params.put("p_location_code", locationCode);
		params.put("p_pagesize", pageSize);
		params.put("p_pagenumber", pageNumber);
		try {
			List<GetLocationResp> locationList = jdbcTemplate.query(query, params, (rs, rowNum) -> new GetLocationResp(

					rs.getInt("location_id"), rs.getString("location_code"), rs.getString("display_value"),
					rs.getString("short_name")));

			logger.debug("Record fetched successfully.");

			return locationList;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_location: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> getLocationCount(int locationId, String locationName, String locationCode) throws SQLException {
		logger.debug("Calling db function fn_get_location_count with parameter(s): -{},{},{}", locationId, locationName,
				locationCode);

		final String query = "SELECT * FROM fn_get_location_count(:p_location_id,:p_location_name,:p_location_code)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_location_id", locationId);
		params.put("p_location_name", locationName);
		params.put("p_location_code", locationCode);

		try {
			List<Long> locationResp = jdbcTemplate.query(query, params, (rs, rowNum) -> Long.valueOf(

					rs.getLong("record_count")

			));

			logger.debug("Record fetched successfully.");

			return locationResp;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_location_count: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateLocation(UpdateLocationReq updateLocationReq) throws SQLException {
		logger.debug("Calling db function fn_update_location with parameter(s): -{}", updateLocationReq);

		final String query = "SELECT * FROM fn_update_location(:p_indicator,:p_location_id,:p_location_code,:p_short_name,:p_logged_in_user_id)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_indicator", updateLocationReq.getIndicator());
		params.put("p_location_id", updateLocationReq.getLocationId());
		params.put("p_location_code", updateLocationReq.getLocationCode());
		params.put("p_short_name", updateLocationReq.getShortName());

		if (StringUtils.isEmpty(updateLocationReq.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(updateLocationReq.getLoggedInUserId(), Constant.SALT_AES));
		}

		try {

			List<Long> updateLocationResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("tag_id")));
			logger.debug("Record updated successfully.");

			return updateLocationResp;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_update_location: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<GetLocSumryResp> getLocationSummry(int locationId) throws SQLException {
		logger.debug("Calling db function fn_get_location_info_by_location_extn_id with parameter(s): -{}.",
				locationId);

		final String query = "SELECT * FROM fn_get_location_info_by_location_extn_id(:p_location_id)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_location_id", locationId);
		try {
			List<GetLocSumryResp> locationList = jdbcTemplate.query(query, params, (rs, rowNum) -> new GetLocSumryResp(

					rs.getInt("locationid"), rs.getString("address"), rs.getString("city"), rs.getString("state"),
					rs.getString("zip")));

			logger.debug("Record fetched successfully.");

			return locationList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_location_info_by_location_extn_id: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}
}
