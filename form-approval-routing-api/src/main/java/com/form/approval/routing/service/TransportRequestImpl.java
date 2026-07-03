/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.CopyTransportFormReq;
import com.form.approval.routing.model.request.DashboardDetailsReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.GetDriverInfoRequest;
import com.form.approval.routing.model.request.GetTransportRequest;
import com.form.approval.routing.model.request.TransportStatusReq;
import com.form.approval.routing.model.request.UpAssignReq;
import com.form.approval.routing.model.request.UpdateDriverDetailRequest;
import com.form.approval.routing.model.request.UpdateTransportRequestFormReq;
import com.form.approval.routing.model.request.UserLogin;
import com.form.approval.routing.repo.RouteInfoRepo;
import com.form.approval.routing.repo.TransportFormRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.repo.UserFormRepo;
import com.form.approval.routing.response.CopyTransportFormResp;
import com.form.approval.routing.response.DashboardCountResp;
import com.form.approval.routing.response.DashboardDataResp;
import com.form.approval.routing.response.DashboardDetailsResp;
import com.form.approval.routing.response.DriverCountResp;
import com.form.approval.routing.response.DriverDetailsResp;
import com.form.approval.routing.response.DriverInfoResp;
import com.form.approval.routing.response.FileDetails;
import com.form.approval.routing.response.FormCopyResponse;
import com.form.approval.routing.response.GetApprovalStatusResp;
import com.form.approval.routing.response.GetDriverInfoResp;
import com.form.approval.routing.response.GetTransportInfoFormResp;
import com.form.approval.routing.response.GetTransportRequestFormResp;
import com.form.approval.routing.response.Locations;
import com.form.approval.routing.response.LoginResponse;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.PaymentDetailsResponse;
import com.form.approval.routing.response.TransportDetailResp;
import com.form.approval.routing.response.TransportRequestResp;
import com.form.approval.routing.response.UpAssignResp;
import com.form.approval.routing.response.UpcAssngResp;
import com.form.approval.routing.response.UpdateDriverDetailsResp;
import com.form.approval.routing.response.UpdateTransportationRequestResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.response.UserRouteResponse;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Service
public class TransportRequestImpl implements ITransportRequestImpl {
	private final Logger logger = LogManager.getLogger(TransportRequestImpl.class);

	private Utility utility;
	private TransportFormRepo transportFormRepo;
	private UserDetailsRepo userDetailsRepo;
	private RouteInfoRepo routeInfoRepo;
	private UserFormRepo userFormRepo;

	@Autowired
	TransportRequestImpl(Utility utility, TransportFormRepo transportFormRepo, UserDetailsRepo userDetailsRepo,
			RouteInfoRepo routeInfoRepo, UserFormRepo userFormRepo) {
		this.utility = utility;
		this.transportFormRepo = transportFormRepo;
		this.userDetailsRepo = userDetailsRepo;
		this.routeInfoRepo = routeInfoRepo;
		this.userFormRepo = userFormRepo;
	}

	@Override
	public TransportRequestResp getTransportInfoRequest(GetTransportRequest getTransportRequest) {
		logger.debug("Request for getTransportInfoRequest: \n{}",
				utility.printJson(getTransportRequest) != null ? utility.printJson(getTransportRequest)
						: getTransportRequest);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(getTransportRequest.getConfigKeys())) {
				configList = utility.getConfigList(getTransportRequest.getConfigKeys());
			}

			List<UserRouteResponse> routeList = routeInfoRepo.getUserRouteInfo(getTransportRequest.getRouteType(),
					getTransportRequest.getLoggedInUserId());
			List<Locations> locationList = userDetailsRepo.getLocationList(getTransportRequest.getDisplayValue());

			List<LookupDetails> lookupList = userDetailsRepo.getLookupValues(getTransportRequest.getLookupType());

			List<GetTransportInfoFormResp> getTransportRequestFormList = transportFormRepo
					.getTransPortRequestFormInfoList(getTransportRequest);

			List<PaymentDetailsResponse> paymentDetailsResponse = transportFormRepo
					.getTransportRequestPayment(getTransportRequest.getFormNo());
			List<FileDetails> documentList = transportFormRepo.getTransferDocumentDetails(
					getTransportRequest.getTransportReqId(), getTransportRequest.getFormNo());
			List<GetApprovalStatusResp> approvalStatusList = transportFormRepo
					.getTransportRequestFormRouting(getTransportRequest.getFormNo());

			TransportRequestResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(getTransportRequestFormList)) {
				commonResponse = new TransportRequestResp(true, Constant.getMessageMap().get(Constant.GTRFI_RFS),
						utility.responseDate(LocalDateTime.now()), configList, routeList, locationList,
						getTransportRequestFormList, paymentDetailsResponse, documentList, approvalStatusList,
						lookupList);
				logger.info("Record fetched successfully for getTransportInfoRequest. Total records: {}",
						getTransportRequestFormList.size());
			} else {
				commonResponse = new TransportRequestResp(true, Constant.getMessageMap().get(Constant.GTRFI_RNS),
						utility.responseDate(LocalDateTime.now()), configList, routeList, locationList,
						new ArrayList<>(), paymentDetailsResponse, documentList, approvalStatusList, lookupList);
				logger.info("No record found for getTransportInfoRequest.");
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while calling getTransportInfoRequest: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public TransportDetailResp getGetTransportFormDetails(GetTransportRequest getTransportRequest) {
		logger.debug("Request for getGetTransportFormDetails: \n{}",
				utility.printJson(getTransportRequest) != null ? utility.printJson(getTransportRequest)
						: getTransportRequest);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(getTransportRequest.getConfigKeys())) {
				configList = utility.getConfigList(getTransportRequest.getConfigKeys());
			}

			List<GetTransportRequestFormResp> transportRequestFormList = transportFormRepo
					.getTransPortRequestFormDetails(getTransportRequest);

			List<Long> countList = transportFormRepo.getTransportFormCount(getTransportRequest);

			List<LookupDetails> lookupList = new ArrayList<>();
			if (!StringUtils.isEmpty(getTransportRequest.getLookupType())) {
				lookupList = userDetailsRepo.getLookupValues(getTransportRequest.getLookupType());
			}

			List<UserFormInfoResp> formList = new ArrayList<>();
			if (!StringUtils.isEmpty(getTransportRequest.getFormInfoType())) {
				formList = userFormRepo.getFormInfoList(getTransportRequest.getFormInfoType());
			}

			List<UserResponse> bulkApproveUserList = new ArrayList<>();
			if (StringUtils.isNotBlank(getTransportRequest.getBulkApproveUserType())) {
				bulkApproveUserList = transportFormRepo.getBulkUserList(getTransportRequest.getBulkApproveUserType(),
						getTransportRequest.getAlternateApproverIds());
			}

			TransportDetailResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(transportRequestFormList)) {
				commonResponse = new TransportDetailResp(true, Constant.getMessageMap().get(Constant.GTFD_RFS),
						utility.responseDate(LocalDateTime.now()), configList, transportRequestFormList,
						countList.get(0), lookupList, formList, bulkApproveUserList);
				logger.info("Record fetched successfully for TransportFormDetails. Total records: {}",
						transportRequestFormList.size());
			} else {
				commonResponse = new TransportDetailResp(true, Constant.getMessageMap().get(Constant.GTFD_RNS),
						utility.responseDate(LocalDateTime.now()), configList, new ArrayList<>(), 0L, lookupList,
						formList, bulkApproveUserList);
				logger.info("No record found for TransportFormDetails.");
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while calling getGetTransportFormDetails: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public UpdateTransportationRequestResp updateTransportFormDetails(
			UpdateTransportRequestFormReq updateTransportRequestFormReq) throws JsonProcessingException {
		logger.debug("Request for updateTransportFormDetails: \n{}",
				utility.printJson(updateTransportRequestFormReq) != null
						? utility.printJson(updateTransportRequestFormReq)
						: updateTransportRequestFormReq);
		try {
			UpdateTransportationRequestResp updateTransportationRequestResp = null;

			List<Long> respList = transportFormRepo.updateTransportRequestFromDetails(updateTransportRequestFormReq);

			if (CollectionUtils.isNotEmpty(respList) && respList.get(0) > 0) {

				if (StringUtils.equalsAnyIgnoreCase(updateTransportRequestFormReq.getFormStatus(), "SV")) {

					TransportStatusReq emailPoolReq = new TransportStatusReq(
							updateTransportRequestFormReq.getFormNumber(), updateTransportRequestFormReq.getFormId(),
							AES.encrypt(String.valueOf(updateTransportRequestFormReq.getUserId()), Constant.SALT_AES),
							"", "", "S", null, false, 0, 0, 0, null);
					emailPoolReq.setFormNo(respList.get(0));
					// Get email pool record based on id fn_get_email_pool_form_routing_by_id(id)
					transportFormRepo.getEmailPoolFormRoutingData(emailPoolReq);

					updateTransportationRequestResp = new UpdateTransportationRequestResp(true,
							Constant.getMessageMap().get(Constant.UTRFD_FSS), utility.responseDate(LocalDateTime.now()),
							respList.get(0));
					logger.info(
							"Form submitted successfully for updateTransportFormDetails with formNumber: {} and formStatus: {}",
							updateTransportRequestFormReq.getFormNumber(),
							updateTransportRequestFormReq.getFormStatus());

				} else {

					updateTransportationRequestResp = new UpdateTransportationRequestResp(true,
							Constant.getMessageMap().get(Constant.UTRFD_RUS), utility.responseDate(LocalDateTime.now()),
							respList.get(0));
					logger.info("Form {} successfully for formNumber: {} and formStatus: {}",
							utility.formStatusValueByAbbr(updateTransportRequestFormReq.getFormStatus() != null// NOSONAR
									? updateTransportRequestFormReq.getFormStatus()// NOSONAR
									: ""), // NOSONAR
							updateTransportRequestFormReq.getFormNumber(),
							updateTransportRequestFormReq.getFormStatus());
				}
				return updateTransportationRequestResp;
			} else {
				updateTransportationRequestResp = new UpdateTransportationRequestResp(true,
						Constant.getMessageMap().get(Constant.UTRFD_UTU), utility.responseDate(LocalDateTime.now()),
						respList.get(0));
				logger.info(
						"Form update unsuccessful for updateTransportFormDetails with formNumber: {} and formStatus: {}",
						updateTransportRequestFormReq.getFormNumber(), updateTransportRequestFormReq.getFormStatus());

				return updateTransportationRequestResp;
			}

		} catch (SQLException e) {
			logger.error("Exception occured while calling updateTransportFormDetails: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	@Override
	public DriverInfoResp getDriverInfo(GetDriverInfoRequest getDriverInfoRequest) {
		logger.debug("Request for getDriverInfo: \n{}",
				utility.printJson(getDriverInfoRequest) != null ? utility.printJson(getDriverInfoRequest)
						: getDriverInfoRequest);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(getDriverInfoRequest.getConfigKeys())) {
				configList = utility.getConfigList(getDriverInfoRequest.getConfigKeys());
			}

			List<GetDriverInfoResp> getDriverInfoResp = transportFormRepo.getDriverInfo(getDriverInfoRequest);

			DriverInfoResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(getDriverInfoResp)) {
				commonResponse = new DriverInfoResp(true, Constant.getMessageMap().get(Constant.GDI_RFS),
						utility.responseDate(LocalDateTime.now()), configList, getDriverInfoResp);
				logger.info("Record fetched successfully for DriverInfo. Total records: {}", getDriverInfoResp.size());
			} else {
				commonResponse = new DriverInfoResp(true, Constant.getMessageMap().get(Constant.GDI_RNS),
						utility.responseDate(LocalDateTime.now()), configList, new ArrayList<>());
				logger.info("No record found for DriverInfo.");
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching data for getDriverInfo: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public DriverDetailsResp getDriverDetails(GetDriverInfoRequest getDriverInfoRequest) {
		logger.debug("Request for getDriverDetails: \n{}",
				utility.printJson(getDriverInfoRequest) != null ? utility.printJson(getDriverInfoRequest)
						: getDriverInfoRequest);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(getDriverInfoRequest.getConfigKeys())) {
				configList = utility.getTrnsConfigList(getDriverInfoRequest.getConfigKeys());
			}
			List<GetDriverInfoResp> getDriverInfoResp = transportFormRepo.getDriverInfo(getDriverInfoRequest);

			List<DriverCountResp> countList = transportFormRepo.getDriverDetailsCount(getDriverInfoRequest);

			DriverDetailsResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(getDriverInfoResp)) {
				commonResponse = new DriverDetailsResp(true, Constant.getMessageMap().get(Constant.GDD_RFS),
						utility.responseDate(LocalDateTime.now()), configList, getDriverInfoResp, countList);
				logger.info("Record fetched successfully for DriverDetails. Total records: {}",
						getDriverInfoResp.size());
			} else {
				commonResponse = new DriverDetailsResp(true, Constant.getMessageMap().get(Constant.GDD_RNS),
						utility.responseDate(LocalDateTime.now()), configList, new ArrayList<>(), countList);
				logger.info("No record found for DriverDetails.");
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching data for getDriverDetails: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public CopyTransportFormResp copyTransportForm(CopyTransportFormReq copyTransportFormReq) {
		logger.debug("Request for copyTransportForm: \n{}",
				utility.printJson(copyTransportFormReq) != null ? utility.printJson(copyTransportFormReq)
						: copyTransportFormReq);

		try {

			List<FormCopyResponse> copyTransportFormList = transportFormRepo
					.copyTransportFormRepo(copyTransportFormReq);

			Long count = CollectionUtils.size(copyTransportFormList) > 0 ? copyTransportFormList.get(0).getFormNo()
					: 0l;

			CopyTransportFormResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(copyTransportFormList) && count > 0) {
				FormCopyResponse dto = copyTransportFormList.get(0);
				String template = Constant.getMessageMap().get(Constant.CAF_RIS);

				String finalMessage = template
						.replace("{FORM_TYPE}", dto.getFormType() != null ? dto.getFormType() : "").replace("{FORM_NO}",
								String.valueOf(dto.getFormNo()) != null ? String.valueOf(dto.getFormNo()) : "");
				commonResponse = new CopyTransportFormResp(true, finalMessage,
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("New Draft {} #{} has been create successfully.", dto.getFormType(), dto.getFormNo());
			} else {
				commonResponse = new CopyTransportFormResp(false, Constant.getMessageMap().get(Constant.CTF_UIR),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form copy unsuccessful for formNumber: {}", copyTransportFormReq.getFormNo());
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while copying form for copyTransportForm: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public UpdateDriverDetailsResp updateDriverDetails(UpdateDriverDetailRequest updateDriverDetailRequest)
			throws JsonProcessingException {
		logger.debug("Request for updateDriverDetails: \n{}",
				utility.printJson(updateDriverDetailRequest) != null ? utility.printJson(updateDriverDetailRequest)
						: updateDriverDetailRequest);
		try {
			UpdateDriverDetailsResp updateDriverDetailsResp = null;

			List<Long> respList = transportFormRepo.updateDriverDetails(updateDriverDetailRequest);
			if (CollectionUtils.isNotEmpty(respList) && respList.get(0) > 0) {
				updateDriverDetailsResp = new UpdateDriverDetailsResp(true,
						Constant.getMessageMap().get(Constant.UDD_RUS), utility.responseDate(LocalDateTime.now()),
						respList.get(0));
				logger.info("Record updated successfully for updateDriverDetails with driverId: {}",
						updateDriverDetailRequest.getDriverId());
				return updateDriverDetailsResp;
			} else if (CollectionUtils.isNotEmpty(respList)
					&& StringUtils.equalsIgnoreCase(String.valueOf(respList.get(0)), "-1")) {
				updateDriverDetailsResp = new UpdateDriverDetailsResp(false,
						Constant.getMessageMap().get(Constant.UDD_DDE), utility.responseDate(LocalDateTime.now()),
						respList.get(0));
				logger.info("Record update unsuccessful for updateDriverDetails with duplicate driverId: {}",
						updateDriverDetailRequest.getDriverId());
				return updateDriverDetailsResp;
			} else {
				updateDriverDetailsResp = new UpdateDriverDetailsResp(false,
						Constant.getMessageMap().get(Constant.UDD_UTU), utility.responseDate(LocalDateTime.now()),
						respList.get(0));
				logger.info("Record update unsuccessful for updateDriverDetails with driverId: {}",
						updateDriverDetailRequest.getDriverId());

				return updateDriverDetailsResp;
			}

		} catch (SQLException e) {
			logger.error("Exception occured while updating driver details for updateDriverDetails: {} {}",
					e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	public CopyTransportFormResp updateTransportFormStatus(TransportStatusReq transportStatusReq) {
		logger.debug("Request for updateTransportFormStatus: \n{}",
				utility.printJson(transportStatusReq) != null ? utility.printJson(transportStatusReq)
						: transportStatusReq);

		try {

			List<Long> updateTransportFormStatusList;

			if (("A".equals((transportStatusReq.getIndicator())) || "R".equals((transportStatusReq.getIndicator())))
					&& !StringUtils.isAllBlank(transportStatusReq.getFormNos())
					&& transportStatusReq.getFormNo() == 0) {
				updateTransportFormStatusList = transportFormRepo
						.updateTransportRequestFormStatusMultipleRepo(transportStatusReq);
			} else {
				updateTransportFormStatusList = transportFormRepo.updateTransportFormStatusRepo(transportStatusReq);
			}

			Long count = CollectionUtils.size(updateTransportFormStatusList) > 0 ? updateTransportFormStatusList.get(0)
					: 0l;

			CopyTransportFormResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(updateTransportFormStatusList) && count > 0
					&& StringUtils.equalsIgnoreCase(transportStatusReq.getIndicator(), "A")) {

				transportFormRepo.getEmailPoolFormRoutingData(transportStatusReq);

				commonResponse = new CopyTransportFormResp(true, Constant.getMessageMap().get(Constant.UTFS_RAS),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form approved successfully for formNumber: {}", transportStatusReq.getFormNo());

			} else if (CollectionUtils.isNotEmpty(updateTransportFormStatusList) && count > 0
					&& StringUtils.equalsIgnoreCase(transportStatusReq.getIndicator(), "D")) {
				commonResponse = new CopyTransportFormResp(true, Constant.getMessageMap().get(Constant.UTFS_RDS),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form deleted successfully for formNumber: {}", transportStatusReq.getFormNo());

			} else if (CollectionUtils.isNotEmpty(updateTransportFormStatusList) && count > 0
					&& StringUtils.equalsIgnoreCase(transportStatusReq.getIndicator(), "R")) {

				transportFormRepo.getEmailPoolFormRoutingData(transportStatusReq);

				commonResponse = new CopyTransportFormResp(true, Constant.getMessageMap().get(Constant.UTFS_RRS),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("E Form rejected successfully for formNumber: {}", transportStatusReq.getFormNo());

			} else {

				commonResponse = new CopyTransportFormResp(false, Constant.getMessageMap().get(Constant.UTFS_UUR),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form status update unsuccessful for formNumber: {}", transportStatusReq.getFormNo());
			}

			if (transportStatusReq.isTransportRequestFormData()) {
				GetTransportRequest transportFormRequestParams = new GetTransportRequest(0l,
						transportStatusReq.getPageSize(), transportStatusReq.getPageNumber(),
						transportStatusReq.getUserId(), transportStatusReq.getCallFrom(), "", "", 0l, "", "", "", "",
						0l, 0l, "", 0l, "", "", "", "", "", "");
				TransportDetailResp transportFormDetailsFinalResp = getGetTransportFormDetails(
						transportFormRequestParams);
				commonResponse.setTransportDetailResp(transportFormDetailsFinalResp);
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while updating transport form status for updateTransportFormStatus: {} {}",
					e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public boolean downloadTransportReport(DownloadPdfReq downloadPdfReq, StringBuilder pdfFileLocRet, // NOSONAR
			StringBuilder modifiedTemplateRet, StringBuilder mainHtmlRet, String subFolder) {

		logger.debug("Request for downloadTransportReport: \n{}",
				utility.printJson(downloadPdfReq) != null ? utility.printJson(downloadPdfReq) : downloadPdfReq);

		try {

			List<GetTransportInfoFormResp> getTransportRequestFormList = transportFormRepo
					.getTransPortRequestReportInfoList(downloadPdfReq);

			List<GetApprovalStatusResp> approvalStatusList = transportFormRepo
					.getTransportRequestFormRouting(downloadPdfReq.getFormNo());

			Map<String, String> configList = utility
					.getConfigList("FILETMPL,TEMPL_PATH,AFTRANSPRPT_INS_TEMPT,AFTRANSPRPT_CONTRACT_TEMPT,"
							+ "AFTRANSPRPT_QUOTE_TEMPT,AFTRANSPRPT_PAYMENT_TEMPT,"
							+ "AFTRANSPRPT_OTHER_TEMPT,AFTRANSPRPT_APPROVAL_STATUS_TEMPT");

			String approvalStatus = Constant.getMessageMap().get(Constant.DEC_PNDG);

			String pdfFileName = getTransportRequestFormList.get(0).getFormType() + "_"
					+ getTransportRequestFormList.get(0).getFormNo() + ".pdf";

			String pdfFileLoc = configList.get("FILETMPL") + File.separator + subFolder + pdfFileName;

			String templatePath = configList.get("TEMPL_PATH") + File.separator
					+ configList.get("AFTRANSPRPT_INS_TEMPT");

			String html = FileUtils.readFileToString(new File(templatePath), StandardCharsets.UTF_8);

			String quoteTemplate = FileUtils.readFileToString(
					new File(configList.get("TEMPL_PATH") + File.separator + configList.get("AFTRANSPRPT_QUOTE_TEMPT")),
					StandardCharsets.UTF_8);

			String contractTemplate = FileUtils.readFileToString(new File(
					configList.get("TEMPL_PATH") + File.separator + configList.get("AFTRANSPRPT_CONTRACT_TEMPT")),
					StandardCharsets.UTF_8);

			String paymentTemplate = FileUtils.readFileToString(new File(
					configList.get("TEMPL_PATH") + File.separator + configList.get("AFTRANSPRPT_PAYMENT_TEMPT")),
					StandardCharsets.UTF_8);

			String otherTemplate = FileUtils.readFileToString(
					new File(configList.get("TEMPL_PATH") + File.separator + configList.get("AFTRANSPRPT_OTHER_TEMPT")),
					StandardCharsets.UTF_8);

			String approvalTemplate = FileUtils.readFileToString(new File(configList.get("TEMPL_PATH") + File.separator
					+ configList.get("AFTRANSPRPT_APPROVAL_STATUS_TEMPT")), StandardCharsets.UTF_8);

			String templatePathModified = configList.get("FILETMPL") + File.separator + "ModFied_Template.html";

			Map<String, String> replacers = new HashMap<>();
			boolean isDataPresent = false;

			for (GetTransportInfoFormResp resp : getTransportRequestFormList) {

				replacers.clear();
				String status = StringUtils.defaultString(resp.getFormStatusAbbrev());
				replacers.put("{ATTACHMENT_NAME}", pdfFileName);

				replacers.put("{REQUEST_ID_LABEL}",
						"P".equalsIgnoreCase(downloadPdfReq.getCalledFrom())
								? Constant.getMessageMap().get(Constant.DEC_TRBCL)
								: Constant.getMessageMap().get(Constant.DEC_TRIDL));
				replacers.put("{REQUEST_ID}", String.valueOf(resp.getFormNo()));
				replacers.put("{ROUTINGNO}", String.valueOf(resp.getRouteNo()));
				replacers.put("{ROUTE}", resp.getRouteName());
				replacers.put("{TITLE}", resp.getFormTitle());
				replacers.put("{REQ_ORGANIZATION}", resp.getOrganisationName());
				replacers.put("{REQ_NAME}", resp.getRequestorFname() + " " + resp.getRequestorLname());
				replacers.put("{WORK_NUMBER}", resp.getWorkNo());
				replacers.put("{PICK_UP_WORKEMAIL}", resp.getWorkEmail());
				List<LookupDetails> lookupList = userDetailsRepo.getLookupValues("TRIPTYP");

				String tripTypeValue = "";
				String tripTypeCode = StringUtils.defaultString(resp.getTripType());

				if (lookupList != null && !lookupList.isEmpty()) {

					for (LookupDetails lookup : lookupList) {

						if (tripTypeCode.equalsIgnoreCase(StringUtils.defaultString(lookup.getLookupabbreviation()))) {

							tripTypeValue = StringUtils.defaultString(lookup.getLookupvalue());
							break;
						}

					}
				}

				replacers.put("{PICK_UP_TRIPTYPE}", tripTypeValue);
				String accountNo = resp.getAccountNo();

				String accountStr = String.valueOf(accountNo);

				Pattern pattern = Pattern
						.compile("^(\\d{0,2})(\\d{0,3})(\\d{0,3})(\\d{0,3})(\\d{0,3})(\\d{0,2})(\\d{0,4}).*");

				Matcher matcher = pattern.matcher(accountStr);
				String formattedAccount = accountStr;

				if (matcher.matches()) {
					formattedAccount = matcher.replaceFirst("$1-$2-$3-$4-$5-$6-$7");

					formattedAccount = formattedAccount.replaceAll("-+$", "");// NOSONAR
				}
				replacers.put("{PICK_UP_ACCOUNT}", formattedAccount);

				/* ===================== STATUS ===================== */
				if ("FN".equalsIgnoreCase(status)) {

					List<PaymentDetailsResponse> paymentInfoList = transportFormRepo
							.getTransportRequestPayment(downloadPdfReq.getFormNo());

					// QUOTE
					Map<String, String> quoteMap = new HashMap<>();
					quoteMap.put("{QUOTE_NO}", StringUtils.defaultString(resp.getQuoteNo()));
					quoteMap.put("{JOB_ID}", StringUtils.defaultString(resp.getJobId()));
					if (StringUtils.isNotBlank(resp.getQuoteDate())) {

						resp.setQuoteDate(utility.changeDateFormatPattern(resp.getQuoteDate(), "MM/dd/yyyy EEE hh:mm a",
								"MM/dd/yyyy hh:mm a"));
					}
					quoteMap.put("{DATE_TIME}", StringUtils.defaultString(resp.getQuoteDate()));
					String quoteSection = utility.replaceString(quoteMap, quoteTemplate);

					// CONTRACT
					Map<String, String> contractMap = new HashMap<>();
					contractMap.put("{CONFIRMED_NUMBER}", StringUtils.defaultString(resp.getConfirmNo()));
					contractMap.put("{CONTRACT_NUMBER}", StringUtils.defaultString(resp.getContractNo()));
					String contractSection = utility.replaceString(contractMap, contractTemplate);

					// OTHER
					Map<String, String> otherMap = new HashMap<>();
					otherMap.put("{DRIVER_INFO}", StringUtils.defaultString(resp.getDriverInfo()));
					String otherSection = utility.replaceString(otherMap, otherTemplate);

					// PAYMENT
					String paymentSection = "";
					if (paymentTemplate != null) {

						String paymentRowTemplate = StringUtils.substringBetween(paymentTemplate, "{ROW_START}",
								"{ROW_END}");

						if (paymentRowTemplate != null && paymentInfoList != null && !paymentInfoList.isEmpty()) {

							StringBuilder paymentRows = new StringBuilder();

							for (PaymentDetailsResponse pay : paymentInfoList) {

								Map<String, String> paymentMap = new HashMap<>();
								paymentMap.put("{QUANTITY}", String.valueOf(pay.getBusQty()));
								paymentMap.put("{BUS_TYPE}", StringUtils.defaultString(pay.getBusType()));
								paymentMap.put("{HOURS}", String.valueOf(pay.getNoOfHour()));
								paymentMap.put("{COST}", String.valueOf(pay.getCostRate()));
								paymentMap.put("{TOTAL_AMOUNT}", String.valueOf(pay.getTotalAmt()));

								paymentRows.append(utility.replaceString(paymentMap, paymentRowTemplate));
							}

							paymentSection = paymentTemplate.replace("{ROW_START}" + paymentRowTemplate + "{ROW_END}",
									paymentRows.toString());
						} else {
							paymentSection = paymentTemplate.replace("{ROW_START}" + paymentRowTemplate + "{ROW_END}",
									"");
						}

						paymentSection = paymentSection.replace("{ROW_START}", "").replace("{ROW_END}", "");
					}

					replacers.put("{QUOTE_DETAILS}", quoteSection);
					replacers.put("{CONTRACT_DETAILS}", contractSection);
					replacers.put("{OTHER_DETAILS}", otherSection);
					replacers.put("{PAYMENT_INFORMATION}", paymentSection);
					replacers.put("{APPROVAL_STATUS}", "");

				}
				/* ===================== APPROVAL SECTION ===================== */
				else if (!"DF".equalsIgnoreCase(status)) {

					String approvalSection = "";

					replacers.put("{SUBMITTEDBY}", StringUtils.defaultString(resp.getInitiatedByName()));
					if (StringUtils.isNotBlank(resp.getSubmittedDatetime())) {
						resp.setSubmittedDatetime(utility.changeDateFormatPattern(resp.getSubmittedDatetime(),
								"dd.MM.yyyy HH:mm", "MM/dd/yyyy HH:mm:ss"));
					}

					replacers.put("{SUBMITTED_BYDATE}", StringUtils.defaultString(resp.getSubmittedDatetime()));

					if (approvalTemplate != null && approvalStatusList != null && !approvalStatusList.isEmpty()) {

						String approvalRowTemplate = StringUtils.substringBetween(approvalTemplate, "{ROW_START}",
								"{ROW_END}");

						if (approvalRowTemplate != null) {

							StringBuilder approvalRows = new StringBuilder();

							for (GetApprovalStatusResp ap : approvalStatusList) {

								Map<String, String> approvalMap = new HashMap<>();

								approvalMap.put("{APPROVED_BY}", StringUtils.defaultString(ap.getApproverName()));

								if (StringUtils.isNotBlank(ap.getStatusUpdatedOn())) {
									ap.setStatusUpdatedOn(utility.changeDateFormatPattern(ap.getStatusUpdatedOn(),
											"yyyy-MM-dd HH:mm:ss", "MM/dd/yyyy HH:mm:ss"));
								}

								approvalMap.put("{APPROVED_DATE}",
										StringUtils.defaultIfBlank(ap.getStatusUpdatedOn(), StringUtils.defaultIfBlank(
												ap.getApprovalStatus(), StringUtils.defaultString(approvalStatus))));

								approvalRows.append(utility.replaceString(approvalMap, approvalRowTemplate));
							}

							approvalSection = approvalTemplate.replace(
									"{ROW_START}" + approvalRowTemplate + "{ROW_END}", approvalRows.toString());
						}

						approvalSection = approvalSection.replace("{ROW_START}", "").replace("{ROW_END}", "");
					}

					approvalSection = utility.replaceString(replacers, approvalSection);

					replacers.put("{QUOTE_DETAILS}", "");
					replacers.put("{CONTRACT_DETAILS}", "");
					replacers.put("{OTHER_DETAILS}", "");
					replacers.put("{PAYMENT_INFORMATION}", "");
					replacers.put("{APPROVAL_STATUS}", approvalSection);
				}
				/* ===================== OTHER STATUS ===================== */
				else {
					replacers.put("{QUOTE_DETAILS}", "");
					replacers.put("{CONTRACT_DETAILS}", "");
					replacers.put("{OTHER_DETAILS}", "");
					replacers.put("{PAYMENT_INFORMATION}", "");
					replacers.put("{APPROVAL_STATUS}", "");
				}

				/* ===================== COMMON FIELDS ===================== */

				replacers.put("{INITIATED_BY}", resp.getInitiatedByName());

				if (StringUtils.isNotBlank(resp.getPickupDt())) {
					resp.setPickupDt(utility.changeDateFormatPattern(resp.getPickupDt(), "dd.MM.yyyy", "MM-dd-yyyy"));
				}

				replacers.put("{PICK_UP_DATE}", resp.getPickupDt());

				if (StringUtils.isNotBlank(resp.getPickupTime())) {
					resp.setPickupTime(utility.formatTimeToAmPm(resp.getPickupTime()));
				}

				replacers.put("{PICK_UP_TIME}", StringUtils.defaultString(resp.getPickupTime(), ""));

				replacers.put("{PICK_UP_LOCATION}", resp.getPickupLocationName());
				replacers.put("{PICK_UP_ADDRESS}", resp.getPickupAddr());
				replacers.put("{CITY}", resp.getPickupCity());
				replacers.put("{State_1}", StringUtils.defaultString(resp.getPickupState(), ""));
				replacers.put("{ZIP}", resp.getPickupZip());
				replacers.put("{STUDENT_COUNT}", String.valueOf(resp.getStudentCount()));
				replacers.put("{DESTINATION_Location}", resp.getDestLocation());
				replacers.put("{DESTINATION_ADDRESS}", resp.getDestAddr());
				replacers.put("{City}", resp.getDestCity());
				replacers.put("{State_2}", StringUtils.defaultString(resp.getDestState(), ""));
				replacers.put("{NUMBER_OF_BUSES}", String.valueOf(resp.getNoOfBus()));

				if (StringUtils.isNotBlank(resp.getReturnDt())) {
					resp.setReturnDt(utility.changeDateFormatPattern(resp.getReturnDt(), "dd.MM.yyyy", "MM-dd-yyyy"));
				}

				replacers.put("{RETURN_DATE}", resp.getReturnDt());

				if (StringUtils.isNotBlank(resp.getReturnTime())) {
					resp.setReturnTime(utility.formatTimeToAmPm(resp.getReturnTime()));
				}

				replacers.put("{RETURN_TIME}", resp.getReturnTime());
				replacers.put("{SPECIAL_INF}", resp.getSpecialInfo());
				replacers.put("{SUBMITTED_BY}", StringUtils.defaultString(resp.getInitiatedByName()));

				if (StringUtils.isNotBlank(resp.getSubmittedDatetime())) {
					resp.setSubmittedDatetime(utility.changeDateFormatPattern(resp.getSubmittedDatetime(),
							"dd.MM.yyyy HH:mm", "MM/dd/yyyy HH:mm:ss"));
				}

				replacers.put("{SUBMITTED_BYDATE}", StringUtils.defaultString(resp.getSubmittedDatetime()));

				html = utility.replaceString(replacers, html);
				isDataPresent = true;
			}

			if (isDataPresent) {
				pdfFileLocRet.append(pdfFileLoc);
				modifiedTemplateRet.append(templatePathModified);
				mainHtmlRet.append(html);
				logger.info("Transport report generated successfully for formNumber: {}", downloadPdfReq.getFormNo());
				return true;
			}

			return false;

		} catch (SQLException | IOException e) {
			logger.error("Exception occured while generating transport report for downloadTransportReport: {} {}",
					e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	public LoginResponse logInService(UserLogin logInReq) {

		logger.debug("Performing logInService for userId: {}", logInReq.getUserId());

		Map<String, Object> result = transportFormRepo.userLogin(logInReq.getUserId(), logInReq.getPassword());

		Map<String, String> configList = Collections.emptyMap();
		if (StringUtils.isNotBlank(logInReq.getConfigKeys())) {
			configList = utility.getTrnsConfigList(logInReq.getConfigKeys());
		}
		if (result == null) {
			return new LoginResponse(false, 3, Constant.getMessageMap().get(Constant.ULG_AFUP), "", 0, configList);
		}

		boolean isValid = (boolean) result.get("is_valid");
		int resultCode = (int) result.get("result_code");
		String userName = (String) result.get("user_name");
		long loggedInUserId = (long) (result.get("logged_in_user_id") == null ? 0l : result.get("logged_in_user_id"));

		String message;

		switch (resultCode) {
		case 1:
			message = Constant.getMessageMap().get(Constant.ULG_AFUF);
			logger.info("Authentication failed. Invalid username. UserId: {}", logInReq.getUserId());
			break;
		case 2:
			message = Constant.getMessageMap().get(Constant.ULG_AFPF);
			logger.info("Authentication failed. Invalid password. UserId: {}", logInReq.getUserId());
			break;
		case 3:
			message = Constant.getMessageMap().get(Constant.ULG_AFUP);
			logger.info("Authentication failed. Invalid Username and password. UserId: {}", logInReq.getUserId());
			break;
		case 4:
			message = Constant.getMessageMap().get(Constant.ULG_LGNS);
			logger.info("Login successful. UserId: {}", logInReq.getUserId());
			break;
		default:
			message = "Unknown error";
		}

		return new LoginResponse(isValid, resultCode, message, userName, loggedInUserId, configList);
	}

	@Override
	public DashboardDetailsResp getDashboardDetails(DashboardDetailsReq dashboardDetailsReq) {
		logger.debug("Request for getDashboardDetails API: \n{}",
				utility.printJson(dashboardDetailsReq) != null ? utility.printJson(dashboardDetailsReq)
						: dashboardDetailsReq);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(dashboardDetailsReq.getConfigKeys())) {
				configList = utility.getTrnsConfigList(dashboardDetailsReq.getConfigKeys());
			}

			List<LookupDetails> lookupList = new ArrayList<>();
			if (!StringUtils.isEmpty(dashboardDetailsReq.getLookupType())) {
				lookupList = userDetailsRepo.getLookupValues(dashboardDetailsReq.getLookupType());
			}

			List<Locations> locationList = userDetailsRepo.getLocationList(dashboardDetailsReq.getDisplayValue());

			List<DashboardDataResp> dashboardList = transportFormRepo.getDashboardDetails(dashboardDetailsReq);

			List<DashboardCountResp> dashboardCountList = transportFormRepo.getDashboardCount(dashboardDetailsReq);

			DashboardDetailsResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(dashboardList)) {
				commonResponse = new DashboardDetailsResp(true, Constant.getMessageMap().get(Constant.GDD_RFS),
						utility.responseDate(LocalDateTime.now()), configList, dashboardList, dashboardCountList,
						locationList, lookupList);
				logger.info("Record fetched successfully for DashboardDetails. Total records: {}",
						dashboardList.size());
			} else {
				commonResponse = new DashboardDetailsResp(true, Constant.getMessageMap().get(Constant.GDD_RNS),
						utility.responseDate(LocalDateTime.now()), configList, new ArrayList<>(), new ArrayList<>(),
						locationList, lookupList);
				logger.info("No record found for DashboardDetails.");
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching data for getDashboardDetails API: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public UpAssignResp getUpcomingAssignments(UpAssignReq upAssignReq) {
		logger.debug("Request for getUpcomingAssignments API: \n{}",
				utility.printJson(upAssignReq) != null ? utility.printJson(upAssignReq) : upAssignReq);

		try {

			List<UpcAssngResp> assingListResp = transportFormRepo.getUpcomingAssignmentsList(upAssignReq.getDriverId());

			UpAssignResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(assingListResp)) {
				commonResponse = new UpAssignResp(true, Constant.getMessageMap().get(Constant.GDD_RFS),
						utility.responseDate(LocalDateTime.now()), assingListResp);
				logger.debug("Record fetched successfully for getUpcomingAssignments. Total records: {}",
						assingListResp.size());
			} else {
				commonResponse = new UpAssignResp(true, Constant.getMessageMap().get(Constant.GDD_RNS),
						utility.responseDate(LocalDateTime.now()), new ArrayList<>());
				logger.info("No record found for getUpcomingAssignments.");
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching data for getUpcomingAssignments API: {} {}", e.getMessage(),
					e);
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public boolean printPageTransport(GetTransportRequest getTransportRequest, StringBuilder pdfFileLocRet,
			StringBuilder modifiedTemplateRet, StringBuilder mainHtmlRet, String subFolder) {

		boolean processReturn = false;

		try {

			List<GetTransportRequestFormResp> transportFormList = transportFormRepo
					.getTransPortRequestFormDetails(getTransportRequest);

			Map<String, String> configList = utility.getConfigList("FILETMPL,TEMPL_PATH,TF_PRINT_PAGE");

			String templatePath = configList.get("TEMPL_PATH") + File.separator + configList.get("TF_PRINT_PAGE");

			String html = FileUtils.readFileToString(new File(templatePath), StandardCharsets.UTF_8);

			String templatePathModified = configList.get("FILETMPL") + File.separator + "Modified_Template.html";

			boolean isDataPresent = false;

			String rowTemplate = StringUtils.substringBetween(html, "{ROW_START}", "{ROW_END}");

			if (rowTemplate != null && CollectionUtils.isNotEmpty(transportFormList)) {

				StringBuilder rows = new StringBuilder();

				for (GetTransportRequestFormResp resp : transportFormList) {

					Map<String, String> replacers = new HashMap<>();

					replacers.put("{TF_NO}", "TF" + String.valueOf(resp.getTfNo())); // NOSONAR
					replacers.put("{ROUTING_NO}", String.valueOf(resp.getRouteId()));
					replacers.put("{FORM_TYPE}", StringUtils.defaultString(resp.getFormType()));
					replacers.put("{TF_TITLE}", StringUtils.defaultString(resp.getTfTitle()));
					replacers.put("{TF_INITIATOR}", StringUtils.defaultString(resp.getInitiatedByName()));
					replacers.put("{TF_STATUS}", StringUtils.defaultString(resp.getStatus()));

					replacers.put("{SUBMITTED_DATE_TIME}", StringUtils.defaultString(resp.getSubmittedDatetime()));

					replacers.put("{FINALIZED_DATE_TIME}", StringUtils.defaultString(resp.getFinalizeDatetime()));

					rows.append(utility.replaceString(replacers, rowTemplate));
				}

				html = html.replace("{ROW_START}" + rowTemplate + "{ROW_END}", rows.toString());

				isDataPresent = true;
			}

			html = html.replace("{ROW_START}", "").replace("{ROW_END}", "");

			if (isDataPresent) {

				modifiedTemplateRet.append(templatePathModified);
				mainHtmlRet.append(html);
				processReturn = true;
			}

		} catch (Exception e) { // NOSONAR
			logger.error("Exception while generating Connectivity Form PDF: {}{}", e.getMessage(), e);
			throw new FormApprovalException("PDF_ERROR", "Unable to generate PDF");
		}

		return processReturn;
	}
}
