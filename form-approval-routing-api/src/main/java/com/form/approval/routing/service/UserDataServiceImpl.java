/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.GetEmployeeInfoReq;
import com.form.approval.routing.model.request.GetEmployeeReq;
import com.form.approval.routing.model.request.GetUserDetailsReq;
import com.form.approval.routing.model.request.GetUserInfoReq;
import com.form.approval.routing.model.request.GetUserListReq;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.EmployeeInfoResp;
import com.form.approval.routing.response.EmployeeList;
import com.form.approval.routing.response.EmployeeResp;
import com.form.approval.routing.response.GetEmployeeInfoResp;
import com.form.approval.routing.response.GetUserDetailsResp;
import com.form.approval.routing.response.Locations;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.UpdateUserReq;
import com.form.approval.routing.response.UserDetailsCountResp;
import com.form.approval.routing.response.UserInfoByIdResp;
import com.form.approval.routing.response.UserInfoResp;
import com.form.approval.routing.response.UserList;
import com.form.approval.routing.response.UserListResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

/*
 * 
 * Date: 02-June-2025
 * Class: OvertimepreapprovalDataServiceImpl.java
 *
 */
@Service
public class UserDataServiceImpl implements IUserDataService {

	private final Logger logger = LogManager.getLogger(UserDataServiceImpl.class);

	private Utility utility;
	private UserDetailsRepo userDetailsRepo;

	@Autowired
	UserDataServiceImpl(Utility utility, UserDetailsRepo userDetailsRepo) {
		this.utility = utility;
		this.userDetailsRepo = userDetailsRepo;
	}

	@Override
	public CommonResponseDTO getuserDetailsData(GetUserDetailsReq getUserDetails) {

		logger.debug("Request for getuserDetailsData: \n{}",
				utility.printJson(getUserDetails) != null ? utility.printJson(getUserDetails) : getUserDetails);
		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(getUserDetails.getConfigKeys())) {
				configList = utility.getConfigList(getUserDetails.getConfigKeys());
			}

			List<GetUserDetailsResp> userDetailsList = userDetailsRepo.getUserDetails(getUserDetails);
			List<UserDetailsCountResp> countList = userDetailsRepo.getUserDetailsCount(getUserDetails);

			if (CollectionUtils.isNotEmpty(userDetailsList)) {
				logger.info("User details fetched successfully. Total records: {}", userDetailsList.size());
			} else {
				logger.info("No user details found for the given parameter(s):= {}.", getUserDetails);
			}

			CommonResponseDTO commonResponse = null;

			commonResponse = new CommonResponseDTO(true, Constant.getMessageMap().get(Constant.OTPR_RUS),
					utility.responseDate(LocalDateTime.now()), configList, userDetailsList);
			commonResponse.setCount(countList.get(0).getCount());
			commonResponse.setActiveUserCount(countList.get(0).getActiveUserCount());
			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching data:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}

	}

	@Override
	public CommonResponseDTO updateuserDetailsData(UpdateUserReq updateUserDetailsRequest) {

		logger.debug("Request for updateuserDetailsData: \n{}",
				utility.printJson(updateUserDetailsRequest) != null ? utility.printJson(updateUserDetailsRequest)
						: updateUserDetailsRequest);
		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(updateUserDetailsRequest.getConfigKeys())) {
				configList = utility.getConfigList(updateUserDetailsRequest.getConfigKeys());
			}

			List<Long> userDetailsList = userDetailsRepo.updateUserDetails(updateUserDetailsRequest);

			List<UserResponse> userList = userDetailsRepo.getUserInfo(updateUserDetailsRequest.getApproverUserType());

			CommonResponseDTO commonResponse = null;

			if (CollectionUtils.isNotEmpty(userDetailsList) && userDetailsList.get(0) > 0) {

				commonResponse = new CommonResponseDTO(true, Constant.getMessageMap().get(Constant.UUD_RUS),
						utility.responseDate(LocalDateTime.now()), configList, userDetailsList);
				logger.info("User details updated successfully for the given parameter(s):= {}.",
						updateUserDetailsRequest);
				commonResponse.setUserList(userList);
			} else if (CollectionUtils.isNotEmpty(userDetailsList) && userDetailsList.get(0) == -1) {
				commonResponse = new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.UUD_UAE),
						utility.responseDate(LocalDateTime.now()), configList, userDetailsList);
				logger.info("User ID already exist for the given parameter(s):= {}.", updateUserDetailsRequest);
				commonResponse.setUserList(userList);
			} else {
				commonResponse = new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.UUD_UTU),
						utility.responseDate(LocalDateTime.now()), configList, userDetailsList);
				commonResponse.setUserList(userList);
				logger.info("User details updation failed for the given parameter(s):= {}.", updateUserDetailsRequest);
			}
			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while calling updateuserDetailsData API: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	@Override
	public UserInfoResp getuserInfo(GetUserDetailsReq getUserDetails) {

		logger.debug("Request for getuserInfo: \n{}",
				utility.printJson(getUserDetails) != null ? utility.printJson(getUserDetails) : getUserDetails);
		try {
			List<GetUserDetailsResp> userDetailsList = null;
			if (getUserDetails.getId() > 0) {
				userDetailsList = userDetailsRepo.getUserDetails(getUserDetails);
				if (CollectionUtils.isNotEmpty(userDetailsList)) {
					logger.info("User details fetched successfully. Total records: {}", userDetailsList.size());
				} else {
					logger.info("No user details found for the given parameter(s):= {}.", getUserDetails);
				}
			}

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(getUserDetails.getConfigKeys())) {
				configList = utility.getConfigList(getUserDetails.getConfigKeys());
			}

			List<UserResponse> userList = userDetailsRepo.getUserInfo(getUserDetails.getUserType());
			if (CollectionUtils.isNotEmpty(userList)) {
				logger.info("User list fetched successfully. Total records: {}", userList.size());
			} else {
				logger.info("No user found for the given parameter(s):= {}.", getUserDetails);
			}

			List<LookupDetails> lookupList = StringUtils.isBlank(getUserDetails.getLookupType()) ? new ArrayList<>()
					: userDetailsRepo.getLookupValues(getUserDetails.getLookupType());

			List<Locations> locationList = userDetailsRepo.getLocationList(getUserDetails.getDisplayValue());

			return new UserInfoResp(true, Constant.getMessageMap().get(Constant.OTPR_RUS),
					utility.responseDate(LocalDateTime.now()), userList, userDetailsList, lookupList, locationList,
					configList);

		} catch (SQLException e) {
			logger.error("Exception occured while calling getuserInfo API: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	public GetEmployeeInfoResp getEmployeeList(GetEmployeeReq getEmployeeReq) {

		try {
			logger.debug("Fetching Employee list.");

			List<EmployeeResp> empList = userDetailsRepo.getEmployeeList(getEmployeeReq.getSearch());

			GetEmployeeInfoResp response = new GetEmployeeInfoResp();

			if (empList != null && !empList.isEmpty()) {
				logger.info("Employee list fetched successfully. Total records: {}", empList.size());
				response.setSuccess(true);
				response.setMessage(Constant.getMessageMap().get(Constant.GUI_RFS));
				response.setEmployeeList(empList);

			} else {
				logger.error("No employee found.");
				response.setSuccess(true);
				response.setMessage(Constant.getMessageMap().get(Constant.GUI_RNS));
				response.setEmployeeList(empList);
			}

			return response;

		} catch (SQLException e) {
			logger.error("Error while fetching Employee list: {}", e.getMessage());
			GetEmployeeInfoResp response = new GetEmployeeInfoResp();
			response.setSuccess(false);
			response.setMessage("Error fetching Employee list");
			response.setEmployeeList(Collections.emptyList());
			return response;
		}
	}

	@Override
	public UserListResp getUserList(GetUserListReq getUserListReq) {

		logger.debug("Request for getuserDetailsData API: \n{}",
				utility.printJson(getUserListReq) != null ? utility.printJson(getUserListReq) : getUserListReq);
		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(getUserListReq.getConfigKeys())) {
				configList = utility.getConfigList(getUserListReq.getConfigKeys());
			}

			List<UserResponse> userList = userDetailsRepo.getUserInfo(getUserListReq.getUserType());
			if (CollectionUtils.isNotEmpty(userList)) {
				logger.info("User list fetched successfully. Total records: {}", userList.size());
			} else {
				logger.info("No user found for the given parameter(s):= {}.", getUserListReq);
			}

			UserListResp commonResponse = null;

			commonResponse = new UserListResp(true, Constant.getMessageMap().get(Constant.GDD_RFS),
					utility.responseDate(LocalDateTime.now()), userList, configList);
			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while calling getUserList API: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	@Override
	public EmployeeInfoResp getEmployeInfo(GetEmployeeInfoReq getEmployeeInfoReq) {

		logger.info("Request for getEmployeInfo: \n{}",
				utility.printJson(getEmployeeInfoReq) != null ? utility.printJson(getEmployeeInfoReq)
						: getEmployeeInfoReq);
		try {

			List<EmployeeList> employeeList = userDetailsRepo.getEmployeeInfo(getEmployeeInfoReq.getEmployeeId());
			if (CollectionUtils.isNotEmpty(employeeList)) {
				logger.info("Employee info fetched successfully. Total records: {}", employeeList.size());
			} else {
				logger.info("No employee info found for the given parameter(s):= {}.", getEmployeeInfoReq);
			}

			EmployeeInfoResp commonResponse = null;

			commonResponse = new EmployeeInfoResp(true, Constant.getMessageMap().get(Constant.GDD_RFS),
					utility.responseDate(LocalDateTime.now()), employeeList);
			if (StringUtils.equalsIgnoreCase(getEmployeeInfoReq.getCalledForm(), "LOGIN")
					&& CollectionUtils.isNotEmpty(employeeList) && !employeeList.get(0).isRegistered()) {
				commonResponse.setRegistered(employeeList.get(0).isRegistered());
				commonResponse.setMessage(Constant.getMessageMap().get(Constant.GDD_RTS));
				commonResponse.setSuccess(false);
			}
			commonResponse.setForgetLink(
					CollectionUtils.isNotEmpty(employeeList) ? employeeList.get(0).isForgetLink() : false);// NOSONAR
			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while calling getEmployeInfo API: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	@Override
	public UserInfoByIdResp getUserInfoById(GetUserInfoReq getUserInfoReq) {

		logger.info("Request for getUserInfoById: \n{}",
				utility.printJson(getUserInfoReq) != null ? utility.printJson(getUserInfoReq) : getUserInfoReq);
		try {
			UserInfoByIdResp commonResponse = null;

			List<UserList> userList = userDetailsRepo.getUserInfobyId(getUserInfoReq.getUserId());
			if (CollectionUtils.isNotEmpty(userList)) {
				logger.info("User info fetched successfully. Total records: {}", userList.size());
				commonResponse = new UserInfoByIdResp(true, Constant.getMessageMap().get(Constant.GDD_RFS),
						utility.responseDate(LocalDateTime.now()), userList);
				commonResponse.setForgetLink(userList.get(0).isForgetLink());
			} else {
				logger.info("No user info found for the given parameter(s):= {}.", getUserInfoReq);
				commonResponse = new UserInfoByIdResp(true, Constant.getMessageMap().get(Constant.GDD_RNS),
						utility.responseDate(LocalDateTime.now()), userList);
			}

			return commonResponse;

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occured while calling getUserInfoById API: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

}
