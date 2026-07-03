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

import com.form.approval.routing.model.request.EmailPoolReq;
import com.form.approval.routing.model.request.GenerateCodeRequest;
import com.form.approval.routing.response.GenerateRegistrationResp;

@Repository
public class OpraRegistrationRepo {
	private final Logger logger = LogManager.getLogger(OpraRegistrationRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	public OpraRegistrationRepo(final NamedParameterJdbcTemplate jdbcTemplate,
			@Qualifier("dev-jcboetransportrequest-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateTransPortRequest) {
		this.jdbcTemplate = jdbcTemplate;

	}

	public List<GenerateRegistrationResp> generateRegistraionData(GenerateCodeRequest genCodeReq) throws SQLException {

		final String query = "SELECT * FROM fn_generate_registration_code(:p_id,:p_name, :p_email,:p_registration_code,:p_status,:p_indicator)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_id", genCodeReq.getId());
		params.put("p_name", genCodeReq.getName());
		params.put("p_email", genCodeReq.getEmail());
		params.put("p_registration_code", genCodeReq.getRegistrationCode());
		params.put("p_status", genCodeReq.getStatus());
		params.put("p_indicator", genCodeReq.getIndicator());
		try {
			List<GenerateRegistrationResp> empEmails = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new GenerateRegistrationResp(

							rs.getLong("inf_id")));

			logger.info("Record updated successfully.");

			return empEmails;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database: {}", e.getMessage());
			throw new SQLException(e);
		}
	}

	public List<Long> updateRegisteredOn(long id) throws SQLException {
		logger.debug("Calling db function fncUpdateMailSendOn with parameter(s): -{}", id);

		final String query = "SELECT * FROM fn_update_mail_send_on(:p_id)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_id", id);

		try {
			List<Long> empEmails = jdbcTemplate.query(query, params, (rs, rowNum) -> Long.valueOf(

					rs.getLong("id")));

			logger.debug("Record updated successfully.");

			return empEmails;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_update_mail_send_on function call: {}",
					e.getMessage());
			throw new SQLException(e);
		}
	}

	public List<Long> updateEmailPoolData(EmailPoolReq emailPoolReq) throws SQLException {
		logger.debug("Calling db function fn_update_email_pool_data with parameter(s): -{}", emailPoolReq);

		final String query = "SELECT * FROM fn_update_email_pool_status(:p_id,:p_status)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_id", emailPoolReq.getEmailPoolId());
		params.put("p_status", emailPoolReq.getIndicator());

		try {
			List<Long> emailPoolId = jdbcTemplate.query(query, params, (rs, rowNum) -> Long.valueOf(

					rs.getLong("v_tag_id")));

			logger.debug("Record updated successfully.");

			return emailPoolId;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_update_email_pool_status function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	/**
	 * public List<Long> getEmailSendingData(EmailPoolReq emailPoolReq) throws
	 * SQLException { logger. info("Calling db function fn_update_email_pool_data
	 * with parameter(s): -{}", emailPoolReq);
	 * 
	 * final String query = "SELECT * FROM
	 * fn_update_email_pool_form_routing(:p_indicator,:p_id,:p_form_no,:p_form_id,:p_form_routing_id,:p_mail_type,:p_mailed_to,:p_copied_to,:p_number_of_times_tried,:p_status)"
	 * ;
	 * 
	 * Map<String, Object> params = new HashMap<>(); params.put("p_indicator",
	 * emailPoolReq.getIndicator()); params.put("p_id",
	 * emailPoolReq.getEmailPoolId()); params.put("p_form_no",
	 * emailPoolReq.getFormNo()); params.put("p_form_id", emailPoolReq.getFormId());
	 * params.put("p_form_routing_id", emailPoolReq.getFormRoutingId());
	 * params.put("p_mail_type", emailPoolReq.getMailType());
	 * params.put("p_mailed_to", emailPoolReq.getNextApproverEmailId());
	 * params.put("p_copied_to", emailPoolReq.getCopiedTo());
	 * params.put("p_number_of_times_tried",
	 * Long.valueOf(emailPoolReq.getNumberOfTimesTried())); params.put("p_status",
	 * emailPoolReq.getStatus());
	 * 
	 * try { List<Long> empEmails = jdbcTemplate.query(query, params, (rs, rowNum)
	 * -> Long.valueOf(
	 * 
	 * rs.getLong("id")));
	 * 
	 * logger.info("Record updated successfully.");
	 * 
	 * return empEmails;
	 * 
	 * } catch (DataAccessException e) { logger.error("Exception occured while
	 * interacting with database: {} {}", e.getMessage(), e); throw new
	 * SQLException(e); } }
	 */

	public List<EmailPoolReq> getEmailPoolData(long id) throws SQLException {

		logger.debug("Calling db function fn_get_email_pool_form_routing_by_id with parameter(s): -{}", id);

		final String query = "SELECT * FROM fn_get_email_pool_form_routing_by_id(:p_id)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_id", id);

		try {

			return jdbcTemplate.query(query, params, (rs, rowNum) -> new EmailPoolReq(

					"", "", rs.getLong("id"), rs.getLong("form_no"), rs.getLong("form_id"),
					rs.getLong("form_routing_id"), rs.getLong("transport_request_quote"), rs.getString("mail_type"),
					rs.getString("form_name"), rs.getString("contract_no"), rs.getString("form_title"),
					rs.getLong("initiated_by"), rs.getString("initiated_by_name"), rs.getString("initiated_on"),
					rs.getString("initiator_email_id"), rs.getLong("approver_id"), rs.getString("approver_name"),
					rs.getString("approved_on"), rs.getLong("next_approver_id"), rs.getString("next_approver_name"),
					rs.getString("next_approver_email_id"), rs.getString("copied_to"), rs.getString("mailed_on"),
					rs.getString("last_tried_on"), rs.getInt("number_of_times_tried"), rs.getString("status"), false,
					rs.getString("form_abbreviation"), rs.getString("form_type")));

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database for fn_get_email_pool_form_routing_by_id function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

}
