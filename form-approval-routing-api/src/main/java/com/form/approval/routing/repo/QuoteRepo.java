/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.repo;

import java.sql.SQLException;
import java.util.ArrayList;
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

import com.form.approval.routing.model.request.GetQuoteDetailsRequest;
import com.form.approval.routing.model.request.UpdateQuoteDetailsRequest;
import com.form.approval.routing.response.DriverList;
import com.form.approval.routing.response.GetQuoteDetailsResp;
import com.form.approval.routing.response.GetQuoteInfoResp;

@Repository
public class QuoteRepo {

	private final Logger logger = LogManager.getLogger(QuoteRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplateTransPortRequest;

	@Autowired
	public QuoteRepo(
			@Qualifier("dev-jcboetransportrequest-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateTransPortRequest) {
		this.jdbcTemplateTransPortRequest = jdbcTemplateTransPortRequest;
	}

	public List<GetQuoteDetailsResp> getQuoteDetails(GetQuoteDetailsRequest getQuoteDetailsRequest)
			throws SQLException {

		logger.debug("Calling db function fn_get_quote with parameter(s) := {}.", getQuoteDetailsRequest);

		final String query = "SELECT * FROM fn_get_quote(:p_organization,:p_pagesize,:p_pagenumber,:p_start_date,:p_end_date,:p_callfrom,:p_pickup_location_id,:p_destination,:p_enteredby_id)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_organization", getQuoteDetailsRequest.getOrganizationId());
		params.put("p_pagesize", getQuoteDetailsRequest.getPageSize());
		params.put("p_pagenumber", getQuoteDetailsRequest.getPageNumber());
		params.put("p_start_date", getQuoteDetailsRequest.getStartDate());
		params.put("p_end_date", getQuoteDetailsRequest.getEndDate());
		params.put("p_callfrom", getQuoteDetailsRequest.getCallFrom());
		params.put("p_pickup_location_id", getQuoteDetailsRequest.getPickupLocationId());
		params.put("p_destination", getQuoteDetailsRequest.getDestination());
		params.put("p_enteredby_id", getQuoteDetailsRequest.getEnteredbyId());

		try {
			List<GetQuoteDetailsResp> quoteDetailsResp = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new GetQuoteDetailsResp(

							rs.getLong("id"), rs.getString("organization"), rs.getString("pickup_date"),
							rs.getString("pickup_time"), rs.getString("return_date"), rs.getString("return_time"),
							rs.getString("pickup_location"), rs.getString("destination_location"),
							rs.getString("entered_by")));

			logger.debug("Quote details fetched successfully. Total records: {}", quoteDetailsResp.size());

			return quoteDetailsResp;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database for fn_get_quote function call: {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> getQuoteCount(GetQuoteDetailsRequest getQuoteDetailsRequest) throws SQLException {
		logger.debug("Calling db function fn_get_quote_count with parameter(s): -{}", getQuoteDetailsRequest);

		final String query = "SELECT * FROM fn_get_quote_count(:p_organization,:p_start_date,:p_end_date,:p_callfrom,:p_pickup_location_id,:p_destination,:p_enteredby_id)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_organization", getQuoteDetailsRequest.getOrganizationId());
		params.put("p_start_date", getQuoteDetailsRequest.getStartDate());
		params.put("p_end_date", getQuoteDetailsRequest.getEndDate());
		params.put("p_callfrom", getQuoteDetailsRequest.getCallFrom());
		params.put("p_pickup_location_id", getQuoteDetailsRequest.getPickupLocationId());
		params.put("p_destination", getQuoteDetailsRequest.getDestination());
		params.put("p_enteredby_id", getQuoteDetailsRequest.getEnteredbyId());

		try {
			List<Long> quoteCountResp = jdbcTemplateTransPortRequest.query(query, params, (rs, rowNum) -> Long.valueOf(

					rs.getLong("record_count")

			));

			logger.debug("Record updated successfully.");

			return quoteCountResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_quote_count fucntion call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<GetQuoteInfoResp> getQuoteInfo(long formNo) throws SQLException {

		logger.debug("Calling db function fn_get_quote_info.");

		final String query = "SELECT * FROM fn_get_quote_info(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);

		try {
			List<GetQuoteInfoResp> getInfoResp = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new GetQuoteInfoResp(

							rs.getLong("quote_id"), rs.getLong("form_no"), rs.getLong("form_id"),
							rs.getLong("payment_id"), rs.getString("account_no"), rs.getInt("organisation_id"),
							rs.getString("organisation"), rs.getString("quote_no"), rs.getString("date_time"),
							rs.getString("contract_no"), rs.getString("job_id"), rs.getString("first_name"),
							rs.getString("last_name"), rs.getString("trip_type"), rs.getString("work_no"),
							rs.getString("work_email"), rs.getString("pickup_date"), rs.getString("pickup_time"),
							rs.getInt("pickup_location"), rs.getString("pickup_location_name"),
							rs.getString("pickup_address"), rs.getString("pickup_city"), rs.getString("pickup_state"),
							rs.getString("pickup_zip"), rs.getString("return_date"), rs.getString("return_time"),
							rs.getString("destination_location"), rs.getString("destination_address"),
							rs.getString("destination_city"), rs.getString("destination_state"), rs.getInt("qty"),
							rs.getString("bus_type"), rs.getDouble("hours"), rs.getDouble("cost"),
							rs.getDouble("total"), rs.getDouble("total_pay"), rs.getString("entered_by"),
							rs.getString("viewing"), rs.getInt("total_bus"), rs.getString("special_info"),
							rs.getString("driver_id"), rs.getString("confirm_no")));

			logger.debug("Record fetched successfully.");

			return getInfoResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database for fn_get_quote_info function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<DriverList> getDriverList(long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_driver_list .");

		final String query = "SELECT * FROM fn_get_driver_list(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);

		try {
			List<DriverList> driverList = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new DriverList(

							rs.getLong("id"), rs.getLong("driver_id"), rs.getString("driver_name"),
							rs.getString("driver_assigned")));

			logger.debug("Record fetched successfully.");

			return driverList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_driver_list function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateQuoteDetails(UpdateQuoteDetailsRequest req) throws SQLException {

		logger.debug("Calling db function fn_update_quote with parameter(s) := {}.", req);

		final String query = "SELECT * FROM fn_update_quote("
				+ ":p_form_no, :p_organisation, :p_work_no, :p_work_email,"
				+ ":p_pickup_dt, :p_pickup_time, :p_pickup_location, :p_pickup_addr,"
				+ ":p_pickup_city, :p_pickup_state, :p_pickup_zip,"
				+ ":p_dest_location, :p_dest_addr, :p_dest_city, :p_dest_state,"
				+ ":p_return_dt, :p_return_time, :p_user_id,"
				+ ":p_payment_indicator, :p_payment_id, :p_bus_qty, :p_bus_type,"
				+ ":p_no_of_hour,:p_cost_rate,:p_total_amt, :p_total_pay," + ":p_quote_indicator, :p_quote_id,"
				+ " :p_driver_id,:p_trip_type,:p_special_info, :p_total_bus,:p_callform, :p_first_name, :p_last_name)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_form_no", req.getFormNo());
		params.put("p_organisation", req.getOrganisation());
		params.put("p_work_no", req.getWorkNo());
		params.put("p_work_email", req.getWorkEmail());
		params.put("p_pickup_dt", req.getPickupDt());
		params.put("p_pickup_time", req.getPickupTime());
		params.put("p_pickup_location", req.getPickupLocation());
		params.put("p_pickup_addr", req.getPickupAddr());
		params.put("p_pickup_city", req.getPickupCity());
		params.put("p_pickup_state", req.getPickupState());
		params.put("p_pickup_zip", req.getPickupZip());
		params.put("p_dest_location", req.getDestLocation());
		params.put("p_dest_addr", req.getDestAddr());
		params.put("p_dest_city", req.getDestCity());
		params.put("p_dest_state", req.getDestState());
		params.put("p_return_dt", req.getReturnDt());
		params.put("p_return_time", req.getReturnTime());
		params.put("p_user_id", req.getUserId());

		params.put("p_payment_indicator", req.getPaymentIndicator());
		params.put("p_payment_id", req.getPaymentId());
		params.put("p_bus_qty", req.getBusQty());
		params.put("p_bus_type", req.getBusType());

		params.put("p_no_of_hour", req.getNoOfHour());
		params.put("p_cost_rate", req.getCostRate());
		params.put("p_total_amt", req.getTotalAmt());
		params.put("p_total_pay", req.getTotalPay());

		params.put("p_quote_indicator", req.getQuoteIndicator());
		params.put("p_quote_id", req.getQuoteId());
		params.put("p_driver_id", req.getDriverId());

		params.put("p_trip_type", req.getTripType());
		params.put("p_special_info", req.getSpecialInfo());
		params.put("p_total_bus", req.getTotalBus());
		params.put("p_callform", req.getCallform());
		params.put("p_first_name", req.getFirstName());
		params.put("p_last_name", req.getLastName());

		try {
			List<Long> response = new ArrayList<>();

			jdbcTemplateTransPortRequest.query(query, params, rs -> {
				response.add(rs.getLong("payment_tag_id"));
				response.add(rs.getLong("quote_tag_id"));
			});
			logger.debug("Quote details updated successfully.");
			return response;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while updating quote details for fn_update_quote function call", e);
			throw new SQLException("Failed to update quote details", e);
		}
	}

}
