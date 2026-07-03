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

import com.form.approval.routing.model.request.AllAttchFileReq;
import com.form.approval.routing.model.request.CopyTransportFormReq;
import com.form.approval.routing.model.request.DashboardDetailsReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.GetDriverInfoRequest;
import com.form.approval.routing.model.request.GetTransportRequest;
import com.form.approval.routing.model.request.TransportStatusReq;
import com.form.approval.routing.model.request.UpdateDriverDetailRequest;
import com.form.approval.routing.model.request.UpdateTransportRequestFormReq;
import com.form.approval.routing.response.AttachFileResp;
import com.form.approval.routing.response.DashboardCountResp;
import com.form.approval.routing.response.DashboardDataResp;
import com.form.approval.routing.response.DriverCountResp;
import com.form.approval.routing.response.FileDetails;
import com.form.approval.routing.response.FormCopyResponse;
import com.form.approval.routing.response.GetApprovalStatusResp;
import com.form.approval.routing.response.GetDriverInfoResp;
import com.form.approval.routing.response.GetTransportInfoFormResp;
import com.form.approval.routing.response.GetTransportRequestFormResp;
import com.form.approval.routing.response.PaymentDetailsResponse;
import com.form.approval.routing.response.UpcAssngResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;

@Repository
public class TransportFormRepo {

	private final Logger logger = LogManager.getLogger(TransportFormRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplateTransPortRequest;

	@Autowired
	public TransportFormRepo(
			@Qualifier("dev-jcboetransportrequest-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateTransPortRequest) {
		this.jdbcTemplateTransPortRequest = jdbcTemplateTransPortRequest;
	}

	public List<GetTransportRequestFormResp> getTransPortRequestFormDetails(GetTransportRequest getTransportRequest)
			throws SQLException {

		logger.debug("Calling db function fn_get_transport_form with parameter(s): -{}.", getTransportRequest);

		final String query = "SELECT * FROM fn_get_transport_form("
				+ ":p_form_no, :p_pagesize, :p_pagenumber, :p_user_id, :p_approver_ids, :p_callfrom,:p_route_no,:p_form_id,:p_title,:p_search_user_id,:p_status_abbrev,:p_search_date_for,:p_start_date,:p_end_date)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", getTransportRequest.getFormNo());
		params.put("p_pagesize", getTransportRequest.getPageSize());
		params.put("p_pagenumber", getTransportRequest.getPageNumber());
		params.put("p_user_id", getTransportRequest.getUserId());
		params.put("p_approver_ids", getTransportRequest.getAlternateApproverIds());
		params.put("p_callfrom", getTransportRequest.getCallFrom());
		params.put("p_route_no", getTransportRequest.getRouteNo());
		params.put("p_form_id", getTransportRequest.getFormId());
		params.put("p_title", getTransportRequest.getTitle());
		params.put("p_search_user_id", getTransportRequest.getSearchUserId());
		params.put("p_status_abbrev", getTransportRequest.getStatusAbbrev());
		params.put("p_search_date_for", getTransportRequest.getSearchDateFor());
		params.put("p_start_date", getTransportRequest.getStartDate());
		params.put("p_end_date", getTransportRequest.getEndDate());

		try {
			return jdbcTemplateTransPortRequest.query(query, params, (rs, rowNum) -> new GetTransportRequestFormResp(

					rs.getLong("tf_no"), rs.getLong("form_id"), rs.getLong("route_no"), rs.getString("form_type"),
					rs.getString("tf_title"), rs.getString("summary"), rs.getLong("initiated_by"),
					rs.getString("initiated_by_name"), rs.getString("status"), rs.getString("submitted_datetime"),
					rs.getString("previous_review_datetime"), rs.getString("received_datetime"),
					rs.getString("finalize_datetime"), rs.getString("status_abbrev")));

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database for fn_get_transport_form function call. {}",
					e.getMessage());
			throw new SQLException(e);
		}
	}

	public List<GetTransportInfoFormResp> getTransPortRequestFormInfoList(GetTransportRequest getTransportRequest)
			throws SQLException {

		logger.debug("Calling db function fn_get_transport_form_info with parameter(s): -{}.", getTransportRequest);

		final String query = "SELECT * FROM fn_get_transport_form_info(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", getTransportRequest.getFormNo());

		try {
			return jdbcTemplateTransPortRequest.query(query, params, (rs, rowNum) -> new GetTransportInfoFormResp(

					rs.getLong("form_no"), rs.getLong("form_id"), rs.getLong("route_no"), rs.getString("trip_type"),
					rs.getString("trip_type_name"), rs.getString("tf_type"), rs.getString("form_abbrev"),
					rs.getString("form_type"), rs.getString("form_title"), rs.getInt("organisation"),
					rs.getString("requestor_fname"), rs.getString("requestor_lname"), rs.getString("work_no"),
					rs.getString("work_email"), rs.getString("account_no"), rs.getInt("student_count"),
					rs.getInt("no_of_bus"), rs.getString("pickup_dt"), rs.getString("pickup_time"),
					rs.getInt("pickup_location"), rs.getString("pickup_addr"), rs.getString("pickup_city"),
					rs.getString("pickup_state"), rs.getString("pickup_zip"), rs.getString("dest_location"),
					rs.getString("dest_addr"), rs.getString("dest_city"), rs.getString("dest_state"),
					rs.getString("return_dt"), rs.getString("return_time"), rs.getString("special_info"),
					rs.getLong("route_id"), rs.getLong("initiated_by"), rs.getString("initiated_by_name"),
					rs.getString("submitted_datetime"), rs.getLong("current_holder"),
					rs.getString("form_status_abbrev"), rs.getString("form_status"), rs.getString("fund_status"),
					rs.getString("resubmitted_status"), rs.getString("updated_on"), rs.getString("finalized_datetime"),
					rs.getString("previous_review_datetime"), rs.getString("received_datetime"),
					rs.getString("organisation_name"), rs.getString("pickup_location_name"), rs.getString("route_name"),
					rs.getString("quote_no"), rs.getString("quote_date"), rs.getString("job_id"),
					rs.getString("total_bus"), rs.getString("driver_info"), rs.getString("confirm_no"),
					rs.getString("contract_no"), rs.getDouble("total_amount"), rs.getString("rejection_reason")));

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database for fn_get_transport_form_info function call. {}",
					e.getMessage());
			throw new SQLException(e);
		}
	}

	public List<Long> getTransportFormCount(GetTransportRequest getTransportRequest) throws SQLException {
		logger.debug("Calling db function fn_get_transport_form_count with parameter(s): -{}", getTransportRequest);

		final String query = "SELECT * FROM fn_get_transport_form_count(:p_form_no,:p_user_id,:p_approver_ids,:p_callfrom,:p_route_no,:p_form_id,:p_title,:p_search_user_id,:p_status_abbrev,:p_search_date_for,:p_start_date,:p_end_date)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", getTransportRequest.getFormNo());
		params.put("p_user_id", getTransportRequest.getUserId());
		params.put("p_approver_ids", getTransportRequest.getAlternateApproverIds());
		params.put("p_callfrom", getTransportRequest.getCallFrom());
		params.put("p_route_no", getTransportRequest.getRouteNo());
		params.put("p_form_id", getTransportRequest.getFormId());
		params.put("p_title", getTransportRequest.getTitle());
		params.put("p_search_user_id", getTransportRequest.getSearchUserId());
		params.put("p_status_abbrev", getTransportRequest.getStatusAbbrev());
		params.put("p_search_date_for", getTransportRequest.getSearchDateFor());
		params.put("p_start_date", getTransportRequest.getStartDate());
		params.put("p_end_date", getTransportRequest.getEndDate());

		try {
			List<Long> budgetTransferResp = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> Long.valueOf(

							rs.getLong("count")

					));

			logger.debug("Record updated successfully.");

			return budgetTransferResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_transport_form_count function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateTransportRequestFromDetails(UpdateTransportRequestFormReq req) throws SQLException {

		logger.debug("Calling db function fn_update_transport_form with parameter(s): -{}.", req);

		final String query = "SELECT * FROM fn_update_transport_form("
				+ ":p_indicator, :p_form_no, :p_form_id, :p_trip_type, :p_form_title, :p_organisation, "
				+ ":p_requestor_fname, :p_requestor_lname, :p_work_no, :p_work_email, "
				+ ":p_account_no, :p_student_count, :p_no_of_bus, :p_pickup_dt, :p_pickup_time, "
				+ ":p_pickup_location, :p_pickup_addr, :p_pickup_city, :p_pickup_state, :p_pickup_zip, "
				+ ":p_dest_location, :p_dest_addr, :p_dest_city, :p_dest_state, :p_return_dt, :p_return_time, "
				+ ":p_special_info, :p_route_id, :p_initiated_by, :p_form_status, :p_user_id)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_indicator", req.getIndicator());
		params.put("p_form_no", req.getFormNumber());
		params.put("p_form_id", req.getFormId());
		params.put("p_trip_type", req.getTripType());
		params.put("p_form_title", req.getFormTitle());
		params.put("p_organisation", req.getOrganisation());
		params.put("p_requestor_fname", req.getRequestorFirstName());
		params.put("p_requestor_lname", req.getRequestorLastName());
		params.put("p_work_no", req.getWorkNo());
		params.put("p_work_email", req.getWorkEmail());
		params.put("p_account_no", req.getAccountNo());
		params.put("p_student_count", req.getStudentCount());
		params.put("p_no_of_bus", req.getNoOfBus());
		params.put("p_pickup_dt", req.getPickupDate());
		params.put("p_pickup_time", req.getPickupTime());
		params.put("p_pickup_location", req.getPickupLocation());
		params.put("p_pickup_addr", req.getPickupAddress());
		params.put("p_pickup_city", req.getPickupCity());
		params.put("p_pickup_state", req.getPickupState());
		params.put("p_pickup_zip", req.getPickupZip());
		params.put("p_dest_location", req.getDestinationLocation());
		params.put("p_dest_addr", req.getDestinationAddress());
		params.put("p_dest_city", req.getDestinationCity());
		params.put("p_dest_state", req.getDestinationState());
		params.put("p_return_dt", req.getReturnDate());
		params.put("p_return_time", req.getReturnTime());
		params.put("p_special_info", req.getSpecialInfo());
		params.put("p_route_id", req.getRouteId());
		params.put("p_initiated_by", req.getInitiatedBy());
		params.put("p_form_status", req.getFormStatus());
		params.put("p_user_id", req.getUserId());

		try {
			List<Long> response = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> rs.getLong("tag_id"));

			logger.info("Transport request form updated successfully.");
			return response;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database for fn_update_transport_form function call. {}",
					e.getMessage());
			throw new SQLException(e);
		}
	}

	public List<GetDriverInfoResp> getDriverInfo(GetDriverInfoRequest getDriverInfoRequest) throws SQLException {

		logger.debug("Calling db function fn_get_driver with parameter(s):= {}.", getDriverInfoRequest);

		final String query = "SELECT * FROM fn_get_driver(:p_driver_id,:p_pagesize,:p_pagenumber,:p_driver_name)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_driver_id", getDriverInfoRequest.getDriverId());
		params.put("p_pagesize", getDriverInfoRequest.getPageSize());
		params.put("p_pagenumber", getDriverInfoRequest.getPageNumber());
		params.put("p_driver_name", getDriverInfoRequest.getDriverName());

		try {
			List<GetDriverInfoResp> driverInfo = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new GetDriverInfoResp(

							rs.getLong("id"), rs.getLong("driver_id"), rs.getString("driver_name"),
							rs.getBoolean("status")));

			logger.debug("Record fetched successfully.");

			return driverInfo;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database for fn_get_driver function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<DriverCountResp> getDriverDetailsCount(GetDriverInfoRequest getDriverInfoRequest) throws SQLException {
		logger.debug("Calling db function fn_get_driver_count with parameter(s): -{}", getDriverInfoRequest);

		final String query = "SELECT * FROM fn_get_driver_count(:p_driver_id,:p_driver_name)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_driver_id", getDriverInfoRequest.getDriverId());
		params.put("p_driver_name", getDriverInfoRequest.getDriverName());

		try {
			List<DriverCountResp> driverDetailsResp = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new DriverCountResp(

							rs.getLong("all_driver_count"), rs.getLong("active_driver_count")));

			logger.debug("Record updated successfully.");

			return driverDetailsResp;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database for fn_get_driver_count: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<FormCopyResponse> copyTransportFormRepo(CopyTransportFormReq copyTransportFormReq) throws SQLException {
		logger.debug("Calling db function fn_copy_transport_form with parameter(s): -{} .", copyTransportFormReq);

		final String query = "SELECT * FROM fn_copy_transport_form(:p_form_no,:p_form_id,:p_initiated_by,:p_user_id)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", copyTransportFormReq.getFormNo());
		params.put("p_form_id", copyTransportFormReq.getFormId());
		params.put("p_initiated_by", copyTransportFormReq.getInitiatedBy());
		params.put("p_user_id", AES.decrypt(copyTransportFormReq.getUserId(), Constant.SALT_AES));
		try {
			List<FormCopyResponse> copyTransportFormFormResp = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new FormCopyResponse(rs.getLong("tag_id"), rs.getString("form_name")));

			logger.debug("Record fetched successfully.");

			return copyTransportFormFormResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_copy_transport_form function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateDriverDetails(UpdateDriverDetailRequest req) throws SQLException {

		logger.debug("Calling db function fn_update_driver with parameter(s): -{}.", req);

		final String query = "SELECT * FROM fn_update_driver(" + ":p_indicator, " + ":p_id, " + ":p_driver_id, "
				+ ":p_driver_name, " + ":p_user_id, " + ":p_is_active)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_indicator", req.getIndicator());
		params.put("p_id", req.getId());
		params.put("p_driver_id", req.getDriverId());
		params.put("p_driver_name", req.getDriverName());
		params.put("p_user_id", req.getUserId());
		params.put("p_is_active", req.isActive());

		try {
			List<Long> response = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> rs.getLong("tag_id"));

			logger.debug("Driver details updated successfully.");
			return response;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database for fn_update_driver function call- {}",
					e.getMessage());
			throw new SQLException("Failed to update driver details", e);
		}
	}

	public List<PaymentDetailsResponse> getTransportRequestPayment(long formNo) throws SQLException {

		logger.debug("Calling db function fn_get_transport_request_payment with parameter(s):- {}.", formNo);

		final String query = "SELECT * FROM fn_get_transport_request_payment(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);

		try {
			List<PaymentDetailsResponse> paymentDetailsResponse = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new PaymentDetailsResponse(

							rs.getInt("bus_qty"), rs.getString("bus_type"), rs.getString("bus_type_name"),
							rs.getDouble("no_of_hour"), rs.getDouble("cost_rate"), rs.getDouble("total_amt")));

			logger.debug("Record fetched successfully.");

			return paymentDetailsResponse;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_transport_request_payment functin call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateTransportFormStatusRepo(TransportStatusReq transportStatusReq) throws SQLException {

		logger.debug("Calling db function fn_transport_request_form_status with parameter(s) :- {}.",
				transportStatusReq);

		final String query = "SELECT * FROM fn_transport_request_form_status(:p_form_no,:p_form_id,:p_logged_in_user_id,:p_fund_status,:p_comment,:p_indicator)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", transportStatusReq.getFormNo());
		params.put("p_form_id", transportStatusReq.getFormId());
		if (StringUtils.isEmpty(transportStatusReq.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(transportStatusReq.getLoggedInUserId(), Constant.SALT_AES));
		}
		params.put("p_fund_status", transportStatusReq.getFundStatus());
		params.put("p_comment", transportStatusReq.getComment());
		params.put("p_indicator", transportStatusReq.getIndicator());
		try {
			List<Long> updateTransportFormResp = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> Long.valueOf(

							rs.getLong("_tag_id")

					));

			logger.debug("Record updated successfully.");

			return updateTransportFormResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_transport_request_form_status function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateTransportRequestFormStatusMultipleRepo(TransportStatusReq transportStatusReq)
			throws SQLException {
		logger.debug("Calling db function fn_transport_request_form_status_multiple.");

		final String query = "SELECT * FROM fn_transport_request_form_status_multiple(:p_form_nos,:p_form_id,:p_logged_in_user_id,:p_fund_status,:p_comment,:p_indicator)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_nos", transportStatusReq.getFormNos());
		params.put("p_form_id", transportStatusReq.getFormId());
		if (StringUtils.isEmpty(transportStatusReq.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(transportStatusReq.getLoggedInUserId(), Constant.SALT_AES));
		}
		params.put("p_fund_status", transportStatusReq.getFundStatus());
		params.put("p_comment", transportStatusReq.getComment());
		params.put("p_indicator", transportStatusReq.getIndicator());

		try {
			List<Long> updateActionFormResp = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("ret_val")));

			logger.debug("Record updated successfully.");

			return updateActionFormResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_transport_request_form_status_multiple: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<FileDetails> getTransferDocumentDetails(long id, long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_transport_request_document with parameter(s): -{}, {}", id, formNo);

		final String query = "SELECT * FROM fn_get_transport_request_document(:p_id,:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_id", id);
		params.put("p_form_no", formNo);

		try {

			List<FileDetails> documentList = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new FileDetails(rs.getLong("id"), rs.getLong("form_no"), rs.getLong("form_id"),
							rs.getInt("document_type"), rs.getString("original_file_name"),
							rs.getString("original_file_extn"), rs.getDouble("original_file_size"),
							rs.getString("encrypted_file_guid"), rs.getString("file_storage_ind"),
							rs.getString("uploaded_on"), rs.getLong("uploaded_by"), rs.getString("uploaded_by_name"),
							""));

			logger.debug("Record fetched successfully. Total records: {}", documentList.size());

			return documentList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database for fn_get_transport_request_document function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<GetApprovalStatusResp> getTransportRequestFormRouting(Long formNo) throws SQLException {

		logger.debug("Calling db function fn_get_transport_request_routing with parameter(s):= {}.", formNo);

		final String query = "SELECT * FROM fn_get_transport_request_routing(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);

		try {
			List<GetApprovalStatusResp> approvalStatusList = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new GetApprovalStatusResp(rs.getLong("id"), rs.getLong("form_no"),
							rs.getLong("route_detail_id"), rs.getLong("approver_id"), rs.getString("approver_name"),
							rs.getInt("rank"), rs.getString("approval_status"), rs.getString("fund_status"),
							rs.getInt("notification"), rs.getLong("form_progress_approver"),
							rs.getLong("form_progress_alternate"), rs.getInt("form_progress_status"),
							rs.getString("status_updated_on")));

			logger.debug("Record fetched successfully.");
			return approvalStatusList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database for fn_get_transport_request_routing function call. {}",
					e.getMessage());
			throw new SQLException("Failed to fetch action form routing details", e);
		}
	}

	public List<GetTransportInfoFormResp> getTransPortRequestReportInfoList(DownloadPdfReq getTransportRequest)
			throws SQLException {

		logger.debug("Calling db function fn_get_transport_form_info with parameter(s) := {}.", getTransportRequest);

		final String query = "SELECT * FROM fn_get_transport_form_info(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", getTransportRequest.getFormNo());

		try {
			return jdbcTemplateTransPortRequest.query(query, params, (rs, rowNum) -> new GetTransportInfoFormResp(

					rs.getLong("form_no"), rs.getLong("form_id"), rs.getLong("route_no"), rs.getString("trip_type"),
					rs.getString("trip_type_name"), rs.getString("tf_type"), rs.getString("form_abbrev"),
					rs.getString("form_type"), rs.getString("form_title"), rs.getInt("organisation"),
					rs.getString("requestor_fname"), rs.getString("requestor_lname"), rs.getString("work_no"),
					rs.getString("work_email"), rs.getString("account_no"), rs.getInt("student_count"),
					rs.getInt("no_of_bus"), rs.getString("pickup_dt"), rs.getString("pickup_time"),
					rs.getInt("pickup_location"), rs.getString("pickup_addr"), rs.getString("pickup_city"),
					rs.getString("pickup_state"), rs.getString("pickup_zip"), rs.getString("dest_location"),
					rs.getString("dest_addr"), rs.getString("dest_city"), rs.getString("dest_state"),
					rs.getString("return_dt"), rs.getString("return_time"), rs.getString("special_info"),
					rs.getLong("route_id"), rs.getLong("initiated_by"), rs.getString("initiated_by_name"),
					rs.getString("submitted_datetime"), rs.getLong("current_holder"),
					rs.getString("form_status_abbrev"), rs.getString("form_status"), rs.getString("fund_status"),
					rs.getString("resubmitted_status"), rs.getString("updated_on"), rs.getString("finalized_datetime"),
					rs.getString("previous_review_datetime"), rs.getString("received_datetime"),
					rs.getString("organisation_name"), rs.getString("pickup_location_name"), rs.getString("route_name"),
					rs.getString("quote_no"), rs.getString("quote_date"), rs.getString("job_id"),
					rs.getString("total_bus"), rs.getString("driver_info"), rs.getString("confirm_no"),
					rs.getString("contract_no"), rs.getDouble("total_amount"), rs.getString("rejection_reason")));

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database for fn_get_transport_form_info function call.",
					e);
			throw new SQLException(e);
		}
	}

	public Map<String, Object> userLogin(String userId, String password) {

		try {
			logger.debug("Calling db function fn_application_user_login with parameters: userName: {}, password: {}",
					userId, password);

			final String query = "SELECT * FROM fn_application_user_login(:p_userid, :p_password)";

			Map<String, Object> params = new HashMap<>();
			params.put("p_userid", AES.decryptToString(userId, Constant.SALT_AES));
			params.put("p_password", AES.decryptToString(password, Constant.SALT_AES));

			List<Map<String, Object>> result = jdbcTemplateTransPortRequest.queryForList(query, params);

			if (result.isEmpty()) {
				logger.info("No records found for userId: {}", userId);
				return new HashMap<>();
			}

			logger.info("Login successful for userId: {}", userId);
			return result.get(0);
		} catch (DataAccessException e) {
			logger.error("Error during login check for fn_application_user_login function call. {}", e.getMessage());
			return new HashMap<>();
		}
	}

	public List<DashboardDataResp> getDashboardDetails(DashboardDetailsReq dashboardDetailsReq) throws SQLException {
		logger.debug("Calling db function fn_get_dashboard_list with parameter(s): -{}", "");

		final String query = "SELECT * FROM fn_get_dashboard_list(:p_start_date,:p_end_date,:p_contract_no,:p_pickup_loc_code,:p_destination_loc,:p_bus_type,:p_driver_name)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_start_date", dashboardDetailsReq.getStartDate());
		params.put("p_end_date", dashboardDetailsReq.getEndDate());
		params.put("p_contract_no", dashboardDetailsReq.getContractNo());
		params.put("p_pickup_loc_code", dashboardDetailsReq.getPickupLocCode());
		params.put("p_destination_loc", dashboardDetailsReq.getDestinationLoc());
		params.put("p_bus_type", dashboardDetailsReq.getBusType());
		params.put("p_driver_name", dashboardDetailsReq.getDriverName());

		try {

			List<DashboardDataResp> dashboardList = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new DashboardDataResp(rs.getString("slno"), rs.getLong("id"),
							rs.getString("contract_no"), rs.getString("pickup_location"),
							rs.getString("destination_location"), rs.getString("bus_type"), rs.getString("driver_name"),
							rs.getString("total_duration"), rs.getString("total_cost")));

			logger.info("Record fetched successfully. Total records: {}", dashboardList.size());

			return dashboardList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database for fn_get_dashboard_list function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<DashboardCountResp> getDashboardCount(DashboardDetailsReq dashboardDetailsReq) throws SQLException {
		logger.debug("Calling db function fn_get_dashboard_count with parameter(s): -{}", dashboardDetailsReq);

		final String query = "SELECT * FROM fn_get_dashboard_count(:p_start_date,:p_end_date)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_start_date", dashboardDetailsReq.getStartDate());
		params.put("p_end_date", dashboardDetailsReq.getEndDate());

		try {
			List<DashboardCountResp> dashboardCountList = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new DashboardCountResp(rs.getLong("number_of_buses"),
							rs.getLong("trips_undertaken"), rs.getLong("total_destination"),
							rs.getDouble("grant_total"), rs.getLong("no_of_quote_are_not_contract")));

			logger.debug("Record updated successfully.");

			return dashboardCountList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_dashboard_count function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<AttachFileResp> getTransAttachReport(AllAttchFileReq allAttchFileReq) throws SQLException {

		logger.debug("Calling db function fn_get_all_transfer_attach_report with parameter(s): {}.", allAttchFileReq);

		final String query = "SELECT * FROM fn_get_all_transfer_attach_report(:p_form_status,:p_start_fiz_date,:p_end_fiz_date,:p_form_id,:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_status", allAttchFileReq.getFormStatus());
		params.put("p_start_fiz_date", allAttchFileReq.getStartFinalizedDate());
		params.put("p_end_fiz_date", allAttchFileReq.getEndFinalizedDate());

		params.put("p_form_id", allAttchFileReq.getFormId());
		params.put("p_form_no", allAttchFileReq.getFormNo());
		try {
			List<AttachFileResp> attachFileList = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new AttachFileResp(rs.getLong("id"), rs.getLong("form_id"), rs.getLong("form_no"),
							rs.getString("file_name"), rs.getString("file_indicator"),
							rs.getString("original_file_extn"), rs.getString("encrypted_file_guid"),
							rs.getString("modified_file_name"), rs.getInt("document_type")));

			logger.debug("Record fetched successfully.");
			return attachFileList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database for fn_get_all_transfer_attach_report function call.",
					e);
			throw new SQLException("Failed to fetch action form routing details", e);
		}
	}

	public List<Long> getEmailPoolFormRoutingData(TransportStatusReq emailPoolReq) throws SQLException {

		logger.debug("Calling db function fn_get_email_pool_form_routing with parameter(s): -{}", emailPoolReq);

		final String query = "SELECT * FROM fn_get_email_pool_form_routing("
				+ ":p_indicator,:p_form_no,:p_form_id,:p_logged_in_user_id)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_indicator", emailPoolReq.getIndicator());
		params.put("p_form_no", emailPoolReq.getFormNo());
		params.put("p_form_id", emailPoolReq.getFormId());
		if (StringUtils.isEmpty(emailPoolReq.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(emailPoolReq.getLoggedInUserId(), Constant.SALT_AES));
		}

		try {
			return jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("tag_id")));

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database for fn_get_email_pool_form_routing function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UserResponse> getBulkUserList(String userType, String approverIds) throws SQLException {
		logger.debug("Calling db function fn_get_bulk_user_list with parameter(s): -{}", userType);

		final String query = "SELECT * FROM fn_get_bulk_user_list(:p_user_type,:p_approver_ids)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_user_type", userType);
		params.put("p_approver_ids", approverIds);

		try {
			List<UserResponse> userDetailsResp = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new UserResponse(

							rs.getLong("id"), rs.getString("user_id"), rs.getString("user_name"),
							rs.getString("display_value"), rs.getString("user_type"), rs.getString("description")));

			logger.debug("Record fetched successfully.");

			return userDetailsResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_bulk_user_list, budget transfer db: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UpcAssngResp> getUpcomingAssignmentsList(long driverId) throws SQLException {
		logger.debug("Calling db function fn_get_upcoming_assignments with parameter(s): -{}", driverId);

		final String query = "SELECT * FROM fn_get_upcoming_assignments(:p_driver_id)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_driver_id", driverId);

		try {
			List<UpcAssngResp> assingListResp = jdbcTemplateTransPortRequest.query(query, params,
					(rs, rowNum) -> new UpcAssngResp(

							rs.getLong("id"), rs.getString("upcoming_date"), rs.getString("contract_no"),
							rs.getString("quote_id"), rs.getString("pickup_location"),
							rs.getString("destination_location")));

			logger.debug("Record fetched successfully.");

			return assingListResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_upcoming_assignments: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}
}
