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

import com.form.approval.routing.response.FormApprovalConfig;

@Repository
public class ConfigRepo {
	private final Logger logger = LogManager.getLogger(ConfigRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplate;
	private NamedParameterJdbcTemplate jdbcTemplateTransPortRequest;

	@Autowired
	public ConfigRepo(NamedParameterJdbcTemplate jdbcTemplate,
			@Qualifier("dev-jcboetransportrequest-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateTransPortRequest) {
		this.jdbcTemplate = jdbcTemplate;
		this.jdbcTemplateTransPortRequest = jdbcTemplateTransPortRequest;
	}

	public List<FormApprovalConfig> getMgmtConfigValuesByKey(String configkeys) throws SQLException {
		logger.debug("Calling db function fn_get_config_values with parameter(s): configkeys {} ", configkeys);
		final String query = "SELECT * FROM fn_get_config_values(:p_config_key)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_config_key", configkeys);

		try {
			List<FormApprovalConfig> configList = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new FormApprovalConfig(rs.getInt("configuration_id"),

							StringUtils.defaultString(rs.getString("configuration_key")),

							StringUtils.defaultString(rs.getString("configuration_value")),

							rs.getBoolean("is_active"),

							""

					));

			logger.debug("Response received from the database.");

			return configList;
		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database: {}{}", e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<FormApprovalConfig> getTrnsptConfigValuesByKey(String configkeys) throws SQLException {
		logger.debug("Calling db function fn_get_config_values with parameter(s): configkeys {} ", configkeys);
		final String query = "SELECT * FROM fn_get_config_values(:p_config_key)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_config_key", configkeys);

		try {
			List<FormApprovalConfig> configList = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new FormApprovalConfig(rs.getInt("configuration_id"),

							StringUtils.defaultString(rs.getString("configuration_key")),

							StringUtils.defaultString(rs.getString("configuration_value")),

							rs.getBoolean("is_active"),

							""

					));

			logger.debug("Response received from the database.");

			return configList;
		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database: {}{}", e.getMessage(), e);
			throw new SQLException(e);
		}
	}
}
