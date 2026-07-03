/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.GetUserFormDetails;
import com.form.approval.routing.model.request.UpdateUserFormDetailsReq;
import com.form.approval.routing.model.request.UserFormInfoReq;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.repo.UserFormRepo;
import com.form.approval.routing.response.AssignInfoForm;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.FormVsUserResp;
import com.form.approval.routing.response.GetFormVsUserResp;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.UserFormInfoListResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Service
public class UserFormImpl implements IUserFormImpl {

	private final Logger logger = LogManager.getLogger(UserFormImpl.class);

	private Utility utility;

	private UserDetailsRepo userDetailsRepo;
	private UserFormRepo userFormRepo;

	@Autowired
	UserFormImpl(Utility utility, UserDetailsRepo userDetailsRepo, UserFormRepo userFormRepo) {
		this.utility = utility;
		this.userDetailsRepo = userDetailsRepo;
		this.userFormRepo = userFormRepo;
	}

	@Override
	public CommonResponseDTO getUserFormDetails(GetUserFormDetails userFormDetailsReq) {
		logger.debug("Request for getUserFormDetails: \n{}",
				utility.printJson(userFormDetailsReq) != null ? utility.printJson(userFormDetailsReq)
						: userFormDetailsReq);
		CommonResponseDTO commonResponse = null;
		try {

			List<Long> countList = userFormRepo.assignInfoFormListCount(userFormDetailsReq.getUserId(),
					userFormDetailsReq.getUserName());

			List<AssignInfoForm> assignFormList = userFormRepo.assignInfoFormList(userFormDetailsReq.getId(),
					userFormDetailsReq.getUserId(), userFormDetailsReq.getUserName(), userFormDetailsReq.getPageSize(),
					userFormDetailsReq.getPageNo());
			if (CollectionUtils.isNotEmpty(assignFormList)) {
				logger.info("Record fetched successfully for assignInfoFormList. Total records: {}",
						assignFormList.size());
			}

			commonResponse = new CommonResponseDTO(true, Constant.getMessageMap().get(Constant.OTPR_RUS),
					utility.responseDate(LocalDateTime.now()), null, assignFormList);

			commonResponse.setCount(countList.get(0));

			if (StringUtils.isNotEmpty(userFormDetailsReq.getConfigKeys())) {
				Map<String, String> configMap = utility.getConfigList(userFormDetailsReq.getConfigKeys());
				commonResponse.setConfigList(configMap);
			}
			List<UserResponse> userList = userDetailsRepo.getUserInfo(userFormDetailsReq.getUserTypes());

			List<LookupDetails> lookupList = userDetailsRepo.getLookupValues(userFormDetailsReq.getLookupTypes());

			commonResponse.setUserList(userList);
			commonResponse.setLookupList(lookupList);

			return commonResponse;
		} catch (SQLException e) {
			logger.error("Exception occured while calling getUserFormDetails:= {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public UserFormInfoListResp getUserFormInfo(UserFormInfoReq userFormInfoReq) {
		logger.debug("Request for getUserFormInfo: \n{}",
				utility.printJson(userFormInfoReq) != null ? utility.printJson(userFormInfoReq) : userFormInfoReq);
		try {
			List<UserResponse> userList = StringUtils.isBlank(userFormInfoReq.getUserType()) ? new ArrayList<>()
					: userDetailsRepo.getUserInfo(userFormInfoReq.getUserType());
			List<LookupDetails> lookupList = StringUtils.isBlank(userFormInfoReq.getLookupTypes()) ? new ArrayList<>()
					: userDetailsRepo.getLookupValues(userFormInfoReq.getLookupTypes());
			List<UserFormInfoResp> formList = StringUtils.isBlank(userFormInfoReq.getFormInfoType()) ? new ArrayList<>()
					: userFormRepo.getFormInfoList(userFormInfoReq.getFormInfoType());
			List<AssignInfoForm> assignFormList = null;
			if (userFormInfoReq.getId() > 0) {
				assignFormList = userFormRepo.assignInfoFormList(userFormInfoReq.getId(), userFormInfoReq.getUserId(),
						userFormInfoReq.getUserName(), userFormInfoReq.getPagesize(), userFormInfoReq.getPageNumber());
				if (CollectionUtils.isNotEmpty(assignFormList)) {
					logger.info("Record fetched successfully for assignInfoFormList. Total records: {}",
							assignFormList.size());

				}
			}

			UserFormInfoListResp commonResponse = new UserFormInfoListResp(true, "",
					utility.responseDate(LocalDateTime.now()), null, lookupList, assignFormList, userList, formList);

			if (StringUtils.isNotEmpty(userFormInfoReq.getConfigKeys())) {
				Map<String, String> configMap = utility.getConfigList(userFormInfoReq.getConfigKeys());
				commonResponse.setConfigList(configMap);
			}

			return commonResponse;
		} catch (SQLException e) {
			logger.error("Exception occured while calling getUserFormInfo:= {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	@Override
	public CommonResponseDTO updateUserFormDetails(UpdateUserFormDetailsReq updateUserFormDetailsReq) {
		logger.debug("Request for updateUserFormDetails: \n{}",
				utility.printJson(updateUserFormDetailsReq) != null ? utility.printJson(updateUserFormDetailsReq)
						: updateUserFormDetailsReq);
		try {
			CommonResponseDTO commonResponse = null;

			List<Long> respList = userFormRepo.updateuserFormDetails(updateUserFormDetailsReq);
			if (CollectionUtils.isNotEmpty(respList) && respList.get(0) > 0) {
				commonResponse = new CommonResponseDTO(true, Constant.getMessageMap().get(Constant.UUF_RUS),
						utility.responseDate(LocalDateTime.now()), null, new ArrayList<>());
				logger.info("Record updated successfully for updateUserFormDetails with userId: {} and formType: {}",
						updateUserFormDetailsReq.getUserId(), updateUserFormDetailsReq.getFormType());
				return commonResponse;
			} else {
				commonResponse = new CommonResponseDTO(true, Constant.getMessageMap().get(Constant.UUF_UNU),
						utility.responseDate(LocalDateTime.now()), null, new ArrayList<>());
				logger.warn("No record updated for updateUserFormDetails with userId: {} and formType: {}",
						updateUserFormDetailsReq.getUserId(), updateUserFormDetailsReq.getFormType());
				return commonResponse;
			}

		} catch (SQLException e) {
			logger.error("Exception occured while calling updateUserFormDetails:= {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	@Override
	public GetFormVsUserResp getFormVsUser(String formType) {
		logger.debug("Request for getFormVsUser: \n{}",
				utility.printJson(formType) != null ? utility.printJson(formType) : formType);
		try {
			List<FormVsUserResp> formVsUserList = userFormRepo.getFormVsUserList(formType);
			GetFormVsUserResp commonResponse = new GetFormVsUserResp(); // NOSONAR

			if (CollectionUtils.isNotEmpty(formVsUserList)) {
				commonResponse = new GetFormVsUserResp(true, Constant.getMessageMap().get(Constant.GFI_RFS),
						utility.responseDate(LocalDateTime.now()), formVsUserList);
			} else {
				commonResponse = new GetFormVsUserResp(false, Constant.getMessageMap().get(Constant.GFI_RNS),
						utility.responseDate(LocalDateTime.now()), formVsUserList);
			}

			return commonResponse;
		} catch (SQLException e) {
			logger.error("Exception occured while calling getFormVsUser:= {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}
}
