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

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.model.request.AllAttchFileReq;
import com.form.approval.routing.model.request.BudgetTransferStatusReq;
import com.form.approval.routing.model.request.CopyBudgetTransferFormReq;
import com.form.approval.routing.model.request.GetBudgetTransferFormReq;
import com.form.approval.routing.model.request.UpdateBudgetTransferFormReq;
import com.form.approval.routing.response.AttachFileResp;
import com.form.approval.routing.response.BudgetTransferDocResp;
import com.form.approval.routing.response.FormCopyResponse;
import com.form.approval.routing.response.GetBudgetApprovalStatusResp;
import com.form.approval.routing.response.GetBudgetTransferFormDetailResp;
import com.form.approval.routing.response.GetBudgetTransferFormInfoResp;
import com.form.approval.routing.response.GetBudgetTransferFormResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Repository
public class BudgetTransferFormRepo {
	private final Logger logger = LogManager.getLogger(BudgetTransferFormRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplateBudgetTransfer;
	private Utility utility;

	@Autowired
	public BudgetTransferFormRepo(final NamedParameterJdbcTemplate jdbcTemplate,
			@Qualifier("dev-jcboebudgettransfer-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateBudgetTransfer,
			Utility utility) {
		this.jdbcTemplateBudgetTransfer = jdbcTemplateBudgetTransfer;
		this.utility = utility;
	}

	public List<GetBudgetTransferFormResp> getBudgetTransferForm(GetBudgetTransferFormReq getBudgetTransferFormReq)
			throws SQLException {
		logger.debug("Calling db function fn_get_budgettransfer_form .");

		final String query = "SELECT * FROM fn_get_budgettransfer_form(:p_form_no,:p_pagesize,:p_pagenumber,:p_user_id,:p_approver_ids,:p_callfrom,:p_route_no,:p_form_id,:p_title,:p_search_user_id,:p_status_abbrev,:p_routed_approver_id,:p_search_date_for,:p_start_date,:p_end_date)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", getBudgetTransferFormReq.getFormNo());
		params.put("p_pagesize", getBudgetTransferFormReq.getPageSize());
		params.put("p_pagenumber", getBudgetTransferFormReq.getPageNumber());
		params.put("p_user_id", getBudgetTransferFormReq.getUserId());
		params.put("p_approver_ids", getBudgetTransferFormReq.getAlternateApproverIds());
		params.put("p_callfrom", getBudgetTransferFormReq.getCallFrom());
		params.put("p_route_no", getBudgetTransferFormReq.getRouteNo());
		params.put("p_form_id", getBudgetTransferFormReq.getFormId());
		params.put("p_title", getBudgetTransferFormReq.getTitle());
		params.put("p_search_user_id", getBudgetTransferFormReq.getSearchUserId());
		params.put("p_status_abbrev", getBudgetTransferFormReq.getStatusAbbrev());
		params.put("p_routed_approver_id", getBudgetTransferFormReq.getRoutedApproverId());
		params.put("p_search_date_for", getBudgetTransferFormReq.getSearchDateFor());
		params.put("p_start_date", getBudgetTransferFormReq.getStartDate());
		params.put("p_end_date", getBudgetTransferFormReq.getEndDate());
		try {
			List<GetBudgetTransferFormResp> budgettransferForm = jdbcTemplateBudgetTransfer.query(query, params,
					(rs, rowNum) -> new GetBudgetTransferFormResp(

							rs.getLong("form_no"), rs.getLong("form_id"), rs.getLong("route_no"),
							rs.getString("form_type"), rs.getString("title"), rs.getString("summary"),
							rs.getInt("initiated_by"), rs.getString("initiated_by_name"), rs.getString("status_abbrev"),
							rs.getString("status"), rs.getString("submitted_datetime"),
							rs.getString("previous_review_datetime"), rs.getString("received_datetime"),
							rs.getString("finalize_datetime")));

			logger.debug("Record fetched successfully.");

			return budgettransferForm;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_budgettransfer_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<GetBudgetTransferFormInfoResp> getBudgetTransferFormInfo(long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_budgettransfer_form_info .");

		final String query = "SELECT * FROM fn_get_budgettransfer_form_info(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<GetBudgetTransferFormInfoResp> budgettransferForm = jdbcTemplateBudgetTransfer.query(query, params,
					(rs, rowNum) -> new GetBudgetTransferFormInfoResp(

							rs.getLong("form_no"), rs.getLong("route_no"), rs.getLong("form_id"),
							rs.getString("form_type"), rs.getString("form_abbrev"), rs.getString("form_title"),
							rs.getLong("route_id"), rs.getString("route_name"), rs.getString("budget_trasfer_dt"),
							rs.getInt("cost_center"), rs.getString("location_name"), rs.getString("requestor"),
							rs.getString("Justification"), rs.getInt("initiated_by"), rs.getString("initiated_by_name"),
							rs.getString("intitiated_on"), rs.getLong("current_holder"), rs.getString("form_status"),
							rs.getString("form_status_name"), rs.getString("fund_status"),
							rs.getString("fund_status_name"), rs.getString("resubmitted_status"),
							rs.getString("updated_on"), rs.getString("finalized_datetime"),
							rs.getString("previous_review_datetime"), rs.getString("received_datetime"),
							rs.getString("rejection_reason")));

			logger.debug("Record fetched successfully.");

			return budgettransferForm;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_budgettransfer_form_info: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> getBudgetTransferFormCount(GetBudgetTransferFormReq getBudgetTransferFormReq)
			throws SQLException {
		logger.debug("Calling db function fn_get_budgettransfer_form_count with parameter(s): -{}",
				getBudgetTransferFormReq);

		final String query = "SELECT * FROM fn_get_budgettransfer_form_count(:p_form_no,:p_user_id,:p_approver_ids,:p_callfrom,:p_route_no,:p_form_id,:p_title,:p_search_user_id,:p_status_abbrev,:p_routed_approver_id,:p_search_date_for,:p_start_date,:p_end_date)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", getBudgetTransferFormReq.getFormNo());
		params.put("p_user_id", getBudgetTransferFormReq.getUserId());
		params.put("p_approver_ids", getBudgetTransferFormReq.getAlternateApproverIds());
		params.put("p_callfrom", getBudgetTransferFormReq.getCallFrom());
		params.put("p_route_no", getBudgetTransferFormReq.getRouteNo());
		params.put("p_form_id", getBudgetTransferFormReq.getFormId());
		params.put("p_title", getBudgetTransferFormReq.getTitle());
		params.put("p_search_user_id", getBudgetTransferFormReq.getSearchUserId());
		params.put("p_status_abbrev", getBudgetTransferFormReq.getStatusAbbrev());
		params.put("p_routed_approver_id", getBudgetTransferFormReq.getRoutedApproverId());
		params.put("p_search_date_for", getBudgetTransferFormReq.getSearchDateFor());
		params.put("p_start_date", getBudgetTransferFormReq.getStartDate());
		params.put("p_end_date", getBudgetTransferFormReq.getEndDate());

		try {
			List<Long> budgetTransferResp = jdbcTemplateBudgetTransfer.query(query, params,
					(rs, rowNum) -> Long.valueOf(

							rs.getLong("count")

					));

			logger.debug("Record updated successfully.");

			return budgetTransferResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_budgettransfer_form_count: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<GetBudgetTransferFormDetailResp> getBudgetTransferFormDetail(long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_budgettransfer_form_detail .");

		final String query = "SELECT * FROM fn_get_budgettransfer_form_detail(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<GetBudgetTransferFormDetailResp> budgettransferFormDetail = jdbcTemplateBudgetTransfer.query(query,
					params,
					(rs, rowNum) -> new GetBudgetTransferFormDetailResp(rs.getLong("id"), rs.getLong("form_no"),
							rs.getString("account"), rs.getString("description"),
							String.format("%.2f", rs.getDouble("ac_balance")),
							String.format("%.2f", rs.getDouble("from_amount")),
							String.format("%.2f", rs.getDouble("to_amount"))));

			logger.debug("Record fetched successfully.");

			return budgettransferFormDetail;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_budgettransfer_form_detail: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateBudgetTransferForm(UpdateBudgetTransferFormReq updateBudgetTransferFormReq)
			throws SQLException, JsonProcessingException {
		logger.debug("Calling db function fn_update_budgettransfer_form .");

		final String query = "SELECT * FROM fn_update_budgettransfer_form(:p_indicator,:p_form_no,:p_form_id,:p_form_title,:p_route_id,:p_budget_trasfer_dt,:p_cost_center,:p_requestor,:p_justification,:p_initiated_by,:p_form_status,:p_fund_status,:p_budget_transfer_detail_xml_string)";

		Map<String, Object> params = new HashMap<>();
		String updateBudgetTransferData = utility
				.stringToXmlFormat(updateBudgetTransferFormReq.getBudgetTransferList());
		updateBudgetTransferData = updateBudgetTransferData.replace("ArrayList", "BudgetTransferDetails")
				.replace("item", "BudgetTransferDetail");
		params.put("p_indicator", updateBudgetTransferFormReq.getIndicator());
		params.put("p_form_no", updateBudgetTransferFormReq.getFormNumber());
		params.put("p_form_id", updateBudgetTransferFormReq.getFormId());
		params.put("p_form_title", updateBudgetTransferFormReq.getFormTitle());
		params.put("p_route_id", updateBudgetTransferFormReq.getRouteId());
		params.put("p_budget_trasfer_dt", updateBudgetTransferFormReq.getBudgetTrasferDt());
		params.put("p_cost_center", updateBudgetTransferFormReq.getCostCenter());
		params.put("p_requestor", updateBudgetTransferFormReq.getRequestor());
		params.put("p_justification", updateBudgetTransferFormReq.getJustification());
		params.put("p_initiated_by", updateBudgetTransferFormReq.getInitiatedBy());
		params.put("p_form_status", updateBudgetTransferFormReq.getFormStatus());
		params.put("p_fund_status", updateBudgetTransferFormReq.getFundStatus());
		params.put("p_budget_transfer_detail_xml_string", updateBudgetTransferData);

		try {

			List<Long> budgetTransferResp = jdbcTemplateBudgetTransfer.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("tag_id")));
			logger.debug("Record updated successfully.");

			return budgetTransferResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_update_budgettransfer_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<FormCopyResponse> copyBudgetTransferFormDetail(CopyBudgetTransferFormReq copyBudgetTransferFormReq)
			throws SQLException {
		logger.debug("Calling db function fn_copy_budget_transfer_form .");

		final String query = "SELECT * FROM fn_copy_budget_transfer_form(:p_form_no,:p_form_id,:p_initiated_by)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_form_no", copyBudgetTransferFormReq.getFormNo());
		params.put("p_form_id", copyBudgetTransferFormReq.getFormId());
		params.put("p_initiated_by", copyBudgetTransferFormReq.getInitiatedBy());

		try {

			List<FormCopyResponse> copyBudgetTransferResp = jdbcTemplateBudgetTransfer.query(query, params,
					(rs, rowNum) -> new FormCopyResponse(rs.getLong("tag_id"), rs.getString("form_name")));
			logger.debug("Record insered successfully.");

			return copyBudgetTransferResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_copy_budget_transfer_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<BudgetTransferDocResp> budgetTransferDocument(long id, long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_budget_transfer_document.");

		final String query = "SELECT * FROM fn_get_budget_transfer_document(:p_id,:p_form_no)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_id", id);
		params.put("p_form_no", formNo);

		try {

			List<BudgetTransferDocResp> budgettransferFormDoc = jdbcTemplateBudgetTransfer.query(query, params,
					(rs, rowNum) -> new BudgetTransferDocResp(

							rs.getLong("id"), rs.getLong("form_no"), rs.getString("original_file_name"),
							rs.getString("original_file_extn"), rs.getDouble("original_file_size"),
							rs.getString("encrypted_file_guid"), rs.getString("file_storage_ind"),
							rs.getString("uploaded_on"), rs.getLong("uploaded_by"), rs.getString("uploaded_by_name")));

			logger.debug("Record fetched successfully.");

			return budgettransferFormDoc;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_budget_transfer_document: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateBudgetTransferStatusRepo(BudgetTransferStatusReq budgetTransferStatus) throws SQLException {

		logger.debug("Calling db function fn_budget_transfer_form_status.");

		final String query = "SELECT * FROM fn_budget_transfer_form_status(:p_form_no,:p_form_id,:p_logged_in_user_id,:p_fund_status,:p_comment,:p_indicator)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", budgetTransferStatus.getFormNo());
		params.put("p_form_id", budgetTransferStatus.getFormId());
		if (StringUtils.isEmpty(budgetTransferStatus.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(budgetTransferStatus.getLoggedInUserId(), Constant.SALT_AES));
		}
		params.put("p_fund_status", budgetTransferStatus.getFundStatus());
		params.put("p_comment", budgetTransferStatus.getComment());
		params.put("p_indicator", budgetTransferStatus.getIndicator());
		try {
			List<Long> updateBudgetTransferFormResp = jdbcTemplateBudgetTransfer.query(query, params,
					(rs, rowNum) -> Long.valueOf(

							rs.getLong("_tag_id")

					));

			logger.debug("Record updated successfully.");

			return updateBudgetTransferFormResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_budget_transfer_form_status: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateBudgetTransferFormStatusMultipleRepo(BudgetTransferStatusReq budgetTransferStatusReq)
			throws SQLException {
		logger.debug("Calling db function fn_budget_transfer_form_status_multiple.");

		final String query = "SELECT * FROM fn_budget_transfer_form_status_multiple(:p_form_nos,:p_form_id,:p_logged_in_user_id,:p_fund_status,:p_comment,:p_indicator)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_nos", budgetTransferStatusReq.getFormNos());
		params.put("p_form_id", budgetTransferStatusReq.getFormId());
		if (StringUtils.isEmpty(budgetTransferStatusReq.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id",
					AES.decrypt(budgetTransferStatusReq.getLoggedInUserId(), Constant.SALT_AES));
		}
		params.put("p_fund_status", budgetTransferStatusReq.getFundStatus());
		params.put("p_comment", budgetTransferStatusReq.getComment());
		params.put("p_indicator", budgetTransferStatusReq.getIndicator());

		try {
			List<Long> updateActionFormResp = jdbcTemplateBudgetTransfer.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("ret_val")));

			logger.debug("Record updated successfully.");

			return updateActionFormResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_update_action_form_status_multiple: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<GetBudgetApprovalStatusResp> getBudgetTransferFormRouting(Long formNo) throws SQLException {

		logger.debug("Calling db function fn_get_budget_transfer_routing.");

		final String query = "SELECT * FROM fn_get_budget_transfer_routing(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);

		try {
			List<GetBudgetApprovalStatusResp> approvalStatusList = jdbcTemplateBudgetTransfer.query(query, params,
					(rs, rowNum) -> new GetBudgetApprovalStatusResp(rs.getLong("id"), rs.getLong("form_no"),
							rs.getLong("route_detail_id"), rs.getLong("approver_id"), rs.getString("approver_name"),
							rs.getInt("rank"), rs.getString("approval_status"), rs.getString("approval_status_abbrev"),
							rs.getString("fund_status"), rs.getInt("notification"),
							rs.getLong("form_progress_approver"), rs.getLong("form_progress_alternate"),
							rs.getInt("form_progress_status"), rs.getString("status_updated_on")));

			logger.debug("Record fetched successfully.");
			return approvalStatusList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_budget_transfer_routing",
					e);
			throw new SQLException("Failed to fetch action form routing details", e);
		}
	}

	public List<AttachFileResp> getBudetAttachReport(AllAttchFileReq allAttchFileReq) throws SQLException {

		logger.debug("Calling db function fn_get_all_budget_attach_report.");

		final String query = "SELECT * FROM fn_get_all_budget_attach_report(:p_form_status,:p_start_fiz_date,:p_end_fiz_date,:p_form_id,:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_status", allAttchFileReq.getFormStatus());
		params.put("p_start_fiz_date", allAttchFileReq.getStartFinalizedDate());
		params.put("p_end_fiz_date", allAttchFileReq.getEndFinalizedDate());
		params.put("p_form_id", allAttchFileReq.getFormId());
		params.put("p_form_no", allAttchFileReq.getFormNo());
		try {
			List<AttachFileResp> attachFileList = jdbcTemplateBudgetTransfer.query(query, params,
					(rs, rowNum) -> new AttachFileResp(rs.getLong("id"), rs.getLong("form_id"), rs.getLong("form_no"),
							rs.getString("file_name"), rs.getString("file_indicator"),
							rs.getString("original_file_extn"), rs.getString("encrypted_file_guid"),
							rs.getString("modified_file_name"), rs.getInt("document_type")));

			logger.debug("Record fetched successfully.");
			return attachFileList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_all_budget_attach_report",
					e);
			throw new SQLException("Failed to fetch action form routing details", e);
		}
	}

	public List<UserResponse> getBulkUserList(String userType, String approverIds) throws SQLException {
		logger.debug("Calling db function fn_get_bulk_user_list with parameter(s): -{}", userType);

		final String query = "SELECT * FROM fn_get_bulk_user_list(:p_user_type,:p_approver_ids)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_user_type", userType);
		params.put("p_approver_ids", approverIds);

		try {
			List<UserResponse> userDetailsResp = jdbcTemplateBudgetTransfer.query(query, params,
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
}
