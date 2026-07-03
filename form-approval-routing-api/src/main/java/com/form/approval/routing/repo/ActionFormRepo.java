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
import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.ActionFormRequestParams;
import com.form.approval.routing.model.request.AllAttchFileReq;
import com.form.approval.routing.model.request.CopyActionFormReq;
import com.form.approval.routing.model.request.UpdateActionFormReq;
import com.form.approval.routing.model.request.UpdateTravelFormReq;
import com.form.approval.routing.response.AFCommentDataResp;
import com.form.approval.routing.response.ActionForm;
import com.form.approval.routing.response.ActionFormData;
import com.form.approval.routing.response.ActionFormDetailsResp;
import com.form.approval.routing.response.AttachFileResp;
import com.form.approval.routing.response.ContractDetail;
import com.form.approval.routing.response.ExtracompDetail;
import com.form.approval.routing.response.FormCopyResponse;
import com.form.approval.routing.response.GetActionFormApprovalStatusResp;
import com.form.approval.routing.response.GetContractFormDetailsResp;
import com.form.approval.routing.response.GetPurchasingFormDetailsResp;
import com.form.approval.routing.response.GetPurchasingFormResp;
import com.form.approval.routing.response.GrantDetail;
import com.form.approval.routing.response.PaymentDetail;
import com.form.approval.routing.response.PersonalFormResponse;
import com.form.approval.routing.response.PurchasingDetail;
import com.form.approval.routing.response.TravelDetail;
import com.form.approval.routing.response.TravelFormDetails;
import com.form.approval.routing.response.TravelFormInfoResp;
import com.form.approval.routing.response.UpdateActionFormStatus;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Repository
public class ActionFormRepo {

	private final Logger logger = LogManager.getLogger(ActionFormRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplateActionForm;
	private Utility utility;

	@Autowired
	public ActionFormRepo(final NamedParameterJdbcTemplate jdbcTemplate,
			@Qualifier("dev-jcboeactionform-named-param-jdbc-template") NamedParameterJdbcTemplate jdbcTemplateActionForm,
			Utility utility) {
		this.jdbcTemplateActionForm = jdbcTemplateActionForm;
		this.utility = utility;
	}

	public List<GetPurchasingFormResp> getPurchasingForm(Long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_purchasing_form .");

		final String query = "SELECT * FROM fn_get_purchasing_form(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<GetPurchasingFormResp> formPurchasing = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new GetPurchasingFormResp(

							rs.getLong("form_no"), rs.getLong("form_id"), rs.getString("form_title"),
							rs.getString("rationale"), rs.getString("recommendation"), rs.getLong("route_id"),
							rs.getLong("organised_by"), rs.getInt("location_id"), rs.getString("resolution_type"),
							rs.getInt("initiated_by"), rs.getString("initiated_by_name"), rs.getString("intitiated_on"),
							rs.getInt("current_holder"), rs.getString("form_status"), rs.getString("fund_status"),
							rs.getString("resubmitted_status"), rs.getString("updated_on")));

			logger.debug("Record fetched successfully");

			return formPurchasing;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_purchasing_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<GetPurchasingFormDetailsResp> getPurchasingFormDetails(Long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_purchasing_form_detail .");

		final String query = "SELECT * FROM fn_get_purchasing_form_detail(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<GetPurchasingFormDetailsResp> formPurchasingDetails = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new GetPurchasingFormDetailsResp(

							rs.getLong("id"), rs.getLong("form_no"), rs.getString("award_item"),
							rs.getString("award_bid"), rs.getString("award_dt"), rs.getDouble("amount"),
							rs.getString("account_no"), rs.getString("loc_service")));

			logger.debug("Record fetched successfully");

			return formPurchasingDetails;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_purchasing_form_detail: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<GetPurchasingFormResp> getContractForm(Long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_contract_form .");

		final String query = "SELECT * FROM fn_get_contract_form(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<GetPurchasingFormResp> formContract = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new GetPurchasingFormResp(

							rs.getLong("form_no"), rs.getLong("form_id"), rs.getString("form_title"),
							rs.getString("rationale"), rs.getString("recommendation"), rs.getLong("route_id"),
							rs.getLong("organised_by"), rs.getInt("location_id"), rs.getString("resolution_type"),
							rs.getInt("initiated_by"), rs.getString("initiated_by_name"), rs.getString("intitiated_on"),
							rs.getInt("current_holder"), rs.getString("form_status"), rs.getString("fund_status"),
							rs.getString("resubmitted_status"), rs.getString("updated_on")));

			logger.debug("Record fetched successfully");

			return formContract;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_contract_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<GetContractFormDetailsResp> getContractFormDetails(Long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_contract_form_detail .");

		final String query = "SELECT * FROM fn_get_contract_form_detail(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<GetContractFormDetailsResp> formContractDetails = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new GetContractFormDetailsResp(

							rs.getLong("id"), rs.getString("company_name"), rs.getString("individual"),
							rs.getInt("contract_period"), rs.getInt("bid_no"), rs.getString("account_no"),
							rs.getDouble("rate"), rs.getDouble("amount")));

			logger.debug("Record fetched successfully.");

			return formContractDetails;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_contract_form_detail: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<PersonalFormResponse> getPersonalFormDetails(long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_personnel_form .");

		final String query = "SELECT * FROM fn_get_personnel_form(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<PersonalFormResponse> formPersonalDetails = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new PersonalFormResponse(rs.getLong("form_no"), rs.getLong("form_id"),
							rs.getLong("route_no"), rs.getString("form_title"), rs.getString("pdf_header"),
							rs.getString("form_abbrev"), rs.getString("rationale"), rs.getString("recommendation"),
							rs.getLong("route_id"), rs.getString("route_name"), rs.getLong("originated_by"),
							rs.getString("originated_by_name"), rs.getInt("location_id"), rs.getString("location_name"),
							rs.getString("resolution_type"), rs.getString("resolution_type_name"),
							rs.getString("p_form_type"), rs.getString("p_form_type_name"), rs.getString("action_item"),
							rs.getString("action_item_name"), rs.getString("emp_name"), rs.getString("emp_id"),
							rs.getString("emp_title"), rs.getString("emp_position_no"), rs.getString("emp_addr"),
							rs.getInt("p_form_month"), rs.getString("p_form_step"), rs.getString("p_form_step_name"),
							rs.getString("old_acc_no"), rs.getString("new_acc_no"), rs.getString("old_upc"),
							rs.getString("new_upc"), rs.getString("salary"), rs.getString("longevity"),
							rs.getString("old_location"), rs.getString("new_location"), rs.getString("pay_location"),
							rs.getString("job_code"), rs.getString("effective_dt"), rs.getLong("initiated_by"),
							rs.getString("initiated_by_name"), rs.getString("intitiated_on"),
							rs.getLong("current_holder"), rs.getString("form_status"), rs.getString("form_status_name"),
							rs.getString("fund_status"), rs.getString("resubmitted_status"), rs.getString("updated_on"),
							rs.getString("appv_comment")));

			logger.debug("Record fetched successfully.");

			return formPersonalDetails;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_personnel_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updatePersonalForm(PersonalFormResponse personalFormResponse) throws SQLException {
		logger.debug("Calling db function fn_update_personnel_form with parameter(s): -{}", personalFormResponse);

		final String query = "SELECT * FROM fn_update_personnel_form(:p_indicator,:p_form_no,:p_form_id"
				+ ",:p_form_title,:p_rationale,:p_recommendation,:p_route_id,:p_organised_by"
				+ ",:p_location_id,:p_resolution_type,:p_p_form_type,:p_action_item,:p_emp_name"
				+ ",:p_emp_id,:p_emp_title,:p_emp_position_no,:p_emp_addr,:p_p_form_month,:p_p_form_step"
				+ ",:p_old_acc_no,:p_new_acc_no,:p_old_upc,:p_new_upc,:p_salary,:p_longevity"
				+ ",:p_old_location,:p_new_location,:p_pay_location,:p_job_code,:p_effective_dt,:p_initiated_by,:p_form_status,:p_logged_in_user_id)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_indicator", personalFormResponse.getIndicator());
		params.put("p_form_no", personalFormResponse.getFormNo());
		params.put("p_form_id", personalFormResponse.getFormId());
		params.put("p_form_title", personalFormResponse.getFormTitle());
		params.put("p_rationale", personalFormResponse.getRationale());
		params.put("p_recommendation", personalFormResponse.getRecommendation());
		params.put("p_route_id", personalFormResponse.getRouteId());
		params.put("p_organised_by", personalFormResponse.getOrganisedBy());
		params.put("p_location_id", personalFormResponse.getLocationId());
		params.put("p_resolution_type", personalFormResponse.getResolutionType());
		params.put("p_p_form_type", personalFormResponse.getpFormType());
		params.put("p_action_item", personalFormResponse.getActionItem());
		params.put("p_emp_name", personalFormResponse.getEmpName());
		params.put("p_emp_id", personalFormResponse.getEmpId());
		params.put("p_emp_title", personalFormResponse.getEmpIitle());
		params.put("p_emp_position_no", personalFormResponse.getEmpPositionNo());
		params.put("p_emp_addr", personalFormResponse.getEmpAddr());
		params.put("p_p_form_month", personalFormResponse.getpFormMonth());
		params.put("p_p_form_step", personalFormResponse.getpFormStep());
		params.put("p_old_acc_no", personalFormResponse.getOldAccNo());
		params.put("p_new_acc_no", personalFormResponse.getNewAccNo());
		params.put("p_old_upc", personalFormResponse.getOldUpc());
		params.put("p_new_upc", personalFormResponse.getNewUpc());
		params.put("p_salary", (personalFormResponse.getSalary()));
		params.put("p_longevity", personalFormResponse.getLongevity());
		params.put("p_old_location", personalFormResponse.getOldLocation());
		params.put("p_new_location", personalFormResponse.getNewLocation());
		params.put("p_pay_location", personalFormResponse.getPayLocation());
		params.put("p_job_code", personalFormResponse.getJobCode());
		params.put("p_effective_dt", personalFormResponse.getEffectiveDt());
		params.put("p_initiated_by", personalFormResponse.getInitiatedBy());
		params.put("p_form_status", personalFormResponse.getFormStatus());
		if (StringUtils.isEmpty(personalFormResponse.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(personalFormResponse.getLoggedInUserId(), Constant.SALT_AES));
		}

		try {

			List<Long> countList = jdbcTemplateActionForm.query(query, params, (rs, rowNum) ->

			Long.valueOf(rs.getLong("tag_id")));

			logger.debug("Record updated successfully.");

			return countList;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_update_personnel_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<TravelFormInfoResp> getTravelForm(long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_travel_form -{}.", formNo);

		final String query = "SELECT * FROM fn_get_travel_form(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<TravelFormInfoResp> formPersonalDetails = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new TravelFormInfoResp(rs.getLong("form_no"), rs.getLong("form_id"),
							rs.getString("form_title"), rs.getString("rationale"), rs.getString("recommendation"),
							rs.getLong("route_id"), rs.getLong("organised_by"), rs.getInt("location_id"),
							rs.getString("resolution_type"), rs.getLong("initiated_by"),
							rs.getString("initiated_by_name"), rs.getString("intitiated_on"),
							rs.getLong("current_holder"), rs.getString("form_status"), rs.getString("fund_status"),
							rs.getString("resubmitted_status"), rs.getString("updated_on")));

			logger.debug("Record fetched successfully.");

			return formPersonalDetails;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_travel_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<TravelFormDetails> getTravelFormDetails(long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_travel_form_detail -{}.", formNo);

		final String query = "SELECT * FROM fn_get_travel_form_detail(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<TravelFormDetails> formPersonalDetails = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new TravelFormDetails(rs.getLong("id"), rs.getLong("form_no"),
							rs.getString("account"), rs.getString("emp_name"), rs.getString("emp_id"),
							rs.getString("travel_to"), rs.getString("travel_from_date"), rs.getString("travel_to_date"),
							rs.getInt("no_of_days"), rs.getDouble("food"), rs.getDouble("milage"),
							rs.getDouble("hotel"), rs.getDouble("amount"), rs.getString("title")));

			logger.debug("Record fetched successfully.");

			return formPersonalDetails;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_travel_form_detail: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateTravelFormDetails(UpdateTravelFormReq updateTravelFormReq) throws SQLException {
		logger.debug("Calling db function fn_update_travel_form with parameter(s): -{}", updateTravelFormReq);

		final String query = "SELECT * FROM fn_update_travel_form(:p_indicator,:p_form_no,:p_form_id,:p_form_title,:p_rationale,:p_recommendation,:p_route_id,:p_organised_by,:p_location_id,:p_resolution_type,:p_initiated_by,:p_form_status,:p_travel_detail_xml_string)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_indicator", updateTravelFormReq.getIndicator());
		params.put("p_form_no", updateTravelFormReq.getFormNo());
		params.put("p_form_id", updateTravelFormReq.getFormId());
		params.put("p_form_title", updateTravelFormReq.getFormTitle());
		params.put("p_rationale", updateTravelFormReq.getRationale());
		params.put("p_recommendation", updateTravelFormReq.getRecommendation());
		params.put("p_route_id", updateTravelFormReq.getRouteId());
		if (StringUtils.isEmpty(updateTravelFormReq.getOrganisedBy())) {
			params.put("p_organised_by", 0);
		} else {
			params.put("p_organised_by", Long.valueOf(updateTravelFormReq.getOrganisedBy()));
		}
		params.put("p_location_id", updateTravelFormReq.getLocationId());
		params.put("p_resolution_type", updateTravelFormReq.getResolutionType());
		if (StringUtils.isEmpty(updateTravelFormReq.getInitiatedBy())) {
			params.put("p_initiated_by", 0);
		} else {
			params.put("p_initiated_by", Long.valueOf(updateTravelFormReq.getInitiatedBy()));
		}
		params.put("p_form_status", updateTravelFormReq.getFormStatus());

		try {
			String travleDetailsXml = utility.stringToXmlFormat(updateTravelFormReq.getTravelFormDetails());
			travleDetailsXml = travleDetailsXml.replace("ArrayList", "travels").replace("item", "travel");

			params.put("p_travel_detail_xml_string", travleDetailsXml);

			List<Long> countList = jdbcTemplateActionForm.query(query, params, (rs, rowNum) ->

			Long.valueOf(rs.getLong("tag_id")));

			logger.debug("Record updated successfully.");

			return countList;

		} catch (DataAccessException | JsonProcessingException e) {
			logger.error("Exception occured while interacting with database, calling fn_update_travel_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<ActionForm> getActionForm(long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_action_form_by_form_no with parameter(s): -{}", formNo);

		final String query = "SELECT * FROM fn_get_action_form_by_form_no(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", Long.valueOf(formNo));

		try {
			List<ActionForm> actionFormList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new ActionForm(rs.getLong("form_no"), rs.getLong("form_id"), rs.getLong("route_no"),
							rs.getString("form_title"), rs.getString("pdf_header"), rs.getString("form_abbrev"),
							rs.getString("form_type"), rs.getString("rationale"), rs.getString("recommendation"),
							rs.getLong("route_id"), rs.getString("route_name"), rs.getLong("originated_by"),
							rs.getString("originated_by_name"), rs.getInt("location_id"), rs.getString("location_name"),
							rs.getString("resolution_type"), rs.getString("resolution_type_name"),
							rs.getString("account_no"), rs.getLong("initiated_by"), rs.getString("initiated_by_name"),
							rs.getString("intitiated_on"), rs.getLong("current_holder"), rs.getString("form_status"),
							rs.getString("form_status_name"), rs.getString("fund_status"),
							rs.getString("fund_status_name"), rs.getString("resubmitted_status"),
							rs.getString("updated_on"), null, null, rs.getString("appv_comment")));

			logger.debug("Record fetched successfully. Total records: {}", actionFormList.size());

			return actionFormList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occurred while interacting with database, calling fn_get_action_form_by_form_no: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<ContractDetail> getContractFormDetailsByFormNo(long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_contract_form_detail .");

		final String query = "SELECT * FROM fn_get_contract_form_detail(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<ContractDetail> formContractDetails = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new ContractDetail(rs.getLong("id"), formNo, rs.getString("company_name"),
							rs.getString("individual"), rs.getString("contract_period"), rs.getString("bid_no"),
							rs.getString("account_no"), rs.getString("rate"), rs.getString("amount")));

			logger.debug("Record fetched successfully.");

			return formContractDetails;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_contract_form_detail: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<ExtracompDetail> getExtraCompFormDetails(long formNo) throws SQLException {
		logger.debug("Calling DB function fn_get_extracomp_form_detail with parameter: {}", formNo);

		final String query = "SELECT * FROM fn_get_extracomp_form_detail(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);

		try {
			List<ExtracompDetail> extracompDetailsList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new ExtracompDetail(rs.getLong("id"), formNo, rs.getString("comp_type"),
							rs.getString("emp_id"), rs.getString("last_name"), rs.getString("first_name"),
							rs.getString("extracomp_position"), rs.getInt("location_ID"), rs.getString("location_code"),
							rs.getString("eff_start_dt"), rs.getString("eff_end_dt"), rs.getDouble("ex_hour"),
							rs.getDouble("hourly_comp"), rs.getDouble("total_comp"), rs.getString("funding_source"),
							rs.getString("program_name"), rs.getString("comp_type_name")));

			logger.debug("ExtraComp form details fetched successfully. Total records: {}", extracompDetailsList.size());
			return extracompDetailsList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_extracomp_form_detail", e);
			throw new SQLException(e);
		}
	}

	public List<GrantDetail> getGrantFormDetails(long formNo) throws SQLException {

		logger.debug("Calling db function fn_get_grant_form_detail with parameter(s): -{}", formNo);

		final String query = "SELECT * FROM fn_get_grant_form_detail(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", Long.valueOf(formNo));
		try {
			List<GrantDetail> grantDetailsList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new GrantDetail(rs.getLong("id"), formNo, rs.getString("fiscal_year"),
							rs.getString("grant_description"), rs.getString("contact_period"),
							rs.getString("grant_amount"), rs.getString("receiving_dept"), rs.getString("account_no")));

			logger.debug("Grant form details fetched successfully. Total records: {}", grantDetailsList.size());

			return grantDetailsList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_grant_form_detail", e);
			throw new SQLException(e);
		}
	}

	public List<PaymentDetail> getPaymentFormDetailsList(long formNo) throws SQLException {

		logger.debug("Calling db function fn_get_payment_from_detail with parameter(s): -{}", formNo);

		final String query = "SELECT * FROM fn_get_payment_from_detail(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);

		try {
			List<PaymentDetail> paymentDetailsList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new PaymentDetail(rs.getLong("id"), formNo, rs.getString("fiscal_year"),
							rs.getString("account_no"), rs.getString("amount"), rs.getString("receipient"),
							rs.getString("note")));

			logger.debug("Payment form details fetched successfully. Total records: {}", paymentDetailsList.size());

			return paymentDetailsList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_payment_from_detail", e);
			throw new SQLException(e);
		}
	}

	public List<PurchasingDetail> getPurchasingFormList(Long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_purchasing_form_detail .");

		final String query = "SELECT * FROM fn_get_purchasing_form_detail(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<PurchasingDetail> formPurchasingDetails = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new PurchasingDetail(

							rs.getLong("id"), rs.getLong("form_no"), rs.getString("award_item"),
							rs.getString("award_bid"), rs.getString("award_dt"), rs.getString("amount"),
							rs.getString("account_no"), rs.getString("loc_service")));

			logger.debug("Record fetched successfully.");

			return formPurchasingDetails;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_purchasing_form_detail: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<TravelDetail> getTravelFormDetailsByFormNo(long formNo) throws SQLException {
		logger.debug("Calling db function fn_get_travel_form_detail -{}.", formNo);

		final String query = "SELECT * FROM fn_get_travel_form_detail(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<TravelDetail> formPersonalDetails = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new TravelDetail(rs.getLong("id"), rs.getLong("form_no"), rs.getString("account"),
							rs.getString("emp_name"), rs.getString("emp_id"), rs.getString("travel_to"),
							rs.getString("travel_from_date"), rs.getString("travel_to_date"), rs.getInt("no_of_days"),
							rs.getString("food"), rs.getString("milage"), rs.getString("hotel"), rs.getString("amount"),
							rs.getString("title")));

			logger.debug("Record fetched successfully.");

			return formPersonalDetails;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_travel_form_detail: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> updateActionForm(ActionForm actionForm) throws SQLException {
		logger.debug("Calling db function fn_update_action_form .");

		final String query = "SELECT * FROM fn_update_action_form(:p_indicator,:p_form_no,:p_form_id,:p_form_title,:p_rationale,:p_recommendation,:p_route_id,:p_organised_by,:p_location_id,:p_resolution_type,:p_account_no,:p_initiated_by,:p_form_status,:p_logged_in_user_id,:p_update_form_info,:p_detail_xml_string)";

		Map<String, Object> params = new HashMap<>();

		String actionFormDetails = getActionFormDetailsData(actionForm);

		params.put("p_indicator", actionForm.getIndicator());
		params.put("p_form_no", actionForm.getFormNo());
		params.put("p_form_id", actionForm.getFormId());
		params.put("p_form_title", actionForm.getFormTitle());
		params.put("p_rationale", actionForm.getRationale());
		params.put("p_recommendation", actionForm.getRecommendation());
		params.put("p_route_id", actionForm.getRouteId());
		params.put("p_organised_by", actionForm.getOrganisedBy());
		params.put("p_location_id", actionForm.getLocationId());
		params.put("p_resolution_type", actionForm.getResolutionType());
		params.put("p_account_no", actionForm.getAccountNo());
		params.put("p_initiated_by", actionForm.getInitiatedBy());
		params.put("p_form_status", actionForm.getFormStatus());
		if (StringUtils.isEmpty(actionForm.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(actionForm.getLoggedInUserId(), Constant.SALT_AES));
		}

		params.put("p_update_form_info", actionForm.isUpdateFormInfo());

		params.put("p_detail_xml_string", actionFormDetails);

		try {

			List<Long> purchaseFormResp = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> Long.valueOf(rs.getLong("_tag_id")

					));
			logger.debug("Record updated successfully.");

			return purchaseFormResp;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_update_action_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public String getActionFormDetailsData(ActionForm getActionFormReq) {
		String detailsXml = "";
		try {
			switch ((int) getActionFormReq.getFormId()) {
			case 3:// -- Travel/Training Form
				detailsXml = getActionFormReq.getTravelDetailList().size() > 0 // NOSONAR
						? utility.stringToXmlFormat(getActionFormReq.getTravelDetailList())
						: "";
				detailsXml = detailsXml.replace("ArrayList", "travels").replace("item", "travel");
				break;
			case 4:// -- Grant/Duration Form
				detailsXml = getActionFormReq.getGrantDetailList().size() > 0 // NOSONAR
						? utility.stringToXmlFormat(getActionFormReq.getGrantDetailList())
						: "";
				detailsXml = detailsXml.replace("ArrayList", "GrantDetails").replace("item", "GrantDetail");
				break;
			case 5:// -- Purchasing Form
				detailsXml = getActionFormReq.getPurchasingDetailList().size() > 0 // NOSONAR
						? utility.stringToXmlFormat(getActionFormReq.getPurchasingDetailList())
						: "";
				detailsXml = detailsXml.replace("ArrayList", "purchasingDetail").replace("item", "purchasing");
				break;
			case 6:// -- Contract Form
				detailsXml = getActionFormReq.getContarctDetailList().size() > 0 // NOSONAR
						? utility.stringToXmlFormat(getActionFormReq.getContarctDetailList())
						: "";
				detailsXml = detailsXml.replace("ArrayList", "ContractDetails").replace("item", "ContractDetail");
				break;
			case 7:// -- Payments Form
				detailsXml = getActionFormReq.getPaymentDetailList().size() > 0 // NOSONAR
						? utility.stringToXmlFormat(getActionFormReq.getPaymentDetailList())
						: "";
				detailsXml = detailsXml.replace("ArrayList", "PaymentDetails").replace("item", "PaymentDetail");
				break;
			case 8:// -- Stipends/Extracomp Form
				detailsXml = getActionFormReq.getExtraCompDetailList().size() > 0 // NOSONAR
						? utility.stringToXmlFormat(getActionFormReq.getExtraCompDetailList())
						: "";
				detailsXml = detailsXml.replace("ArrayList", "ExtracompDetails").replace("item", "ExtracompDetail");
				break;
			default:
				break;
			}

		} catch (JsonProcessingException e) {
			logger.error("Exception occured while parsing the xml data :{}", e.getMessage());
			throw new FormApprovalException("", "");
		}
		return detailsXml;
	}

	public List<ActionFormDetailsResp> getActionFormDetailsRepo(ActionFormRequestParams actionFormRequestParams)
			throws SQLException {
		logger.debug("Calling db function fn_get_all_action_form .");

		final String query = "SELECT * FROM fn_get_all_action_form(:p_form_no,:p_pagesize,:p_pagenumber,:p_user_id,:p_approver_ids,:p_callfrom,:p_route_no,:p_form_id,:p_title,:p_search_user_id,:p_status_abbrev,:p_routed_approver_id,:p_search_date_for,:p_start_date,:p_end_date)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", actionFormRequestParams.getFormNo());
		params.put("p_pagesize", actionFormRequestParams.getPageSize());
		params.put("p_pagenumber", actionFormRequestParams.getPageNumber());
		params.put("p_user_id", actionFormRequestParams.getUserId());
		params.put("p_approver_ids", actionFormRequestParams.getAlternateApproverIds());
		params.put("p_callfrom", actionFormRequestParams.getCallFrom());
		params.put("p_route_no", actionFormRequestParams.getRouteNo());
		params.put("p_form_id", actionFormRequestParams.getFormId());
		params.put("p_title", actionFormRequestParams.getTitle());
		params.put("p_search_user_id", actionFormRequestParams.getSearchUserId());
		params.put("p_status_abbrev", actionFormRequestParams.getStatusAbbrev());
		params.put("p_routed_approver_id", actionFormRequestParams.getRoutedApproverId());
		params.put("p_search_date_for", actionFormRequestParams.getSearchDateFor());
		params.put("p_start_date", actionFormRequestParams.getStartDate());
		params.put("p_end_date", actionFormRequestParams.getEndDate());
		try {
			List<ActionFormDetailsResp> formPurchasing = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new ActionFormDetailsResp(rs.getLong("af_no"), rs.getLong("routing_no"),
							rs.getLong("form_id"), rs.getString("af_type"), rs.getString("af_abbrev"),
							rs.getString("af_title"), rs.getString("af_initiator"), rs.getString("af_status"),
							rs.getString("submitted_datetime"), rs.getString("finalized_datetime"),
							rs.getString("previous_review_datetime"), rs.getString("received_datetime"),
							rs.getLong("current_holder"), rs.getLong("initiated_by"),
							rs.getString("af_status_abbrev")));

			logger.debug("Record fetched successfully.");

			return formPurchasing;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_get_all_action_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Long> getActionFormDetailsRepoCount(ActionFormRequestParams actionFormRequestParams)
			throws SQLException {
		logger.debug("Calling db function fn_get_all_action_form_count with parameter(s): -{}",
				actionFormRequestParams);

		final String query = "SELECT * FROM fn_get_all_action_form_count(:p_form_no,:p_user_id,:p_approver_ids,:p_callfrom,:p_route_no,:p_form_id,:p_title,:p_search_user_id,:p_status_abbrev,:p_routed_approver_id,:p_search_date_for,:p_start_date,:p_end_date)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_form_no", actionFormRequestParams.getFormNo());

		params.put("p_user_id", actionFormRequestParams.getUserId());
		params.put("p_approver_ids", actionFormRequestParams.getAlternateApproverIds());
		params.put("p_callfrom", actionFormRequestParams.getCallFrom());
		params.put("p_route_no", actionFormRequestParams.getRouteNo());
		params.put("p_form_id", actionFormRequestParams.getFormId());
		params.put("p_title", actionFormRequestParams.getTitle());
		params.put("p_search_user_id", actionFormRequestParams.getSearchUserId());
		params.put("p_status_abbrev", actionFormRequestParams.getStatusAbbrev());
		params.put("p_routed_approver_id", actionFormRequestParams.getRoutedApproverId());
		params.put("p_search_date_for", actionFormRequestParams.getSearchDateFor());
		params.put("p_start_date", actionFormRequestParams.getStartDate());
		params.put("p_end_date", actionFormRequestParams.getEndDate());

		try {

			List<Long> countList = jdbcTemplateActionForm.query(query, params, (rs, rowNum) ->

			Long.valueOf(rs.getLong("count")));

			logger.debug("Record updated successfully.");

			return countList;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_get_all_action_form_count: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<FormCopyResponse> copyActionFormRepo(CopyActionFormReq copyActionFormReq) throws SQLException {
		logger.debug("Calling db function fn_copy_action_form.");

		final String query = "SELECT * FROM fn_copy_action_form(:p_form_no,:p_initiated_by)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", copyActionFormReq.getFormNo());
		params.put("p_initiated_by", copyActionFormReq.getInitiatedBy());
		try {
			List<FormCopyResponse> copyActionFormResp = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new FormCopyResponse(rs.getLong("tag_id"), rs.getString("form_name")));

			logger.debug("Record fetched successfully.");

			return copyActionFormResp;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database, calling fn_copy_action_form: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UpdateActionFormStatus> updateActionFormStatusRepo(UpdateActionFormReq updateActionFormReq)
			throws SQLException {
		logger.debug("Calling db function fn_update_action_form_status.");

		final String query = "SELECT * FROM fn_update_action_form_status(:p_form_no,:p_form_id,:p_logged_in_user_id,:p_fund_status,:p_comment,:p_indicator)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", updateActionFormReq.getFormNo());
		params.put("p_form_id", updateActionFormReq.getFormId());
		if (StringUtils.isEmpty(updateActionFormReq.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(updateActionFormReq.getLoggedInUserId(), Constant.SALT_AES));
		}
		params.put("p_fund_status", updateActionFormReq.getFundStatus());
		params.put("p_comment", updateActionFormReq.getComment());
		params.put("p_indicator", updateActionFormReq.getIndicator());

		try {
			List<UpdateActionFormStatus> updateActionFormResp = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new UpdateActionFormStatus(

							rs.getLong("_tag_id"), rs.getString("result")

					));

			logger.debug("Record updated successfully.");

			return updateActionFormResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_update_action_form_status: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<UpdateActionFormStatus> updateActionFormStatusMultipleRepo(UpdateActionFormReq updateActionFormReq)
			throws SQLException {
		logger.debug("Calling db function fn_update_action_form_status_multiple.");

		final String query = "SELECT * FROM fn_update_action_form_status_multiple(:p_form_nos,:p_form_id,:p_logged_in_user_id,:p_fund_status,:p_comment,:p_indicator)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_nos", updateActionFormReq.getFormNos());
		params.put("p_form_id", updateActionFormReq.getFormId());
		if (StringUtils.isEmpty(updateActionFormReq.getLoggedInUserId())) {
			params.put("p_logged_in_user_id", 0);
		} else {
			params.put("p_logged_in_user_id", AES.decrypt(updateActionFormReq.getLoggedInUserId(), Constant.SALT_AES));
		}
		params.put("p_fund_status", updateActionFormReq.getFundStatus());
		params.put("p_comment", updateActionFormReq.getComment());
		params.put("p_indicator", updateActionFormReq.getIndicator());

		try {
			List<UpdateActionFormStatus> updateActionFormResp = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new UpdateActionFormStatus(

							rs.getLong("ret_val"), rs.getString("ret_result")

					));

			logger.debug("Record updated successfully.");

			return updateActionFormResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_update_action_form_status_multiple: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<GetActionFormApprovalStatusResp> getActionFormRouting(Long formNo) throws SQLException {

		logger.debug("Calling db function fn_get_action_form_routing.");

		final String query = "SELECT * FROM fn_get_action_form_routing(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);

		try {
			List<GetActionFormApprovalStatusResp> approvalStatusList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new GetActionFormApprovalStatusResp(rs.getLong("id"), rs.getLong("form_no"),
							rs.getLong("route_detail_id"), rs.getLong("approver_id"), rs.getString("approver_name"),
							rs.getInt("rank"), rs.getString("approval_status"), rs.getString("approval_status_abbrev"),
							rs.getString("fund_status"), rs.getInt("notification"),
							rs.getLong("form_progress_approver"), rs.getLong("form_progress_alternate"),
							rs.getInt("form_progress_status"), rs.getString("status_updated_on")));

			logger.debug("Record fetched successfully.");
			return approvalStatusList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_action_form_routing", e);
			throw new SQLException("Failed to fetch action form routing details", e);
		}
	}

	public List<AttachFileResp> getAttachReport(AllAttchFileReq allAttchFileReq) throws SQLException {

		logger.debug("Calling db function fn_get_all_attachment_report.");

		final String query = "SELECT * FROM fn_get_all_attachment_report(:p_form_status,:p_start_fiz_date,:p_end_fiz_date,:p_form_id,:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_status", allAttchFileReq.getFormStatus());
		params.put("p_start_fiz_date", allAttchFileReq.getStartFinalizedDate());
		params.put("p_end_fiz_date", allAttchFileReq.getEndFinalizedDate());
		params.put("p_form_id", allAttchFileReq.getFormId());
		params.put("p_form_no", allAttchFileReq.getFormNo());
		try {
			List<AttachFileResp> attachFileList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new AttachFileResp(rs.getLong("id"), rs.getLong("form_id"), rs.getLong("form_no"),
							rs.getString("file_name"), rs.getString("file_indicator"),
							rs.getString("original_file_extn"), rs.getString("encrypted_file_guid"),
							rs.getString("modified_file_name"), rs.getInt("document_type")));

			logger.debug("Record fetched successfully.");
			return attachFileList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_all_attachment_report", e);
			throw new SQLException("Failed to fetch action form routing details", e);
		}
	}

	public List<AFCommentDataResp> getAFCommentData(long formNo) throws SQLException {

		logger.debug("Calling db function fn_get_action_form_comment.");

		final String query = "SELECT * FROM fn_get_action_form_comment(:p_form_no)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_form_no", formNo);
		try {
			List<AFCommentDataResp> actionFormCmntList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new AFCommentDataResp(rs.getLong("id"), rs.getLong("form_no"),
							rs.getLong("routing_id"), rs.getString("appv_comment"), rs.getLong("commented_by"),
							rs.getString("commented_by_name"), rs.getString("commented_on")));

			logger.debug("Record fetched successfully.");
			return actionFormCmntList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_action_form_comment", e);
			throw new SQLException("Failed to fetch action form routing details", e);
		}
	}

	public List<ActionFormData> getActionFormReport(String status, String start, String end) throws SQLException {
		logger.debug(
				"Calling DB function fn_get_action_form_extracomp_detail with parameter: status:{},start:{},end:{}",
				status, start, end);

		final String query = "SELECT * FROM fn_get_action_form_extracomp_detail(:p_status,:p_start_date,:p_end_date)";
		Map<String, Object> params = new HashMap<>();
		params.put("p_status", status);
		params.put("p_start_date", start);
		params.put("p_end_date", end);

		try {

			List<ActionFormData> extracompDetailsList = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new ActionFormData(rs.getString("comp_type_name"), rs.getString("last_name"),
							rs.getString("first_name"), rs.getString("emp_id"), rs.getString("extracomp_position"),
							rs.getString("location_code"), rs.getString("eff_start_dt"), rs.getString("eff_end_dt"),
							String.format("%.2f", rs.getDouble("ex_hour")),
							String.format("$" + "%.2f", rs.getDouble("hourly_comp")),
							String.format("$" + "%.2f", rs.getDouble("total_comp")),
							utility.formatAccountNumberWithDot(rs.getString("funding_source")),
							rs.getString("program_name"), 0, rs.getString("form_no"), rs.getString("submitter_name"),
							rs.getLong("id")));

			logger.debug("ExtraComp form report details fetched successfully. Total records: {}",
					extracompDetailsList.size());
			return extracompDetailsList;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database, calling fn_get_extracomp_form_detail", e);
			throw new SQLException(e);
		}
	}

	public List<UpdateActionFormStatus> updateExtraCompDetails(String xmlData) throws SQLException {
		logger.debug("Calling db function fn_update_extracomp_details.");

		final String query = "SELECT * FROM fn_update_extracomp_details(:p_input_xml)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_input_xml", xmlData);

		try {
			List<UpdateActionFormStatus> updateActionFormResp = jdbcTemplateActionForm.query(query, params,
					(rs, rowNum) -> new UpdateActionFormStatus(

							rs.getLong("_tag_id"), ""

					));

			logger.debug("Record updated successfully.");

			return updateActionFormResp;

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while interacting with database, calling fn_update_action_form_status: {} {}",
					e.getMessage(), e);
			throw new SQLException(e);
		}
	}
}
