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

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.model.request.UpdateExtraCompFormDetailsReq;
import com.form.approval.routing.response.ExtraCompInfoResp;
import com.form.approval.routing.response.GetExtraCompFormDetailsResp;
import com.form.approval.routing.utilities.Utility;

@Repository
public class ExtraCompFormRepo {

	private final Logger logger = LogManager.getLogger(ExtraCompFormRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplateActionForm;

	private Utility utility;

	@Autowired
	public ExtraCompFormRepo(final NamedParameterJdbcTemplate jdbcTemplate,
			@Qualifier("dev-jcboeactionform-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateActionForm,
			Utility utility) {
		this.jdbcTemplateActionForm = jdbcTemplateActionForm;
		this.utility = utility;

	}

	public List<ExtraCompInfoResp> getExtraCompFormInfoList(long formNo) throws SQLException {
		logger.debug("Calling DB function fn_get_extracomp_form with parameter: {}", formNo);

		final String query = "SELECT * FROM fn_get_extracomp_form(:p_form_no)";
		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);

		try {
			List<ExtraCompInfoResp> extraCompInfoFormList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new ExtraCompInfoResp(rs.getLong("form_no"), rs.getLong("form_id"),
							rs.getString("form_title"), rs.getString("rationale"), rs.getString("recommendation"),
							rs.getLong("route_id"), rs.getLong("organised_by"), rs.getInt("location_id"),
							rs.getString("resolution_type"), rs.getLong("initiated_by"),
							rs.getString("initiated_by_name"), rs.getString("intitiated_on"),
							rs.getLong("current_holder"), rs.getString("form_status"), rs.getString("fund_status"),
							rs.getString("resubmitted_status"), rs.getString("updated_on")));

			logger.debug("Record fetched successfully. Total records: {}", extraCompInfoFormList.size());
			return extraCompInfoFormList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_extracomp_form", e);
			throw new SQLException(e);
		}
	}

	public List<GetExtraCompFormDetailsResp> getExtraCompFormDetails(long formNo) throws SQLException {
		logger.debug("Calling DB function fn_get_extracomp_form_detail with parameter: {}", formNo);

		final String query = "SELECT * FROM fn_get_extracomp_form_detail(:p_form_no)";
		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);

		try {
			List<GetExtraCompFormDetailsResp> extracompDetailsList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new GetExtraCompFormDetailsResp(rs.getLong("id"), rs.getString("comp_type"),
							rs.getString("emp_id"), rs.getString("last_name"), rs.getString("first_name"),
							rs.getString("extracomp_position"), rs.getInt("location_ID"), rs.getString("eff_start_dt"),
							rs.getString("eff_end_dt"), rs.getBigDecimal("ex_hour"), rs.getBigDecimal("hourly_comp"),
							rs.getBigDecimal("total_comp"), rs.getString("funding_source"),
							rs.getString("program_name")));

			logger.debug("ExtraComp form details fetched successfully. Total records: {}", extracompDetailsList.size());
			return extracompDetailsList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_extracomp_form_detail", e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateExtraCompDetailsForm(UpdateExtraCompFormDetailsReq req)
			throws SQLException, JsonProcessingException {

		String extraCompDetailXml = utility.stringToXmlFormat(req.getExtracompDetailList());

		extraCompDetailXml = extraCompDetailXml.replace("ArrayList", "ExtracompDetails").replace("item",
				"ExtracompDetail");

		final String sql = "SELECT tag_id FROM fn_update_extracomp_form(" + ":p_indicator, " + ":p_form_no, "
				+ ":p_form_id, " + ":p_form_title, " + ":p_rationale, " + ":p_recommendation, " + ":p_route_id, "
				+ ":p_organised_by, " + ":p_location_id, " + ":p_resolution_type, " + ":p_initiated_by, "
				+ ":p_form_status, " + ":p_extracomp_detail_xml_string" + ")";

		Map<String, Object> params = new HashMap<>();
		params.put("p_indicator", req.getIndicator());
		params.put("p_form_no", req.getFormNo());
		params.put("p_form_id", req.getFormId());
		params.put("p_form_title", req.getFormTitle());
		params.put("p_rationale", req.getRationale());
		params.put("p_recommendation", req.getRecommendation());
		params.put("p_route_id", req.getRouteId());
		params.put("p_organised_by", req.getOrganisedBy());
		params.put("p_location_id", req.getLocationId());
		params.put("p_resolution_type", req.getResolutionType());
		params.put("p_initiated_by", req.getInitiatedBy());
		params.put("p_form_status", req.getFormStatus());
		params.put("p_extracomp_detail_xml_string", extraCompDetailXml);

		try {
			return jdbcTemplateActionForm.query(sql, params, (rs, rowNum) -> rs.getLong("tag_id"));
		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_update_extracomp_form", e);
			throw new SQLException("Error calling fn_update_extracomp_form", e);
		}
	}
}
