/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.ConnectivityFormRequestParams;
import com.form.approval.routing.model.request.ConnectivityStatusReq;
import com.form.approval.routing.model.request.CopyConnectivityFormReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.GetConnectivityFormReq;
import com.form.approval.routing.model.request.UpdateConnectivityFormReq;
import com.form.approval.routing.repo.ConnectivityFormRepo;
import com.form.approval.routing.repo.RouteInfoRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.repo.UserFormRepo;
import com.form.approval.routing.response.ConnectivityFormDetailsFinalResp;
import com.form.approval.routing.response.ConnectivityFormDetailsResp;
import com.form.approval.routing.response.ConnectivityFormInfoResp;
import com.form.approval.routing.response.CopyConnectivityForm;
import com.form.approval.routing.response.FormCopyResponse;
import com.form.approval.routing.response.GetAdditionalAccessDetailsResp;
import com.form.approval.routing.response.GetClerkAccessDetailsResp;
import com.form.approval.routing.response.GetConnectivityApprovalStatusResp;
import com.form.approval.routing.response.GetConnectivityFormInfoResp;
import com.form.approval.routing.response.GetEmpLocDetailsResp;
import com.form.approval.routing.response.GetNurseAccessDetailsResp;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.UpdateConnectivityResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.response.UserRouteResponse;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Service
public class ConnectivityFormServiceImpl implements IConnectivityFormServiceImpl {
	private final Logger logger = LogManager.getLogger(ConnectivityFormServiceImpl.class);

	private Utility utility;
	private ConnectivityFormRepo connectivityFormRepo;
	private UserDetailsRepo userDetailsRepo;
	private UserFormRepo userFormRepo;
	private RouteInfoRepo routeInfoRepo;

	public ConnectivityFormServiceImpl(Utility utility, ConnectivityFormRepo connectivityFormRepo,
			UserDetailsRepo userDetailsRepo, UserFormRepo userFormRepo, RouteInfoRepo routeInfoRepo) {

		this.utility = utility;
		this.connectivityFormRepo = connectivityFormRepo;
		this.userDetailsRepo = userDetailsRepo;
		this.userFormRepo = userFormRepo;
		this.routeInfoRepo = routeInfoRepo;
	}

	@Override
	public ConnectivityFormDetailsFinalResp getConnectivityFormDetails(
			ConnectivityFormRequestParams connectivityFormRequestParams) { // NOSONAR
		logger.debug("Request for actionFormRequestParams: \n{}",
				utility.printJson(connectivityFormRequestParams) != null
						? utility.printJson(connectivityFormRequestParams)
						: connectivityFormRequestParams);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(connectivityFormRequestParams.getConfigKeys())) {
				configList = utility.getConfigList(connectivityFormRequestParams.getConfigKeys());
			}

			List<ConnectivityFormDetailsResp> connectivityFormList = connectivityFormRepo
					.getConnectivityFormDetailsRepo(connectivityFormRequestParams);

			List<Long> countList = connectivityFormRepo
					.getConnectivityFormDetailsRepoCount(connectivityFormRequestParams);

			Long totalCount = CollectionUtils.size(countList) > 0 ? countList.get(0) : 0l;

			List<LookupDetails> lookupList = new ArrayList<>();
			if (!StringUtils.isEmpty(connectivityFormRequestParams.getLookupType())) {
				lookupList = userDetailsRepo.getLookupValues(connectivityFormRequestParams.getLookupType());
			}

			List<UserFormInfoResp> formList = new ArrayList<>();
			if (!StringUtils.isEmpty(connectivityFormRequestParams.getFormInfoType())) {
				formList = userFormRepo.getFormInfoList(connectivityFormRequestParams.getFormInfoType());
			}

			List<UserResponse> bulkApproveUserList = new ArrayList<>();
			if (StringUtils.isNotBlank(connectivityFormRequestParams.getBulkApproveUserType())) {
				bulkApproveUserList = connectivityFormRepo.getBulkUserList(
						connectivityFormRequestParams.getBulkApproveUserType(),
						connectivityFormRequestParams.getAlternateApproverIds());
			}
			if (CollectionUtils.isNotEmpty(connectivityFormList)) {
				return new ConnectivityFormDetailsFinalResp(true, Constant.getMessageMap().get(Constant.GCFD_RFS),
						utility.responseDate(LocalDateTime.now()), totalCount, connectivityFormList, configList,
						bulkApproveUserList, lookupList, formList);
			} else {
				return new ConnectivityFormDetailsFinalResp(true, Constant.getMessageMap().get(Constant.GCFD_RNS),
						utility.responseDate(LocalDateTime.now()), 0l, new ArrayList<>(), configList,
						bulkApproveUserList, lookupList, formList);
			}
		} catch (Exception e) { // NOSONAR
			logger.error("Exception occured while calling getConnectivityFormDetails:{} ", e.getMessage());
			throw new FormApprovalException("", ""); // NOSONAR
		}
	}

	@Override
	public ConnectivityFormInfoResp getConnectivityFormInfo(GetConnectivityFormReq getConnectivityFormReq) { // NOSONAR
		logger.debug("Request for getConnectivityFormInfo: \n{}",
				utility.printJson(getConnectivityFormReq) != null ? utility.printJson(getConnectivityFormReq)
						: getConnectivityFormReq);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(getConnectivityFormReq.getConfigKeys())) {
				configList = utility.getConfigList(getConnectivityFormReq.getConfigKeys());
			}

			List<UserResponse> userList = userDetailsRepo.getUserInfo(getConnectivityFormReq.getUserType());

			List<GetConnectivityFormInfoResp> connectivityFormList = connectivityFormRepo
					.getConnectivityFormInfo(getConnectivityFormReq.getFormNo());
			List<Long> defaultApproverId = connectivityFormRepo.getDefaultApproverId(getConnectivityFormReq);

			String routeUserId = getConnectivityFormReq.getLoggedInUserId();

			List<UserRouteResponse> routeList = routeInfoRepo.getUserRouteInfo(getConnectivityFormReq.getRouteType(),
					routeUserId);
			List<GetConnectivityApprovalStatusResp> approvalStatusList = connectivityFormRepo
					.getConnectivityFormRouting(getConnectivityFormReq.getFormNo());

			List<LookupDetails> lookupList = new ArrayList<>();
			if (!StringUtils.isEmpty(getConnectivityFormReq.getLookupType())) {
				lookupList = userDetailsRepo.getLookupValues(getConnectivityFormReq.getLookupType());
			}

			List<GetNurseAccessDetailsResp> nurseAccessResp = connectivityFormRepo
					.getNurseAccessDetails(getConnectivityFormReq.getFormNo());

			List<GetClerkAccessDetailsResp> clerkAccessResp = connectivityFormRepo
					.getClerkAccessDetails(getConnectivityFormReq.getFormNo());

			List<GetAdditionalAccessDetailsResp> additionalAccessResp = connectivityFormRepo
					.getAdditionalAccessDetails(getConnectivityFormReq.getFormNo());

			List<GetEmpLocDetailsResp> empLocResp = connectivityFormRepo
					.getEmpLocDetails(getConnectivityFormReq.getFormNo());

			ConnectivityFormInfoResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(connectivityFormList)) {

				commonResponse = new ConnectivityFormInfoResp(true, Constant.getMessageMap().get(Constant.GCI_RFS),
						utility.responseDate(LocalDateTime.now()), configList, routeList, connectivityFormList,
						lookupList, nurseAccessResp, clerkAccessResp, additionalAccessResp, empLocResp,
						approvalStatusList, userList, defaultApproverId.get(0));
				logger.debug("Connectivity Form Info found for formNo: {}", getConnectivityFormReq.getFormNo());

			} else {
				commonResponse = new ConnectivityFormInfoResp(true, Constant.getMessageMap().get(Constant.GCI_RNS),
						utility.responseDate(LocalDateTime.now()), configList, routeList, new ArrayList<>(), lookupList,
						nurseAccessResp, clerkAccessResp, additionalAccessResp, empLocResp, approvalStatusList,
						userList, defaultApproverId.get(0));
				logger.debug("No connectivity form info found for formNo: {}", getConnectivityFormReq.getFormNo());
			}

			return commonResponse;

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occured while fetching connectivity form info data:{} ", e.getMessage());
			throw new FormApprovalException("", "");// NOSONAR
		}
	}

	@Override
	public UpdateConnectivityResp updateConnectivityFormFormDetails(
			UpdateConnectivityFormReq updateConnectivityFormReq) { // NOSONAR
		logger.debug("Request for updateConnectivityFormFormDetails: \n{}",
				utility.printJson(updateConnectivityFormReq) != null ? utility.printJson(updateConnectivityFormReq)
						: updateConnectivityFormReq);
		try {
			UpdateConnectivityResp updateConnectivityResp = null;

			List<Long> respList = connectivityFormRepo.updateConnectivityForm(updateConnectivityFormReq);
			if (CollectionUtils.isNotEmpty(respList) && respList.get(0) > 0) {
				if (StringUtils.equalsAnyIgnoreCase(updateConnectivityFormReq.getFormStatus(), "SV")) {
					updateConnectivityResp = new UpdateConnectivityResp(true,
							Constant.getMessageMap().get(Constant.UCF_FSS), utility.responseDate(LocalDateTime.now()),
							respList.get(0));
					logger.info("Form submitted successfully for routed for formNo: {}",
							updateConnectivityFormReq.getFormNumber());
				} else {
					updateConnectivityResp = new UpdateConnectivityResp(true,
							Constant.getMessageMap().get(Constant.UCF_RUS), utility.responseDate(LocalDateTime.now()),
							respList.get(0));
					logger.info("Form {} successfully for formNo: {}",
							utility.formStatusValueByAbbr(updateConnectivityFormReq.getFormStatus() != null// NOSONAR
									? updateConnectivityFormReq.getFormStatus()// NOSONAR
									: ""), // NOSONAR
							updateConnectivityFormReq.getFormNumber());
				}
				return updateConnectivityResp;
			} else {
				updateConnectivityResp = new UpdateConnectivityResp(false,
						Constant.getMessageMap().get(Constant.UCF_UTU), utility.responseDate(LocalDateTime.now()),
						respList.get(0));
				logger.info("Unable to update the form.");

				return updateConnectivityResp;

			}

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occured while updating Connectivity Form Details : {} {}", e.getMessage(), e);
			throw new FormApprovalException("", ""); // NOSONAR
		}
	}

	@Override
	public CopyConnectivityForm updateConnectivityFormStatus(ConnectivityStatusReq connectivityStatus) { // NOSONAR
		logger.debug("Request for updateConnectivityFormStatus: \n{}",
				utility.printJson(connectivityStatus) != null ? utility.printJson(connectivityStatus)
						: connectivityStatus);

		try {

			List<Long> updateConnectivityFormStatusList;

			if (("A".equals((connectivityStatus.getIndicator())) || "R".equals((connectivityStatus.getIndicator())))
					&& !StringUtils.isAllBlank(connectivityStatus.getFormNos())
					&& connectivityStatus.getFormNo() == 0) {
				updateConnectivityFormStatusList = connectivityFormRepo
						.updateConnectivityFormStatusMultipleRepo(connectivityStatus);
			} else {
				updateConnectivityFormStatusList = connectivityFormRepo
						.updateConnectivityStatusRepo(connectivityStatus);
			}

			Long count = CollectionUtils.size(updateConnectivityFormStatusList) > 0
					? updateConnectivityFormStatusList.get(0)
					: 0l;

			CopyConnectivityForm commonResponse = null;

			if (CollectionUtils.isNotEmpty(updateConnectivityFormStatusList) && count > 0
					&& StringUtils.equalsIgnoreCase(connectivityStatus.getIndicator(), "A")) {
				commonResponse = new CopyConnectivityForm(true, Constant.getMessageMap().get(Constant.UCFS_RAS),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form approved successfully for formNumber: {}", connectivityStatus.getFormNo());
			} else if (CollectionUtils.isNotEmpty(updateConnectivityFormStatusList) && count > 0
					&& StringUtils.equalsIgnoreCase(connectivityStatus.getIndicator(), "D")) {
				commonResponse = new CopyConnectivityForm(true, Constant.getMessageMap().get(Constant.UCFS_RDS),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form deleted successfully for formNumber: {}", connectivityStatus.getFormNo());
			} else if (CollectionUtils.isNotEmpty(updateConnectivityFormStatusList) && count > 0
					&& StringUtils.equalsIgnoreCase(connectivityStatus.getIndicator(), "R")) {
				commonResponse = new CopyConnectivityForm(true, Constant.getMessageMap().get(Constant.UCFS_RRS),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("E Form rejected successfully for formNumber: {}", connectivityStatus.getFormNo());
			} else {
				commonResponse = new CopyConnectivityForm(false, Constant.getMessageMap().get(Constant.UCFS_UUR),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form status update unsuccessful for formNumber: {}", connectivityStatus.getFormNo());
			}

			if (connectivityStatus.isConnectivityFormData()) {
				ConnectivityFormRequestParams connectivityFormRequestParams = new ConnectivityFormRequestParams(0l, 0l,
						connectivityStatus.getPageSize(), connectivityStatus.getPageNumber(),
						connectivityStatus.getUserId(), connectivityStatus.getCallFrom(), "", "", "", "", "", 0l, 0l,
						"", 0l, "", 0l, "", "", "", "", "", "");
				ConnectivityFormDetailsFinalResp connectivityFormDetailsFinalResp = getConnectivityFormDetails(
						connectivityFormRequestParams);
				commonResponse.setConnectivityFormDetailsResp(connectivityFormDetailsFinalResp);
			}

			return commonResponse;

		} catch (Exception e) { // NOSONAR
			logger.error("Exception occured while updating Connectivity Form Status:{} ", e.getMessage());
			throw new FormApprovalException("", ""); // NOSONAR
		}
	}

	@Override
	public CopyConnectivityForm copyConnectivityForm(CopyConnectivityFormReq copyConnectivityFormReq) {// NOSONAR
		logger.debug("Request for copyConnectivityForm: \n{}",
				utility.printJson(copyConnectivityFormReq) != null ? utility.printJson(copyConnectivityFormReq)
						: copyConnectivityFormReq);

		try {

			List<FormCopyResponse> copyConnectivityFormList = connectivityFormRepo
					.copyConnectivityFormDetail(copyConnectivityFormReq);

			Long count = CollectionUtils.size(copyConnectivityFormList) > 0
					? copyConnectivityFormList.get(0).getFormNo()
					: 0l;

			CopyConnectivityForm commonResponse = null;

			if (CollectionUtils.isNotEmpty(copyConnectivityFormList) && count > 0) {

				FormCopyResponse dto = copyConnectivityFormList.get(0);

				String template = Constant.getMessageMap().get(Constant.CCF_RIS);

				String finalMessage = template
						.replace("{FORM_TYPE}", dto.getFormType() != null ? dto.getFormType() : "").replace("{FORM_NO}",
								String.valueOf(dto.getFormNo()) != null ? String.valueOf(dto.getFormNo()) : "");

				commonResponse = new CopyConnectivityForm(true, finalMessage, utility.responseDate(LocalDateTime.now()),
						count);
				logger.info("New Draft {} #{} has been create successfully.", dto.getFormType(), dto.getFormNo());
			} else {
				commonResponse = new CopyConnectivityForm(false, Constant.getMessageMap().get(Constant.CCF_UIR),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form copy unsuccessful for formNumber: {}", copyConnectivityFormReq.getFormNo());
			}

			return commonResponse;

		} catch (Exception e) { // NOSONAR
			logger.error("Exception occured while copying form for copConnectivityForm:{} ", e.getMessage());
			throw new FormApprovalException("", ""); // NOSONAR
		}
	}

	@Override
	public boolean downloadConnectivityFormPdf(DownloadPdfReq downloadPdfReq, StringBuilder pdfFileLocRet, // NOSONAR
			StringBuilder modifiedTemplateRet, StringBuilder mainHtmlRet, String subFolder) {

		logger.debug("Request for downloadConnectivityFormPdf: \n{}",
				utility.printJson(downloadPdfReq) != null ? utility.printJson(downloadPdfReq) : downloadPdfReq);

		try {

			List<GetConnectivityFormInfoResp> connectivityFormList = connectivityFormRepo // NOSONAR
					.getConnectivityFormInfo(downloadPdfReq.getFormNo()); // NOSONAR
			List<GetEmpLocDetailsResp> empLocList = connectivityFormRepo.getEmpLocDetails(downloadPdfReq.getFormNo()); // NOSONAR
			List<GetNurseAccessDetailsResp> nurseAccessList = connectivityFormRepo // NOSONAR
					.getNurseAccessDetails(downloadPdfReq.getFormNo());
			List<GetAdditionalAccessDetailsResp> additionalAccessList = connectivityFormRepo // NOSONAR
					.getAdditionalAccessDetails(downloadPdfReq.getFormNo());
			List<GetClerkAccessDetailsResp> clerkAccessList = connectivityFormRepo // NOSONAR
					.getClerkAccessDetails(downloadPdfReq.getFormNo());
			List<GetConnectivityApprovalStatusResp> approvalStatusList = connectivityFormRepo // NOSONAR
					.getConnectivityFormRouting(downloadPdfReq.getFormNo());
			String status = Constant.getMessageMap().get(Constant.DEC_PNDG); // NOSONAR
			String approvalStatus = connectivityFormList.get(0).getFormStatus();// NOSONAR

			Map<String, String> configList = utility// NOSONAR
					.getConfigList(
							"FILETMPL,TEMPL_PATH,CF_MAIN_PDF_TMPL,CF_NWHR_PDF_TMPL,CF_LOTO_PDF_TMPL,CF_COTD_PDF_TMPL,CF_ADAR_PDF_TMPL,CF_APRV_PDF_TMPL");

			if (connectivityFormList == null || connectivityFormList.isEmpty()) {
				logger.info("No connectivity form list found for form number: {}", downloadPdfReq.getFormNo());
				return false;
			}

			GetConnectivityFormInfoResp resp = connectivityFormList.get(0);

			String pdfFileName = resp.getFormType() + "_" + resp.getFormNo() + ".pdf";

			String pdfFileLoc = configList.get("FILETMPL") + File.separator + subFolder + pdfFileName;

			String templatePath = configList.get("TEMPL_PATH") + File.separator + configList.get("CF_MAIN_PDF_TMPL");

			String html = FileUtils.readFileToString(new File(templatePath), StandardCharsets.UTF_8);

			String modifiedTemplate = configList.get("FILETMPL") + File.separator + "Modified_ConnectivityForm.html";

			switch (StringUtils.defaultString(resp.getRequestType()).toUpperCase()) {

			case "NWHR":
				html = handleNewHire(html, resp, configList);
				break;

			case "LOTO":
				html = handleLocationTransfer(html, resp, empLocList, configList);
				break;

			case "COTD":
				html = handleChangeOfTitle(html, resp, nurseAccessList, additionalAccessList, clerkAccessList,
						configList);
				break;

			case "ADAR":
				html = handleAdditionalAccess(html, resp, nurseAccessList, additionalAccessList, clerkAccessList,
						configList);
				break;

			default:
				break;
			}

			/* ================= APPROVAL SECTION ================= */

			String approvalSection = "";
			String headerApporvalStatus = null;
			String approvalTemplate = FileUtils.readFileToString(
					new File(configList.get("TEMPL_PATH") + File.separator + configList.get("CF_APRV_PDF_TMPL")),
					StandardCharsets.UTF_8);

			approvalSection = handleApprovalStatus(approvalStatus, approvalTemplate, approvalStatusList,
					headerApporvalStatus, status);

			/* ================= MAIN PLACEHOLDERS ================= */

			Map<String, String> mainReplacer = new HashMap<>();

			mainReplacer.put("{ATTACHMENT_NAME}", StringUtils.defaultIfBlank(pdfFileName, ""));
			mainReplacer.put("{TYPE_CNVT_REQ}", StringUtils.defaultIfBlank(resp.getRequestTypeName(), ""));
			mainReplacer.put("{FORM_NO}", StringUtils.defaultIfBlank("CF" + String.valueOf(resp.getFormNo()), "")); // NOSONAR
			mainReplacer.put("{ROUTE_NO}",
					StringUtils.defaultIfBlank(String.valueOf((resp.getrId() == 0 ? "" : resp.getrId())), ""));
			mainReplacer.put("{FORM_TITLE}", StringUtils.defaultIfBlank(resp.getFormTitle(), ""));
			mainReplacer.put("{ROUTE}", StringUtils.defaultIfBlank(resp.getRouteName(), ""));
			mainReplacer.put("{APPROVAL_STATUS}", approvalSection);
			mainReplacer.put("{SUBMITTED_BY}", StringUtils.defaultIfBlank(resp.getInitiatedByName(), ""));
			if (StringUtils.isNotBlank(resp.getInitiatedOn())) {
				resp.setInitiatedOn(utility.changeDateFormatPattern(resp.getInitiatedOn(), "MM.dd.yyyy HH:mm",
						"MM/dd/yyyy HH:mm:ss"));
			}
			mainReplacer.put("{SUBMITTED_BYDATE}", StringUtils.defaultIfBlank(resp.getInitiatedOn(), ""));

			if (StringUtils.isNotBlank(resp.getInitiatedOn())) {
				resp.setInitiatedOn(utility.changeDateFormatPattern(resp.getInitiatedOn(), "MM/dd/yyyy HH:mm:ss",
						"yyyy-MM-dd HH:mm:ss"));
			}
			if (StringUtils.equalsIgnoreCase(resp.getFormStatus(), "DF")) {
				String removePart = StringUtils.substringBetween(html, "{SUBMITTED_DATE_TIME_ROW_START}",
						"{SUBMITTED_DATE_TIME_ROW_END}");

				html = StringUtils.replace(html,
						"{SUBMITTED_DATE_TIME_ROW_START}" + removePart + "{SUBMITTED_DATE_TIME_ROW_END}", "");
			} else {
				mainReplacer.put("{SUBMITTED_DATE_TIME}", StringUtils.defaultIfBlank(resp.getInitiatedOn(), ""));
				html = StringUtils.replace(html, "{SUBMITTED_DATE_TIME_ROW_START}", "");
				html = StringUtils.replace(html, "{SUBMITTED_DATE_TIME_ROW_END}", "");
			}

			html = utility.replaceString(mainReplacer, html);

			pdfFileLocRet.append(pdfFileLoc);
			modifiedTemplateRet.append(modifiedTemplate);
			mainHtmlRet.append(html);
			logger.info("Connectivity Form PDF generated successfully for formNumber: {}", downloadPdfReq.getFormNo());
			return true;

		} catch (Exception e) { // NOSONAR
			logger.error("Exception while generating Connectivity Form PDF: {}{}", e.getMessage(), e);
			throw new FormApprovalException("PDF_ERROR", "Unable to generate PDF");
		}
	}

	public String handleNewHire(String html, GetConnectivityFormInfoResp resp, Map<String, String> configList)
			throws Exception { // NOSONAR

		String newHireTemplate = FileUtils.readFileToString(
				new File(configList.get("TEMPL_PATH") + File.separator + configList.get("CF_NWHR_PDF_TMPL")),
				StandardCharsets.UTF_8);
		Map<String, String> replacer = new HashMap<>();

		replacer.put("{EMPLOYEE_NAME}", StringUtils.defaultString(resp.getEmployeeName()));
		replacer.put("{EMP_ID_NO}",
				StringUtils.defaultString(String.valueOf((resp.getEmployeeId() == 0 ? "" : resp.getEmployeeId()))));
		replacer.put("{EMP_EMAIL}", StringUtils.defaultString(resp.getEmployeeEmail()));
		replacer.put("{NEW_HIRE_TITLE}", StringUtils.defaultString(resp.getTitleTypeName()));

		html = html.replace("{NEW_HIRE}", newHireTemplate);
		html = html.replace("{LOCATION_TRANSFER}", "");
		html = html.replace("{CHANGE_OF_TITLE}", "");
		html = html.replace("{ADDITIONAL_ACCESS}", "");
		html = utility.replaceString(replacer, html);

		return html;
	}

	public String handleLocationTransfer(String html, GetConnectivityFormInfoResp resp,
			List<GetEmpLocDetailsResp> empLocList, Map<String, String> configList) throws Exception { // NOSONAR

		String locTransTemplate = FileUtils.readFileToString(
				new File(configList.get("TEMPL_PATH") + File.separator + configList.get("CF_LOTO_PDF_TMPL")),
				StandardCharsets.UTF_8);
		String empLocPart = "";
		if (!empLocList.isEmpty()) {
			empLocPart = empLocList.stream().map(GetEmpLocDetailsResp::getLocationTypeName)
					.collect(Collectors.joining("<br>"));
		}

		Map<String, String> replacer = new HashMap<>();

		replacer.put("{EMP_ID_NO}",
				StringUtils.defaultString(String.valueOf((resp.getEmployeeId() == 0 ? "" : resp.getEmployeeId()))));
		replacer.put("{EMPLOYEE_NAME}", StringUtils.defaultString(resp.getEmployeeName()));
		replacer.put("{EMP_EMAIL}", StringUtils.defaultString(resp.getEmployeeEmail()));
		replacer.put("{TRANS_TO_LOC}", StringUtils.defaultString(empLocPart));

		html = html.replace("{LOCATION_TRANSFER}", locTransTemplate);
		html = html.replace("{NEW_HIRE}", "");
		html = html.replace("{CHANGE_OF_TITLE}", "");
		html = html.replace("{ADDITIONAL_ACCESS}", "");
		html = utility.replaceString(replacer, html);

		return html;
	}

	public String handleChangeOfTitle(String html, GetConnectivityFormInfoResp resp,
			List<GetNurseAccessDetailsResp> nurseAccessList, List<GetAdditionalAccessDetailsResp> additionalAccessList,
			List<GetClerkAccessDetailsResp> clerkAccessList, Map<String, String> configList) throws Exception {

		String changeOfTitleTemplate = FileUtils.readFileToString(
				new File(configList.get("TEMPL_PATH") + File.separator + configList.get("CF_COTD_PDF_TMPL")),
				StandardCharsets.UTF_8);
		String additionalAccessTemplate = FileUtils.readFileToString(
				new File(configList.get("TEMPL_PATH") + File.separator + configList.get("CF_ADAR_PDF_TMPL")),
				StandardCharsets.UTF_8);

		switch (StringUtils.defaultString(resp.getNewTitleType()).toUpperCase()) {

		case "NRSE":
			html = handleNurse(html, resp, nurseAccessList, additionalAccessList, changeOfTitleTemplate,
					additionalAccessTemplate);
			break;

		case "CLRK":
			html = handleClerk(html, resp, nurseAccessList, additionalAccessList, clerkAccessList,
					changeOfTitleTemplate, additionalAccessTemplate);
			break;

		case "OTHR":
			html = handleOther(html, resp, additionalAccessList, changeOfTitleTemplate, additionalAccessTemplate);
			break;

		default:
			html = handleElseChngTitl(html, resp, changeOfTitleTemplate, additionalAccessTemplate);
			break;
		}

		return html;

	}

	public String handleNurse(String html, GetConnectivityFormInfoResp resp,
			List<GetNurseAccessDetailsResp> nurseAccessList, List<GetAdditionalAccessDetailsResp> additionalAccessList,
			String changeOfTitleTemplate, String additionalAccessTemplate) throws Exception { // NOSONAR

		String removePart = StringUtils.substringBetween(changeOfTitleTemplate, "{CLERK_START}", "{CLERK_END}");
		changeOfTitleTemplate = changeOfTitleTemplate.replace("{CLERK_START}" + removePart + "{CLERK_END}", "");
		String nurseAccessPart = "";
		String additionalAccessPart = "";

		if (!nurseAccessList.isEmpty()) {
			nurseAccessPart = nurseAccessList.stream().map(GetNurseAccessDetailsResp::getAccessTypeName)
					.collect(Collectors.joining("<br>"));
		}

		if (!additionalAccessList.isEmpty()) {
			additionalAccessPart = additionalAccessList.stream().map(GetAdditionalAccessDetailsResp::getAccessTypeName)
					.collect(Collectors.joining("<br>"));
		}

		Map<String, String> replacer = new HashMap<>();

		replacer.put("{PREVIOUS_TITLE}", StringUtils.defaultString(resp.getPreviousTitleTypeName()));
		replacer.put("{NEW_TITLE}", StringUtils.defaultString(resp.getNewTitleTypeName()));
		replacer.put("{PREVIOUS_LOC}", StringUtils.defaultString(resp.getPreviousLocation()));
		replacer.put("{STD_SYS_REQ_ACCESS}", StringUtils.defaultString(nurseAccessPart));
		replacer.put("{OTHER_TITLE}", StringUtils.defaultString(resp.getOtherTitle()));
		replacer.put("{SYS_ACCESS}", StringUtils.defaultString(resp.getSystemAccessName()));
		replacer.put("{ADDITIONAL_ACCESS_OPT}", StringUtils.defaultString(resp.getAdditionalAccessName()));
		replacer.put("{ADDITIONAL_ACCESS}", StringUtils.defaultString(additionalAccessPart));
		replacer.put("{NJ_HOMEROOM_PROGRAM}", StringUtils.defaultString(resp.getHomeroomProgram()));
		replacer.put("{RATIONAL}", StringUtils.defaultString(resp.getRationale()));
		replacer.put("{CHANGE_OF_TITLE_START}", "");
		replacer.put("{CHANGE_OF_TITLE_END}", "");
		replacer.put("{NURSE_START}", "");
		replacer.put("{NURSE_END}", "");
		replacer.put("{OTHER_TITLE_START}", "");
		replacer.put("{OTHER_TITLE_END}", "");

		html = html.replace("{CHANGE_OF_TITLE}", changeOfTitleTemplate);
		html = html.replace("{ADDITIONAL_ACCESS}", additionalAccessTemplate);
		html = html.replace("{NEW_HIRE}", "");
		html = html.replace("{LOCATION_TRANSFER}", "");
		html = utility.replaceString(replacer, html);

		return html;
	}

	public String handleClerk(String html, GetConnectivityFormInfoResp resp,
			List<GetNurseAccessDetailsResp> nurseAccessList, List<GetAdditionalAccessDetailsResp> additionalAccessList,
			List<GetClerkAccessDetailsResp> clerkAccessList, String changeOfTitleTemplate,
			String additionalAccessTemplate) throws Exception { // NOSONAR

		String clerkAccessPart = "";
		String nurseAccessPart = "";
		String additionalAccessPart = "";

		if (!clerkAccessList.isEmpty()) {
			clerkAccessPart = clerkAccessList.stream().map(GetClerkAccessDetailsResp::getAccessTypeName)
					.collect(Collectors.joining("<br>"));
		}

		if (!nurseAccessList.isEmpty()) {
			nurseAccessPart = nurseAccessList.stream().map(GetNurseAccessDetailsResp::getAccessTypeName)
					.collect(Collectors.joining("<br>"));
		}

		if (!additionalAccessList.isEmpty()) {
			additionalAccessPart = additionalAccessList.stream().map(GetAdditionalAccessDetailsResp::getAccessTypeName)
					.collect(Collectors.joining("<br>"));
		}

		Map<String, String> replacer = new HashMap<>();

		replacer.put("{PREVIOUS_TITLE}", StringUtils.defaultString(resp.getPreviousTitleTypeName()));
		replacer.put("{NEW_TITLE}", StringUtils.defaultString(resp.getNewTitleTypeName()));
		replacer.put("{PREVIOUS_LOC}", StringUtils.defaultString(resp.getPreviousLocation()));
		replacer.put("{REQ_ACCESS}", StringUtils.defaultString(clerkAccessPart));
		replacer.put("{STD_SYS_REQ_ACCESS}", StringUtils.defaultString(nurseAccessPart));
		replacer.put("{OTHER_TITLE}", StringUtils.defaultString(resp.getOtherTitle()));
		replacer.put("{SYS_ACCESS}", StringUtils.defaultString(resp.getSystemAccessName()));
		replacer.put("{ADDITIONAL_ACCESS_OPT}", StringUtils.defaultString(resp.getAdditionalAccessName()));
		replacer.put("{ADDITIONAL_ACCESS}", StringUtils.defaultString(additionalAccessPart));
		replacer.put("{NJ_HOMEROOM_PROGRAM}", StringUtils.defaultString(resp.getHomeroomProgram()));
		replacer.put("{RATIONAL}", StringUtils.defaultString(resp.getRationale()));
		replacer.put("{CHANGE_OF_TITLE_START}", "");
		replacer.put("{CHANGE_OF_TITLE_END}", "");
		replacer.put("{CLERK_START}", "");
		replacer.put("{CLERK_END}", "");
		replacer.put("{NURSE_START}", "");
		replacer.put("{NURSE_END}", "");
		replacer.put("{OTHER_TITLE_START}", "");
		replacer.put("{OTHER_TITLE_END}", "");

		html = html.replace("{CHANGE_OF_TITLE}", changeOfTitleTemplate);
		html = html.replace("{ADDITIONAL_ACCESS}", additionalAccessTemplate);
		html = html.replace("{NEW_HIRE}", "");
		html = html.replace("{LOCATION_TRANSFER}", "");
		html = utility.replaceString(replacer, html);

		return html;
	}

	public String handleOther(String html, GetConnectivityFormInfoResp resp,
			List<GetAdditionalAccessDetailsResp> additionalAccessList, String changeOfTitleTemplate,
			String additionalAccessTemplate) throws Exception { // NOSONAR

		String removePart = StringUtils.substringBetween(changeOfTitleTemplate, "{CLERK_START}", "{NURSE_END}");

		changeOfTitleTemplate = changeOfTitleTemplate.replace(removePart, "");

		String additionalAccessPart = "";

		if (!additionalAccessList.isEmpty()) {
			additionalAccessPart = additionalAccessList.stream().map(GetAdditionalAccessDetailsResp::getAccessTypeName)
					.collect(Collectors.joining("<br>"));
		}

		Map<String, String> replacer = new HashMap<>();

		replacer.put("{PREVIOUS_TITLE}", StringUtils.defaultString(resp.getPreviousTitleTypeName()));
		replacer.put("{NEW_TITLE}", StringUtils.defaultString(resp.getNewTitleTypeName()));
		replacer.put("{PREVIOUS_LOC}", StringUtils.defaultString(resp.getPreviousLocation()));
		replacer.put("{OTHER_TITLE}", StringUtils.defaultString(resp.getOtherTitle()));
		replacer.put("{SYS_ACCESS}", StringUtils.defaultString(resp.getSystemAccessName()));
		replacer.put("{ADDITIONAL_ACCESS_OPT}", StringUtils.defaultString(resp.getAdditionalAccessName()));
		replacer.put("{ADDITIONAL_ACCESS}", StringUtils.defaultString(additionalAccessPart));
		replacer.put("{NJ_HOMEROOM_PROGRAM}", StringUtils.defaultString(resp.getHomeroomProgram()));
		replacer.put("{RATIONAL}", StringUtils.defaultString(resp.getRationale()));
		replacer.put("{CHANGE_OF_TITLE_START}", "");
		replacer.put("{CHANGE_OF_TITLE_END}", "");
		replacer.put("{CLERK_START}", "");
		replacer.put("{NURSE_END}", "");
		replacer.put("{OTHER_TITLE_START}", "");
		replacer.put("{OTHER_TITLE_END}", "");

		html = html.replace("{CHANGE_OF_TITLE}", changeOfTitleTemplate);
		html = html.replace("{ADDITIONAL_ACCESS}", additionalAccessTemplate);
		html = html.replace("{NEW_HIRE}", "");
		html = html.replace("{LOCATION_TRANSFER}", "");
		html = utility.replaceString(replacer, html);

		return html;
	}

	public String handleElseChngTitl(String html, GetConnectivityFormInfoResp resp, String changeOfTitleTemplate,
			String additionalAccessTemplate) throws Exception { // NOSONAR

		String changeOfTitlePart = StringUtils.substringBetween(changeOfTitleTemplate, "{CHANGE_OF_TITLE_START}",
				"{CHANGE_OF_TITLE_END}");

		Map<String, String> replacer = new HashMap<>();

		replacer.put("{PREVIOUS_TITLE}", StringUtils.defaultString(resp.getPreviousTitleTypeName()));
		replacer.put("{NEW_TITLE}", StringUtils.defaultString(resp.getNewTitleTypeName()));
		replacer.put("{PREVIOUS_LOC}", StringUtils.defaultString(resp.getPreviousLocation()));

		html = html.replace("{CHANGE_OF_TITLE}", changeOfTitlePart);
		html = html.replace("{ADDITIONAL_ACCESS}", "");
		html = html.replace("{NEW_HIRE}", "");
		html = html.replace("{LOCATION_TRANSFER}", "");
		html = utility.replaceString(replacer, html);

		return html;
	}

	public String handleAdditionalAccess(String html, GetConnectivityFormInfoResp resp,
			List<GetNurseAccessDetailsResp> nurseAccessList, List<GetAdditionalAccessDetailsResp> additionalAccessList,
			List<GetClerkAccessDetailsResp> clerkAccessList, Map<String, String> configList) throws Exception { // NOSONAR

		String newHireTemplate = FileUtils.readFileToString(
				new File(configList.get("TEMPL_PATH") + File.separator + configList.get("CF_NWHR_PDF_TMPL")),
				StandardCharsets.UTF_8);
		String changeOfTitleTemplate = FileUtils.readFileToString(
				new File(configList.get("TEMPL_PATH") + File.separator + configList.get("CF_COTD_PDF_TMPL")),
				StandardCharsets.UTF_8);
		String additionalAccessTemplate = FileUtils.readFileToString(
				new File(configList.get("TEMPL_PATH") + File.separator + configList.get("CF_ADAR_PDF_TMPL")),
				StandardCharsets.UTF_8);

		Map<String, String> replacer = new HashMap<>();

		replacer.put("{EMPLOYEE_NAME}", StringUtils.defaultString(resp.getEmployeeName()));
		replacer.put("{EMP_ID_NO}",
				StringUtils.defaultString(String.valueOf((resp.getEmployeeId() == 0 ? "" : resp.getEmployeeId()))));
		replacer.put("{EMP_EMAIL}", StringUtils.defaultString(resp.getEmployeeEmail()));
		replacer.put("{NEW_HIRE_TITLE}", StringUtils.defaultString(resp.getTitleTypeName()));

		html = html.replace("{NEW_HIRE}", newHireTemplate);
		html = utility.replaceString(replacer, html);

		switch (StringUtils.defaultString(resp.getTitleType()).toUpperCase()) {

		case "NRSE":
			String removePart = StringUtils.substringBetween(changeOfTitleTemplate, "{CHANGE_OF_TITLE_START}",
					"{CLERK_END}");
			changeOfTitleTemplate = changeOfTitleTemplate
					.replace("{CHANGE_OF_TITLE_START}" + removePart + "{CLERK_END}", "");
			html = handleNurse(html, resp, nurseAccessList, additionalAccessList, changeOfTitleTemplate,
					additionalAccessTemplate);
			break;

		case "CLRK":
			String removePartClerk = StringUtils.substringBetween(changeOfTitleTemplate, "{CHANGE_OF_TITLE_START}",
					"{CHANGE_OF_TITLE_END}");

			changeOfTitleTemplate = changeOfTitleTemplate.replace(removePartClerk, "");
			html = handleClerk(html, resp, nurseAccessList, additionalAccessList, clerkAccessList,
					changeOfTitleTemplate, additionalAccessTemplate);
			break;

		case "OTHR":
			String removePartOther = StringUtils.substringBetween(changeOfTitleTemplate, "{CHANGE_OF_TITLE_START}",
					"{CHANGE_OF_TITLE_END}");

			changeOfTitleTemplate = changeOfTitleTemplate.replace(removePartOther, "");
			html = handleOther(html, resp, additionalAccessList, changeOfTitleTemplate, additionalAccessTemplate);
			break;

		default:
			html = handleElseAddiAcss(html, newHireTemplate, replacer);
			break;
		}

		return html;

	}

	public String handleElseAddiAcss(String html, String newHireTemplate, Map<String, String> replacer)
			throws Exception { // NOSONAR

		html = html.replace("{NEW_HIRE}", newHireTemplate);
		html = html.replace("{LOCATION_TRANSFER}", "");
		html = html.replace("{CHANGE_OF_TITLE}", "");
		html = html.replace("{ADDITIONAL_ACCESS}", "");
		html = utility.replaceString(replacer, html);

		return html;
	}

	public String handleApprovalStatus(String approvalStatus, String approvalTemplate, // NOSONAR
			List<GetConnectivityApprovalStatusResp> approvalStatusList, String headerApporvalStatus, String status)
			throws Exception { // NOSONAR

		String approvalSection = "";

		if (!"DF".equalsIgnoreCase(approvalStatus) && approvalTemplate != null && approvalStatusList != null
				&& !approvalStatusList.isEmpty()) {
			List<LookupDetails> lookupList = userDetailsRepo.getLookupValues("APRVSTS");
			Map<String, String> approvalStatusKeyVal = new HashMap<>();
			if (lookupList != null) {
				for (LookupDetails lk : lookupList) {
					approvalStatusKeyVal.put(lk.getLookupabbreviation(), lk.getLookupvalue());
				}
			}

			boolean isRejected = approvalStatusList.stream()
					.anyMatch(ap -> "RJ".equalsIgnoreCase(ap.getAprvStatusAbbrev()));
			boolean isApproved = approvalStatusList.stream()
					.allMatch(ap -> "AP".equalsIgnoreCase(ap.getAprvStatusAbbrev()));

			if (isRejected) {
				String value = approvalStatusKeyVal.getOrDefault("RJ", "");
				approvalTemplate = approvalTemplate.replace("{APPROVAL_STATUS_VALUE}", value);
			} else if (isApproved) {
				String value = approvalStatusKeyVal.getOrDefault("AP", "");
				approvalTemplate = approvalTemplate.replace("{APPROVAL_STATUS_VALUE}", value);
			} else {
				approvalTemplate = approvalTemplate.replace("{APPROVAL_STATUS_VALUE}", status);
			}
			String approvalRowTemplate = StringUtils.substringBetween(approvalTemplate, "{ROW_START}", "{ROW_END}");

			if (approvalRowTemplate != null) {

				StringBuilder approvalRows = new StringBuilder();

				boolean rejectedFound = false;

				for (GetConnectivityApprovalStatusResp ap : approvalStatusList) {

					boolean checkIfRejected = "RJ".equalsIgnoreCase(ap.getAprvStatusAbbrev());

					Map<String, String> approvalMap = new HashMap<>();

					if (StringUtils.isBlank(headerApporvalStatus) && StringUtils.isBlank(ap.getStatusUpdatedOn())) {
						headerApporvalStatus = ap.getApprovalStatus();
					}

					approvalMap.put("{APPROVED_BY}", StringUtils.defaultString(ap.getApproverName()));

					if (StringUtils.isNotBlank(ap.getStatusUpdatedOn())) {
						ap.setStatusUpdatedOn(utility.changeDateFormatPattern(ap.getStatusUpdatedOn(),
								"yyyy-MM-dd HH:mm:ss", "MM-dd-yyyy HH:mm:ss"));
					}

					if (isRejected && rejectedFound) {
						// After a rejected record, blank the APPROVED_DATE
						approvalMap.put("{APPROVED_DATE}", "");
					} else {
						approvalMap
								.put("{APPROVED_DATE}",
										!checkIfRejected
												? StringUtils.defaultIfBlank(ap.getStatusUpdatedOn(),
														StringUtils.defaultIfBlank(ap.getApprovalStatus(),
																StringUtils.defaultString(status)))
												: ap.getApprovalStatus());
					}

					// If current record is rejected
					if (checkIfRejected) {
						rejectedFound = true;
					}

					approvalRows.append(utility.replaceString(approvalMap, approvalRowTemplate));
				}

				Map<String, String> headerMap = new HashMap<>();
				headerMap.put("{APPROVAL_STATUS_VALUE}", StringUtils.defaultIfBlank(headerApporvalStatus, ""));

				approvalSection = approvalTemplate.replace("{ROW_START}" + approvalRowTemplate + "{ROW_END}",
						approvalRows.toString());

				approvalSection = approvalSection.replace("{ROW_START}", "").replace("{ROW_END}", "");
				approvalSection = utility.replaceString(headerMap, approvalSection);
			}
		}

		return approvalSection;
	}

	@Override
	public boolean printPageConectivity(ConnectivityFormRequestParams connectivityFormRequestParams,
			StringBuilder pdfFileLocRet, StringBuilder modifiedTemplateRet, StringBuilder mainHtmlRet,
			String subFolder) {

		boolean processReturn = false;

		try {

			List<ConnectivityFormDetailsResp> connectivityFormList = connectivityFormRepo
					.getConnectivityFormDetailsRepo(connectivityFormRequestParams);

			Map<String, String> configList = utility.getConfigList("FILETMPL,TEMPL_PATH,CF_PRINT_PAGE");

			String templatePath = configList.get("TEMPL_PATH") + File.separator + configList.get("CF_PRINT_PAGE");

			String html = FileUtils.readFileToString(new File(templatePath), StandardCharsets.UTF_8);

			String templatePathModified = configList.get("FILETMPL") + File.separator + "Modified_Template.html";

			boolean isDataPresent = false;

			String rowTemplate = StringUtils.substringBetween(html, "{ROW_START}", "{ROW_END}");

			if (rowTemplate != null && CollectionUtils.isNotEmpty(connectivityFormList)) {

				StringBuilder rows = new StringBuilder();

				for (ConnectivityFormDetailsResp resp : connectivityFormList) {

					Map<String, String> replacers = new HashMap<>();

					replacers.put("{CF_NO}", "CF" + String.valueOf(resp.getFormNo())); // NOSONAR
					replacers.put("{ROUTING_NO}", String.valueOf(resp.getRouteNo()));
					replacers.put("{FORM_TYPE}", StringUtils.defaultString(resp.getFormType()));
					replacers.put("{CF_TITLE}", StringUtils.defaultString(resp.getTitle()));
					replacers.put("{CF_INITIATOR}", StringUtils.defaultString(resp.getInitiatedByName()));
					replacers.put("{CF_STATUS}", StringUtils.defaultString(resp.getStatus()));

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
