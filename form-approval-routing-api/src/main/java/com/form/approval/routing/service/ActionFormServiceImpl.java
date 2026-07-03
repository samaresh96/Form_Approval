/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.output.FileWriterWithEncoding;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.supercsv.cellprocessor.Optional;
import org.supercsv.cellprocessor.ift.CellProcessor;
import org.supercsv.io.CsvBeanWriter;
import org.supercsv.io.ICsvBeanWriter;
import org.supercsv.prefs.CsvPreference;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.AFCommentReq;
import com.form.approval.routing.model.request.ActionFormRequestParams;
import com.form.approval.routing.model.request.CopyActionFormReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.ExtracompCsvRow;
import com.form.approval.routing.model.request.ExtracompHRCsvRow;
import com.form.approval.routing.model.request.FormDocumentReq;
import com.form.approval.routing.model.request.FormInfoReq;
import com.form.approval.routing.model.request.GetActionFormReq;
import com.form.approval.routing.model.request.PersonalFormReq;
import com.form.approval.routing.model.request.UpdExtraCompDetailsList;
import com.form.approval.routing.model.request.UpdateActionFormReq;
import com.form.approval.routing.repo.ActionFormRepo;
import com.form.approval.routing.repo.FileUploadRepo;
import com.form.approval.routing.repo.RouteInfoRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.repo.UserFormRepo;
import com.form.approval.routing.response.AFCommentDataResp;
import com.form.approval.routing.response.AFCommentResp;
import com.form.approval.routing.response.ActionForm;
import com.form.approval.routing.response.ActionFormData;
import com.form.approval.routing.response.ActionFormDetailsFinalResp;
import com.form.approval.routing.response.ActionFormDetailsResp;
import com.form.approval.routing.response.ActionFormWrapper;
import com.form.approval.routing.response.ContractDetail;
import com.form.approval.routing.response.CopyActionFormResp;
import com.form.approval.routing.response.DataOnlyWhitespaceQuoteMode;
import com.form.approval.routing.response.ExtracompDetail;
import com.form.approval.routing.response.FileDetails;
import com.form.approval.routing.response.FormCopyResponse;
import com.form.approval.routing.response.FormInfoListResp;
import com.form.approval.routing.response.GetActionFormApprovalStatusResp;
import com.form.approval.routing.response.GrantDetail;
import com.form.approval.routing.response.Locations;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.PaymentDetail;
import com.form.approval.routing.response.PersonalFormResp;
import com.form.approval.routing.response.PersonalFormResponse;
import com.form.approval.routing.response.PurchasingDetail;
import com.form.approval.routing.response.TravelDetail;
import com.form.approval.routing.response.UpdateActionFormStatus;
import com.form.approval.routing.response.UpdateTravelResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.response.UserRouteResponse;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Service
public class ActionFormServiceImpl implements IActionFormServiceImpl {
	private final Logger logger = LogManager.getLogger(ActionFormServiceImpl.class);

	private Utility utility;
	private ActionFormRepo actionFormRepo;
	private UserDetailsRepo userDetailsRepo;
	private RouteInfoRepo routeInfoRepo;
	private UserFormRepo userFormRepo;
	private FileUploadRepo fileUploadRepo;
	private IFileUploadService uploadService;
	private FileUploadServiceImpl fileUploadServiceImpl;

	@Autowired
	ActionFormServiceImpl(Utility utility, ActionFormRepo actionFormRepo, UserDetailsRepo userDetailsRepo,
			RouteInfoRepo routeInfoRepo, UserFormRepo userFormRepo, FileUploadRepo fileUploadRepo,
			IFileUploadService uploadService, FileUploadServiceImpl fileUploadServiceImpl) {
		this.utility = utility;
		this.actionFormRepo = actionFormRepo;
		this.userDetailsRepo = userDetailsRepo;
		this.routeInfoRepo = routeInfoRepo;
		this.userFormRepo = userFormRepo;
		this.fileUploadRepo = fileUploadRepo;
		this.uploadService = uploadService;
		this.fileUploadServiceImpl = fileUploadServiceImpl;
	}

	@Override
	public PersonalFormResp getPersonalFormInfo(PersonalFormReq personalFormReq) {

		logger.debug("Request for getPersonalFormInfo: \n{}",
				utility.printJson(personalFormReq) != null ? utility.printJson(personalFormReq) : personalFormReq);
		try {

			List<UserResponse> userList = userDetailsRepo.getUserInfo(personalFormReq.getUserType());

			List<LookupDetails> lookupList = userDetailsRepo.getLookupValues(personalFormReq.getLookupType());

			List<Locations> locationList = userDetailsRepo.getLocationList(personalFormReq.getDisplayValue());

			List<PersonalFormResponse> listPerSonalFormList = actionFormRepo
					.getPersonalFormDetails(personalFormReq.getFormNo());

			String routeUserId = personalFormReq.getLoggedInUserId();

			List<UserRouteResponse> routeList = routeInfoRepo.getUserRouteInfo(personalFormReq.getRouteType(),
					routeUserId);

			List<GetActionFormApprovalStatusResp> approvalStatusList = actionFormRepo
					.getActionFormRouting(personalFormReq.getFormNo());

			List<FileDetails> documentList = new ArrayList<>();
			if (personalFormReq.getFormNo() > 0) {
				documentList = fileUploadRepo.getFileDetails(personalFormReq.getId(), personalFormReq.getFormNo());
			}

			return new PersonalFormResp(true, Constant.getMessageMap().get(Constant.OTPR_RUS),
					utility.responseDate(LocalDateTime.now()), userList, lookupList, locationList, routeList,
					listPerSonalFormList, documentList, approvalStatusList);

		} catch (SQLException e) {
			logger.error("Exception occured while fetching data calling from getPersonalFormInfo:{}{} ", e.getMessage(),
					e);
			throw new FormApprovalException("", "");
		}

	}

	@Override
	public UpdateTravelResp updatePersonnelFormDetails(PersonalFormResponse personalFormReq) {
		logger.debug("Request for updatePersonnelFormDetails: \n{}",
				utility.printJson(personalFormReq) != null ? utility.printJson(personalFormReq) : personalFormReq);
		try {
			UpdateTravelResp updateTravelResp = null;

			List<Long> respList = actionFormRepo.updatePersonalForm(personalFormReq);
			if (CollectionUtils.isNotEmpty(respList) && respList.get(0) > 0) {
				if (StringUtils.equalsIgnoreCase(personalFormReq.getFormStatus(), "SV")) {
					updateTravelResp = new UpdateTravelResp(true, Constant.getMessageMap().get(Constant.AFU_FSS),
							utility.responseDate(LocalDateTime.now()), respList.get(0));
					logger.info("Form submitted successfully for routed for formNo: {}", personalFormReq.getFormNo());
				} else {
					updateTravelResp = new UpdateTravelResp(true, Constant.getMessageMap().get(Constant.AFU_RUS),
							utility.responseDate(LocalDateTime.now()), respList.get(0));
					logger.info("Form {} successfully for formNo: {}", utility.formStatusValueByAbbr(// NOSONAR
							personalFormReq.getFormStatus() != null ? personalFormReq.getFormStatus() : ""), // NOSONAR
							personalFormReq.getFormNo());
				}
				return updateTravelResp;
			} else {
				updateTravelResp = new UpdateTravelResp(true, Constant.getMessageMap().get(Constant.AFU_UTU),
						utility.responseDate(LocalDateTime.now()), respList.get(0));
				logger.info("Unable to update the form.");

				return updateTravelResp;
			}

		} catch (SQLException e) {
			logger.error("Exception occured while called from updatePersonnelFormDetails:{}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	@Override
	public FormInfoListResp getFormInfo(FormInfoReq formInfoReq) {
		logger.debug("Request for getFormInfo: \n{}",
				utility.printJson(formInfoReq) != null ? utility.printJson(formInfoReq) : formInfoReq);
		try {
			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(formInfoReq.getConfigKeys())) {
				configList = utility.getConfigList(formInfoReq.getConfigKeys());
			}
			FormInfoListResp commonResponse = null;

			List<UserFormInfoResp> formList = userFormRepo.getFormInfoList(formInfoReq.getFormInfoType());

			if (CollectionUtils.isNotEmpty(formList)) {
				commonResponse = new FormInfoListResp(true, Constant.getMessageMap().get(Constant.GFI_RFS),
						utility.responseDate(LocalDateTime.now()), configList, formList);
				logger.info("Form(s) found successfully for formInfoType : {}", formInfoReq.getFormInfoType());
			} else {
				commonResponse = new FormInfoListResp(true, Constant.getMessageMap().get(Constant.GFI_RNS),
						utility.responseDate(LocalDateTime.now()), configList, new ArrayList<>());
				logger.info("Form(s) not found for formInfoType : {}", formInfoReq.getFormInfoType());
			}

			return commonResponse;
		} catch (SQLException e) {
			logger.error("Exception occured while calling from getFormInfo:{}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	@Override
	public ActionForm getActionForm(GetActionFormReq getActionFormReq) {// NOSONAR
		logger.debug("Request for getActionForm: \n{}",
				utility.printJson(getActionFormReq) != null ? utility.printJson(getActionFormReq) : getActionFormReq);
		try {

			List<ActionForm> actionForm = null;
			if (getActionFormReq.getFormNo() > 0 && getActionFormReq.isFormInfo()) {
				actionForm = actionFormRepo.getActionForm(getActionFormReq.getFormNo());
				if (actionForm == null || actionForm.isEmpty()) {
					ActionForm actionFormResp = new ActionForm();
					actionFormResp.setAccessedOn(utility.responseDate(LocalDateTime.now()));
					actionFormResp.setSuccess(false);
					actionFormResp.setMessage(Constant.getMessageMap().get(Constant.GAF_ANF));
					logger.info("Action form data not found, called from getActionForm");
					return actionFormResp;
				}
			}

			ActionForm actionFormResp = CollectionUtils.isNotEmpty(actionForm) ? actionForm.get(0) : new ActionForm();
			actionFormResp.setSuccess(true);
			actionFormResp.setMessage("");
			actionFormResp.setAccessedOn(utility.responseDate(LocalDateTime.now()));

			Map<String, String> configMap = Collections.emptyMap();
			if (StringUtils.isNotEmpty(getActionFormReq.getConfigKeys())) {
				configMap = utility.getConfigList(getActionFormReq.getConfigKeys());
			}
			actionFormResp.setConfigList(configMap);

			List<UserResponse> userList = new ArrayList<>();
			if (!StringUtils.isEmpty(getActionFormReq.getUserType())) {
				userList = userDetailsRepo.getUserInfo(getActionFormReq.getUserType());
			}
			actionFormResp.setUserList(userList);

			List<FileDetails> documentList = new ArrayList<>();
			if (getActionFormReq.getFormNo() > 0) {
				documentList = fileUploadRepo.getFileDetails(0, getActionFormReq.getFormNo());
			}
			actionFormResp.setDocumentList(documentList);

			List<GetActionFormApprovalStatusResp> approvalStatusList = new ArrayList<>();
			if (getActionFormReq.getFormNo() > 0) {
				approvalStatusList = actionFormRepo.getActionFormRouting(getActionFormReq.getFormNo());
			}
			actionFormResp.setApprovalStatusList(approvalStatusList);

			List<LookupDetails> lookupList = new ArrayList<>();
			if (!StringUtils.isEmpty(getActionFormReq.getLookupTypes())) {
				lookupList = userDetailsRepo.getLookupValues(getActionFormReq.getLookupTypes());
			}
			actionFormResp.setLookupList(lookupList);

			List<UserFormInfoResp> formList = new ArrayList<>();
			if (!StringUtils.isEmpty(getActionFormReq.getFormInfoType())) {
				formList = userFormRepo.getFormInfoList(getActionFormReq.getFormInfoType());
			}
			actionFormResp.setFormList(formList);

			List<Locations> locationList = new ArrayList<>();
			if (getActionFormReq.isLocationList()) {
				locationList = userDetailsRepo.getLocationList(getActionFormReq.getDisplayValue());
			}
			actionFormResp.setLocationList(locationList);

			String routeUserId = getActionFormReq.getLoggedInUser();
			List<UserRouteResponse> existingRouteList = routeInfoRepo.getUserRouteInfo(getActionFormReq.getRouteType(),
					routeUserId);
			actionFormResp.setRouteList(existingRouteList);

			if (getActionFormReq != null && getActionFormReq.isDetails() && getActionFormReq.getFormId() > 0
					&& getActionFormReq.getFormNo() > 0) {
				ActionForm updateActionForm = new ActionForm();
				getActionFormDetailsData(getActionFormReq, actionFormResp, updateActionForm, false);
			}

			return actionFormResp;
		} catch (SQLException e) {
			logger.error("Exception occured while calling from getActionForm: {}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public ActionForm updateActionForm(ActionForm updateActionForm) {// NOSONAR
		logger.debug("Request for updateActionForm API: \n{}",
				utility.printJson(updateActionForm) != null ? utility.printJson(updateActionForm) : updateActionForm);

		try {
			List<Long> updateId = actionFormRepo.updateActionForm(updateActionForm);

			ActionForm actionFormResp = new ActionForm();
			List<FileDetails> documentList = null;

			if (!updateActionForm.isGetDetailAfterUpdate()
					&& StringUtils.equalsIgnoreCase(String.valueOf(updateActionForm.getFormId()), "8")) {// NOSONAR
				if (CollectionUtils.isNotEmpty(updateId) && updateId.get(0) > 0) {// NOSONAR

					String result = fileUploadRepo.deleteAllDocumentData(updateActionForm.getFormNo(), 2);
					if (StringUtils.isNotEmpty(result) && !StringUtils.equalsIgnoreCase(result, "1")) {
						Map<String, String> configKeyValuesForF = utility.getConfigList(
								"FPATH,S3LIBBKTNAME,S3ACCESSKEY,S3SECRETKEY,S3BUCKETREGION,S3BUCKETFOLDER,FILECOM");
						for (String obj : result.split(",")) {
							String[] splitMultipleFile = obj.split("~");
							String fileGuid = splitMultipleFile[0];
							String fileStorageInd = splitMultipleFile[1];
							String subFolder = splitMultipleFile[2];
							fileUploadServiceImpl.deleteDocument(fileGuid, fileStorageInd, subFolder,
									configKeyValuesForF, updateActionForm.getFormNo());
						}

					}
					GetActionFormReq getActionFormReq = new GetActionFormReq();
					getActionFormReq.setFormId(updateActionForm.getFormId());
					getActionFormReq.setFormNo(updateId.get(0));
					getActionFormDetailsData(getActionFormReq, actionFormResp, updateActionForm, true);
				}
			}

			List<ActionForm> actionForm = null;
			actionFormResp = new ActionForm();
			if (updateActionForm.isGetFormInfoAfterUpdate()) {
				if (CollectionUtils.isNotEmpty(updateId) && updateId.get(0) > 0) {
					actionForm = actionFormRepo.getActionForm(updateId.get(0));
					actionFormResp = CollectionUtils.isNotEmpty(actionForm) ? actionForm.get(0) : new ActionForm();
					documentList = fileUploadRepo.getFileDetails(0, updateId.get(0));
					actionFormResp.setDocumentList(documentList);
					if (StringUtils.equalsIgnoreCase(updateActionForm.getFormStatus(), "SV")) {
						actionFormResp.setMessage(Constant.getMessageMap().get(Constant.AFU_FSS));
						logger.info("Form submitted successfully for routed for formNo: {}",
								updateActionForm.getFormNo());
					} else {
						actionFormResp.setMessage(Constant.getMessageMap().get(Constant.AFU_RUS));
						logger.info("Form {} successfully for fromNo: {}.", utility.formStatusValueByAbbr(// NOSONAR
								updateActionForm.getFormStatus() != null ? updateActionForm.getFormStatus() : ""), // NOSONAR
								updateActionForm.getFormNo());
					}
					actionFormResp.setSuccess(true);
				} else {
					actionFormResp.setMessage(Constant.getMessageMap().get(Constant.AFU_UTU));
					actionFormResp.setSuccess(false);
				}
			}

			// form id - 8 extracomp isGetDetailAfterUpdate this is always false
			if (updateActionForm.isGetDetailAfterUpdate()) {
				if (CollectionUtils.isNotEmpty(updateId) && updateId.get(0) > 0) {
					GetActionFormReq getActionFormReq = new GetActionFormReq();
					getActionFormReq.setFormId(updateActionForm.getFormId());
					getActionFormReq.setFormNo(updateId.get(0));
					getActionFormDetailsData(getActionFormReq, actionFormResp, updateActionForm, false);
					actionFormResp.setSuccess(true);
				} else {
					actionFormResp.setSuccess(false);
				}
			}
			actionFormResp.setAccessedOn(utility.responseDate(LocalDateTime.now()));
			return actionFormResp;

		} catch (SQLException e) {
			logger.error("Exception occured while calling from updateActionForm:{}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	public void getActionFormDetailsData(GetActionFormReq getActionFormReq, ActionForm actionFormResp,
			ActionForm updateActionForm, boolean iscomeFromUpdate) {
		logger.debug("Called for getActionFormDetailsData: \n{}",
				utility.printJson(updateActionForm) != null ? utility.printJson(updateActionForm) : updateActionForm);
		try {
			switch ((int) getActionFormReq.getFormId()) {
			case 3:// -- Travel/Training Form
				List<TravelDetail> travelDetailsList = actionFormRepo
						.getTravelFormDetailsByFormNo(getActionFormReq.getFormNo());
				actionFormResp.setTravelDetailList(travelDetailsList);
				logger.info("Fetching data for Travel/Training form, count: {}", travelDetailsList.size());
				break;
			case 4:// -- Grant/Duration Form
				List<GrantDetail> grantFormList = actionFormRepo.getGrantFormDetails(getActionFormReq.getFormNo());
				actionFormResp.setGrantDetailList(grantFormList);
				logger.info("Fetching data for Grant/Duration form, count: {}", grantFormList.size());
				break;
			case 5:// -- Purchasing Form
				List<PurchasingDetail> purchasingFormList = actionFormRepo
						.getPurchasingFormList(getActionFormReq.getFormNo());
				actionFormResp.setPurchasingDetailList(purchasingFormList);
				logger.info("Fetching data for Purchasing form, count: {}", purchasingFormList.size());
				break;
			case 6:// -- Contract Form
				List<ContractDetail> contractFormList = actionFormRepo
						.getContractFormDetailsByFormNo(getActionFormReq.getFormNo());
				actionFormResp.setContarctDetailList(contractFormList);
				logger.info("Fetching data for Contract form, count: {}", contractFormList.size());
				break;
			case 7:// -- Payments Form
				List<PaymentDetail> payementFormList = actionFormRepo
						.getPaymentFormDetailsList(getActionFormReq.getFormNo());
				actionFormResp.setPaymentDetailList(payementFormList);
				logger.info("Fetching data for Payments form, count: {}", payementFormList.size());
				break;
			case 8:// -- Stipends/Extracomp Form
				List<ExtracompDetail> extraCompList = actionFormRepo
						.getExtraCompFormDetails(getActionFormReq.getFormNo());
				if (iscomeFromUpdate) {
					createPdfFile(extraCompList, getActionFormReq, updateActionForm);
					createCSVFileEC(extraCompList, getActionFormReq, updateActionForm);
					createCSVFileHR(extraCompList, getActionFormReq, updateActionForm);
				}
				actionFormResp.setExtraCompDetailList(extraCompList);
				logger.info("Fetching data for Stipends/Extracomp form, count: {}", extraCompList.size());
				break;

			default:
				break;
			}

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occured while calling getActionFormDetailsData:{}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	public ActionFormDetailsFinalResp getActionFormDetails(ActionFormRequestParams actionFormRequestParams) {
		logger.debug("Request for actionFormRequestParams: \n{}",
				utility.printJson(actionFormRequestParams) != null ? utility.printJson(actionFormRequestParams)
						: actionFormRequestParams);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(actionFormRequestParams.getConfigKeys())) {
				configList = utility.getConfigList(actionFormRequestParams.getConfigKeys());
			}

			List<ActionFormDetailsResp> actionFormList = actionFormRepo
					.getActionFormDetailsRepo(actionFormRequestParams);

			List<Long> countList = actionFormRepo.getActionFormDetailsRepoCount(actionFormRequestParams);

			Long count = CollectionUtils.size(countList) > 0 ? countList.get(0) : 0l;

			List<UserResponse> userList = new ArrayList<>();
			if (StringUtils.isNotBlank(actionFormRequestParams.getBulkApproveUserType())) {
				userList = userDetailsRepo.getBulkUserList(actionFormRequestParams.getBulkApproveUserType(),
						actionFormRequestParams.getAlternateApproverIds());
			}

			List<LookupDetails> lookupList = new ArrayList<>();
			if (!StringUtils.isEmpty(actionFormRequestParams.getLookupType())) {
				lookupList = userDetailsRepo.getLookupValues(actionFormRequestParams.getLookupType());
			}

			List<UserFormInfoResp> formList = new ArrayList<>();
			if (!StringUtils.isEmpty(actionFormRequestParams.getFormInfoType())) {
				formList = userFormRepo.getFormInfoList(actionFormRequestParams.getFormInfoType());
			}

			return new ActionFormDetailsFinalResp(true, Constant.getMessageMap().get(Constant.GPFI_RFS),
					utility.responseDate(LocalDateTime.now()), count, actionFormList, configList, userList, lookupList,
					formList);

		} catch (SQLException e) {
			logger.error("Exception occured while calling getActionFormDetails:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

	public CopyActionFormResp copyActionForm(CopyActionFormReq copyActionFormReq) {
		logger.debug("Request for copyActionForm: \n{}",
				utility.printJson(copyActionFormReq) != null ? utility.printJson(copyActionFormReq)
						: copyActionFormReq);

		try {

			List<FormCopyResponse> copyActionFormList = actionFormRepo.copyActionFormRepo(copyActionFormReq);

			Long count = CollectionUtils.size(copyActionFormList) > 0 ? copyActionFormList.get(0).getFormNo() : 0l;

			CopyActionFormResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(copyActionFormList) && count > 0) {
				FormCopyResponse dto = copyActionFormList.get(0);
				String template = Constant.getMessageMap().get(Constant.CAF_RIS);

				String finalMessage = template
						.replace("{FORM_TYPE}", dto.getFormType() != null ? dto.getFormType() : "").replace("{FORM_NO}",
								String.valueOf(dto.getFormNo()) != null ? String.valueOf(dto.getFormNo()) : "");
				commonResponse = new CopyActionFormResp(true, finalMessage, utility.responseDate(LocalDateTime.now()),
						count);
				logger.info("New Draft {} #{} has been create successfully.", dto.getFormType(), dto.getFormNo());
			} else {
				commonResponse = new CopyActionFormResp(false, Constant.getMessageMap().get(Constant.CAF_UIR),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form copy unsuccessful for formNumber: {}", copyActionFormReq.getFormNo());
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while copying form for copyActionForm:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

	public CopyActionFormResp updateActionFormStatus(UpdateActionFormReq updateActionFormReq) {// NOSONAR
		logger.debug("Request for updateActionFormStatus: \n{}",
				utility.printJson(updateActionFormReq) != null ? utility.printJson(updateActionFormReq)
						: updateActionFormReq);// NOSONAR

		try {
			List<UpdateActionFormStatus> updateActionFormList;

			if (("A".equals((updateActionFormReq.getIndicator())) || "R".equals((updateActionFormReq.getIndicator())))
					&& !StringUtils.isAllBlank(updateActionFormReq.getFormNos())
					&& updateActionFormReq.getFormNo() == 0) {
				updateActionFormList = actionFormRepo.updateActionFormStatusMultipleRepo(updateActionFormReq);

			} else {
				updateActionFormList = actionFormRepo.updateActionFormStatusRepo(updateActionFormReq);
			}

			Long count = CollectionUtils.size(updateActionFormList) > 0 ? updateActionFormList.get(0).getTagId() : 0l;// NOSONAR

			if (CollectionUtils.size(updateActionFormList) > 0
					&& StringUtils.isNotEmpty(updateActionFormList.get(0).getResult())) {
				String result = updateActionFormList.get(0).getResult();
				if (StringUtils.isNotEmpty(result)) {// NOSONAR

					Map<String, String> configKeyValuesForF = utility.getConfigList(
							"FPATH,S3LIBBKTNAME,S3ACCESSKEY,S3SECRETKEY,S3BUCKETREGION,S3BUCKETFOLDER,FILECOM");
					for (String obj : result.split(",")) {// NOSONAR
						String[] splitMultipleFile = obj.split("~");
						String fileGuid = splitMultipleFile[0];
						String fileStorageInd = splitMultipleFile[1];
						String subFolder = splitMultipleFile[2];
						fileUploadServiceImpl.deleteDocument(fileGuid, fileStorageInd, subFolder, configKeyValuesForF,
								updateActionFormReq.getFormNo());
					}
				}
			}

			CopyActionFormResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(updateActionFormList) && count > 0
					&& StringUtils.equalsIgnoreCase(updateActionFormReq.getIndicator(), "A")) {
				commonResponse = new CopyActionFormResp(true, Constant.getMessageMap().get(Constant.UAFS_RAS),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form approved successfully for formNumber: {}", updateActionFormReq.getFormNo());
			} else if (CollectionUtils.isNotEmpty(updateActionFormList) && count > 0
					&& StringUtils.equalsIgnoreCase(updateActionFormReq.getIndicator(), "D")) {
				commonResponse = new CopyActionFormResp(true, Constant.getMessageMap().get(Constant.UAFS_RDS),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form deleted successfully for formNumber: {}", updateActionFormReq.getFormNo());
			} else if (CollectionUtils.isNotEmpty(updateActionFormList) && count > 0
					&& StringUtils.equalsIgnoreCase(updateActionFormReq.getIndicator(), "R")) {
				commonResponse = new CopyActionFormResp(true, Constant.getMessageMap().get(Constant.UAFS_RRS),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("E Form rejected successfully for formNumber: {}", updateActionFormReq.getFormNo());
			} else {
				commonResponse = new CopyActionFormResp(false, Constant.getMessageMap().get(Constant.UAFS_UUR),
						utility.responseDate(LocalDateTime.now()), count);
				logger.info("Form status update unsuccessful for formNumber: {}", updateActionFormReq.getFormNo());
			}

			if (updateActionFormReq.isGetActionFormData()) {
				ActionFormRequestParams actionFormRequestParams = new ActionFormRequestParams(0l,
						updateActionFormReq.getPageSize(), updateActionFormReq.getPageNumber(),
						updateActionFormReq.getUserId(), "", updateActionFormReq.getCallFrom(), 0l, 0l, "", 0l, "", "",
						"", "", "", "", "", 0l, "");

				ActionFormDetailsFinalResp actionFormDetailsFinalResp = getActionFormDetails(actionFormRequestParams);
				commonResponse.setActionFormDetailsFinalResp(actionFormDetailsFinalResp);
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while updating transport form status for updateActionFormStatus: {} ",
					e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public boolean downloadActionFormPdf(DownloadPdfReq downloadPdfReq, StringBuilder pdfFileLocRet, // NOSONAR
			StringBuilder modifiedTemplateRet, StringBuilder mainHtmlRet, String subFolder) {

		logger.debug("Request for downloadActionFormPdf:\n{}",
				utility.printJson(downloadPdfReq) != null ? utility.printJson(downloadPdfReq) : downloadPdfReq);

		try {

			List<ActionForm> actionFormList = actionFormRepo.getActionForm(downloadPdfReq.getFormNo());
			List<FileDetails> documentList = new ArrayList<>();// NOSONAR
			if (actionFormList == null || actionFormList.isEmpty()) {
				return false;
			}

			String pdfFilename = actionFormList.get(0).getFormType() + "_" + actionFormList.get(0).getFormNo() + ".pdf";// NOSONAR

			List<GetActionFormApprovalStatusResp> approvalStatusList = actionFormRepo// NOSONAR
					.getActionFormRouting(downloadPdfReq.getFormNo());

			Map<String, String> configList;
			String mainTemplatePath;
			String bodyTemplatePath;
			String modifiedTemplate;// NOSONAR
			String pdfFileLoc = "";// NOSONAR
			String mainHtml = "";
			String subHtml = "";
			String headerHtml = "";
			String bodyHtml = "";
			String approverHtml = "";// NOSONAR
			String aprvlStsTemplatePath = "";// NOSONAR
			boolean isDataPresent = false;
			List<PersonalFormResponse> personalFormList = new ArrayList<>();

			String tmplNameFormType = "AF_SUB_TMPL_" + downloadPdfReq.getAbbreviation();
			String tmplNameFormStatus = "AF_SUB_TMPL_" + actionFormList.get(0).getFormStatus();
			String tmplNameFormTypeStatus = "AF_SUB_TMPL_" + downloadPdfReq.getAbbreviation() + "_"
					+ actionFormList.get(0).getFormStatus();
			String tmplNameBody = "AF_" + downloadPdfReq.getAbbreviation() + "_BODY_TMPL";

			isDataPresent = true;
			configList = utility.getConfigList("FILETMPL,TEMPL_PATH,AF_MAIN_PDF_TMPL,AF_HDR_PDF_TMPL,AF_APRV_PDF_TMPL,"
					+ tmplNameBody + "," + tmplNameFormType + "," + tmplNameFormStatus + "," + tmplNameFormTypeStatus);

			mainTemplatePath = configList.get("TEMPL_PATH") + File.separator + configList.get("AF_MAIN_PDF_TMPL");
			mainHtml = FileUtils.readFileToString(new File(mainTemplatePath), StandardCharsets.UTF_8);

			// replace body of main html if any special template defined
			String rowTemplate = StringUtils.substringBetween(mainHtml, "<body", "</body>");
			if (!StringUtils.isEmpty(rowTemplate)) {
				int index = rowTemplate.indexOf(">");
				if (index != -1) {
					rowTemplate = rowTemplate.substring(index + 1);
				}
			}
			if (!StringUtils.isEmpty(rowTemplate)) {
				if (!StringUtils.isEmpty(configList.get(tmplNameFormTypeStatus))) {
					// replace body of main html by tmplNameFormTypeStatus
					subHtml = FileUtils.readFileToString(new File(
							configList.get("TEMPL_PATH") + File.separator + configList.get(tmplNameFormTypeStatus)),
							StandardCharsets.UTF_8);
					mainHtml = mainHtml.replace(rowTemplate, subHtml);
				} else if (!StringUtils.isEmpty(configList.get(tmplNameFormType))) {
					// replace body of main html by tmplNameFormType
					subHtml = FileUtils.readFileToString(
							new File(configList.get("TEMPL_PATH") + File.separator + configList.get(tmplNameFormType)),
							StandardCharsets.UTF_8);
					mainHtml = mainHtml.replace(rowTemplate, subHtml);
				} else if (!StringUtils.isEmpty(configList.get(tmplNameFormStatus))) {
					// replace body of main html by tmplNameFormStatus
					subHtml = FileUtils.readFileToString(
							new File(
									configList.get("TEMPL_PATH") + File.separator + configList.get(tmplNameFormStatus)),
							StandardCharsets.UTF_8);
					mainHtml = mainHtml.replace(rowTemplate, subHtml);
				}
			}

			if (!StringUtils.isEmpty(configList.get("AF_HDR_PDF_TMPL"))) {
				String headerTemplatePath = configList.get("TEMPL_PATH") + File.separator
						+ configList.get("AF_HDR_PDF_TMPL");
				headerHtml = FileUtils.readFileToString(new File(headerTemplatePath), StandardCharsets.UTF_8);
				if (headerHtml != null) {
					mainHtml = mainHtml.replace("{HEADER}", headerHtml);
				} else {
					mainHtml.replace("{HEADER}", "");// NOSONAR
				}
			} else {
				mainHtml = mainHtml.replace("{HEADER}", "");
			}

			if (!StringUtils.isEmpty(configList.get(tmplNameBody))) {
				bodyTemplatePath = configList.get("TEMPL_PATH") + File.separator + configList.get(tmplNameBody);
				bodyHtml = FileUtils.readFileToString(new File(bodyTemplatePath), StandardCharsets.UTF_8);
			}

			if (!StringUtils.isEmpty(configList.get("AF_APRV_PDF_TMPL"))) {
				aprvlStsTemplatePath = configList.get("TEMPL_PATH") + File.separator
						+ configList.get("AF_APRV_PDF_TMPL");
				approverHtml = FileUtils.readFileToString(new File(aprvlStsTemplatePath), StandardCharsets.UTF_8);
			}

			switch (downloadPdfReq.getAbbreviation()) {// NOSONAR
			case "PSNL":
			case "GNRL":
				mainHtml = mainHtml.replace("{PART_1}", bodyHtml);
				mainHtml = mainHtml.replace("{PART_2}", approverHtml);
				break;
			case "GRNT":
			case "PRCH":
			case "ECMP":
			case "TRVL":
			case "CONT":
			case "PYMS":
				mainHtml = mainHtml.replace("{PART_1}", approverHtml);
				mainHtml = mainHtml.replace("{PART_2}", bodyHtml);
				break;
			}

			mainHtml = utility.headerReplacer(mainHtml, actionFormList);

			switch (downloadPdfReq.getAbbreviation()) {

			case "PSNL":
				personalFormList = actionFormRepo.getPersonalFormDetails(downloadPdfReq.getFormNo());
				mainHtml = personalFormBodyReplace(mainHtml, personalFormList);
				break;

			case "GNRL":
				if (downloadPdfReq.getFormNo() > 0) {
					documentList = fileUploadRepo.getFileDetails(0, downloadPdfReq.getFormNo());
				}
				mainHtml = generalFormBodyReplace(mainHtml, actionFormList, documentList);

				break;
			case "PYMS":
				List<PaymentDetail> payementFormList = actionFormRepo
						.getPaymentFormDetailsList(downloadPdfReq.getFormNo());
				mainHtml = paymentFormBodyReplace(mainHtml, payementFormList);
				break;

			case "GRNT":
				List<GrantDetail> grantFormList = actionFormRepo.getGrantFormDetails(downloadPdfReq.getFormNo());
				mainHtml = grantFormBodyReplace(mainHtml, grantFormList);
				break;

			case "PRCH":
				List<PurchasingDetail> purchasingFormList = actionFormRepo
						.getPurchasingFormList(downloadPdfReq.getFormNo());
				mainHtml = purchaseFormBodyReplace(mainHtml, purchasingFormList);
				break;

			case "ECMP":
				if (downloadPdfReq.getFormNo() > 0) {
					documentList = fileUploadRepo.getFileDetails(0, downloadPdfReq.getFormNo()).stream()
							.filter(x -> x.getDocumentType() == 2).collect(Collectors.toList());
				}

				mainHtml = extraCompFormBodyReplace(mainHtml, documentList);
				break;

			case "TRVL":
				List<TravelDetail> travelDetailsList = actionFormRepo
						.getTravelFormDetailsByFormNo(downloadPdfReq.getFormNo());

				mainHtml = travelFormBodyReplace(mainHtml, travelDetailsList);
				break;

			case "CONT":
				List<ContractDetail> contractFormList = actionFormRepo
						.getContractFormDetailsByFormNo(downloadPdfReq.getFormNo());

				mainHtml = contractFormBodyReplace(mainHtml, contractFormList);
				break;

			default:
				throw new FormApprovalException("INVALID_ABBR", "Invalid abbreviation");
			}

			// Common for all

			mainHtml = utility.aprvlStatusReplacer(mainHtml, approvalStatusList, actionFormList);

			if (downloadPdfReq.getFormNo() > 0) {
				documentList = fileUploadRepo.getFileDetails(0, downloadPdfReq.getFormNo());
			}

			// Attachments Yes/No
			if (tmplNameFormTypeStatus != null && tmplNameFormTypeStatus.endsWith("DF")) {
				Map<String, String> replacers = new HashMap<>();

				boolean hasAttachments = documentList != null && !documentList.isEmpty();

				replacers.put("{ATTACHMENTS}", hasAttachments ? "Yes" : "");
				replacers.put("{ATTACHMENT_SECTION_START}", hasAttachments ? "" : "<!--");
				replacers.put("{ATTACHMENT_SECTION_END}", hasAttachments ? "" : "-->");

				mainHtml = utility.replaceString(replacers, mainHtml);

			} else {
				Map<String, String> replacers = new HashMap<>();
				replacers.put("{ATTACHMENTS}", (documentList != null && !documentList.isEmpty()) ? "Yes" : "No");
				mainHtml = utility.replaceString(replacers, mainHtml);
			}

			// Common for all
			modifiedTemplate = configList.get("FILETMPL") + File.separator + "Modified_ActionForm.html";
			FileUtils.writeStringToFile(new File(modifiedTemplate), mainHtml, StandardCharsets.UTF_8);

			switch (downloadPdfReq.getAbbreviation()) {// NOSONAR
			case "PSNL":
				mainHtml = utility.mainTemplReplacerPersonnelForm(modifiedTemplate, personalFormList, pdfFilename);
				break;
			default:
				mainHtml = utility.mainTemplReplacer(modifiedTemplate, actionFormList, pdfFilename);
				break;
			}

			if (isDataPresent) {

				pdfFileLoc = configList.get("FILETMPL") + File.separator + subFolder + pdfFilename;

				pdfFileLocRet.append(pdfFileLoc);
				modifiedTemplateRet.append(modifiedTemplate);
				mainHtmlRet.append(mainHtml);
				logger.info("Action Form PDF generated successfully for formNumber: {}", downloadPdfReq.getFormNo());
			}

			return true;

		} catch (SQLException | IOException e) {
			logger.error("Exception while generating Action Form PDF", e);
			throw new FormApprovalException("PDF_ERROR", "Unable to generate PDF");
		}
	}

	private String generalFormBodyReplace(String mainHtml, List<ActionForm> formInfoList,
			List<FileDetails> documentList) {
		logger.debug("Request for generalFormBodyReplace:\n{}",
				utility.printJson(formInfoList) != null ? utility.printJson(formInfoList) : formInfoList);
		try {
			String html = mainHtml;

			if (html != null && formInfoList != null && !formInfoList.isEmpty()) {

				ActionForm af = formInfoList.get(0);

				Map<String, String> replacers = new HashMap<>();
				replacers.put("{ATTACHMENTS}", (documentList != null && !documentList.isEmpty()) ? "Yes" : "No");

				replacers.put("{ACCOUNT_NUMBER}", StringUtils.defaultIfBlank(af.getAccountNo(), ""));

				String populatedBody = utility.replaceString(replacers, html);

				return html.replace(html, populatedBody);
			}

			return html;

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occured while fetching data:{}{}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	private String grantFormBodyReplace(String mainHtml, List<GrantDetail> grantFormList) {
		logger.debug("Request for grantFormBodyReplace:\n{}",
				utility.printJson(grantFormList) != null ? utility.printJson(grantFormList) : grantFormList);
		try {
			String html = mainHtml;

			if (html == null) {
				return null;
			}

			String rowTemplate = StringUtils.substringBetween(html, "{ROW_START_BODY}", "{ROW_END_BODY}");

			StringBuilder approvalRows = new StringBuilder();

			if (html != null && grantFormList != null && !grantFormList.isEmpty()) {

				for (GrantDetail gd : grantFormList) {

					Map<String, String> rowReplacers = new HashMap<>();
					rowReplacers.put("{RECIPIENT}", StringUtils.defaultIfBlank(gd.getReceivingDept(), ""));
					rowReplacers.put("{GRANT}", StringUtils.defaultString(gd.getGrantDescription(), ""));
					rowReplacers.put("{FISCAL_YEAR}",
							StringUtils.defaultString(String.valueOf(gd.getFiscalYear()), ""));
					rowReplacers.put("{AMOUNT}", "$" + gd.getGrantAmount());
					String accountStr = String.valueOf(gd.getAccountNo());
					rowReplacers.put("{ACCOUNT}", accountStr);
					rowReplacers.put("{CONTRACT_PERIOD}", StringUtils.defaultString(gd.getContactPeriod(), ""));
					approvalRows.append(utility.replaceString(rowReplacers, rowTemplate));
				}

			}
			html = html.replace("{ROW_START_BODY}" + rowTemplate + "{ROW_END_BODY}", approvalRows.toString());
			return html;

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occured while fetching data:{}{}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	private String purchaseFormBodyReplace(String mainHtml, List<PurchasingDetail> purchasingFormList) {
		logger.debug("Request for purchaseFormBodyReplace:\n{}",
				utility.printJson(purchasingFormList) != null ? utility.printJson(purchasingFormList)
						: purchasingFormList);
		try {
			String html = mainHtml;
			if (html == null) {
				return null;
			}

			String rowTemplate = StringUtils.substringBetween(html, "{ROW_START_BODY}", "{ROW_END_BODY}");

			StringBuilder approvalRows = new StringBuilder();

			if (html != null && purchasingFormList != null && !purchasingFormList.isEmpty()) {

				for (PurchasingDetail pf : purchasingFormList) {

					Map<String, String> rowReplacers = new HashMap<>();
					rowReplacers.put("{ITEM}", StringUtils.defaultString(pf.getAwardItem(), ""));
					rowReplacers.put("{AMOUNT}", "$" + pf.getAmount());
					rowReplacers.put("{LOCATION}", StringUtils.defaultString(pf.getLocService(), ""));
					rowReplacers.put("{BID}", StringUtils.defaultString(pf.getAwardBid(), ""));
					rowReplacers.put("{BID_DATE}", StringUtils.isBlank(pf.getAwardDt()) ? ""
							: utility.changeDateFormatPattern(pf.getAwardDt(), "yyyy-MM-dd", "MM/dd/yyyy"));
					rowReplacers.put("{ACCOUNT}", StringUtils.defaultString(pf.getAccountNo(), ""));

					approvalRows.append(utility.replaceString(rowReplacers, rowTemplate));
				}

			}

			html = html.replace("{ROW_START_BODY}" + rowTemplate + "{ROW_END_BODY}", approvalRows.toString());

			return html;

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occured while fetching data:{}{}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	private String paymentFormBodyReplace(String mainHtml, List<PaymentDetail> payementFormList) {// NOSONAR
		logger.debug("Request for paymentFormBodyReplace:\n{}",
				utility.printJson(payementFormList) != null ? utility.printJson(payementFormList) : payementFormList);
		try {
			String html = mainHtml;

			if (html == null) {
				return null;
			}

			String rowTemplate = StringUtils.substringBetween(html, "{ROW_START_BODY}", "{ROW_END_BODY}");

			StringBuilder approvalRows = new StringBuilder();

			if (html != null && payementFormList != null && !payementFormList.isEmpty()) {

				for (PaymentDetail pay : payementFormList) {

					Map<String, String> rowReplacers = new HashMap<>();
					rowReplacers.put("{FISCAL_YEAR}", StringUtils.defaultString(pay.getFiscalYear(), ""));
					rowReplacers.put("{ACCOUNT_NO}", StringUtils.defaultString(pay.getAccountNo(), ""));
					rowReplacers.put("{AMOUNT}", "$" + StringUtils.defaultString(pay.getAmount(), ""));
					rowReplacers.put("{RECEIPIENT}", StringUtils.defaultString(pay.getReceipient(), ""));
					rowReplacers.put("{NOTE}", StringUtils.defaultString(pay.getNote(), ""));

					approvalRows.append(utility.replaceString(rowReplacers, rowTemplate));
				}

			}

			html = html.replace("{ROW_START_BODY}" + rowTemplate + "{ROW_END_BODY}", approvalRows.toString());

			return html;

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occured while fetching data:{}{}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	private String personalFormBodyReplace(String mainHtml, List<PersonalFormResponse> personalFormList) {
		logger.debug("Request for personalFormBodyReplace:\n{}",
				utility.printJson(personalFormList) != null ? utility.printJson(personalFormList) : personalFormList);
		try {
			String html = mainHtml;

			if (html != null && personalFormList != null && !personalFormList.isEmpty()) {

				PersonalFormResponse resp = personalFormList.get(0);

				Map<String, String> replacers = new HashMap<>();
				replacers.put("{SELECT_TYPE}", StringUtils.defaultString(resp.getResolutionTypeName(), ""));
				replacers.put("{ACTION_ITEM}", StringUtils.defaultString(resp.getActionItemName(), ""));
				replacers.put("{NAME}", StringUtils.defaultString(resp.getEmpName(), ""));
				replacers.put("{EMPLOYEE_ID}", StringUtils.defaultString(resp.getEmpId(), ""));
				replacers.put("{EMPLOYEE_POSITION_TITLE}", StringUtils.defaultString(resp.getEmpIitle(), ""));
				replacers.put("{EMPLOYEE_POSITION_NO}", StringUtils.defaultIfBlank(resp.getEmpPositionNo(), ""));
				replacers.put("{ADDRESS}", StringUtils.defaultIfBlank(resp.getEmpAddr(), ""));
				replacers.put("{MONTHS}", resp.getpFormMonth() > 0 ? String.valueOf(resp.getpFormMonth()) : "");
				replacers.put("{STEP}", StringUtils.defaultString(resp.getpFormStepName(), ""));
				replacers.put("{OLD_ACCOUNT_NO}", StringUtils.defaultString(resp.getOldAccNo()));
				replacers.put("{NEW_ACCOUNT_NO}", StringUtils.defaultString(resp.getNewAccNo()));
				replacers.put("{OLD_UPC}", StringUtils.defaultString(resp.getOldUpc(), ""));
				replacers.put("{NEW_UPC}", StringUtils.defaultString(resp.getNewUpc(), ""));
				replacers.put("{SALARY}", StringUtils.isBlank(resp.getSalary()) ? "" : ("$" + resp.getSalary()));
				replacers.put("{LONGEVITY}", StringUtils.defaultIfBlank(resp.getLongevity(), ""));
				replacers.put("{OLD_LOCATION}", StringUtils.defaultString(resp.getOldLocation(), ""));
				replacers.put("{NEW_LOCATION}", StringUtils.defaultString(resp.getNewLocation(), ""));
				replacers.put("{PAY_LOCATION}", StringUtils.defaultIfBlank(resp.getPayLocation(), ""));
				replacers.put("{JOB_CODE}", StringUtils.defaultString(resp.getJobCode(), ""));
				if (StringUtils.isNotBlank(resp.getEffectiveDt())) {
					resp.setEffectiveDt(
							utility.changeDateFormatPattern(resp.getEffectiveDt(), "dd.MM.yyyy", "MM-dd-yyyy"));
				}
				replacers.put("{EFFECTIVE_DATE}", StringUtils.defaultString(resp.getEffectiveDt(), ""));

				String populatedBody = utility.replaceString(replacers, html);
				return html.replace(html, populatedBody);
			}

			return html;

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occured while fetching data for personalFormBodyReplace:{}{}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	private String extraCompFormBodyReplace(String mainHtml, List<FileDetails> fileList) {
		logger.debug("Request for extraCompFormBodyReplace:\n{}",
				utility.printJson(fileList) != null ? utility.printJson(fileList) : fileList);
		String html = mainHtml;

		try {

			String rowTemplate = StringUtils.substringBetween(html, "{ROW_START_BODY}", "{ROW_END_BODY}");

			StringBuilder documentRows = new StringBuilder();

			if (rowTemplate != null && fileList != null && !fileList.isEmpty()) {

				int index = 1;
				int loopCounter = 1;

				for (FileDetails fd : fileList) {

					if (loopCounter == 2) {
						loopCounter++;
						continue;
					}
					loopCounter++;

					Map<String, String> rowReplacers = new HashMap<>();
					rowReplacers.put("{ATTACHMENT_NO}", String.valueOf(index++));
					rowReplacers.put("{ORIGINAL_FILE_NAME}", StringUtils.defaultString(fd.getOriginalFileName()));

					documentRows.append(utility.replaceString(rowReplacers, rowTemplate));
				}
			}

			if (rowTemplate != null) {
				html = html.replace("{ROW_START_BODY}" + rowTemplate + "{ROW_END_BODY}", documentRows.toString());
			}

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occurred while fetching data for extraCompFormBodyReplace", e);
			throw new FormApprovalException("", "");
		}

		return html;
	}

	private String travelFormBodyReplace(String mainHtml, List<TravelDetail> travelDetailList) {
		logger.debug("Request for travelFormBodyReplace:\n{}",
				utility.printJson(travelDetailList) != null ? utility.printJson(travelDetailList) : travelDetailList);
		try {
			String html = mainHtml;

			String rowTemplate = StringUtils.substringBetween(html, "{ROW_START_BODY}", "{ROW_END_BODY}");

			StringBuilder detailRows = new StringBuilder();

			if (rowTemplate != null && travelDetailList != null && !travelDetailList.isEmpty()) {

				for (TravelDetail td : travelDetailList) {

					Map<String, String> replacers = new HashMap<>();
					replacers.put("{ACCOUNT}", StringUtils.defaultString(String.valueOf(td.getAccount())));
					replacers.put("{NAME}", StringUtils.defaultString(td.getEmpName()));
					replacers.put("{EMP_ID}", StringUtils.defaultString(td.getEmpId()));
					replacers.put("{TITLE}", StringUtils.defaultString(td.getTitle()));
					replacers.put("{TRAVEL_TO}", StringUtils.defaultString(td.getTravelTo()));
					replacers
							.put("{FROM_DATE}",
									StringUtils.defaultString(StringUtils.isNotEmpty(td.getTravelFromDate())
											? utility.changeDateFormatPattern(td.getTravelFromDate(), "yyyy-MM-dd",
													"MM/dd/yyyy")
											: ""));
					replacers.put("{TO_DATE}",
							StringUtils.defaultString(StringUtils.isNotEmpty(td.getTravelToDate())
									? utility.changeDateFormatPattern(td.getTravelToDate(), "yyyy-MM-dd", "MM/dd/yyyy")
									: ""));
					replacers.put("{NO_OF_DAYS}", StringUtils.defaultString(String.valueOf(td.getNoOfDays())));
					replacers.put("{FOOD}", StringUtils.defaultString(String.valueOf(td.getFood())));
					replacers.put("{MILAGE}", StringUtils.defaultString(String.valueOf(td.getMilage())));
					replacers.put("{HOTEL}", StringUtils.defaultString(String.valueOf(td.getHotel())));
					replacers.put("{AMOUNT}", "$" + StringUtils.defaultString(String.valueOf(td.getAmount())));

					detailRows.append(utility.replaceString(replacers, rowTemplate));
				}
			}

			if (rowTemplate != null) {
				html = html.replace("{ROW_START_BODY}" + rowTemplate + "{ROW_END_BODY}", detailRows.toString());
			}

			return html;

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occurred while fetching data for travelFormBodyReplace", e);
			throw new FormApprovalException("", "");
		}
	}

	private String contractFormBodyReplace(String mainHtml, List<ContractDetail> contractDetailList) {
		logger.debug("Request for contractFormBodyReplace:\n{}",
				utility.printJson(contractDetailList) != null ? utility.printJson(contractDetailList)
						: contractDetailList);
		try {
			String html = mainHtml;

			String rowTemplate = StringUtils.substringBetween(html, "{ROW_START_BODY}", "{ROW_END_BODY}");

			StringBuilder detailRows = new StringBuilder();

			if (rowTemplate != null && contractDetailList != null && !contractDetailList.isEmpty()) {

				for (ContractDetail cd : contractDetailList) {

					Map<String, String> replacers = new HashMap<>();
					replacers.put("{COMPANY_NAME_INSTITUTION}", StringUtils.defaultString(cd.getCompanyName(), ""));
					replacers.put("{PUPIL_INDIVIDUAL}", StringUtils.defaultString(cd.getIndividual(), ""));
					replacers.put("{CONTRACT_PERIOD}",
							StringUtils.defaultString(String.valueOf(cd.getContractPeriod()), ""));
					replacers.put("{BID}", StringUtils.defaultString(String.valueOf(cd.getBidNo()), ""));
					replacers.put("{ACCOUNT}", StringUtils.defaultString(cd.getAccountNo(), ""));
					replacers.put("{RATE}", StringUtils.defaultString(String.valueOf(cd.getRate()), ""));
					replacers.put("{AMOUNT}", "$" + StringUtils.defaultString(String.valueOf(cd.getAmount()), ""));

					detailRows.append(utility.replaceString(replacers, rowTemplate));
				}
			}

			if (rowTemplate != null) {
				html = html.replace("{ROW_START_BODY}" + rowTemplate + "{ROW_END_BODY}", detailRows.toString());
			}

			return html;

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occurred while fetching data for contractFormBodyReplace", e);
			throw new FormApprovalException("", "");
		}
	}

	/**
	 * public List<AttachFileResp> fetchAllFileResp(AllAttchFileReq allAttchFileReq,
	 * List<AttachFileResp> allAttchfile) { logger.debug("Request for
	 * fetchAllFileResp:\n{}", utility.printJson(allAttchfile) != null ?
	 * utility.printJson(allAttchfile) : allAttchfile); List<AttachFileResp>
	 * fileDetails = null; try { fileDetails =
	 * transportFormRepo.getTransAttachReport(allAttchFileReq);
	 * allAttchfile.addAll(fileDetails);
	 * 
	 * fileDetails = budgetTransferFormRepo.getBudetAttachReport(allAttchFileReq);
	 * allAttchfile.addAll(fileDetails);
	 * 
	 * fileDetails = actionFormRepo.getAttachReport(allAttchFileReq);
	 * allAttchfile.addAll(fileDetails);
	 * 
	 * } catch (DataAccessException | SQLException e) { logger.error("File fetching
	 * exception occuer: {}", e.getMessage()); } return allAttchfile;
	 * 
	 * }
	 */

	/**
	 * @Override public Resource getAllFileAttachment(AllAttchFileReq
	 *           allAttchFileReq) throws SQLException {// NOSONAR
	 *           logger.debug("Request for getAllFileAttachment:\n{}",
	 *           utility.printJson(allAttchFileReq) != null ?
	 *           utility.printJson(allAttchFileReq) : allAttchFileReq); boolean
	 *           isCompressed = false;
	 * 
	 *           Map<String, String> configKeyValuesForF = utility
	 *           .getConfigList("FPATH," +
	 *           "S3LIBBKTNAME,S3ACCESSKEY,S3SECRETKEY,S3BUCKETREGION,S3BUCKETFOLDER,"
	 *           + "FILEUPLOAD," +
	 *           "FILEEXTN,FILEMSZ,FILECOM,FILETMPL,ALL_ATCH_RPT_NAME,ALL_ATCH_SUB_FOLDER");
	 * 
	 *           if
	 *           (StringUtils.equalsIgnoreCase(configKeyValuesForF.get("FILECOM"),
	 *           "true")) { isCompressed = true; }
	 * 
	 *           List<AttachFileResp> allAttchfile = new ArrayList<>();
	 * 
	 *           allAttchfile = fetchAllFileResp(allAttchFileReq, allAttchfile);
	 * 
	 *           if (CollectionUtils.isEmpty(allAttchfile)) { logger.info("No record
	 *           found in database:"); return null; }
	 * 
	 *           String zipFileName = ""; String zipSubfolderName = ""; String
	 *           temporaryPath = ""; if (StringUtils.isNotEmpty(
	 *           allAttchFileReq.getZipFileName())) { zipFileName =
	 *           allAttchFileReq.getZipFileName(); }else { zipFileName =
	 *           configKeyValuesForF.get("ALL_ATCH_RPT_NAME"); } if
	 *           (StringUtils.isNotEmpty( allAttchFileReq.getZipsubFolderName())) {
	 *           zipSubfolderName = allAttchFileReq.getZipsubFolderName(); }else {
	 *           zipSubfolderName = configKeyValuesForF.get("ALL_ATCH_SUB_FOLDER");
	 *           } temporaryPath = configKeyValuesForF.get("FILETMPL");
	 * 
	 *           List<AttachFileResp> downloadableFiles = new ArrayList<>();
	 * 
	 *           for (AttachFileResp file : allAttchfile) {
	 * 
	 *           try {
	 * 
	 *           String encryptionPass =
	 *           utility.getDocEncPass(String.valueOf(file.getFormNo()),
	 *           String.valueOf(file.getFormId()));
	 * 
	 *           String storageInd = file.getFileIndicator(); String originalExt =
	 *           file.getFileExtn(); String fileGuid = file.getFileGuid(); String
	 *           originalName = file.getFileName();
	 * 
	 *           if (StringUtils.isNotEmpty(StringUtils.strip(storageInd)) &&
	 *           StringUtils.isNotEmpty(StringUtils.strip(originalExt)) &&
	 *           StringUtils.isNotEmpty(StringUtils.strip(fileGuid)) &&
	 *           StringUtils.isNotEmpty(StringUtils.strip(originalName))) {
	 * 
	 *           fileGuid = fileGuid.replace(".txt", "");
	 * 
	 *           List<FormSubFolderResp> subFolderResp =
	 *           fileUploadRepo.getFormSubfolder(file.getFormId());
	 *           FormSubFolderResp subObj = CollectionUtils.size(subFolderResp) > 0
	 *           ? subFolderResp.get(0) : new FormSubFolderResp(); String
	 *           formSubfolder = subObj.getSubFolder();
	 * 
	 *           if (StringUtils.equalsIgnoreCase(storageInd, "S")) {
	 * 
	 *           String s3SubFolder = configKeyValuesForF.get("S3BUCKETFOLDER");
	 * 
	 *           if (StringUtils.isNotEmpty(StringUtils.strip(formSubfolder))) {
	 *           s3SubFolder += "/" + formSubfolder; }
	 * 
	 *           File decodedFile =
	 *           utility.downloadFromS3AsStream(configKeyValuesForF.get("S3ACCESSKEY"),
	 *           configKeyValuesForF.get("S3SECRETKEY"),
	 *           configKeyValuesForF.get("S3LIBBKTNAME"), s3SubFolder,
	 *           configKeyValuesForF.get("S3BUCKETREGION"), fileGuid,
	 *           file.getFileName(), isCompressed, file.getFileGuid() + "." +
	 *           file.getFileExtn(), file.getFileExtn(), encryptionPass,
	 *           temporaryPath);
	 * 
	 *           if (decodedFile != null && decodedFile.exists()) { File renameFile
	 *           = new File(temporaryPath + File.separator + file.getRenameFile());
	 *           decodedFile.renameTo(renameFile); // NOSONAR
	 *           file.setDownloadedFile(renameFile); downloadableFiles.add(file); }
	 *           else { logger.info("File not decoded: {}", originalName); }
	 * 
	 *           } else {
	 * 
	 *           File fPath = new File(configKeyValuesForF.get("FPATH") +
	 *           File.separator + formSubfolder + File.separator + fileGuid +
	 *           ".txt");
	 * 
	 *           if (isCompressed) { File compressedFilePath = new
	 *           File(configKeyValuesForF.get("FPATH") + File.separator +
	 *           formSubfolder + File.separator + fileGuid + ".txt.gz");
	 * 
	 *           utility.decompressGZIP(compressedFilePath, fPath); }
	 * 
	 *           File decodedFile = utility.decodeAndSaveFile(fPath, temporaryPath,
	 *           file.getFileGuid() + "." + file.getFileExtn()); if (decodedFile !=
	 *           null) {
	 * 
	 *           File unzippedFile = utility.getUnzippedFile(decodedFile,
	 *           file.getFileGuid() + "." + file.getFileExtn(), file.getFileName(),
	 *           file.getFileExtn(), encryptionPass, temporaryPath); File renameFile
	 *           = new File(temporaryPath + File.separator + file.getRenameFile());
	 *           unzippedFile.renameTo(renameFile); // NOSONAR
	 *           file.setDownloadedFile(renameFile); downloadableFiles.add(file);
	 * 
	 *           try { utility.permitFileAndFolder(decodedFile);
	 *           FileUtils.forceDelete(decodedFile); } catch (Exception e) {//
	 *           NOSONAR logger.info("File not deleted due to : {} ",
	 *           e.getMessage()); } } else { logger.info("File not decoded: {} ",
	 *           originalName); }
	 * 
	 *           }
	 * 
	 *           }
	 * 
	 *           } catch (Exception e) { logger.error("Exception occured while
	 *           downloading file: {}{}", file.getFileName(), e); }
	 * 
	 *           }
	 * 
	 *           Resource r = null;
	 * 
	 *           try { if (!downloadableFiles.isEmpty()) {
	 * 
	 *           String zipfilePath = temporaryPath + File.separator; File
	 *           zipFilePath = zip4jUtility.zipMultipleFiles(downloadableFiles,
	 *           zipfilePath, zipFileName, zipSubfolderName); r = new
	 *           UrlResource(zipFilePath.toURI());
	 * 
	 *           }
	 * 
	 *           } catch (Exception e) {// NOSONAR logger.error("Exception occured
	 *           while downloading file: {}{}", downloadableFiles.get(0),
	 *           e.getMessage()); throw new FormApprovalException(e.getMessage(),
	 *           "Internal server error", e); }
	 * 
	 *           return r;
	 * 
	 *           }
	 */

	public void createPdfFile(List<ExtracompDetail> extraCompList, GetActionFormReq getActionFormReq,
			ActionForm updateActionForm) throws IOException {
		logger.debug("Request for createPdfFile:\n{}",
				utility.printJson(extraCompList) != null ? utility.printJson(extraCompList) : extraCompList);
		Map<String, String> configList = utility.getConfigList("FILETMPL,TEMPL_PATH,EXCOMP_PDF_TMPL,EXCOMP_PDF_NM");
		try {
			String originalfileName = configList.get("EXCOMP_PDF_NM").replace("<FILENO>",
					String.valueOf(getActionFormReq.getFormNo()));
			originalfileName = originalfileName.replace("<LCN>",
					String.valueOf(extraCompList.get(0).getLocationCode()));
			String pdfFilename = configList.get("FILETMPL") + File.separator + originalfileName;

			String mainTemplatePath = configList.get("TEMPL_PATH") + File.separator + configList.get("EXCOMP_PDF_TMPL");
			String mainHtml = utility.htmlReplacerEC(mainTemplatePath, extraCompList, originalfileName);
			File pdfFilePath = new File(pdfFilename);
			String tempHtmlPath = configList.get("FILETMPL") + File.separator + "modifedAFHtml.html";
			FileUtils.writeStringToFile(new File(tempHtmlPath), mainHtml, StandardCharsets.UTF_8);

			utility.generatePDF(tempHtmlPath, pdfFilePath.getAbsolutePath());

			// For upload document
			FormDocumentReq formDocReq = new FormDocumentReq(getActionFormReq.getFormNo(), getActionFormReq.getFormId(),
					2, originalfileName, updateActionForm.getLoggedInUserId(), updateActionForm.getFormAbbrev());
			MultipartFile multipartFile = utility.convertFileToMultipartFile(pdfFilePath);
			FormDocumentReq response = uploadService.uploadAndParseFile(multipartFile, formDocReq);// NOSONAR

			FileUtils.deleteQuietly(pdfFilePath);
			FileUtils.deleteQuietly(new File(tempHtmlPath));

		} catch (FormApprovalException e) {// NOSONAR
			logger.error("Exception occured while downloading file: {}", e.getMessage());
			throw new FormApprovalException(e.getMessage(), "Internal server error", e);
		}

	}

	public void createCSVFileEC(List<ExtracompDetail> extraCompList, GetActionFormReq getActionFormReq,
			ActionForm updateActionForm) throws IOException {
		logger.debug("Request for createCSVFileEC: \n{}",
				utility.printJson(extraCompList) != null ? utility.printJson(extraCompList) : extraCompList);
		String csvFilePath = "";
		Map<String, String> configList = utility.getConfigList("FILETMPL,EXCOMP_CSV_NM");

		try {
			String originalfileName = configList.get("EXCOMP_CSV_NM").replace("<FILENO>",
					String.valueOf(getActionFormReq.getFormNo()));
			originalfileName = originalfileName.replace("<LCN>",
					String.valueOf(extraCompList.get(0).getLocationCode()));
			csvFilePath = configList.get("FILETMPL") + File.separator + originalfileName;

			if (!extraCompList.isEmpty()) {

				writeToCsvEC(csvFilePath, extraCompList);

				File csvFile = new File(csvFilePath);

				// For upload document
				FormDocumentReq formDocReq = new FormDocumentReq(getActionFormReq.getFormNo(),
						getActionFormReq.getFormId(), 2, originalfileName, updateActionForm.getLoggedInUserId(),
						updateActionForm.getFormAbbrev());
				MultipartFile multipartFile = utility.convertFileToMultipartFile(csvFile);
				FormDocumentReq response = uploadService.uploadAndParseFile(multipartFile, formDocReq);// NOSONAR

				FileUtils.deleteQuietly(csvFile);

			}
		} catch (FormApprovalException e) {
			logger.error("Exception occured while fetching data:{}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	public void createCSVFileHR(List<ExtracompDetail> extraCompList, GetActionFormReq getActionFormReq,
			ActionForm updateActionForm) throws IOException {
		logger.debug("Request for createCSVFileHR: \n{}",
				utility.printJson(extraCompList) != null ? utility.printJson(extraCompList) : extraCompList);

		String csvFilePath = "";
		Map<String, String> configList = utility.getConfigList("FILETMPL,EXCOMP_CSV_HR_NM");

		try {
			String originalfileName = configList.get("EXCOMP_CSV_HR_NM").replace("<FILENO>",
					String.valueOf(getActionFormReq.getFormNo()));
			originalfileName = originalfileName.replace("<LCN>",
					String.valueOf(extraCompList.get(0).getLocationCode()));
			csvFilePath = configList.get("FILETMPL") + File.separator + originalfileName;

			if (!extraCompList.isEmpty()) {

				writeToCsvHR(csvFilePath, extraCompList);
				File csvFile = new File(csvFilePath);

				// For upload document
				FormDocumentReq formDocReq = new FormDocumentReq(getActionFormReq.getFormNo(),
						getActionFormReq.getFormId(), 2, originalfileName, updateActionForm.getLoggedInUserId(),
						updateActionForm.getFormAbbrev());
				MultipartFile multipartFile = utility.convertFileToMultipartFile(csvFile);
				FormDocumentReq response = uploadService.uploadAndParseFile(multipartFile, formDocReq);// NOSONAR

				FileUtils.deleteQuietly(csvFile);

			}
		} catch (FormApprovalException e) {
		    logger.error("Exception occurred while fetching data", e);
		    throw new FormApprovalException("", "");
		}
	}

	public void writeToCsvEC(String csvFilePath, List<ExtracompDetail> items) {// NOSONAR
		logger.debug("Request for writeToCsvEC: \n{}", // NOSONAR
				utility.printJson(items) != null ? utility.printJson(items) : items);// NOSONAR
		File file = new File(csvFilePath);

		File csvParent = new File(new File(csvFilePath).getParent());

		Map<String, String> configList = utility.getConfigList("EXC_HRCSV_LOC,EXC_CSV_TOTAL,EXLD_EXC_CTYP");

		String location = configList.get("EXC_HRCSV_LOC");
		String total = configList.get("EXC_CSV_TOTAL");

		if (!csvParent.exists()) {// NOSONAR
			csvParent.mkdirs();
			logger.debug(csvParent.setExecutable(true));
			logger.debug(csvParent.setReadable(true));
			logger.debug(csvParent.setWritable(true));

		}

		try (ICsvBeanWriter csvWriter = new CsvBeanWriter(
				new FileWriterWithEncoding(file, Constant.WINDOWS_1250_CHAR_SET, true),
				(new CsvPreference.Builder('"', ',', "\r\n").useQuoteMode(new DataOnlyWhitespaceQuoteMode()))
						.build());) {

			String[] header = getHeaderEC();

			String[] columnHeader = getColumnHeaderEC();

			// Write CSV header
			csvWriter.writeHeader(columnHeader);

			CellProcessor[] processors = new CellProcessor[] { new Optional(), new Optional(), new Optional(),
					new Optional(), new Optional(), new Optional(), new Optional(), new Optional(), new Optional(),
					new Optional(), new Optional(), new Optional(), new Optional() };

			BigDecimal totalNTE = BigDecimal.ZERO;

			for (ExtracompDetail item : items) {// NOSONAR
				ExtracompCsvRow resp = new ExtracompCsvRow();

				resp.setCompType((item.getCompTypeName()));
				resp.setLastName((item.getLastName()));
				resp.setFirstName((item.getFirstName()));
				resp.setEmpId((item.getEmpId()));
				resp.setPosition((item.getPosition()));
				if (item.getLocationCode() != null && item.getLocationCode().matches("\\d+")) {
					resp.setLocationId(location.replace("<LCN>", String.valueOf(item.getLocationCode())));
				} else {
					resp.setLocationId((item.getLocationCode()));
				}

				if (StringUtils.isNotEmpty(item.getEffStartDt())) {
					resp.setEffStartDt(
							utility.changeDateFormatPattern(item.getEffStartDt(), "dd.MM.yyyy", "MM/dd/yyyy"));
				} else {
					resp.setEffStartDt((item.getEffStartDt()));
				}

				if (StringUtils.isNotEmpty(item.getEffEndDt())) {
					resp.setEffEndDt(utility.changeDateFormatPattern(item.getEffEndDt(), "dd.MM.yyyy", "MM/dd/yyyy"));
				} else {
					resp.setEffEndDt((item.getEffEndDt()));
				}

				resp.setHour(Constant.TAB + String.format("%.2f", item.getExHour()));
				resp.setHourlyComp("$" + String.format("%.2f", item.getHourlyComp()));
				resp.setTotalComp("$" + String.format("%.2f", item.getTotalComp()));
				resp.setFundingSource(utility.formatAccountNumberWithDot(item.getFundingSource()));
				resp.setProgramName((item.getProgramName()));

				totalNTE = totalNTE.add(BigDecimal.valueOf(utility.containsValue(configList.get("EXLD_EXC_CTYP"),
						StringUtils.defaultString(item.getCompType())) ? 0 : item.getTotalComp()));

				csvWriter.write(resp, header, processors);
			}

			ExtracompCsvRow totalRow = new ExtracompCsvRow();
			totalRow.setHourlyComp(total);
			totalRow.setTotalComp(
					"$" + String.format("%,.2f", totalNTE.setScale(2, RoundingMode.HALF_UP).doubleValue()));

			csvWriter.write(totalRow, header);

		} catch (IOException e) {
			logger.error("Error while creating csv:{} {}", e.getMessage(), e);
		}
	}

	private static String[] getColumnHeaderEC() {

		return new String[] { "            Type of Compensation", "Last Name", "First Name", "Employee ID", "Position",
				"Location", "Effective Date Start", "Effective Date End", "Hours",
				"Hourly Compensation/ Stipend Amount", "Total Compensation", "Funding Source (Full Account Number)",
				"Program Name" };
	}

	private static String[] getHeaderEC() {
		return new String[] { "compType", "lastName", "firstName", "empId", "position", "locationId", "effStartDt",
				"effEndDt", "hour", "hourlyComp", "totalComp", "fundingSource", "programName" };
	}

	public void writeToCsvHR(String csvFilePath, List<ExtracompDetail> items) {// NOSONAR
		logger.debug("Request for writeToCsvHR: \n{}",
				utility.printJson(items) != null ? utility.printJson(items) : items);
		File file = new File(csvFilePath);
		File parentDir = file.getParentFile();
		if (parentDir != null && !parentDir.exists()) {
			parentDir.mkdirs();
		}

		Map<String, String> configList = utility
				.getConfigList("EXC_HRCSV_SAL,EXC_HRCSV_LOC,EXC_CSV_TOTAL,EXLD_EXC_CTYP");
		String salary = configList.get("EXC_HRCSV_SAL");
		String location = configList.get("EXC_HRCSV_LOC");
		String total = configList.get("EXC_CSV_TOTAL");
		String excludeCsvName = configList.get("EXLD_EXC_CTYP");

		try (ICsvBeanWriter csvWriter = new CsvBeanWriter(
				new FileWriterWithEncoding(file, Constant.WINDOWS_1250_CHAR_SET, false),
				(new CsvPreference.Builder('"', ',', "\r\n").useQuoteMode(new DataOnlyWhitespaceQuoteMode()))
						.build())) {

			String[] header = getHeaderHR();
			String[] columnHeader = getColumnHeaderHR();
			csvWriter.writeHeader(columnHeader);

			CellProcessor[] processors = new CellProcessor[] { new Optional(), new Optional(), new Optional(),
					new Optional(), new Optional(), new Optional() };

			BigDecimal totalNTE = BigDecimal.ZERO;

			for (ExtracompDetail item : items) {
				ExtracompHRCsvRow row = new ExtracompHRCsvRow();

				row.setName(item.getFirstName() + " " + item.getLastName());
				row.setPosition(item.getPosition());
				if (item.getLocationCode() != null && item.getLocationCode().matches("\\d+")) {
					row.setLocation(location.replace("<LCN>", String.valueOf(item.getLocationCode())));
				} else {
					row.setLocation((item.getLocationCode()));
				}

				if (StringUtils.isNotEmpty(item.getEffStartDt())) {
					row.setEffDate(utility.changeDateFormatPattern(item.getEffStartDt(), "dd.MM.yyyy", "MM/dd/yyyy"));
				} else {
					row.setEffDate("");
				}
				String salaryStr = "";

				if (StringUtils.equalsIgnoreCase(item.getCompType(), "STPD")) {
					salaryStr = ("$" + item.getTotalComp());
				} else {
					salaryStr = String.format(salary, item.getExHour(), item.getHourlyComp(), item.getTotalComp());
				}
				row.setSalary(salaryStr);

				row.setFundingSource(utility.formatAccountNumberWithDot(item.getFundingSource()));

				totalNTE = totalNTE.add(BigDecimal.valueOf(
						utility.containsValue(excludeCsvName, StringUtils.defaultString(item.getCompType())) ? 0
								: (StringUtils.equalsIgnoreCase(item.getCompType(), "STPD") ? item.getTotalComp()// NOSONAR
										: (item.getExHour() * item.getHourlyComp()))));// NOSONAR

				csvWriter.write(row, header, processors);
			}

			// Total row
			ExtracompHRCsvRow totalRow = new ExtracompHRCsvRow();
			totalRow.setEffDate(total);
			totalRow.setSalary("$" + String.format("%,.2f", totalNTE));

			csvWriter.write(totalRow, header);

		} catch (IOException e) {
			logger.error("Error while creating csv: {}", e.getMessage(), e);
		}
	}

	private static String[] getColumnHeaderHR() {

		return new String[] { "            Name", "Position", "Location", "Effective Date", "Salary",
				"Funding Source" };
	}

	private static String[] getHeaderHR() {

		return new String[] { "name", "position", "location", "effDate", "salary", "fundingSource" };

	}

	@Override
	public AFCommentResp getActionFormComment(AFCommentReq afCommentReq) {
		logger.debug("Request for getActionFormComment: \n{}",
				utility.printJson(afCommentReq) != null ? utility.printJson(afCommentReq) : afCommentReq);
		try {

			AFCommentResp commonResponse = null;

			List<AFCommentDataResp> actionFormCmntList = actionFormRepo.getAFCommentData(afCommentReq.getFormNo());

			if (CollectionUtils.isNotEmpty(actionFormCmntList)) {
				commonResponse = new AFCommentResp(true, Constant.getMessageMap().get(Constant.ACFO_RFS),
						utility.responseDate(LocalDateTime.now()), actionFormCmntList);
				logger.info("Action form comment data found successfully.");
			} else {
				commonResponse = new AFCommentResp(true, Constant.getMessageMap().get(Constant.ACFO_RNS),
						utility.responseDate(LocalDateTime.now()), new ArrayList<>());
				logger.info("Action form comment data not found.");
			}

			return commonResponse;
		} catch (SQLException e) {
			logger.error("Exception occured while calling ActionFormComment:{}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	@Override
	public boolean printPage(ActionFormRequestParams actionFormRequestParams, StringBuilder pdfFileLocRet,
			StringBuilder modifiedTemplateRet, StringBuilder mainHtmlRet, String subFolder)
			throws SQLException, IOException {

		boolean processReturn = false;

		try {

			List<ActionFormDetailsResp> actionFormList = actionFormRepo
					.getActionFormDetailsRepo(actionFormRequestParams);

			Map<String, String> configList = utility.getConfigList("FILETMPL,TEMPL_PATH,AF_PRINT_PAGE");

			String templatePath = configList.get("TEMPL_PATH") + File.separator + configList.get("AF_PRINT_PAGE");

			String html = FileUtils.readFileToString(new File(templatePath), StandardCharsets.UTF_8);

			String templatePathModified = configList.get("FILETMPL") + File.separator + "Modified_Template.html";

			boolean isDataPresent = false;

			String rowTemplate = StringUtils.substringBetween(html, "{ROW_START}", "{ROW_END}");

			if (rowTemplate != null && CollectionUtils.isNotEmpty(actionFormList)) {

				StringBuilder rows = new StringBuilder();

				for (ActionFormDetailsResp resp : actionFormList) {

					Map<String, String> replacers = new HashMap<>();

					replacers.put("{AF_NO}", String.valueOf(resp.getAfNo()));
					replacers.put("{ROUTING_NO}", String.valueOf(resp.getRoutingNo()));
					replacers.put("{FORM_TYPE}", StringUtils.defaultString(resp.getAfType()));
					replacers.put("{AF_TITLE}", StringUtils.defaultString(resp.getAfTitle()));
					replacers.put("{AF_INITIATOR}", StringUtils.defaultString(resp.getAfInitiator()));
					replacers.put("{AF_STATUS}", StringUtils.defaultString(resp.getAfStatus()));

					replacers.put("{SUBMITTED_DATE_TIME}", StringUtils.defaultString(resp.getSubmittedDatetime()));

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

		} catch (FormApprovalException e) {
			logger.error("Exception occurred while generating print page", e);
		}

		return processReturn;
	}

	@Override
	public ActionFormWrapper getActionFormReport(String status, String start, String end) {
		logger.debug("Request for getActionFormReport: \n status:{},start:{},end:{}", status, start, end);
		try {

			if (StringUtils.isNotEmpty(start)) {
				String startDate = utility.changeDateFormatPatternForAf(start, "yyyy-MM-dd", "MM/dd/yyyy");
				if (StringUtils.equals(startDate, "Error")) {
					logger.error("Invalid start date: {}", start);
					return new ActionFormWrapper(false, new ArrayList<>());
				}

			}

			if (StringUtils.isNotEmpty(end)) {
				String endDate = utility.changeDateFormatPatternForAf(end, "yyyy-MM-dd", "MM/dd/yyyy");
				if (StringUtils.equals(endDate, "Error")) {
					logger.error("Invalid end date date: {}", end);
					return new ActionFormWrapper(false, new ArrayList<>());
				}
			}
			if (StringUtils.isNotEmpty(start) && StringUtils.isNotEmpty(end)
					&& utility.compareDateYYYYMMDD(start, end) < 0) {
				logger.error("Invalid start or end date date: Start date:{},end date:{}", start, end);
				return new ActionFormWrapper(false, new ArrayList<>());
			}

			List<ActionFormData> actionFormDataList = actionFormRepo.getActionFormReport(status, start, end);
			ActionFormWrapper commonResponse = null;

			if (CollectionUtils.isNotEmpty(actionFormDataList)) {
				commonResponse = new ActionFormWrapper(true, actionFormDataList);
				logger.info("Action form report data found successfully.");
			} else {
				commonResponse = new ActionFormWrapper(false, actionFormDataList);
				logger.info("Action form report data not found.");
			}

			return commonResponse;
		} catch (SQLException e) {
			logger.error("Exception occured while calling report:{}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	public CopyActionFormResp updateExtraCompDetails(UpdExtraCompDetailsList updExtraCompList) {// NOSONAR
		logger.debug("Request for updateExtraCompDetails: \n{}",
				utility.printJson(updExtraCompList) != null ? utility.printJson(updExtraCompList) : updExtraCompList);// NOSONAR

		try {
			List<UpdateActionFormStatus> updateActionFormList;

			String xmlData = utility.stringToXmlFormat(updExtraCompList.getUpdExtraCompDetailsList());
			xmlData = xmlData.replace("ArrayList", "ExtraCompDetailList").replace("item", "ExtraCompDetail");

			updateActionFormList = actionFormRepo.updateExtraCompDetails(xmlData);

			Long count = CollectionUtils.size(updateActionFormList) > 0 ? updateActionFormList.get(0).getTagId() : 0l;// NOSONAR

			if (CollectionUtils.size(updateActionFormList) > 0) {
				return new CopyActionFormResp(true, Constant.getMessageMap().get(Constant.UAFS_RUS),
						utility.responseDate(LocalDateTime.now()), count);
			} else {
				return new CopyActionFormResp(false, Constant.getMessageMap().get(Constant.UAFS_UUR),
						utility.responseDate(LocalDateTime.now()), count);

			}

		} catch (Exception e) {// NOSONAR

			logger.error("Exception occured while updating transport form status for updateActionFormStatus: {} ",
					e.getMessage());
			throw new FormApprovalException("", "");
		}
	}
	


}
