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
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.BudgetTransferStatusReq;
import com.form.approval.routing.model.request.CopyBudgetTransferFormReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.FormDocumentReq;
import com.form.approval.routing.model.request.GetBudgetTransferFormReq;
import com.form.approval.routing.model.request.UpdateBudgetTransferFormReq;
import com.form.approval.routing.repo.BudgetTransferFormRepo;
import com.form.approval.routing.repo.FileUploadRepo;
import com.form.approval.routing.repo.RouteInfoRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.repo.UserFormRepo;
import com.form.approval.routing.response.BudgetTransferDetailResp;
import com.form.approval.routing.response.BudgetTransferDocResp;
import com.form.approval.routing.response.BudgetTransferInfoResp;
import com.form.approval.routing.response.CopyBudgetTransferForm;
import com.form.approval.routing.response.FileDetails;
import com.form.approval.routing.response.FormCopyResponse;
import com.form.approval.routing.response.GetBudgetApprovalStatusResp;
import com.form.approval.routing.response.GetBudgetTransferFormDetailResp;
import com.form.approval.routing.response.GetBudgetTransferFormInfoResp;
import com.form.approval.routing.response.GetBudgetTransferFormResp;
import com.form.approval.routing.response.Locations;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.UpdateBudgetTransferResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.response.UserRouteResponse;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Service
public class BudgetTransferFormServcImpl implements IBudgetTransferFormServcImpl {
	private final Logger logger = LogManager.getLogger(BudgetTransferFormServcImpl.class);

	private Utility utility;
	private BudgetTransferFormRepo budgetTransferFormRepo;
	private UserDetailsRepo userDetailsRepo;
	private RouteInfoRepo routeInfoRepo;
	private UserFormRepo userFormRepo;
	private FileUploadRepo fileUploadRepo;
	private IFileUploadService iFileUploadService;

	@Autowired
	BudgetTransferFormServcImpl(Utility utility, BudgetTransferFormRepo budgetTransferFormRepo,
			UserDetailsRepo userDetailsRepo, RouteInfoRepo routeInfoRepo, UserFormRepo userFormRepo,
			FileUploadRepo fileUploadRepo, IFileUploadService iFileUploadService) {
		this.utility = utility;
		this.budgetTransferFormRepo = budgetTransferFormRepo;
		this.userDetailsRepo = userDetailsRepo;
		this.routeInfoRepo = routeInfoRepo;
		this.userFormRepo = userFormRepo;
		this.fileUploadRepo = fileUploadRepo;
		this.iFileUploadService = iFileUploadService;
	}

	public BudgetTransferDetailResp getBudgetTransferFormDetails(GetBudgetTransferFormReq getBudgetTransferFormReq) {
		logger.debug("Request for getBudgetTransferFormDetails: \n{}",
				utility.printJson(getBudgetTransferFormReq) != null ? utility.printJson(getBudgetTransferFormReq)
						: getBudgetTransferFormReq);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(getBudgetTransferFormReq.getConfigKeys())) {
				configList = utility.getConfigList(getBudgetTransferFormReq.getConfigKeys());
			}
			List<GetBudgetTransferFormResp> budgettransferFormList = budgetTransferFormRepo
					.getBudgetTransferForm(getBudgetTransferFormReq);

			List<Long> countList = budgetTransferFormRepo.getBudgetTransferFormCount(getBudgetTransferFormReq);

			List<LookupDetails> lookupList = new ArrayList<>();
			if (!StringUtils.isEmpty(getBudgetTransferFormReq.getLookupType())) {
				lookupList = userDetailsRepo.getLookupValues(getBudgetTransferFormReq.getLookupType());
			}

			List<UserFormInfoResp> formList = new ArrayList<>();
			if (!StringUtils.isEmpty(getBudgetTransferFormReq.getFormInfoType())) {
				formList = userFormRepo.getFormInfoList(getBudgetTransferFormReq.getFormInfoType());
			}

			List<UserResponse> bulkApproveUserList = new ArrayList<>();
			if (StringUtils.isNotBlank(getBudgetTransferFormReq.getBulkApproveUserType())) {
				bulkApproveUserList = budgetTransferFormRepo.getBulkUserList(
						getBudgetTransferFormReq.getBulkApproveUserType(),
						getBudgetTransferFormReq.getAlternateApproverIds());
			}

			BudgetTransferDetailResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(budgettransferFormList)) {
				commonResponse = new BudgetTransferDetailResp(true, Constant.getMessageMap().get(Constant.GBTF_RFS),
						utility.responseDate(LocalDateTime.now()), configList, budgettransferFormList, countList.get(0),
						lookupList, formList, bulkApproveUserList);
				logger.info("Budget transfer data found for form number: {}", getBudgetTransferFormReq.getFormNo());
			} else {
				commonResponse = new BudgetTransferDetailResp(true, Constant.getMessageMap().get(Constant.GBTF_RNS),
						utility.responseDate(LocalDateTime.now()), configList, new ArrayList<>(), 0, lookupList,
						formList, bulkApproveUserList);
				logger.info("No budget transfer data found for form number: {}", getBudgetTransferFormReq.getFormNo());
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching budget transfer details data:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

	public BudgetTransferInfoResp getBudgetTransferFormInfo(GetBudgetTransferFormReq getBudgetTransferFormReq) {
		logger.debug("Request for getBudgetTransferFormInfo: \n{}",
				utility.printJson(getBudgetTransferFormReq) != null ? utility.printJson(getBudgetTransferFormReq)
						: getBudgetTransferFormReq);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(getBudgetTransferFormReq.getConfigKeys())) {
				configList = utility.getConfigList(getBudgetTransferFormReq.getConfigKeys());
			}

			List<Locations> locationList = userDetailsRepo.getLocationList(getBudgetTransferFormReq.getDisplayValue());

			List<GetBudgetTransferFormInfoResp> budgettransferFormList = budgetTransferFormRepo
					.getBudgetTransferFormInfo(getBudgetTransferFormReq.getFormNo());

			String routeUserId = getBudgetTransferFormReq.getLoggedInUserId();

			List<UserRouteResponse> routeList = routeInfoRepo.getUserRouteInfo(getBudgetTransferFormReq.getRouteType(),
					routeUserId);

			List<GetBudgetTransferFormDetailResp> budgettransferFormDetail = budgetTransferFormRepo
					.getBudgetTransferFormDetail(getBudgetTransferFormReq.getFormNo());

			List<BudgetTransferDocResp> budgettransferFormDocList = budgetTransferFormRepo
					.budgetTransferDocument(getBudgetTransferFormReq.getId(), getBudgetTransferFormReq.getFormNo());

			List<GetBudgetApprovalStatusResp> approvalStatusList = budgetTransferFormRepo
					.getBudgetTransferFormRouting(getBudgetTransferFormReq.getFormNo());

			BudgetTransferInfoResp commonResponse = null;

			List<FileDetails> documentList = new ArrayList<>();

			if (getBudgetTransferFormReq.getFormNo() > 0) {
				documentList = fileUploadRepo.getBudgetTransferFileDetails(0, getBudgetTransferFormReq.getFormNo());
			}

			if (CollectionUtils.isNotEmpty(budgettransferFormList)) {

				commonResponse = new BudgetTransferInfoResp(true, Constant.getMessageMap().get(Constant.GBTF_RFS),
						utility.responseDate(LocalDateTime.now()), configList, routeList, locationList,
						budgettransferFormList, budgettransferFormDetail, budgettransferFormDocList, approvalStatusList,
						null);
				commonResponse.setFormAbbrev(budgettransferFormList.get(0).getFormAbbrev());
				commonResponse.setDocumentList(documentList);
				logger.info("Budget transfer form info found for formNo: {}", getBudgetTransferFormReq.getFormNo());

			} else {
				commonResponse = new BudgetTransferInfoResp(true, Constant.getMessageMap().get(Constant.GBTF_RNS),
						utility.responseDate(LocalDateTime.now()), configList, routeList, locationList,
						new ArrayList<>(), budgettransferFormDetail, budgettransferFormDocList, approvalStatusList,
						null);
				commonResponse.setDocumentList(documentList);
				logger.info("No budget transfer form info found for formNo: {}", getBudgetTransferFormReq.getFormNo());
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching budget transfer form info data:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public UpdateBudgetTransferResp updateBudgetTransferFormDetails(
			UpdateBudgetTransferFormReq updateBudgetTransferFormReq) throws JsonProcessingException {
		logger.debug("Request for updateBudgetTransferFormDetails: \n{}",
				utility.printJson(updateBudgetTransferFormReq) != null ? utility.printJson(updateBudgetTransferFormReq)
						: updateBudgetTransferFormReq);
		try {
			UpdateBudgetTransferResp updateBudgetTransferResp = null;

			List<Long> respList = budgetTransferFormRepo.updateBudgetTransferForm(updateBudgetTransferFormReq);
			if (CollectionUtils.isNotEmpty(respList) && respList.get(0) > 0) {
				if (StringUtils.equalsAnyIgnoreCase(updateBudgetTransferFormReq.getFormStatus(), "SV")) {
					updateBudgetTransferResp = new UpdateBudgetTransferResp(true,
							Constant.getMessageMap().get(Constant.UBF_FSS), utility.responseDate(LocalDateTime.now()),
							respList.get(0));
					logger.info("Form submitted successfully for routed for formNo: {}",
							updateBudgetTransferFormReq.getFormNumber());
				} else {
					updateBudgetTransferResp = new UpdateBudgetTransferResp(true,
							Constant.getMessageMap().get(Constant.UBF_RUS), utility.responseDate(LocalDateTime.now()),
							respList.get(0));
					logger.info("Form {} successfully for formNo: {}",
							utility.formStatusValueByAbbr(updateBudgetTransferFormReq.getFormStatus() != null// NOSONAR
									? updateBudgetTransferFormReq.getFormStatus()// NOSONAR
									: ""), // NOSONAR
							updateBudgetTransferFormReq.getFormNumber());
				}
				return updateBudgetTransferResp;
			} else {
				updateBudgetTransferResp = new UpdateBudgetTransferResp(false,
						Constant.getMessageMap().get(Constant.UBF_UTU), utility.responseDate(LocalDateTime.now()),
						respList.get(0));
				logger.info("Unable to update the form.");

				return updateBudgetTransferResp;
			}

		} catch (SQLException e) {
			logger.error("Exception occured while updating Budget Transfer Form Details : {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	public CopyBudgetTransferForm copyBudgetTransferForm(CopyBudgetTransferFormReq copyBudgetTransferFormReq) {// NOSONAR
		logger.debug("Request for copyBudgetTransferForm: \n{}",
				utility.printJson(copyBudgetTransferFormReq) != null ? utility.printJson(copyBudgetTransferFormReq)
						: copyBudgetTransferFormReq);

		try {

			List<FormCopyResponse> copyBudgetTransferFormList = budgetTransferFormRepo
					.copyBudgetTransferFormDetail(copyBudgetTransferFormReq);

			Long count = CollectionUtils.size(copyBudgetTransferFormList) > 0
					? copyBudgetTransferFormList.get(0).getFormNo()
					: 0l;

			CopyBudgetTransferForm commonResponse = null;

			if (CollectionUtils.isNotEmpty(copyBudgetTransferFormList) && count > 0) {

				FormCopyResponse dto = copyBudgetTransferFormList.get(0);

				List<FileDetails> documentList = new ArrayList<>();

				if (dto.getFormNo() > 0) {
					documentList = fileUploadRepo.getBudgetTransferFileDetails(0,
							copyBudgetTransferFormReq.getFormNo());
				}
				for (FileDetails fd : documentList) {
					Resource resource = iFileUploadService.getFilesForDownload(fd.getId(), fd.getFormNo(), "CFRM");
					FormDocumentReq formDocReq = new FormDocumentReq(dto.getFormNo(),
							copyBudgetTransferFormReq.getFormId(), 1,
							FilenameUtils.getName(StringUtils.replace(resource.getFilename(), "%20", " ")),
							AES.encrypt(String.valueOf(copyBudgetTransferFormReq.getInitiatedBy()), Constant.SALT_AES),
							"CFRM");

					formDocReq.setId(fd.getId());

					MultipartFile multipartFile = utility.convertFileToMultipartFile(resource.getFile());

					FormDocumentReq response = iFileUploadService.uploadAndParseFile(multipartFile, formDocReq);// NOSONAR

					if (response.isSuccess()) {
						logger.info("File uploaded sucessfully from budget transfer API :{}",
								copyBudgetTransferFormReq);

						FileUtils.deleteQuietly(resource.getFile());
					}

				}

				String template = Constant.getMessageMap().get(Constant.CAF_RIS);

				String finalMessage = template
						.replace("{FORM_TYPE}", dto.getFormType() != null ? dto.getFormType() : "").replace("{FORM_NO}",
								String.valueOf(dto.getFormNo()) != null ? String.valueOf(dto.getFormNo()) : "");

				commonResponse = new CopyBudgetTransferForm(true, finalMessage,
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("New Draft {} #{} has been create successfully.", dto.getFormType(), dto.getFormNo());
			} else {
				commonResponse = new CopyBudgetTransferForm(false, Constant.getMessageMap().get(Constant.CBF_UIR),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form copy unsuccessful for formNumber: {}", copyBudgetTransferFormReq.getFormNo());
			}

			return commonResponse;

		} catch (SQLException | IOException e) {
			logger.error("Exception occured while copying form for copyBudgetTransferForm:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

	public CopyBudgetTransferForm updateBudgetTransferFormStatus(BudgetTransferStatusReq budgetTransferStatus) {
		logger.debug("Request for updateBudgetTransferFormStatus: \n{}",
				utility.printJson(budgetTransferStatus) != null ? utility.printJson(budgetTransferStatus)
						: budgetTransferStatus);

		try {

			List<Long> updateBudgetTransferFormStatusList;

			if (("A".equals((budgetTransferStatus.getIndicator())) || "R".equals((budgetTransferStatus.getIndicator())))
					&& !StringUtils.isAllBlank(budgetTransferStatus.getFormNos())
					&& budgetTransferStatus.getFormNo() == 0) {
				updateBudgetTransferFormStatusList = budgetTransferFormRepo
						.updateBudgetTransferFormStatusMultipleRepo(budgetTransferStatus);
			} else {
				updateBudgetTransferFormStatusList = budgetTransferFormRepo
						.updateBudgetTransferStatusRepo(budgetTransferStatus);
			}

			Long count = CollectionUtils.size(updateBudgetTransferFormStatusList) > 0
					? updateBudgetTransferFormStatusList.get(0)
					: 0l;

			CopyBudgetTransferForm commonResponse = null;

			if (CollectionUtils.isNotEmpty(updateBudgetTransferFormStatusList) && count > 0
					&& StringUtils.equalsIgnoreCase(budgetTransferStatus.getIndicator(), "A")) {
				commonResponse = new CopyBudgetTransferForm(true, Constant.getMessageMap().get(Constant.UBTF_RAS),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form approved successfully for formNumber: {}", budgetTransferStatus.getFormNo());
			} else if (CollectionUtils.isNotEmpty(updateBudgetTransferFormStatusList) && count > 0
					&& StringUtils.equalsIgnoreCase(budgetTransferStatus.getIndicator(), "D")) {
				commonResponse = new CopyBudgetTransferForm(true, Constant.getMessageMap().get(Constant.UBTF_RDS),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form deleted successfully for formNumber: {}", budgetTransferStatus.getFormNo());
			} else if (CollectionUtils.isNotEmpty(updateBudgetTransferFormStatusList) && count > 0
					&& StringUtils.equalsIgnoreCase(budgetTransferStatus.getIndicator(), "R")) {
				commonResponse = new CopyBudgetTransferForm(true, Constant.getMessageMap().get(Constant.UBTF_RRS),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("E Form rejected successfully for formNumber: {}", budgetTransferStatus.getFormNo());
			} else {
				commonResponse = new CopyBudgetTransferForm(false, Constant.getMessageMap().get(Constant.UBTF_UUR),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form status update unsuccessful for formNumber: {}", budgetTransferStatus.getFormNo());
			}

			if (budgetTransferStatus.isGetBudgetTransferFormData()) {
				GetBudgetTransferFormReq budgetTransferFormRequestParams = new GetBudgetTransferFormReq(0l, 0l,
						budgetTransferStatus.getPageSize(), budgetTransferStatus.getPageNumber(),
						budgetTransferStatus.getUserId(), budgetTransferStatus.getCallFrom(), "", "", "", "", "", 0l,
						0l, "", 0l, "", 0l, "", "", "", "", "", "");
				BudgetTransferDetailResp budgetTransferFormDetailsFinalResp = getBudgetTransferFormDetails(
						budgetTransferFormRequestParams);
				commonResponse.setBudgetTransferDetailResp(budgetTransferFormDetailsFinalResp);
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while updating Budget Transfer FormS tatus:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public boolean downloadBudgetTransferPdf(DownloadPdfReq downloadPdfReq, StringBuilder pdfFileLocRet, // NOSONAR
			StringBuilder modifiedTemplateRet, StringBuilder mainHtmlRet, String subFolder) {

		logger.debug("Request for downloadBudgetTransferPdf: \n{}",
				utility.printJson(downloadPdfReq) != null ? utility.printJson(downloadPdfReq) : downloadPdfReq);

		try {

			List<GetBudgetTransferFormInfoResp> budgettransferFormList = budgetTransferFormRepo
					.getBudgetTransferFormInfo(downloadPdfReq.getFormNo());

			List<GetBudgetTransferFormDetailResp> accountDetails = budgetTransferFormRepo// NOSONAR
					.getBudgetTransferFormDetail(downloadPdfReq.getFormNo());

			List<GetBudgetApprovalStatusResp> approvalStatusList = budgetTransferFormRepo// NOSONAR
					.getBudgetTransferFormRouting(downloadPdfReq.getFormNo());
			String status = Constant.getMessageMap().get(Constant.DEC_PNDG);// NOSONAR
			String approvalStatus = budgettransferFormList.get(0).getFormStatus();// NOSONAR
			Map<String, String> configList = utility// NOSONAR
					.getConfigList(
							"FILETMPL,TEMPL_PATH,AFBUDGTTRNSRPT_INS_TEMPT,AFBUDGTTRNSRPT_APPROVAL_STATUS_TEMPT,AFBDGTPRPT_ATTACHMENT_TMPL");

			if (budgettransferFormList == null || budgettransferFormList.isEmpty()) {
				logger.info("No budget transfer form list found for form number: {}", downloadPdfReq.getFormNo());
				return false;
			}

			GetBudgetTransferFormInfoResp resp = budgettransferFormList.get(0);

			String pdfFileName = resp.getFormType() + "_B" + resp.getFormNo() + ".pdf";

			String pdfFileLoc = configList.get("FILETMPL") + File.separator + subFolder + pdfFileName;

			String templatePath = configList.get("TEMPL_PATH") + File.separator
					+ configList.get("AFBUDGTTRNSRPT_INS_TEMPT");

			String html = FileUtils.readFileToString(new File(templatePath), StandardCharsets.UTF_8);

			String modifiedTemplate = configList.get("FILETMPL") + File.separator + "Modified_BudgetTransfer.html";

			String attachmentTemplate = FileUtils.readFileToString(new File(
					configList.get("TEMPL_PATH") + File.separator + configList.get("AFBDGTPRPT_ATTACHMENT_TMPL")),
					StandardCharsets.UTF_8);

			/* ================= ATTACHMENT SECTION ================= */

			String attachmentSection = "";

			if ("P".equalsIgnoreCase(downloadPdfReq.getCalledFrom())) {

				List<BudgetTransferDocResp> budgettransferFormDocList = budgetTransferFormRepo.budgetTransferDocument(0,
						downloadPdfReq.getFormNo());

				Map<String, String> attachmentMap = new HashMap<>();

				attachmentMap.put("{ATTACHMENT_VALUE}", (!budgettransferFormDocList.isEmpty()) ? "Yes" : "No");

				attachmentSection = utility.replaceString(attachmentMap, attachmentTemplate);
			}

			html = html.replace("{ATTACHMENT}", attachmentSection);

			String approvalTemplate = FileUtils.readFileToString(new File(configList.get("TEMPL_PATH") + File.separator
					+ configList.get("AFBUDGTTRNSRPT_APPROVAL_STATUS_TEMPT")), StandardCharsets.UTF_8);

			/* ================= ACCOUNT DETAILS ================= */

			String accountSection = "";
			double totalToAmount = 0.0;
			double totalFromAmount = 0.0;

			if (accountDetails != null && !accountDetails.isEmpty()) {

				String accountRowTemplate = StringUtils.substringBetween(html, "{ACCOUNT_ROW_START}",
						"{ACCOUNT_ROW_END}");

				StringBuilder accountRows = new StringBuilder();

				for (GetBudgetTransferFormDetailResp acc : accountDetails) {

					Map<String, String> rowMap = new HashMap<>();
					String accountNo = acc.getAccount();
					String accountStr = String.valueOf(accountNo);
					accountStr = accountStr.replace("-", "");
					accountStr = accountStr.replaceAll("\\D", "");
					Pattern pattern = Pattern
							.compile("^(\\d{0,2})(\\d{0,3})(\\d{0,3})(\\d{0,3})(\\d{0,3})(\\d{0,2})(\\d{0,4})");
					Matcher matcher = pattern.matcher(accountStr);
					String formattedAccount = accountStr;
					if (matcher.find()) {
						formattedAccount = matcher.replaceFirst("$1-$2-$3-$4-$5-$6-$7").replaceAll("-+$", "");// NOSONAR
					}
					rowMap.put("{ACCOUNT_NO}", formattedAccount);
					rowMap.put("{DESCRIPTION}", StringUtils.defaultString(acc.getDescription()));
					rowMap.put("{BALANCE}", acc.getAcBalance());
					rowMap.put("{TO_AMOUNT}", acc.getToAmount());
					rowMap.put("{FROM_AMOUNT}", acc.getFromAmount());

					totalToAmount += Double.parseDouble(acc.getToAmount());
					totalFromAmount += Double.parseDouble(acc.getFromAmount());

					accountRows.append(utility.replaceString(rowMap, accountRowTemplate));
				}

				accountSection = html.substring(html.indexOf("{ACCOUNT_SECTION_START}"),
						html.indexOf("{ACCOUNT_SECTION_END}") + "{ACCOUNT_SECTION_END}".length());

				accountSection = accountSection.replace(
						"{ACCOUNT_ROW_START}" + accountRowTemplate + "{ACCOUNT_ROW_END}", accountRows.toString());

				accountSection = accountSection.replace("{TOTAL_TO_AMOUNT}", String.format("%.2f", totalToAmount))
						.replace("{TOTAL_FROM_AMOUNT}", String.format("%.2f", totalFromAmount));

				accountSection = accountSection.replace("{ACCOUNT_SECTION_START}", "").replace("{ACCOUNT_SECTION_END}",
						"");
			}

			/* Replace full section */
			html = html.replace(
					StringUtils.substringBetween(html, "{ACCOUNT_SECTION_START}", "{ACCOUNT_SECTION_END}") != null
							? "{ACCOUNT_SECTION_START}" + StringUtils.substringBetween(html, "{ACCOUNT_SECTION_START}",
									"{ACCOUNT_SECTION_END}") + "{ACCOUNT_SECTION_END}"
							: "",
					accountSection);

			/* ================= APPROVAL SECTION ================= */

			String approvalSection = "";
			String headerApporvalStatus = null;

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

					for (GetBudgetApprovalStatusResp ap : approvalStatusList) {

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
							approvalMap.put("{APPROVED_DATE}",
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

			/* ================= MAIN PLACEHOLDERS ================= */

			Map<String, String> replacers = new HashMap<>();

			replacers.put("{ATTACHMENT_NAME}", StringUtils.defaultIfBlank(pdfFileName, ""));
			replacers.put("{REQUEST_ID}",
					StringUtils.isNotBlank(String.valueOf(resp.getFormNo())) ? "B" + resp.getFormNo() : "");
			replacers.put("{ROUTING_ID}", StringUtils.defaultIfBlank(String.valueOf(resp.getRoutingId()), ""));
			replacers.put("{TITLE}", StringUtils.defaultIfBlank(resp.getFormTitle(), ""));
			if (StringUtils.isNotBlank(resp.getBudgetTransferDatetime())) {
				resp.setBudgetTransferDatetime(
						utility.changeDateFormatPattern(resp.getBudgetTransferDatetime(), "dd.MM.yyyy", "yyyy-MM-dd"));
			}
			replacers.put("{BUDGET_TRANSFER_DATE}", StringUtils.defaultIfBlank(resp.getBudgetTransferDatetime(), ""));
			if (StringUtils.isNotBlank(resp.getInitiatedOn())) {
				resp.setInitiatedOn(utility.changeDateFormatPattern(resp.getInitiatedOn(), "MM.dd.yyyy HH:mm",
						"yyyy-MM-dd HH:mm:ss"));
			}
			replacers.put("{SUBMITTED_DATE_TIME}", StringUtils.defaultIfBlank(resp.getInitiatedOn(), ""));
			replacers.put("{COST_CENTER}", StringUtils.defaultIfBlank(String.valueOf(resp.getLocationName()), ""));
			replacers.put("{REQUESTOR}", StringUtils.defaultIfBlank(resp.getRequestor(), ""));
			replacers.put("{ORIGINATED_BY}", StringUtils.defaultIfBlank(resp.getInitiatedByName(), ""));
			replacers.put("{JUSTIFICATION_FOR_TRANSFER}", StringUtils.defaultIfBlank(resp.getJustification(), ""));
			replacers.put("{APPROVAL_STATUS}", approvalSection);
			if ("DF".equalsIgnoreCase(approvalStatus)) {
				replacers.put("{TOTAL_TO_AMOUNT}",
						StringUtils.defaultIfBlank(String.format("%.2f", totalToAmount), ""));
				replacers.put("{TOTAL_FROM_AMOUNT}",
						StringUtils.defaultIfBlank(String.format("%.2f", totalFromAmount), ""));
				replacers.put("{AMOUNT_START}", "");
				replacers.put("{AMOUNT_END}", "");
			} else {
				String amountHtml = StringUtils.substringBetween(html, "{AMOUNT_START}", "{AMOUNT_END}");
				replacers.put(amountHtml, "");
				replacers.put("{AMOUNT_START}", "");
				replacers.put("{AMOUNT_END}", "");
			}
			replacers.put("{SUBMITTED_BY}", StringUtils.defaultIfBlank(resp.getInitiatedByName(), ""));
			if (StringUtils.isNotBlank(resp.getInitiatedOn())) {
				resp.setInitiatedOn(utility.changeDateFormatPattern(resp.getInitiatedOn(), "yyyy-MM-dd HH:mm:ss",
						"MM/dd/yyyy HH:mm:ss"));
			}
			replacers.put("{SUBMITTED_BYDATE}", StringUtils.defaultIfBlank(resp.getInitiatedOn(), ""));
			html = utility.replaceString(replacers, html);

			pdfFileLocRet.append(pdfFileLoc);
			modifiedTemplateRet.append(modifiedTemplate);
			mainHtmlRet.append(html);
			logger.info("Budget Transfer PDF generated successfully for formNumber: {}", downloadPdfReq.getFormNo());
			return true;

		} catch (SQLException | IOException e) {
			logger.error("Exception while generating Budget Transfer PDF: {}{}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public boolean printBudgetTransfer(GetBudgetTransferFormReq getBudgetTransferFormReq, StringBuilder pdfFileLocRet,
			StringBuilder modifiedTemplateRet, StringBuilder mainHtmlRet, String subFolder) {

		boolean processReturn = false;

		try {

			List<GetBudgetTransferFormResp> budgettransferFormList = budgetTransferFormRepo
					.getBudgetTransferForm(getBudgetTransferFormReq);

			Map<String, String> configList = utility.getConfigList("FILETMPL,TEMPL_PATH,OF_PRINT_PAGE");

			String templatePath = configList.get("TEMPL_PATH") + File.separator + configList.get("OF_PRINT_PAGE");

			String html = FileUtils.readFileToString(new File(templatePath), StandardCharsets.UTF_8);

			String templatePathModified = configList.get("FILETMPL") + File.separator + "Modified_Template.html";

			boolean isDataPresent = false;

			String rowTemplate = StringUtils.substringBetween(html, "{ROW_START}", "{ROW_END}");

			if (rowTemplate != null && CollectionUtils.isNotEmpty(budgettransferFormList)) {

				StringBuilder rows = new StringBuilder();

				for (GetBudgetTransferFormResp resp : budgettransferFormList) {

					Map<String, String> replacers = new HashMap<>();

					replacers.put("{OF_NO}", "B" + String.valueOf(resp.getFormNo())); // NOSONAR
					replacers.put("{ROUTING_NO}", String.valueOf(resp.getRoutingNo()));
					replacers.put("{FORM_TYPE}", StringUtils.defaultString(resp.getFormType()));
					replacers.put("{OF_TITLE}", StringUtils.defaultString(resp.getFormTitle()));
					replacers.put("{OF_INITIATOR}", StringUtils.defaultString(resp.getInitiatedByName()));
					replacers.put("{OF_STATUS}", StringUtils.defaultString(resp.getFormStatus()));

					replacers.put("{SUBMITTED_DATE_TIME}", StringUtils.defaultString(resp.getSubmittedDateTime()));

					replacers.put("{FINALIZED_DATE_TIME}", StringUtils.defaultString(resp.getFinalizedDatetime()));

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
