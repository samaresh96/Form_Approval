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

import com.form.approval.routing.model.request.ActionFormReportReq;
import com.form.approval.routing.model.request.BudgetTransferReportReq;
import com.form.approval.routing.model.request.ExtraCompReportReq;
import com.form.approval.routing.model.request.PersonnelReportReq;
import com.form.approval.routing.response.ActionFormReportResp;
import com.form.approval.routing.response.BudgetTransferRespReportResp;
import com.form.approval.routing.response.ExtraCompReportResp;
import com.form.approval.routing.response.ExtracompReportFormNo;
import com.form.approval.routing.response.ExtracompSummaryReport;
import com.form.approval.routing.response.PersonnelReportResp;

@Repository
public class ReportRepo {
	private final Logger logger = LogManager.getLogger(ReportRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplateActionForm;
	private NamedParameterJdbcTemplate jdbcTemplateBudgetTransfer;

	@Autowired
	public ReportRepo(
			@Qualifier("dev-jcboeactionform-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateActionForm,
			@Qualifier("dev-jcboebudgettransfer-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateBudgetTransfer) {

		this.jdbcTemplateActionForm = jdbcTemplateActionForm;
		this.jdbcTemplateBudgetTransfer = jdbcTemplateBudgetTransfer;
	}

	public List<PersonnelReportResp> getPersonnelReport(PersonnelReportReq personnelReportReq) throws SQLException {
		logger.debug("Calling db function fn_get_personnel_report with parameter(s) := {}.", personnelReportReq);

		final String query = "SELECT * FROM fn_get_personnel_report(:p_form_status,:p_select_type,:p_start_date,:p_end_date,:p_finalized)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_status", personnelReportReq.getFormStatus());
		params.put("p_select_type", personnelReportReq.getReportType());
		params.put("p_start_date", personnelReportReq.getStartDate());
		params.put("p_end_date", personnelReportReq.getEndDate());
		params.put("p_finalized", personnelReportReq.isFinalized());
		try {
			List<PersonnelReportResp> personnelReport = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new PersonnelReportResp(rs.getString("name"), rs.getString("emp_position"),
							rs.getString("location"), rs.getString("effective_date"), rs.getString("salary"),
							rs.getString("funding_source"), rs.getString("action_item")));

			logger.debug("Record fetched successfully.");

			return personnelReport;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_personnel_report function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<ActionFormReportResp> getActionFormReport(ActionFormReportReq actionFormReportReq) throws SQLException {
		logger.debug("Calling db function fn_get_action_form_report with parameter(s) := {}.", actionFormReportReq);

		final String query = "SELECT * FROM fn_get_action_form_report(:p_form_status,:p_form_id,:p_start_date,:p_end_date)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_status", actionFormReportReq.getFormStatus());
		params.put("p_form_id", actionFormReportReq.getFormId());
		params.put("p_start_date", actionFormReportReq.getStartDate());
		params.put("p_end_date", actionFormReportReq.getEndDate());
		try {
			List<ActionFormReportResp> actionFormReport = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new ActionFormReportResp(

							rs.getString("af_type"), rs.getLong("af_no"), rs.getLong("routing_no"),
							rs.getString("submit_user"), rs.getString("submit_date_time"),
							rs.getString("finalized_date_time"), rs.getString("af_desc"), rs.getString("af_status"),
							rs.getLong("af_attch")));

			logger.debug("Record fetched successfully.");

			return actionFormReport;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_action_form_report function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<BudgetTransferRespReportResp> getBudgetTransferReport(BudgetTransferReportReq budgetTransferReportReq)
			throws SQLException {
		logger.debug("Calling db function fn_get_budget_transfer_report with parameter(s) := {}.",
				budgetTransferReportReq);

		final String query = "SELECT * FROM fn_get_budget_transfer_report(:p_form_status,:p_form_id,:p_start_finalized_date,:p_end_finalized_date)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_status", budgetTransferReportReq.getFormStatus());
		params.put("p_form_id", budgetTransferReportReq.getFormId());
		params.put("p_start_finalized_date", budgetTransferReportReq.getStartFinalizedDate());
		params.put("p_end_finalized_date", budgetTransferReportReq.getEndFinalizedDate());
		try {
			List<BudgetTransferRespReportResp> budgetTransferReport = jdbcTemplateBudgetTransfer.query(query, params,
					(rs, rowNum) -> new BudgetTransferRespReportResp(

							rs.getString("formtype"), rs.getString("id"), rs.getString("title"),
							rs.getString("justification"), rs.getString("accountnumber"),
							rs.getString("accountdescription"), rs.getString("fromamount"), rs.getString("toamount")));

			logger.debug("Record fetched successfully.");

			return budgetTransferReport;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_budget_transfer_report function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<ExtraCompReportResp> getExtraCompReport(ExtraCompReportReq extraCompReportReq) throws SQLException {
		logger.debug("Calling db function fn_get_extracomp_detail_report with parameter(s) := {}.", extraCompReportReq);

		final String query = "SELECT * FROM fn_get_extracomp_detail_report(:p_form_status,:p_start_date,:p_end_date)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_status", extraCompReportReq.getFormStatus());
		params.put("p_start_date", extraCompReportReq.getStartDate());
		params.put("p_end_date", extraCompReportReq.getEndDate());
		try {
			List<ExtraCompReportResp> extraCompReport = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new ExtraCompReportResp(

							rs.getString("formno"), rs.getString("typeofcompensation"), rs.getString("lastname"),
							rs.getString("firstname"), rs.getString("employeeid"), rs.getString("position"),
							rs.getString("location"), rs.getString("effectiveDateStart"),
							rs.getString("effectiveDateEnd"), rs.getString("hours"), rs.getString("hourlyCompensation"),
							rs.getString("totalCompensation"), rs.getString("fundingsource"),
							rs.getString("programname"), rs.getString("status"), rs.getString("finalizeddatetime"),
							rs.getString("submittedby")));

			logger.debug("Record fetched successfully.");

			return extraCompReport;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_extracomp_detail_report function call : {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<ExtracompSummaryReport> getExtraCompSummaryReport(ExtraCompReportReq extraCompReportReq)
			throws SQLException {
		logger.debug("Calling db function fn_get_extracomp_summary_report with parameter(s):= {}.", extraCompReportReq);

		final String query = "SELECT * FROM fn_get_extracomp_summary_report(:p_form_no,:p_form_status,:p_start_date,:p_end_date)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", extraCompReportReq.getFormNumber());
		params.put("p_form_status", extraCompReportReq.getFormStatus());
		params.put("p_start_date", extraCompReportReq.getStartDate());
		params.put("p_end_date", extraCompReportReq.getEndDate());
		try {
			List<ExtracompSummaryReport> extraCompReport = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new

					ExtracompSummaryReport(rs.getString("name"), rs.getString("employeeid"), rs.getString("position"),
							rs.getString("location_code"), rs.getString("location"), rs.getString("effectiveDate"),
							rs.getString("salary"), rs.getString("fundingsource"), rs.getString("submittedby"))

			);

			logger.debug("Record fetched successfully.");

			return extraCompReport;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_extracomp_summary_report function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<ExtracompReportFormNo> getExtraCompFormNoSummaryReport(ExtraCompReportReq extraCompReportReq)
			throws SQLException {
		logger.debug("Calling db function fn_get_extracomp_formno_summary_report with parameter(s) := {}.",
				extraCompReportReq);

		final String query = "SELECT * FROM fn_get_extracomp_formno_summary_report(:p_form_status,:p_start_date,:p_end_date)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_status", extraCompReportReq.getFormStatus());
		params.put("p_start_date", extraCompReportReq.getStartDate());
		params.put("p_end_date", extraCompReportReq.getEndDate());
		try {
			List<ExtracompReportFormNo> extraCompReport = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new ExtracompReportFormNo(rs.getLong("form_no"), rs.getString("location_code"))

			);

			logger.debug("Record fetched successfully.");

			return extraCompReport;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database for fn_get_extracomp_formno_summary_report function call: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

}
