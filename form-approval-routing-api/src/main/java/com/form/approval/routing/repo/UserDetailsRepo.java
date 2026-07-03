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
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.form.approval.routing.model.request.GetUserDetailsReq;
import com.form.approval.routing.response.EmployeeList;
import com.form.approval.routing.response.EmployeeResp;
import com.form.approval.routing.response.GetUserDetailsResp;
import com.form.approval.routing.response.Locations;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.UpdateUserReq;
import com.form.approval.routing.response.UserDetailsCountResp;
import com.form.approval.routing.response.UserInfoForEmail;
import com.form.approval.routing.response.UserList;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;

@Repository
public class UserDetailsRepo {
	private final Logger logger = LogManager.getLogger(UserDetailsRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplate;
	private NamedParameterJdbcTemplate jdbcTemplateActionForm;

	@Autowired
	public UserDetailsRepo(final NamedParameterJdbcTemplate jdbcTemplate,
			@Qualifier("dev-jcboeactionform-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateActionForm) {
		this.jdbcTemplate = jdbcTemplate;
		this.jdbcTemplateActionForm = jdbcTemplateActionForm;

	}

	public List<GetUserDetailsResp> getUserDetails(GetUserDetailsReq getUserDetails) throws SQLException {
		logger.debug("Calling db function fn_get_user_info with parameter(s): -{}", getUserDetails);

		final String query = "SELECT * FROM fn_get_user_info(:p_u_id,:p_user_id,:p_user_type,:p_user_name,:p_email_id,:p_location_id,:p_is_privilege,:p_is_routed_action_form,:p_is_generate_report,:p_is_budget_transfer,:p_is_received_email,:p_pagesize,:p_pagenumber)";
		Map<String, Object> params = new HashMap<>();

		params.put("p_u_id", getUserDetails.getId());
		params.put("p_user_id", getUserDetails.getUserId());
		params.put("p_user_type", StringUtils.defaultString(getUserDetails.getUserType(), ""));
		params.put("p_user_name", StringUtils.defaultString(getUserDetails.getUserName(), ""));
		params.put("p_email_id", StringUtils.defaultString(getUserDetails.getEmailId(), ""));
		params.put("p_location_id", getUserDetails.getLocationId());
		params.put("p_is_privilege", getUserDetails.isPrivilege());
		params.put("p_is_routed_action_form", getUserDetails.isRoutedActionForm());
		params.put("p_is_generate_report", getUserDetails.isGenerateReport());
		params.put("p_is_budget_transfer", getUserDetails.isBudgetTransfer());
		params.put("p_is_received_email", getUserDetails.isReciveEmail());
		params.put("p_pagesize", getUserDetails.getPageSize());
		params.put("p_pagenumber", getUserDetails.getPageNumber());
		try {
			List<GetUserDetailsResp> userDetailsResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new GetUserDetailsResp(

							rs.getLong("id"), rs.getString("user_id"), "", rs.getLong("employee_id"),
							rs.getString("name"), rs.getString("email_id"), rs.getInt("location_id"),
							rs.getString("user_type"), rs.getLong("alternate_approver_id"), rs.getString("description"),
							rs.getBoolean("is_privilege"), rs.getBoolean("is_routed_action_form"),
							rs.getBoolean("is_generate_report"), rs.getBoolean("is_budget_transfer"),
							rs.getBoolean("is_received_email"), rs.getBoolean("is_active"), ""));

			logger.debug("Record fetched successfully.");

			return userDetailsResp;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database for fn_get_user_info function call:{} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UserDetailsCountResp> getUserDetailsCount(GetUserDetailsReq getUserDetails) throws SQLException {
		logger.debug("Calling db function fn_get_user_info_count with parameter(s): -{}", getUserDetails);

		final String query = "SELECT * FROM fn_get_user_info_count(:p_user_id,:p_user_type,:p_user_name,:p_email_id,:p_location_id,:p_is_privilege,:p_is_routed_action_form,:p_is_generate_report,:p_is_budget_transfer,:p_is_received_email)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_user_id", getUserDetails.getUserId());
		params.put("p_user_type", StringUtils.defaultString(getUserDetails.getUserType(), ""));
		params.put("p_user_name", StringUtils.defaultString(getUserDetails.getUserName(), ""));
		params.put("p_email_id", StringUtils.defaultString(getUserDetails.getEmailId(), ""));
		params.put("p_location_id", getUserDetails.getLocationId());
		params.put("p_is_privilege", getUserDetails.isPrivilege());
		params.put("p_is_routed_action_form", getUserDetails.isRoutedActionForm());
		params.put("p_is_generate_report", getUserDetails.isGenerateReport());
		params.put("p_is_budget_transfer", getUserDetails.isBudgetTransfer());
		params.put("p_is_received_email", getUserDetails.isReciveEmail());

		try {
			List<UserDetailsCountResp> userDetailsResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new UserDetailsCountResp(

							rs.getLong("count"), rs.getLong("active_user_count")

					));

			logger.debug("Record fetched successfully.");

			return userDetailsResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_user_info_count function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateUserDetails(UpdateUserReq updateUserReq) throws SQLException {
		logger.debug("Calling db function fn_update_user_info with parameter(s): -{}", updateUserReq);

		final String query = "SELECT * FROM fn_update_user_info(:p_indicator,:p_id, :p_user_id,:p_password,:p_employee_id,:p_first_name,:p_last_name,:p_email_id,:p_location_id,:p_user_type,:p_alternate_approver_id,:p_description,:p_is_privilege,:p_is_routed_action_form,:p_is_generate_report,:p_is_budget_transfer,:p_is_received_email,:p_is_active,:p_logged_in_user_id)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_indicator", updateUserReq.getIndicator());
		params.put("p_id", updateUserReq.getId());
		params.put("p_user_id", updateUserReq.getUserId());
		if (StringUtils.isEmpty(updateUserReq.getPassword())) {
			params.put("p_password", updateUserReq.getPassword());
		} else {
			params.put("p_password", AES.decryptToString(updateUserReq.getPassword(), Constant.SALT_AES));
		}
		params.put("p_employee_id", updateUserReq.getEmployeeId());
		params.put("p_first_name", updateUserReq.getFirstName());
		params.put("p_last_name", updateUserReq.getLastName());
		params.put("p_email_id", updateUserReq.getEmailId());
		params.put("p_location_id", updateUserReq.getLocationId());
		params.put("p_user_type", updateUserReq.getUserType());
		params.put("p_alternate_approver_id", updateUserReq.getAlternateApproverId());
		params.put("p_description", updateUserReq.getDescription());
		params.put("p_is_privilege", updateUserReq.isPrivilege());
		params.put("p_is_routed_action_form", updateUserReq.isRoutedActionForm());
		params.put("p_is_generate_report", updateUserReq.isGenerateReport());
		params.put("p_is_budget_transfer", updateUserReq.isBudgetTransfer());
		params.put("p_is_received_email", updateUserReq.isReceivedEmail());
		params.put("p_is_active", updateUserReq.isActive());
		if (StringUtils.isEmpty(updateUserReq.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(updateUserReq.getLoggedInUserId(), Constant.SALT_AES));
		}

		try {
			List<Long> userDetailsResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("tag_id")

					));

			logger.debug("Record updated successfully.");

			return userDetailsResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_update_user_info function call: {} {}",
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

			logger.debug("Record fetched successfully.");

			return userDetailsResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_user_info_list fucntion call: {} {}",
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

	public List<Locations> getLocationList(String displayValue) throws SQLException {
		logger.debug("Calling db function fn_get_location_list with parameter(s):");

		final String query = "SELECT * FROM fn_get_location_list(:p_display_column)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_display_column", displayValue);
		try {

			List<Locations> userDetailsResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new Locations(rs.getLong("location_id"), rs.getString("location_code"),
							rs.getString("location_name")));

			logger.debug("Record fetched successfully.");

			return userDetailsResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_location_list function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<EmployeeResp> getEmployeeList(String search) throws SQLException {
		logger.debug("Calling db function fn_get_employee_list with parameter(s): {}", search);

		final String query = "SELECT * FROM fn_get_employee_list(:p_search)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_search", search);

		try {

			List<EmployeeResp> employeeList = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new EmployeeResp(rs.getLong("employee_id"), rs.getString("employee_name")));

			logger.debug("Record fetched successfully.");

			return employeeList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_employee_list function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UserResponse> getBulkUserList(String userType, String approverIds) throws SQLException {
		logger.debug("Calling db function fn_get_bulk_user_list with parameter(s): -{}", userType);

		final String query = "SELECT * FROM fn_get_bulk_user_list(:p_user_type,:p_approver_ids)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_user_type", userType);
		params.put("p_approver_ids", approverIds);

		try {
			List<UserResponse> userDetailsResp = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new UserResponse(

							rs.getLong("id"), rs.getString("user_id"), rs.getString("user_name"),
							rs.getString("display_value"), rs.getString("user_type"), rs.getString("description")));

			logger.debug("Record fetched successfully.");

			return userDetailsResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_bulk_user_list function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<EmployeeList> getEmployeeInfo(long employeeId) throws SQLException {
		logger.debug("Calling db function fn_get_employee_info_by_id with parameter(s): -{}", employeeId);

		final String query = "SELECT * FROM fn_get_employee_info_by_id(:p_employee_id)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_employee_id", employeeId);

		try {
			List<EmployeeList> employeeDetailsResp = jdbcTemplate.query(query, params, (rs, rowNum) -> new EmployeeList(

					rs.getLong("employee_id"), rs.getString("firstname"), rs.getString("lastname"),
					rs.getString("position"), rs.getString("emailId"), rs.getBoolean("isRegistered"),
					rs.getBoolean("isForgetPass"), rs.getString("registeredemail")));

			logger.debug("Record fetched successfully.");

			return employeeDetailsResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_employee_info_by_id function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UserInfoForEmail> getUserInfoForEmail() throws SQLException {
		logger.debug("Calling db function fn_get_user_info_list_fn_email with no parameter(s): ");

		final String query = "SELECT * FROM fn_get_user_info_list_fn_email()";

		Map<String, Object> params = new HashMap<>();

		try {
			List<UserInfoForEmail> userDetailsResp = jdbcTemplate.query(query, params, (rs, rowNum) -> new

			UserInfoForEmail(rs.getLong("id"), rs.getString("user_id"), rs.getString("user_name"),
					rs.getString("email_id"))

			);

			logger.debug("Record Fetched successfully.");

			return userDetailsResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_user_info_list function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UserList> getUserInfobyId(String userId) throws SQLException {
		logger.debug("Calling db function fn_get_user_info_by_user_id with parameter(s): -{}", userId);

		final String query = "SELECT * FROM fn_get_user_info_by_user_id(:p_userId)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_userId", userId);

		try {
			List<UserList> userDetailsResp = jdbcTemplate.query(query, params, (rs, rowNum) -> new UserList(

					rs.getLong("id"), rs.getString("user_id"), rs.getLong("employee_id"), rs.getString("first_name"),
					rs.getString("last_name"), rs.getString("email_id"), rs.getBoolean("isForgetPass")));

			logger.debug("Record fetched successfully.");

			return userDetailsResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_user_info_by_user_id function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}
}
