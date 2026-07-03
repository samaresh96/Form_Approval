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

import com.form.approval.routing.model.request.ForgetPswReq;
import com.form.approval.routing.model.request.LogInReq;
import com.form.approval.routing.model.request.RegsiterUserReq;
import com.form.approval.routing.response.JCBOEApplicationDTO;
import com.form.approval.routing.response.LoginResp;
import com.form.approval.routing.response.MenuResp;
import com.form.approval.routing.response.UserInfoUpdatePasswordResp;
import com.form.approval.routing.response.VerifyUserEmailResp;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;

@Repository
public class LoginRepo {

	private final Logger logger = LogManager.getLogger(LoginRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	public LoginRepo(final NamedParameterJdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;

	}

	public List<LoginResp> checkLoginData(LogInReq loginData) throws SQLException {
		logger.debug("Calling db function fn_user_info_login with parameter(s): -{}", loginData);

		final String query = "SELECT * FROM fn_user_info_login(:p_userid,:p_password,:p_impersonate_userid)";

		Map<String, Object> params = new HashMap<>();
		if (StringUtils.isEmpty(loginData.getUserId())) {
			params.put("p_userid", loginData.getUserId());
		} else {
			params.put("p_userid", AES.decryptToString(loginData.getUserId(), Constant.SALT_AES));
		}
		if (StringUtils.isEmpty(loginData.getPassword())) {
			params.put("p_password", loginData.getPassword());
		} else {
			params.put("p_password", AES.decryptToString(loginData.getPassword(), Constant.SALT_AES));
		}

		if (StringUtils.isEmpty(loginData.getImpersonateUserId())) {
			params.put("p_impersonate_userid", loginData.getImpersonateUserId());
		} else {
			params.put("p_impersonate_userid",
					AES.decryptToString(loginData.getImpersonateUserId(), Constant.SALT_AES));
		}

		try {
			List<LoginResp> empEmails = jdbcTemplate.query(query, params, (rs, rowNum) -> new LoginResp(

					rs.getBoolean("is_valid"),

					rs.getInt("result_code"),

					rs.getInt("logged_in_user_id"),

					rs.getString("logged_in_user_name"),

					rs.getString("logged_in_user_type"),

					rs.getString("logged_in_user_user_id"),

					rs.getString("logged_in_user_type_name"),

					rs.getString("logged_in_user_email"),

					(StringUtils.isEmpty(rs.getString("logged_in_user_password"))
							? StringUtils.defaultString(rs.getString("logged_in_user_password"))
							: AES.encrypt(rs.getString("logged_in_user_password"), Constant.SALT_AES)),

					rs.getString("alternate_approver_ids"), rs.getString("effective_start_date"),
					rs.getString("effective_end_date")));

			logger.debug("Record updated successfully.");

			return empEmails;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_user_info_login: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<MenuResp> menuListByUserType(String userType, int loggedInUserId, String loginType)
			throws SQLException {
		logger.debug("Calling db function fn_get_menu_list_by_user_type with parameter(s): -{}, {}", userType,
				loggedInUserId);

		final String query = "SELECT * FROM fn_get_menu_list_by_user_type(:p_user_type,:p_logged_in_user_id,:p_login_type)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_user_type", userType);
		params.put("p_logged_in_user_id", loggedInUserId);
		params.put("p_login_type", loginType);

		try {
			List<MenuResp> empEmails = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new MenuResp(rs.getString("menu_short_name"), rs.getString("navigation_path"),
							rs.getString("menu_name"), rs.getBoolean("is_privilege"),
							rs.getBoolean("is_routed_action_form"), rs.getBoolean("is_generate_report"),
							rs.getBoolean("is_budget_transfer"), rs.getBoolean("is_received_email"), rs.getLong("id"),
							rs.getString("type"), rs.getString("url_path")

					));

			logger.debug("Record updated successfully.");

			return empEmails;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_menu_list_by_user_type: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<LoginResp> checkEmployeeLoginData(LogInReq loginData) throws SQLException {

		logger.debug("Calling db function fn_employee_login with parameter(s): -{}", loginData);

		final String query = "SELECT * FROM fn_employee_login(:p_user_id,:p_user_password)";

		Map<String, Object> params = new HashMap<>();
		if (StringUtils.isEmpty(loginData.getUserId())) {
			params.put("p_user_id", loginData.getUserId());
		} else {
			params.put("p_user_id", AES.decrypt(loginData.getUserId(), Constant.SALT_AES));
		}
		params.put("p_user_password", loginData.getPassword());

		try {
			List<LoginResp> empEmails = jdbcTemplate.query(query, params, (rs, rowNum) -> new LoginResp(

					rs.getBoolean("is_valid"),

					rs.getInt("result_code"),

					rs.getInt("logged_in_user_id"),

					rs.getString("logged_in_user_name"),

					rs.getString("logged_in_user_type"),

					rs.getString("logged_in_user_user_id"),

					rs.getString("logged_in_user_type_name"),

					rs.getString("logged_in_user_email"),

					rs.getString("logged_in_user_password"),

					rs.getString("alternate_approver_ids"),

					rs.getString("effective_start_date"),

					rs.getString("effective_end_date")

			)

			);

			logger.debug("Record fetched successfully.");

			return empEmails;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_user_info_login: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	/*
	 * 
	 * Date: 01-July-2023 Method: generateOneTimeCode Purpose: to generate OTP
	 *
	 */
	public int registerUser(RegsiterUserReq reqRegister, String otp) throws SQLException {
		int returnVal = 0;

		final String query = "SELECT * FROM \"fnc_update_register_user\"(:p_employee_id,:p_FirstName,:p_ApplicationID,:p_OneTimeCode,:p_email,:p_password,:p_is_register,:p_indicator)";

		Map<String, Object> params = new HashMap<>();

		if (StringUtils.isNotEmpty(reqRegister.getUserId())) {
			params.put("p_employee_id", AES.decryptToString(reqRegister.getUserId(), Constant.SALT_AES));
		} else {
			params.put("p_employee_id", "");
		}
		params.put("p_FirstName", reqRegister.getFirstName());
		params.put("p_ApplicationID", reqRegister.getApplicationId());
		params.put("p_OneTimeCode", otp);
		params.put("p_email", reqRegister.getEmail());
		params.put("p_password", reqRegister.getPassword());
		params.put("p_is_register", reqRegister.isReRegistered());
		params.put("p_indicator", reqRegister.getIndicator());

		try {
			returnVal = this.jdbcTemplate.queryForObject(query, params, Integer.class);
			return returnVal;

		} catch (DataAccessException | IllegalArgumentException e) {
			logger.error("Exception occurred while interacting with database: {}", e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<JCBOEApplicationDTO> getApplicationByAbbr(String applicationAbbr) throws SQLException {
		logger.debug("Calling db function fn_get_application_by_abbr with parameter(s): -{}", applicationAbbr);

		final String query = "SELECT * FROM fn_get_application_by_abbr(:p_applicationAbbr)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_applicationAbbr", applicationAbbr);

		try {
			List<JCBOEApplicationDTO> applicationList = jdbcTemplate.query(query, params, // NOSONAR
					(rs, rowNum) -> new JCBOEApplicationDTO(

							rs.getInt("applicationid"),

							rs.getString("applicationname"),

							rs.getString("applicationurl"),

							rs.getString("applicationabbreviation"),

							rs.getString("applicationlocalurl")

					));

			return applicationList;
		} catch (DataAccessException e) {
			logger.error("Exception occured while calling database function fn_get_application_by_abbr: {}",
					e.getMessage());
			throw new SQLException(e);
		}
	}

	public List<VerifyUserEmailResp> verifyUserEmail(ForgetPswReq forgetPswReq) throws SQLException {
		logger.debug("Calling db function fn_forget_password_user with parameter(s): -{}", forgetPswReq);

		final String query = "SELECT * FROM fn_forget_password(:p_email_id,:p_login_type,:p_employee_id)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_email_id", forgetPswReq.getEmailId());
		params.put("p_login_type", forgetPswReq.getLoginType());
		if (StringUtils.isNotEmpty(forgetPswReq.getEmployeeId())) {
			params.put("p_employee_id", AES.decryptToString(forgetPswReq.getEmployeeId(), Constant.SALT_AES));
		} else {
			params.put("p_employee_id", "");
		}

		try {
			List<VerifyUserEmailResp> importStdResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new VerifyUserEmailResp(rs.getBoolean("status"), rs.getString("employeeId"),
							rs.getString("firstName"), rs.getString("emailID")));

			logger.debug("Record updated successfully.");

			return importStdResp;

		} catch (DataAccessException e) {
			logger.error("Exception occured while calling database function fn_forget_password_user: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UserInfoUpdatePasswordResp> getUpdatePasswordUserData(ForgetPswReq forgetPswReq) throws SQLException {
		logger.debug("Calling db function fn_update_password with parameter(s): -{}", forgetPswReq);

		final String query = "SELECT * FROM fn_update_password(:p_employee_id,:p_password,:p_login_type)";

		Map<String, Object> params = new HashMap<>();

		if (StringUtils.isEmpty(forgetPswReq.getEmployeeId())) {
			params.put("p_employee_id", 0);
		} else {
			params.put("p_employee_id", AES.decryptToString(forgetPswReq.getEmployeeId(), Constant.SALT_AES));
		}
		if (StringUtils.equalsIgnoreCase(forgetPswReq.getLoginType(), "U")) {
			if (StringUtils.isEmpty(forgetPswReq.getPassword())) {
				params.put("p_password", "");
			} else {
				params.put("p_password", AES.decryptToString(forgetPswReq.getPassword(), Constant.SALT_AES));
			}
		} else {
			params.put("p_password", forgetPswReq.getPassword());
		}
		params.put("p_login_type", forgetPswReq.getLoginType());

		try {
			List<UserInfoUpdatePasswordResp> importUserResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new UserInfoUpdatePasswordResp(rs.getLong("tag_id"),
							rs.getString("v_db_email_verified_on")));

			logger.debug("Record updated successfully.");

			return importUserResp;

		} catch (DataAccessException e) {
			logger.error("Exception occured while calling database function fn_update_user_password: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

}
