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
import com.form.approval.routing.model.request.GetCancelContractReq;
import com.form.approval.routing.model.request.GetContractDetailsRequest;
import com.form.approval.routing.model.request.TransportStatusReq;
import com.form.approval.routing.repo.ContractRepo;
import com.form.approval.routing.repo.QuoteRepo;
import com.form.approval.routing.repo.TransportFormRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.response.CancelContractResp;
import com.form.approval.routing.response.ContractDetailResp;
import com.form.approval.routing.response.DriverList;
import com.form.approval.routing.response.GetContractDetailsResp;
import com.form.approval.routing.response.Locations;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Service
public class ContractServiceImpl implements IContractServiceImpl {
	private final Logger logger = LogManager.getLogger(ContractServiceImpl.class);

	private Utility utility;
	private ContractRepo contractRepo;
	private QuoteRepo quoteRepo;
	private UserDetailsRepo userDetailsRepo;
	private TransportFormRepo transportFormRepo;

	@Autowired
	ContractServiceImpl(Utility utility, ContractRepo contractRepo, QuoteRepo quoteRepo,
			UserDetailsRepo userDetailsRepo, TransportFormRepo transportFormRepo) {
		this.utility = utility;
		this.contractRepo = contractRepo;
		this.quoteRepo = quoteRepo;
		this.userDetailsRepo = userDetailsRepo;
		this.transportFormRepo = transportFormRepo;
	}

	@Override
	public ContractDetailResp getGetContractDetails(GetContractDetailsRequest getContractDetailsRequest) {
		logger.debug("Request for getGetContractDetails: \n{}",
				utility.printJson(getContractDetailsRequest) != null ? utility.printJson(getContractDetailsRequest)
						: getContractDetailsRequest);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(getContractDetailsRequest.getConfigKeys())) {
				configList = utility.getTrnsConfigList(getContractDetailsRequest.getConfigKeys());
			}
			List<GetContractDetailsResp> contractDetailsList = contractRepo
					.getContractDetails(getContractDetailsRequest);

			List<DriverList> driverList = quoteRepo.getDriverList(0L);
			List<Locations> locationList = userDetailsRepo.getLocationList(getContractDetailsRequest.getDisplayValue());

			List<Long> countList = contractRepo.getContractCount(getContractDetailsRequest);

			ContractDetailResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(contractDetailsList)) {
				commonResponse = new ContractDetailResp(true, Constant.getMessageMap().get(Constant.GTCD_RFS),
						utility.responseDate(LocalDateTime.now()), configList, contractDetailsList, countList.get(0),
						driverList, locationList);
				logger.info("Contract details found for cotract number: {}", getContractDetailsRequest.getContractNo());
			} else {
				commonResponse = new ContractDetailResp(true, Constant.getMessageMap().get(Constant.GTCD_RNS),
						utility.responseDate(LocalDateTime.now()), configList, new ArrayList<>(), 0L, driverList,
						locationList);
				logger.info("No contract details found for the contract number: {}.",
						getContractDetailsRequest.getContractNo());
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching contract details:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public CancelContractResp getCancelContractDetails(GetCancelContractReq getCancelContractReq) {
		logger.debug("Request for getCancelContractDetails: \n{}",
				utility.printJson(getCancelContractReq) != null ? utility.printJson(getCancelContractReq)
						: getCancelContractReq);

		try {

			List<Long> cancelContractResp = contractRepo.getCancelContractData(getCancelContractReq);

			CancelContractResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(cancelContractResp) && cancelContractResp.get(0) > 0) {

				TransportStatusReq emailPoolReq = new TransportStatusReq(getCancelContractReq.getFormNo(),
						getCancelContractReq.getFormId(), getCancelContractReq.getLoggedInUserId(), "", "", "C", null,
						false, 0, 0, 0, null);

				transportFormRepo.getEmailPoolFormRoutingData(emailPoolReq);

				commonResponse = new CancelContractResp(true, Constant.getMessageMap().get(Constant.GCCD_RUS),
						utility.responseDate(LocalDateTime.now()), cancelContractResp.get(0));
				logger.info("Contract cancelled successfully for form number: {}", getCancelContractReq.getFormNo());
			} else {
				commonResponse = new CancelContractResp(true, Constant.getMessageMap().get(Constant.GCCD_UUR),
						utility.responseDate(LocalDateTime.now()), cancelContractResp.get(0));
				logger.info("Unable to cancelled the contract for form number: {}", getCancelContractReq.getFormNo());
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching Cancel Contract Details:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

}
