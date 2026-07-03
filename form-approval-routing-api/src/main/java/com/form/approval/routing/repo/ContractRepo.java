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

import com.form.approval.routing.model.request.GetCancelContractReq;
import com.form.approval.routing.model.request.GetContractDetailsRequest;
import com.form.approval.routing.response.GetContractDetailsResp;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;

@Repository
public class ContractRepo {
	private final Logger logger = LogManager.getLogger(ContractRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplateTransPortRequest;

	@Autowired
	public ContractRepo(
			@Qualifier("dev-jcboetransportrequest-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateTransPortRequest) {
		this.jdbcTemplateTransPortRequest = jdbcTemplateTransPortRequest;
	}

	public List<GetContractDetailsResp> getContractDetails(GetContractDetailsRequest getContractDetailsRequest)
			throws SQLException {

		logger.debug("Calling db function fn_get_contract with parameter(s): -{}", getContractDetailsRequest);

		final String query = "SELECT * FROM fn_get_contract(:p_contract_no, :p_pagesize, :p_pagenumber,:p_quote_reference,:p_job,:p_confirm_no,:p_pickup_location_id,:p_destination,:p_driver_id,:p_return_start_date,:p_return_end_date)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_contract_no", getContractDetailsRequest.getContractNo());
		params.put("p_pagesize", getContractDetailsRequest.getPageSize());
		params.put("p_pagenumber", getContractDetailsRequest.getPageNumber());
		params.put("p_quote_reference", getContractDetailsRequest.getQuoteReference());
		params.put("p_job", getContractDetailsRequest.getJob());
		params.put("p_confirm_no", getContractDetailsRequest.getConfirmNo());
		params.put("p_pickup_location_id", getContractDetailsRequest.getPickupLocationId());
		params.put("p_destination", getContractDetailsRequest.getDestination());
		params.put("p_driver_id", getContractDetailsRequest.getDriverId());
		params.put("p_return_start_date", getContractDetailsRequest.getReturnStartDate());
		params.put("p_return_end_date", getContractDetailsRequest.getReturnEndDate());

		try {
			List<GetContractDetailsResp> contractDetailsResp = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new GetContractDetailsResp(rs.getLong("id"), rs.getString("contract_no"),
							rs.getString("quote_reference"), rs.getString("job"), rs.getString("confirm_no"),
							rs.getString("pickup_location"), rs.getString("destination_location"),
							rs.getString("driver_details"), rs.getString("departure_time"), rs.getString("return_date"),
							rs.getString("return_time")));

			logger.debug("Contract details fetched successfully. Total records: {}", contractDetailsResp.size());

			return contractDetailsResp;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_contract: {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> getContractCount(GetContractDetailsRequest getContractDetailsRequest) throws SQLException {
		logger.debug("Calling db function fn_get_contract_count with parameter(s): -{}", getContractDetailsRequest);

		final String query = "SELECT * FROM fn_get_contract_count(:p_contract_no,:p_quote_reference,:p_job,:p_confirm_no,:p_pickup_location_id,:p_destination,:p_driver_id,:p_return_start_date,:p_return_end_date)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_contract_no", getContractDetailsRequest.getContractNo());
		params.put("p_quote_reference", getContractDetailsRequest.getQuoteReference());
		params.put("p_job", getContractDetailsRequest.getJob());
		params.put("p_confirm_no", getContractDetailsRequest.getConfirmNo());
		params.put("p_pickup_location_id", getContractDetailsRequest.getPickupLocationId());
		params.put("p_destination", getContractDetailsRequest.getDestination());
		params.put("p_driver_id", getContractDetailsRequest.getDriverId());
		params.put("p_return_start_date", getContractDetailsRequest.getReturnStartDate());
		params.put("p_return_end_date", getContractDetailsRequest.getReturnEndDate());

		try {
			List<Long> quoteCountResp = jdbcTemplateTransPortRequest.query(query, params, (rs, rowNum) -> Long.valueOf(

					rs.getLong("record_count")

			));

			logger.debug("Record updated successfully.");

			return quoteCountResp;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_contract_count: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> getCancelContractData(GetCancelContractReq getCancelContractReq) throws SQLException {
		logger.debug("Calling db function fn_cancel_contract with parameter(s): -{}", getCancelContractReq);

		final String query = "SELECT * FROM fn_cancel_contract(:p_form_no,:p_user_id)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", getCancelContractReq.getFormNo());
		if (StringUtils.isEmpty(getCancelContractReq.getLoggedInUserId())) {
			params.put("p_user_id", 0L);
		} else {
			params.put("p_user_id", AES.decrypt(getCancelContractReq.getLoggedInUserId(), Constant.SALT_AES));
		}

		try {
			List<Long> cancelContractResp = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> Long.valueOf(

							rs.getLong("tag_id")

					));

			logger.debug("Record updated successfully.");

			return cancelContractResp;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_cancel_contract: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

}
