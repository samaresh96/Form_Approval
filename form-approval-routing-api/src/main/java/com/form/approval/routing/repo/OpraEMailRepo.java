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

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.form.approval.routing.response.UserDetailsResp;


@Repository
public class OpraEMailRepo {

	private final Logger logger = LogManager.getLogger(OpraEMailRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplate;

	public OpraEMailRepo(NamedParameterJdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public List<UserDetailsResp> getRegisterEmailDetails(long requesterId) throws SQLException {
		logger.debug("Calling db function fncRegisterNameCode with parameter(s): requesterId -{}", requesterId);
		final String query = "SELECT * FROM fn_register_name_code(:p_id)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_id", requesterId);
		try {
			List<UserDetailsResp> empEmails = jdbcTemplate.query(query, params, (rs, rowNum) -> new UserDetailsResp(

					rs.getString("name"),

					rs.getString("registration_code"),

					rs.getString("date"),

					rs.getString("regtime"),

					rs.getString("email"),

					rs.getString("phone"),

					rs.getString("address"),

					"",

					"",

					"",

					"",

					"",

					"",

					rs.getString("request"),

					rs.getString("months"),

					rs.getString("year")

					, rs.getBoolean("is_convicted")

					, rs.getBoolean("is_for_com_purpose")

					, rs.getBoolean("is_for_legal_proceeding"), rs.getString("initials"))

			);

			logger.debug("Response received from the database.");

			return empEmails;
		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database for all fn_register_name_code function call: {} {}", e.getMessage(), e);
			throw new SQLException(e);
		}
	}
}
