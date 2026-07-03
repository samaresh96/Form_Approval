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
import java.util.concurrent.atomic.AtomicLong;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.model.request.GetAllRouteReq;
import com.form.approval.routing.model.request.GetRouteInfoReq;
import com.form.approval.routing.model.request.ReplaceRouteApprvrDetailsReq;
import com.form.approval.routing.model.request.UpdateUserRouteReq;
import com.form.approval.routing.response.AllRouteListResp;
import com.form.approval.routing.response.ApprvRouteListResp;
import com.form.approval.routing.response.GetRouteInfoResp;
import com.form.approval.routing.response.GetUserRouteResp;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.RouteAprvResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.response.UserRouteDetailListResp;
import com.form.approval.routing.response.UserRouteListResp;
import com.form.approval.routing.response.UserRouteListResponse;
import com.form.approval.routing.response.UserRouteResponse;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Repository
public class RouteInfoRepo {

	private final Logger logger = LogManager.getLogger(RouteInfoRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplate;
	private Utility utility;

	@Autowired
	public RouteInfoRepo(final NamedParameterJdbcTemplate jdbcTemplate, Utility utility) {
		this.jdbcTemplate = jdbcTemplate;
		this.utility = utility;
	}

	public List<GetRouteInfoResp> getApproverRouteDetails(GetRouteInfoReq getRouteInfoReq) throws SQLException {
		logger.debug("Calling db function fn_get_approver_route with parameter(s): -{}", getRouteInfoReq);
		try {
			final String query = "SELECT * FROM fn_get_approver_route(:p_u_id,:p_user_id,:p_user_name,:p_pagesize,:p_pagenumber)";

			Map<String, Object> params = new HashMap<>();

			AtomicLong atom = new AtomicLong(1);

			params.put("p_u_id", getRouteInfoReq.getuId());

			params.put("p_user_id", getRouteInfoReq.getUserId());
			params.put("p_user_name", getRouteInfoReq.getUserName());

			params.put("p_pagesize", getRouteInfoReq.getPageSize());
			params.put("p_pagenumber", getRouteInfoReq.getPageNumber());

			List<GetRouteInfoResp> routeInfoResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new GetRouteInfoResp(

							atom.getAndIncrement(), rs.getLong("u_id"), rs.getString("approver_id"),
							rs.getString("user_name"), rs.getString("total_routes")));

			logger.debug("Record found successfully.");

			return routeInfoResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_approver_route function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> getRouteInfoCount(String userId, String userName) throws SQLException {
		logger.debug("Calling db function fn_get_approver_route_count with parameter(s): -{}", userId);

		final String query = "SELECT * FROM fn_get_approver_route_count(:p_user_id,:p_user_name)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_user_id", userId);
		params.put("p_user_name", userName);

		try {
			List<Long> routeInfoResp = jdbcTemplate.query(query, params, (rs, rowNum) -> Long.valueOf(

					rs.getLong("count")

			));

			logger.debug("Record updated successfully.");

			return routeInfoResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_approver_route_count function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> replaceRouteApproverDetails(ReplaceRouteApprvrDetailsReq replaceRouteApprvrDetailsReq)
			throws SQLException {
		logger.debug("Calling db function fn_replace_route_approver with parameter(s): -{}",
				replaceRouteApprvrDetailsReq);
		try {
			final String query = "SELECT * FROM fn_replace_route_approver(:p_route_detail_ids,:p_approver_id)";

			Map<String, Object> params = new HashMap<>();

			params.put("p_route_detail_ids", replaceRouteApprvrDetailsReq.getRouteDetailIds());
			params.put("p_approver_id", replaceRouteApprvrDetailsReq.getApproverId());

			List<Long> routApprvResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("tag_id")

					));

			logger.debug("Record updated successfully.");

			return routApprvResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_replace_route_approver function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<LookupDetails> getLookupValues(String lookupValues) throws SQLException {
		logger.debug("Calling db function fn_get_lookup_values with parameter(s): -{}", lookupValues);

		final String query = "SELECT * FROM fn_get_lookup_values(:p_lookup_type)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_lookup_type", lookupValues);

		try {
			List<LookupDetails> userDetailsResp = jdbcTemplate.query(query, params, (rs, rowNum) -> new LookupDetails(

					rs.getString("lookup_type"), rs.getInt("lookup_value_id"), rs.getString("lookup_value"),
					rs.getString("lookup_abbreviation"), rs.getBoolean("is_active")));

			logger.debug("Record fetched successfully.");

			return userDetailsResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_lookup_values function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UserResponse> getUserInfo(String userType) throws SQLException {
		logger.debug("Calling db function fn_get_user_info_list with parameter(s): -{}", userType);

		final String query = "SELECT * FROM fn_get_user_info_list(:p_user_type)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_user_type", userType);

		try {
			List<UserResponse> userDetailsResp = jdbcTemplate.query(query, params, (rs, rowNum) -> new UserResponse(

					rs.getLong("id"), rs.getString("user_id"), rs.getString("user_name"), rs.getString("display_value"),
					rs.getString("user_type"), rs.getString("description")));

			logger.debug("Record updated successfully.");

			return userDetailsResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_user_info_list function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UserRouteResponse> getUserRouteInfo(String routeType, String loggedInUserId) throws SQLException {
		logger.debug("Calling db function fn_get_route_list with parameter(s) : {}, {}.", routeType, loggedInUserId);

		final String query = "SELECT * FROM fn_get_route_list(:p_route_type, :p_logged_in_user_id)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_route_type", routeType);
		if (StringUtils.isEmpty(loggedInUserId)) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(loggedInUserId, Constant.SALT_AES));
		}

		try {
			List<UserRouteResponse> userRouteDetailsResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new UserRouteResponse(

							rs.getLong("route_id"), rs.getString("route_name"), rs.getString("route_type")));

			logger.debug("Record fetched successfully.");

			return userRouteDetailsResp;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database for fn_get_route_list funtion call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UserRouteListResponse> getUserRouteInfoList(String routeType) throws SQLException {
		logger.debug("Calling db function fn_get_user_route_info_list .");

		final String query = "SELECT * FROM fn_get_user_route_info_list(:p_route_type)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_route_type", routeType);

		try {
			List<UserRouteListResponse> userRouteDetailsResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new UserRouteListResponse(

							rs.getLong("route_id"), rs.getLong("route_user_id"), rs.getString("first_name"),
							rs.getString("route_name"), rs.getString("route_type")));

			logger.debug("Record fetched successfully.");

			return userRouteDetailsResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_user_route_info_list function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UserRouteListResp> getUserRouteList(long userId, boolean isApprover) throws SQLException {
		logger.debug("Calling db function fn_get_user_route_list with parameter(s): -{}, {}", userId, isApprover);

		final String query = "SELECT * FROM fn_get_user_route_list(:p_user_id,:p_is_approver)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_user_id", userId);
		params.put("p_is_approver", isApprover);

		try {
			List<UserRouteListResp> userRouteListResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new UserRouteListResp(

							rs.getLong("id"), rs.getLong("route_id"), rs.getString("user_id"),
							rs.getString("user_name"), rs.getString("route_name"), rs.getString("route_type"),
							rs.getLong("id")));

			logger.debug("Record fetched successfully.");

			return userRouteListResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_user_route_list function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UserRouteDetailListResp> getUserRouteDetailList(long routeId) throws SQLException {
		logger.debug("Calling db function fn_get_route_details with parameter(s): -{}", routeId);

		final String query = "SELECT * FROM fn_get_route_details(:p_route_id)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_route_id", routeId);

		try {
			List<UserRouteDetailListResp> userRouteDetailsList = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new UserRouteDetailListResp(

							rs.getLong("id"), rs.getInt("rank"), rs.getLong("approver_id"),
							rs.getString("approver_emp_id"), rs.getString("approver_name"), rs.getString("description"),
							rs.getString("alternate_approver_name")));

			logger.debug("Record fetched successfully.");

			return userRouteDetailsList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_route_details function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<ApprvRouteListResp> getApprvRouteList() throws SQLException {
		logger.debug("Calling db function fn_get_approver_route_list .");

		final String query = "SELECT * FROM fn_get_approver_route_list()";

		Map<String, Object> params = new HashMap<>();

		try {
			List<ApprvRouteListResp> apprvRouteList = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new ApprvRouteListResp(

							rs.getString("route_detail_ids"), rs.getString("approver"), rs.getString("approver_id")));

			logger.debug("Record fetched successfully.");

			return apprvRouteList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_approver_route_list function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<GetUserRouteResp> getUserRouteDetails(GetRouteInfoReq getRouteInfoReq) throws SQLException {
		logger.debug("Calling db function fn_get_user_route .");

		final String query = "SELECT * FROM fn_get_user_route(:p_u_id,:p_user_id,:p_user_name,:p_pagesize,:p_pagenumber)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_u_id", getRouteInfoReq.getuId());
		params.put("p_user_id", getRouteInfoReq.getUserId());
		params.put("p_user_name", getRouteInfoReq.getUserName());
		params.put("p_pagesize", getRouteInfoReq.getPageSize());
		params.put("p_pagenumber", getRouteInfoReq.getPageNumber());

		try {
			List<GetUserRouteResp> userRoutedetails = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new GetUserRouteResp(

							rs.getLong("u_id"), rs.getLong("sl_no"), rs.getString("user_id"), rs.getString("user_name"),
							rs.getString("total_routes")));

			logger.debug("Record fetched successfully.");

			return userRoutedetails;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database for fn_get_user_route function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> getUserRouteCount(String userId, String userName) throws SQLException {
		logger.debug("Calling db function fn_get_user_route_count with parameter(s): -{}", userId);

		final String query = "SELECT * FROM fn_get_user_route_count(:p_user_id,:p_user_name)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_user_id", userId);
		params.put("p_user_name", userName);

		try {
			List<Long> userRouteResp = jdbcTemplate.query(query, params, (rs, rowNum) -> Long.valueOf(

					rs.getLong("count")

			));

			logger.debug("Record updated successfully.");

			return userRouteResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_user_route_count function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateRoute(UpdateUserRouteReq updateUserRouteReq) throws SQLException {
		logger.debug("Calling db function fn_update_route with parameter(s): -{}", updateUserRouteReq);
		try {
			final String query = "SELECT * FROM fn_update_route(:p_indicator,:p_route_id,:p_route_name,:p_route_type,:p_routedetails_xml_string,:p_logged_in_user_id)";

			Map<String, Object> params = new HashMap<>();

			String routeListData = utility.stringToXmlFormat(updateUserRouteReq.getRouteList());
			routeListData = routeListData.replace("ArrayList", "RecordList").replace("item", "Record");

			params.put("p_indicator", updateUserRouteReq.getIndicator());
			params.put("p_route_id", updateUserRouteReq.getRouteId());
			params.put("p_route_name", updateUserRouteReq.getRouteName());
			params.put("p_route_type", updateUserRouteReq.getRouteType());
			params.put("p_routedetails_xml_string", routeListData);
			if (StringUtils.isEmpty(updateUserRouteReq.getLoggedInUserId())) {
				params.put("p_logged_in_user_id", 0);
			} else {
				params.put("p_logged_in_user_id",
						AES.decrypt(updateUserRouteReq.getLoggedInUserId(), Constant.SALT_AES));
			}

			List<Long> routApprvResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("tag_id")));

			logger.debug("Record updated successfully.");

			return routApprvResp;

		} catch (DataAccessException | JsonProcessingException e) {
			logger.error("Exception occured while interacting with database for fn_update_route function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}

	}

	public List<Long> updateUserRoute(UpdateUserRouteReq updateUserRouteReq) throws SQLException {
		logger.debug("Calling db function fn_update_user_route with parameter(s): -{}", updateUserRouteReq);
		try {
			final String query = "SELECT * FROM fn_update_user_route(:p_user_route_id,:p_user_id,:p_route_id,:p_indicator,:p_logged_in_user_id)";

			Map<String, Object> params = new HashMap<>();

			params.put("p_user_route_id", updateUserRouteReq.getUserRouteId());
			params.put("p_user_id", updateUserRouteReq.getUserId());
			params.put("p_route_id", updateUserRouteReq.getRouteId());
			params.put("p_indicator", updateUserRouteReq.getIndicator());
			if (StringUtils.isEmpty(updateUserRouteReq.getLoggedInUserId())) {
				params.put("p_logged_in_user_id", 0);
			} else {
				params.put("p_logged_in_user_id",
						AES.decrypt(updateUserRouteReq.getLoggedInUserId(), Constant.SALT_AES));
			}

			List<Long> routApprvResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("tag_id")

					));

			logger.debug("Record updated successfully.");

			return routApprvResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_update_user_route function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<AllRouteListResp> getAllRouteList(GetAllRouteReq getAllRouteReq) throws SQLException {
		logger.debug("Calling db function fn_get_all_route_list -{}.", getAllRouteReq);

		final String query = "SELECT * FROM fn_get_all_route_list(:p_route_name,:p_route_type,:p_initiator_id,:p_pagesize,:p_pagenumber)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_route_name", getAllRouteReq.getRouteName());
		params.put("p_route_type", getAllRouteReq.getRouteType());
		params.put("p_initiator_id", getAllRouteReq.getInitiatorId());
		params.put("p_pagesize", getAllRouteReq.getPageSize());
		params.put("p_pagenumber", getAllRouteReq.getPageNumber());

		try {
			List<AllRouteListResp> routeListDetails = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new AllRouteListResp(rs.getLong("sl_no"), rs.getLong("route_id"),
							rs.getString("route_name"), rs.getString("route_type"), rs.getLong("approver_count"),
							rs.getString("initiator_name"), rs.getBoolean("route_status")));

			logger.debug("Record fetched successfully.");

			return routeListDetails;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_all_route_list: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> getAllRouteListCount(GetAllRouteReq getAllRouteReq) throws SQLException {
		logger.debug("Calling db function fn_get_all_route_list_count -{}.", getAllRouteReq);

		final String query = "SELECT * FROM fn_get_all_route_list_count(:p_route_name,:p_route_type,:p_initiator_id)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_route_name", getAllRouteReq.getRouteName());
		params.put("p_route_type", getAllRouteReq.getRouteType());
		params.put("p_initiator_id", getAllRouteReq.getInitiatorId());

		try {
			List<Long> routeListDetailsCount = jdbcTemplate.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("count")));

			logger.debug("Record fetched successfully.");

			return routeListDetailsCount;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_all_route_list_count: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<RouteAprvResp> getRouteAprvDetailList(long routeId) throws SQLException {
		logger.debug("Calling db function fn_get_route_details with parameter(s): -{}", routeId);

		final String query = "SELECT * FROM fn_get_route_approver_details(:p_route_id)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_route_id", routeId);

		try {
			List<RouteAprvResp> routeAprvDetailList = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new RouteAprvResp(

							rs.getLong("id"), rs.getInt("rank"), rs.getLong("approver_id"),
							rs.getString("approver_emp_id"), rs.getString("approver_name"), rs.getString("description"),
							rs.getString("alternate_approver_name"), rs.getLong("route_id")));

			logger.debug("Record fetched successfully.");

			return routeAprvDetailList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_route_details function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

}
