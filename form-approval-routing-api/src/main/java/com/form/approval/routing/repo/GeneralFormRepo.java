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

import com.form.approval.routing.model.request.UpdateGeneralFormDetailsReq;
import com.form.approval.routing.response.GeneralInfoForm;

@Repository
public class GeneralFormRepo {
	private final Logger logger = LogManager.getLogger(GeneralFormRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplateActionForm;

	@Autowired
	public GeneralFormRepo(final NamedParameterJdbcTemplate jdbcTemplate,
			@Qualifier("dev-jcboeactionform-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateActionForm) {
		this.jdbcTemplateActionForm = jdbcTemplateActionForm;
	}

	public List<GeneralInfoForm> generalInfoFormList(long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_general_form with parameter(s): -{}", formNo);

		final String query = "SELECT * FROM fn_get_general_form(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", Long.valueOf(formNo));

		try {
			List<GeneralInfoForm> generalInfoFormList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new GeneralInfoForm(rs.getLong("form_no"), rs.getLong("form_id"),
							rs.getString("form_title"), rs.getString("rationale"), rs.getString("recommendation"),
							rs.getLong("route_id"), rs.getLong("organised_by"), rs.getInt("location_id"),
							rs.getString("resolution_type"), rs.getString("account_no"), rs.getLong("initiated_by"),
							rs.getString("initiated_by_name"), rs.getString("intitiated_on"),
							rs.getLong("current_holder"), rs.getString("form_status"), rs.getString("fund_status"),
							rs.getString("resubmitted_status"), rs.getString("updated_on")));

			logger.debug("Record fetched successfully. Total records: {}", generalInfoFormList.size());

			return generalInfoFormList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_general_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateGeneralFormDetails(UpdateGeneralFormDetailsReq updateReq) throws SQLException {

		logger.debug("Calling db function fn_update_general_form with parameter(s): -{}", updateReq);

		final String query = "SELECT fn_update_general_form(" + ":p_indicator," + ":p_form_no," + ":p_form_id,"
				+ ":p_form_title," + ":p_rationale," + ":p_recommendation," + ":p_route_id," + ":p_organised_by,"
				+ ":p_location_id," + ":p_resolution_type," + ":p_account_no," + ":p_initiated_by," + ":p_form_status"
				+ ") AS tag_id";

		Map<String, Object> params = new HashMap<>();

		params.put("p_indicator", updateReq.getIndicator());
		params.put("p_form_no", updateReq.getFormNo());
		params.put("p_form_id", updateReq.getFormId());
		params.put("p_form_title", updateReq.getFormTitle());
		params.put("p_rationale", updateReq.getRationale());
		params.put("p_recommendation", updateReq.getRecommendation());
		params.put("p_route_id", updateReq.getRouteId());
		params.put("p_organised_by", updateReq.getOrganisedBy());
		params.put("p_location_id", updateReq.getLocationId());
		params.put("p_resolution_type", updateReq.getResolutionType());
		params.put("p_account_no", updateReq.getAccountNo());
		params.put("p_initiated_by", updateReq.getInitiatedBy());
		params.put("p_form_status", updateReq.getFormStatus());

		try {

			List<Long> tagIdList = jdbcTemplateActionForm.query(query, params, (rs, rowNum) -> rs.getLong("tag_id"));

			logger.debug("General form updated successfully. Tag Id: {}", tagIdList);

			return tagIdList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_update_general_form", e);
			throw new SQLException(e);
		}
	}
}
