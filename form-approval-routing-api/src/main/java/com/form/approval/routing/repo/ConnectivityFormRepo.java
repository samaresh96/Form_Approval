/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.repo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.form.approval.routing.model.request.ConnectivityFormRequestParams;
import com.form.approval.routing.model.request.ConnectivityStatusReq;
import com.form.approval.routing.model.request.CopyConnectivityFormReq;
import com.form.approval.routing.model.request.GetConnectivityFormReq;
import com.form.approval.routing.model.request.UpdateConnectivityFormReq;
import com.form.approval.routing.response.ConnectivityFormDetailsResp;
import com.form.approval.routing.response.FormCopyResponse;
import com.form.approval.routing.response.GetAdditionalAccessDetailsResp;
import com.form.approval.routing.response.GetClerkAccessDetailsResp;
import com.form.approval.routing.response.GetConnectivityApprovalStatusResp;
import com.form.approval.routing.response.GetConnectivityFormInfoResp;
import com.form.approval.routing.response.GetEmpLocDetailsResp;
import com.form.approval.routing.response.GetNurseAccessDetailsResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Repository
public class ConnectivityFormRepo {
	private final Logger logger = LogManager.getLogger(ConnectivityFormRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplateConnectivityForm;
	private Utility utility;

	@Autowired
	public ConnectivityFormRepo(
			@Qualifier("dev-jcboeconnectivityform-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateConnectivityForm,
			Utility utility) {
		this.jdbcTemplateConnectivityForm = jdbcTemplateConnectivityForm;
		this.utility = utility;
	}

	public List<ConnectivityFormDetailsResp> getConnectivityFormDetailsRepo(
			ConnectivityFormRequestParams connectivityFormRequestParams) throws Exception { // NOSONAR
		logger.debug("Calling db function fn_get_connectivity_form with with parameter(s): -{}",
				connectivityFormRequestParams);

		final String query = "SELECT * FROM fn_get_connectivity_form(:p_form_no,:p_pagesize,:p_pagenumber,:p_user_id,:p_approver_ids,:p_callfrom,:p_route_no,:p_form_id,:p_title,:p_search_user_id,:p_status_abbrev,:p_routed_approver_id,:p_search_date_for,:p_start_date,:p_end_date)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", connectivityFormRequestParams.getFormNo());
		params.put("p_pagesize", connectivityFormRequestParams.getPageSize());
		params.put("p_pagenumber", connectivityFormRequestParams.getPageNumber());
		params.put("p_user_id", connectivityFormRequestParams.getUserId());
		params.put("p_approver_ids", connectivityFormRequestParams.getAlternateApproverIds());
		params.put("p_callfrom", connectivityFormRequestParams.getCallFrom());
		params.put("p_route_no", connectivityFormRequestParams.getRouteNo());
		params.put("p_form_id", connectivityFormRequestParams.getFormId());
		params.put("p_title", connectivityFormRequestParams.getTitle());
		params.put("p_search_user_id", connectivityFormRequestParams.getSearchUserId());
		params.put("p_status_abbrev", connectivityFormRequestParams.getStatusAbbrev());
		params.put("p_routed_approver_id", connectivityFormRequestParams.getRoutedApproverId());
		params.put("p_search_date_for", connectivityFormRequestParams.getSearchDateFor());
		params.put("p_start_date", connectivityFormRequestParams.getStartDate());
		params.put("p_end_date", connectivityFormRequestParams.getEndDate());
		try {
			List<ConnectivityFormDetailsResp> formPurchasing = jdbcTemplateConnectivityForm.query(query, params,
					(rs, rowNum) -> new ConnectivityFormDetailsResp(rs.getLong("form_no"), rs.getLong("form_id"),
							rs.getLong("route_no"), rs.getString("form_type"), rs.getString("title"),
							rs.getString("summary"), rs.getLong("initiated_By"), rs.getString("initiated_by_name"),
							rs.getString("status_abbrev"), rs.getString("status"), rs.getString("submitted_datetime"),
							rs.getString("previous_review_datetime"), rs.getString("received_datetime"),
							rs.getString("finalize_datetime")));

			logger.debug("Record fetched successfully.");

			return formPurchasing;

		} catch (Exception e) { // NOSONAR
			logger.error("Exception occured while interacting with database, calling fn_get_connectivity_form: {} {}",
					e.getMessage(), e);
			throw new Exception(e); // NOSONAR
		}
	}

	public List<Long> getConnectivityFormDetailsRepoCount(ConnectivityFormRequestParams connectivityFormRequestParams)
			throws Exception { // NOSONAR
		logger.debug("Calling db function fn_get_connectivity_form_count with parameter(s): -{}",
				connectivityFormRequestParams);

		final String query = "SELECT * FROM fn_get_connectivity_form_count(:p_form_no,:p_user_id,:p_approver_ids,:p_callfrom,:p_route_no,:p_form_id,:p_title,:p_search_user_id,:p_status_abbrev,:p_routed_approver_id,:p_search_date_for,:p_start_date,:p_end_date)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_form_no", connectivityFormRequestParams.getFormNo());

		params.put("p_user_id", connectivityFormRequestParams.getUserId());
		params.put("p_approver_ids", connectivityFormRequestParams.getAlternateApproverIds());
		params.put("p_callfrom", connectivityFormRequestParams.getCallFrom());
		params.put("p_route_no", connectivityFormRequestParams.getRouteNo());
		params.put("p_form_id", connectivityFormRequestParams.getFormId());
		params.put("p_title", connectivityFormRequestParams.getTitle());
		params.put("p_search_user_id", connectivityFormRequestParams.getSearchUserId());
		params.put("p_status_abbrev", connectivityFormRequestParams.getStatusAbbrev());
		params.put("p_routed_approver_id", connectivityFormRequestParams.getRoutedApproverId());
		params.put("p_search_date_for", connectivityFormRequestParams.getSearchDateFor());
		params.put("p_start_date", connectivityFormRequestParams.getStartDate());
		params.put("p_end_date", connectivityFormRequestParams.getEndDate());

		try {

			List<Long> countList = jdbcTemplateConnectivityForm.query(query, params, (rs, rowNum) ->

			Long.valueOf(rs.getLong("count")));

			logger.debug("Record fetched successfully.");

			return countList;

		} catch (Exception e) { // NOSONAR
			logger.error(
					"Exception occured while interacting with database, calling fn_get_connectivity_form_count: {} {}",
					e.getMessage(), e);
			throw new Exception(e); // NOSONAR
		}
	}

	public List<UserResponse> getBulkUserList(String userType, String approverIds) throws Exception { // NOSONAR
		logger.debug("Calling db function fn_get_bulk_user_list with parameter(s): -{}", userType);

		final String query = "SELECT * FROM fn_get_bulk_user_list(:p_user_type,:p_approver_ids)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_user_type", userType);
		params.put("p_approver_ids", approverIds);

		try {
			List<UserResponse> userDetailsResp = jdbcTemplateConnectivityForm.query(query, params,
					(rs, rowNum) -> new UserResponse(

							rs.getLong("id"), rs.getString("user_id"), rs.getString("user_name"),
							rs.getString("display_value"), rs.getString("user_type"), rs.getString("description")));

			logger.debug("Record fetched successfully.");

			return userDetailsResp;

		} catch (Exception e) { // NOSONAR
			logger.error(
					"Exception occured while interacting with database, calling fn_get_bulk_user_list, connectivityform db: {} {}",
					e.getMessage(), e);
			throw new Exception(e); // NOSONAR
		}
	}

	public List<GetConnectivityFormInfoResp> getConnectivityFormInfo(long formNo) throws Exception { // NOSONAR
		logger.debug("Calling db function fn_get_connectivity_form_info with parameter(s): -{} ", formNo);

		final String query = "SELECT * FROM fn_get_connectivity_form_info(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<GetConnectivityFormInfoResp> connectivityForm = jdbcTemplateConnectivityForm.query(query, params,
					(rs, rowNum) -> new GetConnectivityFormInfoResp(

							rs.getLong("form_no"), rs.getLong("form_id"), rs.getString("form_name"),
							rs.getString("form_type"), rs.getString("form_abbrev"), rs.getLong("r_id"),
							rs.getString("form_title"), rs.getLong("route_id"), rs.getString("route_name"),
							rs.getString("request_type"), rs.getString("request_type_name"), rs.getLong("initiated_by"),
							rs.getString("initiated_by_name"), rs.getString("initiated_on"),
							rs.getLong("current_holder"), rs.getString("form_status"), rs.getString("form_status_name"),
							rs.getString("finalized_on"), rs.getString("resubmitted_status"),
							rs.getString("updated_on"), rs.getString("employee_name"), rs.getLong("employee_id"),
							rs.getString("employee_email"), rs.getString("title_type"), rs.getString("title_type_name"),
							rs.getString("previous_title_type"), rs.getString("previous_title_type_name"),
							rs.getString("new_title_type"), rs.getString("new_title_type_name"),
							rs.getString("previous_location"), rs.getString("other_title"),
							rs.getString("system_access"), rs.getString("system_access_name"),
							rs.getString("additional_access"), rs.getString("additional_access_name"),
							rs.getString("homeroom_program"), rs.getString("rationale"), rs.getLong("approver_id"),
							rs.getLong("alternate_approver_id")));

			logger.debug("Record fetched successfully.");

			return connectivityForm;

		} catch (Exception e) {// NOSONAR
			logger.error(
					"Exception occured while interacting with database, calling fn_get_connectivity_form_info: {} {}",
					e.getMessage(), e);
			throw new Exception(e); // NOSONAR
		}
	}

	public List<GetNurseAccessDetailsResp> getNurseAccessDetails(long formNo) throws Exception { // NOSONAR
		logger.debug("Calling db function fn_get_nurse_access_details_by_form_no with parameter(s): -{}", formNo);

		final String query = "SELECT * FROM fn_get_nurse_access_details_by_form_no(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<GetNurseAccessDetailsResp> nurseAccessResp = jdbcTemplateConnectivityForm.query(query, params,
					(rs, rowNum) -> new GetNurseAccessDetailsResp(

							rs.getLong("id"), rs.getString("access_type"), rs.getString("access_type_name")));

			logger.debug("Record fetched successfully.");

			return nurseAccessResp;

		} catch (Exception e) {// NOSONAR
			logger.error(
					"Exception occured while interacting with database, calling fn_get_nurse_access_details_by_form_no: {} {}",
					e.getMessage(), e);
			throw new Exception(e); // NOSONAR
		}
	}

	public List<GetClerkAccessDetailsResp> getClerkAccessDetails(long formNo) throws Exception { // NOSONAR
		logger.debug("Calling db function fn_get_clerk_access_details_by_form_no with parameter(s): -{} ", formNo);

		final String query = "SELECT * FROM fn_get_clerk_access_details_by_form_no(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<GetClerkAccessDetailsResp> clerkAccessResp = jdbcTemplateConnectivityForm.query(query, params,
					(rs, rowNum) -> new GetClerkAccessDetailsResp(

							rs.getLong("id"), rs.getString("access_type"), rs.getString("access_type_name")));

			logger.debug("Record fetched successfully.");

			return clerkAccessResp;

		} catch (Exception e) {// NOSONAR
			logger.error(
					"Exception occured while interacting with database, calling fn_get_clerk_access_details_by_form_no: {} {}",
					e.getMessage(), e);
			throw new Exception(e); // NOSONAR
		}
	}

	public List<GetAdditionalAccessDetailsResp> getAdditionalAccessDetails(long formNo) throws Exception { // NOSONAR
		logger.debug("Calling db function fn_get_additional_access_details_by_form_no with parameter(s): -{}", formNo);

		final String query = "SELECT * FROM fn_get_additional_access_details_by_form_no(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<GetAdditionalAccessDetailsResp> additionalAccessResp = jdbcTemplateConnectivityForm.query(query,
					params, (rs, rowNum) -> new GetAdditionalAccessDetailsResp(

							rs.getLong("id"), rs.getString("access_type"), rs.getString("access_type_name")));

			logger.debug("Record fetched successfully.");

			return additionalAccessResp;

		} catch (Exception e) {// NOSONAR
			logger.error(
					"Exception occured while interacting with database, calling fn_get_additional_access_details_by_form_no: {} {}",
					e.getMessage(), e);
			throw new Exception(e); // NOSONAR
		}
	}

	public List<GetEmpLocDetailsResp> getEmpLocDetails(long formNo) throws Exception { // NOSONAR
		logger.debug("Calling db function fn_get_employee_location_details_by_form_no with parameter(s): -{}", formNo);

		final String query = "SELECT * FROM fn_get_employee_location_details_by_form_no(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<GetEmpLocDetailsResp> empLocResp = jdbcTemplateConnectivityForm.query(query, params,
					(rs, rowNum) -> new GetEmpLocDetailsResp(

							rs.getLong("id"), rs.getString("location_type"), rs.getString("location_type_name")));

			logger.debug("Record fetched successfully.");

			return empLocResp;

		} catch (Exception e) {// NOSONAR
			logger.error(
					"Exception occured while interacting with database, calling fn_get_employee_location_details_by_form_no: {} {}",
					e.getMessage(), e);
			throw new Exception(e); // NOSONAR
		}
	}

	public List<Long> updateConnectivityForm(UpdateConnectivityFormReq updateConnectivityFormReq) throws Exception { // NOSONAR
		logger.debug("Calling db function fn_update_connectivity_form with parameter(s): -{}",
				updateConnectivityFormReq);

		final String query = "SELECT * FROM fn_update_connectivity_form(:p_indicator, :p_form_no, :p_form_id, :p_form_title, :p_route_id, :p_request_type, :p_initiated_by, :p_form_status, :p_employee_name, :p_employee_id,"
				+ ":p_employee_email, :p_title_type, :p_previous_title_type, :p_new_title_type,"
				+ ":p_previous_location, :p_other_title, :p_system_access, :p_additional_access,"
				+ ":p_homeroom_program, :p_rationale, :p_employee_location_detail_xml_string,"
				+ ":p_nurse_access_xml_string, :p_clerk_access_xml_string, :p_additional_access_xml_string, :p_logged_in_user_id,:p_approver_id,:p_alternate_approver_id,:p_initiator_type)";

		Map<String, Object> params = new HashMap<>();

		String employeeLocationXml = utility
				.stringToXmlFormat(updateConnectivityFormReq.getEmployeeLocationDetailList());

		employeeLocationXml = employeeLocationXml.replace("ArrayList", "EmployeeLocationDetails").replace("item",
				"EmployeeLocationDetail");

		String nurseAccessXml = utility.stringToXmlFormat(updateConnectivityFormReq.getNurseAccessList());

		nurseAccessXml = nurseAccessXml.replace("ArrayList", "NurseAccessDetails").replace("item", "NurseAccessDetail");

		String clerkAccessXml = utility.stringToXmlFormat(updateConnectivityFormReq.getClerkAccessList());

		clerkAccessXml = clerkAccessXml.replace("ArrayList", "ClerkAccessDetails").replace("item", "ClerkAccessDetail");

		String additionalAccessXml = utility.stringToXmlFormat(updateConnectivityFormReq.getAdditionalAccessList());

		additionalAccessXml = additionalAccessXml.replace("ArrayList", "AdditionalAccessDetails").replace("item",
				"AdditionalAccessDetail");

		params.put("p_indicator", updateConnectivityFormReq.getIndicator());
		params.put("p_form_no", updateConnectivityFormReq.getFormNumber());
		params.put("p_form_id", updateConnectivityFormReq.getFormId());
		params.put("p_form_title", updateConnectivityFormReq.getFormTitle());
		params.put("p_route_id", updateConnectivityFormReq.getRouteId());
		params.put("p_request_type", updateConnectivityFormReq.getRequestType());
		params.put("p_initiated_by", updateConnectivityFormReq.getInitiatedBy());
		params.put("p_form_status", updateConnectivityFormReq.getFormStatus());
		params.put("p_employee_name", updateConnectivityFormReq.getEmployeeName());
		params.put("p_employee_id", updateConnectivityFormReq.getEmployeeId());
		params.put("p_employee_email", updateConnectivityFormReq.getEmployeeEmail());
		params.put("p_title_type", updateConnectivityFormReq.getTitleType());
		params.put("p_previous_title_type", updateConnectivityFormReq.getPreviousTitleType());
		params.put("p_new_title_type", updateConnectivityFormReq.getNewTitleType());
		params.put("p_previous_location", updateConnectivityFormReq.getPreviousLocation());
		params.put("p_other_title", updateConnectivityFormReq.getOtherTitle());
		params.put("p_system_access", updateConnectivityFormReq.getSystemAccess());
		params.put("p_additional_access", updateConnectivityFormReq.getAdditionalAccess());
		params.put("p_homeroom_program", updateConnectivityFormReq.getHomeroomprogram());
		params.put("p_rationale", updateConnectivityFormReq.getRationale());
		params.put("p_employee_location_detail_xml_string", employeeLocationXml);
		params.put("p_nurse_access_xml_string", nurseAccessXml);
		params.put("p_clerk_access_xml_string", clerkAccessXml);
		params.put("p_additional_access_xml_string", additionalAccessXml);
		if (StringUtils.isEmpty(updateConnectivityFormReq.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id",
					AES.decrypt(updateConnectivityFormReq.getLoggedInUserId(), Constant.SALT_AES));
		}
		params.put("p_approver_id", updateConnectivityFormReq.getApproverId());
		params.put("p_alternate_approver_id", updateConnectivityFormReq.getAlternateApproverId());
		params.put("p_initiator_type", updateConnectivityFormReq.getInitiatorType());

		try {

			List<Long> connectivityResp = jdbcTemplateConnectivityForm.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("tag_id")));
			logger.debug("Record updated successfully.");

			return connectivityResp;

		} catch (Exception e) { // NOSONAR
			logger.error(
					"Exception occured while interacting with database, calling fn_update_connectivity_form: {} {}",
					e.getMessage(), e);
			throw new Exception(e); // NOSONAR
		}
	}

	public List<Long> updateConnectivityFormStatusMultipleRepo(ConnectivityStatusReq connectivityStatus)
			throws Exception { // NOSONAR
		logger.debug("Calling db function fn_connectivity_form_status_multiple with parameter(s): -{}",
				connectivityStatus);

		final String query = "SELECT * FROM fn_connectivity_form_status_multiple(:p_form_nos,:p_logged_in_user_id,:p_comment,:p_indicator,:p_initiator_type)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_nos", connectivityStatus.getFormNos());
		if (StringUtils.isEmpty(connectivityStatus.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(connectivityStatus.getLoggedInUserId(), Constant.SALT_AES));
		}
		params.put("p_comment", connectivityStatus.getComment());
		params.put("p_indicator", connectivityStatus.getIndicator());
		params.put("p_initiator_type", connectivityStatus.getInitiatorType());
		try {
			List<Long> updateConnectivityFormResp = jdbcTemplateConnectivityForm.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("ret_val")));

			logger.debug("Record updated successfully.");

			return updateConnectivityFormResp;

		} catch (Exception e) { // NOSONAR
			logger.error(
					"Exception occured while interacting with database, calling fn_connectivity_form_status_multiple: {} {}",
					e.getMessage(), e);
			throw new Exception(e); // NOSONAR
		}
	}

	public List<Long> updateConnectivityStatusRepo(ConnectivityStatusReq connectivityStatus) throws Exception { // NOSONAR

		logger.debug("Calling db function fn_connectivity_form_status with parameter(s): -{}", connectivityStatus);

		final String query = "SELECT * FROM fn_connectivity_form_status(:p_form_no,:p_logged_in_user_id,:p_comment,:p_indicator,:p_initiator_type)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", connectivityStatus.getFormNo());
		if (StringUtils.isEmpty(connectivityStatus.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(connectivityStatus.getLoggedInUserId(), Constant.SALT_AES));
		}
		params.put("p_comment", connectivityStatus.getComment());
		params.put("p_indicator", connectivityStatus.getIndicator());
		params.put("p_initiator_type", connectivityStatus.getInitiatorType());

		try {
			List<Long> updateConnectivityFormResp = jdbcTemplateConnectivityForm.query(query, params,
					(rs, rowNum) -> Long.valueOf(

							rs.getLong("_tag_id")

					));

			logger.debug("Record updated successfully.");

			return updateConnectivityFormResp;

		} catch (Exception e) { // NOSONAR
			logger.error(
					"Exception occured while interacting with database, calling fn_connectivity_form_status: {} {}",
					e.getMessage(), e);
			throw new Exception(e); // NOSONAR
		}
	}

	public List<FormCopyResponse> copyConnectivityFormDetail(CopyConnectivityFormReq copyConnectivityFormReq)
			throws Exception { // NOSONAR
		logger.debug("Calling db function fn_copy_connectivity_form with parameter(s): -{}", copyConnectivityFormReq);

		final String query = "SELECT * FROM fn_copy_connectivity_form(:p_form_no,:p_form_id,:p_initiated_by,:p_initiator_type)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_form_no", copyConnectivityFormReq.getFormNo());
		params.put("p_form_id", copyConnectivityFormReq.getFormId());
		params.put("p_initiated_by", copyConnectivityFormReq.getInitiatedBy());
		params.put("p_initiator_type", copyConnectivityFormReq.getInitiatorType());

		try {

			List<FormCopyResponse> copyConnectivityResp = jdbcTemplateConnectivityForm.query(query, params,
					(rs, rowNum) -> new FormCopyResponse(rs.getLong("tag_id"), rs.getString("form_name")));
			logger.debug("Record insered successfully.");

			return copyConnectivityResp;

		} catch (Exception e) { // NOSONAR
			logger.error("Exception occured while interacting with database, calling fn_copy_connectivity_form: {} {}",
					e.getMessage(), e);
			throw new Exception(e); // NOSONAR
		}
	}

	public List<GetConnectivityApprovalStatusResp> getConnectivityFormRouting(Long formNo) throws Exception { // NOSONAR

		logger.debug("Calling db function fn_get_connectivity_form_routing with parameter(s): -{}", formNo);

		final String query = "SELECT * FROM fn_get_connectivity_form_routing(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);

		try {
			List<GetConnectivityApprovalStatusResp> approvalStatusList = jdbcTemplateConnectivityForm.query(query,
					params,
					(rs, rowNum) -> new GetConnectivityApprovalStatusResp(rs.getLong("id"), rs.getLong("form_no"),
							rs.getLong("route_detail_id"), rs.getLong("approver_id"), rs.getString("approver_name"),
							rs.getInt("rank"), rs.getString("approval_status"), rs.getString("approval_status_abbrev"),
							rs.getLong("form_progress_approver"), rs.getLong("form_progress_alternate"),
							rs.getInt("form_progress_status"), rs.getString("status_updated_on")));

			logger.debug("Record fetched successfully.");
			return approvalStatusList;

		} catch (Exception e) { // NOSONAR
			logger.error("Exception occurred while interacting with database, calling fn_get_connectivity_form_routing",
					e);
			throw new Exception("Failed to fetch Connectivity form routing details", e); // NOSONAR
		}
	}

	public List<Long> getDefaultApproverId(GetConnectivityFormReq getConnectivityFormReq) throws Exception { // NOSONAR
		logger.debug("Calling db function fn_get_default_approver_id with parameter(s): -{} ", getConnectivityFormReq);

		final String query = "SELECT * FROM fn_get_default_approver_id(:p_loggedin_user_id)";

		Map<String, Object> params = new HashMap<>();
		if (StringUtils.isEmpty(getConnectivityFormReq.getLoggedInUserId())) {
			params.put("p_loggedin_user_id", 0);
		} else {
			params.put("p_loggedin_user_id",
					AES.decrypt(getConnectivityFormReq.getLoggedInUserId(), Constant.SALT_AES));
		}
		try {
			List<Long> connectivityForm = jdbcTemplateConnectivityForm.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("default_approver_id")));

			logger.debug("Record fetched successfully.");

			return connectivityForm;

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occured while interacting with database, calling fn_get_default_approver_id: {} {}",
					e.getMessage(), e);
			throw new Exception(e); // NOSONAR
		}
	}

}
