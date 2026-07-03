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

import com.form.approval.routing.model.request.UpdateUserFormDetailsReq;
import com.form.approval.routing.response.AssignInfoForm;
import com.form.approval.routing.response.FormVsUserResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;

@Repository
public class UserFormRepo {
	private final Logger logger = LogManager.getLogger(UserFormRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	public UserFormRepo(final NamedParameterJdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;

	}

	public List<UserFormInfoResp> getFormInfoList(String formType) throws SQLException {
		logger.debug("Calling db function fn_get_form_info_list with parameter(s): -{}", formType);

		final String query = "SELECT * FROM fn_get_form_info_list(:p_form_type)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_form_type", formType);

		try {
			List<UserFormInfoResp> userFormInfoList = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new UserFormInfoResp(rs.getLong("forminfo_id"), rs.getString("form_name"),
							rs.getString("form_abbreviation"), rs.getString("form_short_description"),
							rs.getString("form_type")

					));

			logger.debug("Record found successfully from form_info table.");

			return userFormInfoList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_form_info_list function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<AssignInfoForm> assignInfoFormList(long id, String userId, String userName, int pageSize, int pageNo)
			throws SQLException {
		logger.debug("Calling db function fn_get_assign_form with parameter(s): -{}", userId);

		final String query = "SELECT * FROM fn_get_assign_form(:p_u_id,:p_user_id,:p_user_name,:p_pagesize,:p_pagenumber)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_u_id", id);
		params.put("p_user_id", userId);
		params.put("p_user_name", userName);
		params.put("p_pagesize", pageSize);
		params.put("p_pagenumber", pageNo);

		try {

			List<AssignInfoForm> assignFormList = jdbcTemplate.query(query, params, (rs, rowNum) ->

			new AssignInfoForm(rs.getLong("u_id"), rs.getString("user_id"), rs.getString("user_name"),
					rs.getString("form_type"), rs.getString("e_form_type")));

			logger.info("Record found successfully from fn_get_assign_form function call.");

			return assignFormList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_assign_form function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> assignInfoFormListCount(String userid, String userName) throws SQLException {
		logger.debug("Calling db function fn_get_assign_form_count with parameter(s): -{}", userid);

		final String query = "SELECT * FROM fn_get_assign_form_count(:p_user_id,:p_user_name)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_user_id", userid);
		params.put("p_user_name", userName);

		try {

			List<Long> countList = jdbcTemplate.query(query, params, (rs, rowNum) ->

			Long.valueOf(rs.getLong("count")));

			logger.info("Record found successfully from fn_get_assign_form_count function call.");

			return countList;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database for fn_get_assign_form_count: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateuserFormDetails(UpdateUserFormDetailsReq updateReq) throws SQLException {
		logger.debug("Calling db function fn_update_assigned_form with parameter(s): -{}", updateReq);

		final String query = "SELECT * FROM fn_update_assigned_form(:p_indicator,:p_user_id,:p_form_type,:p_logged_in_user_id)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_indicator", updateReq.getIndicator());

		params.put("p_user_id", updateReq.getUserId());

		params.put("p_form_type", updateReq.getFormType());

		if (StringUtils.isEmpty(updateReq.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(updateReq.getLoggedInUserId(), Constant.SALT_AES));
		}

		try {

			List<Long> countList = jdbcTemplate.query(query, params, (rs, rowNum) ->

			Long.valueOf(rs.getLong("tag_id")));

			logger.info("Record updated successfully for fn_update_assigned_form function call.");

			return countList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_update_assigned_form function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<FormVsUserResp> getFormVsUserList(String formType) throws SQLException {
		logger.debug("Calling db function fn_get_form_vs_user_list with parameter(s): -{}", formType);

		final String query = "SELECT * FROM fn_get_form_vs_user_list(:p_form_type)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_form_type", formType);

		try {
			List<FormVsUserResp> userFormInfoList = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new FormVsUserResp(rs.getLong("id"), rs.getString("user_id"),
							rs.getLong("employee_id"), rs.getString("name"), rs.getString("email_id"),
							rs.getInt("location_id"), rs.getString("user_type"), rs.getBoolean("is_active"),
							rs.getString("form_type")));

			logger.debug("Record found successfully from uservsform table.");

			return userFormInfoList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_form_vs_user_list function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

}
