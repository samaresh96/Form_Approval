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
import com.form.approval.routing.model.request.UpdateGrantFormDetailsReq;
import com.form.approval.routing.response.GetGrantFormDetailsResp;
import com.form.approval.routing.response.GrantFormInfoResp;
import com.form.approval.routing.utilities.Utility;

@Repository
public class GrantFormRepo {

	private final Logger logger = LogManager.getLogger(GrantFormRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplateActionForm;

	private Utility utility;

	@Autowired
	public GrantFormRepo(final NamedParameterJdbcTemplate jdbcTemplate,
			@Qualifier("dev-jcboeactionform-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateActionForm,
			Utility utility) {
		this.jdbcTemplateActionForm = jdbcTemplateActionForm;
		this.utility = utility;

	}

	public List<GrantFormInfoResp> getGrantFormInfoList(long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_grant_form with parameter(s): -{}", formNo);

		final String query = "SELECT * FROM fn_get_grant_form(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", Long.valueOf(formNo));

		try {
			List<GrantFormInfoResp> grantInfoFormList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new GrantFormInfoResp(rs.getLong("form_no"), rs.getLong("form_id"),
							rs.getString("form_title"), rs.getString("rationale"), rs.getString("recommendation"),
							rs.getLong("route_id"), rs.getLong("organised_by"), rs.getInt("location_id"),
							rs.getString("resolution_type"), rs.getLong("initiated_by"),
							rs.getString("initiated_by_name"), rs.getString("intitiated_on"),
							rs.getLong("current_holder"), rs.getString("form_status"), rs.getString("fund_status"),
							rs.getString("resubmitted_status"), rs.getString("updated_on")));

			logger.debug("Record fetched successfully. Total records: {}", grantInfoFormList.size());

			return grantInfoFormList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_grant_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<GetGrantFormDetailsResp> getGrantFormDetails(long formNo) throws SQLException {

		logger.debug("Calling db function fn_get_grant_form_detail with parameter(s): -{}", formNo);

		final String query = "SELECT * FROM fn_get_grant_form_detail(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", Long.valueOf(formNo));
		try {
			List<GetGrantFormDetailsResp> grantDetailsList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new GetGrantFormDetailsResp(rs.getLong("id"), rs.getInt("fiscal_year"),
							rs.getString("grant_description"), rs.getString("contact_period"),
							rs.getBigDecimal("grant_amount"), rs.getString("receiving_dept"),
							rs.getString("account_no")));

			logger.debug("Grant form details fetched successfully. Total records: {}", grantDetailsList.size());

			return grantDetailsList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_grant_form_detail", e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateGrantForm(UpdateGrantFormDetailsReq req) throws SQLException, JsonProcessingException {

		String grantDetailXml = utility.stringToXmlFormat(req.getGrantDetailList());
		grantDetailXml = grantDetailXml.replace("ArrayList", "GrantDetails").replace("item", "GrantDetail");

		final String sql = "SELECT tag_id FROM fn_update_grant_form(" + ":p_indicator, " + ":p_form_no, "
				+ ":p_form_id, " + ":p_form_title, " + ":p_rationale, " + ":p_recommendation, " + ":p_route_id, "
				+ ":p_organised_by, " + ":p_location_id, " + ":p_resolution_type, " + ":p_initiated_by, "
				+ ":p_form_status, " + ":p_grant_detail_xml_string" + ")";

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
		params.put("p_grant_detail_xml_string", grantDetailXml);

		try {
			return jdbcTemplateActionForm.query(sql, params, (rs, rowNum) -> Long.valueOf(rs.getLong("tag_id")));
		} catch (DataAccessException e) {
			logger.error("Error while calling fn_update_grant_form {}", e.getMessage());
			throw new SQLException("Error calling fn_update_grant_form {}", e.getMessage());
		}
	}
}
