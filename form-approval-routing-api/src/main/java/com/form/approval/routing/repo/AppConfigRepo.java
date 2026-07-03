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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.form.approval.routing.response.IdsKeyValue;

/*
 * 
 * Date: 05-Jan-2023
 * Class: AppConfigRepo.java
 * Purpose: AppConfigRepo class use for fetch data from Config  table.
 *
 */
@Repository
public class AppConfigRepo {

	private NamedParameterJdbcTemplate jdbcTemplate;
	private final Logger logger = LogManager.getLogger(AppConfigRepo.class);
	private NamedParameterJdbcTemplate jdbcTemplateTransPortRequest;

	@Autowired
	public AppConfigRepo(NamedParameterJdbcTemplate jdbcTemplate,
			@Qualifier("dev-jcboetransportrequest-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateTransPortRequest) {
		this.jdbcTemplate = jdbcTemplate;
		this.jdbcTemplateTransPortRequest = jdbcTemplateTransPortRequest;
	}

	/*
	 * 
	 * 
	 * Date: 16-Dec-2022 Method: getScreenTextDetails Purpose: Repository method for
	 * fetching screen text records
	 *
	 */
	public List<IdsKeyValue> getScreenTextDetails(int screenId, int languageId) throws SQLException {
		final String query = "select * from fn_get_screen_text(:p_screenId,:p_languageId)";
		try {
			Map<String, Object> params = new HashMap<>();
			params.put("p_screenId", screenId);
			params.put("p_languageId", languageId);

			return jdbcTemplate.query(query, params,
					(rs, rowNum) -> new IdsKeyValue(rs.getString("ScreenTextKey"), rs.getString("ScreenKeyValue")));
		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_screen_text: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<IdsKeyValue> getTransportScreenTextDetails(int screenId, int languageId) throws SQLException {
		final String query = "select * from fn_get_screen_text(:p_screenId,:p_languageId)";
		try {
			Map<String, Object> params = new HashMap<>();
			params.put("p_screenId", screenId);
			params.put("p_languageId", languageId);

			return jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new IdsKeyValue(rs.getString("ScreenTextKey"), rs.getString("ScreenKeyValue")));
		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_screen_text: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

}
