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
import com.form.approval.routing.model.request.GetQuoteDetailsRequest;
import com.form.approval.routing.model.request.QuoteInfoReq;
import com.form.approval.routing.model.request.TransportStatusReq;
import com.form.approval.routing.model.request.UpdateQuoteDetailsRequest;
import com.form.approval.routing.repo.QuoteRepo;
import com.form.approval.routing.repo.TransportFormRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.response.DriverList;
import com.form.approval.routing.response.GetQuoteDetailsResp;
import com.form.approval.routing.response.GetQuoteInfoResp;
import com.form.approval.routing.response.Locations;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.QuoteDetailResp;
import com.form.approval.routing.response.QuoteInfoResp;
import com.form.approval.routing.response.UpdateQuoteDetailsResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Service
public class QuoteImpl implements IQuoteImpl {

	private final Logger logger = LogManager.getLogger(QuoteImpl.class);

	private Utility utility;
	private QuoteRepo quoteRepo;
	private UserDetailsRepo userDetailsRepo;
	private TransportFormRepo transportFormRepo;

	@Autowired
	QuoteImpl(Utility utility, QuoteRepo quoteRepo, UserDetailsRepo userDetailsRepo,
			TransportFormRepo transportFormRepo) {
		this.utility = utility;
		this.quoteRepo = quoteRepo;
		this.userDetailsRepo = userDetailsRepo;
		this.transportFormRepo = transportFormRepo;
	}

	@Override
	public QuoteDetailResp getGetQuoteDetails(GetQuoteDetailsRequest getQuoteDetailsRequest) {
		logger.debug("Request for getGetQuoteDetails API: \n{}",
				utility.printJson(getQuoteDetailsRequest) != null ? utility.printJson(getQuoteDetailsRequest)
						: getQuoteDetailsRequest);

		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(getQuoteDetailsRequest.getConfigKeys())) {
				configList = utility.getTrnsConfigList(getQuoteDetailsRequest.getConfigKeys());
			}
			List<GetQuoteDetailsResp> quoteDetailsList = quoteRepo.getQuoteDetails(getQuoteDetailsRequest);

			List<Long> countList = quoteRepo.getQuoteCount(getQuoteDetailsRequest);

			List<Locations> locationList = userDetailsRepo.getLocationList(getQuoteDetailsRequest.getDisplayValue());

			List<UserResponse> userList = userDetailsRepo.getUserInfo(getQuoteDetailsRequest.getUserType());

			QuoteDetailResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(quoteDetailsList)) {
				commonResponse = new QuoteDetailResp(true, Constant.getMessageMap().get(Constant.GTQD_RFS),
						utility.responseDate(LocalDateTime.now()), configList, quoteDetailsList, countList.get(0),
						locationList, userList);
				logger.info("Quote details found successfully.");
			} else {
				commonResponse = new QuoteDetailResp(true, Constant.getMessageMap().get(Constant.GTQD_RNS),
						utility.responseDate(LocalDateTime.now()), configList, new ArrayList<>(), 0L, locationList,
						userList);
				logger.info("No quote details found.");
			}

			return commonResponse;

		} catch (SQLException e) {
			logger.error("Exception occured while fetching quote details:{} ", e.getMessage());
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public QuoteInfoResp getQuoteInfo(QuoteInfoReq quoteInfoReq) {

		logger.debug("Request for getQuoteInfo API: \n{}",
				utility.printJson(quoteInfoReq) != null ? utility.printJson(quoteInfoReq) : quoteInfoReq);
		try {
			List<DriverList> driverList = quoteRepo.getDriverList(quoteInfoReq.getFormNo());
			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(quoteInfoReq.getConfigKeys())) {
				configList = utility.getConfigList(quoteInfoReq.getConfigKeys());
			}
			List<LookupDetails> lookupList = userDetailsRepo.getLookupValues(quoteInfoReq.getLookupTypes());
			List<Locations> locationList = userDetailsRepo.getLocationList(quoteInfoReq.getDisplayValue());
			List<GetQuoteInfoResp> quoteInfo = null;
			if (quoteInfoReq.getFormNo() > 0) {
				quoteInfo = quoteRepo.getQuoteInfo(quoteInfoReq.getFormNo());
			}

			QuoteInfoResp commonResponse = null;

			if (CollectionUtils.isNotEmpty(quoteInfo)) {
				commonResponse = new QuoteInfoResp(true, Constant.getMessageMap().get(Constant.GQI_RFS),
						utility.responseDate(LocalDateTime.now()), configList, lookupList, locationList, quoteInfo,
						driverList);
				logger.info("Quote info fetched for formNo {}.", quoteInfoReq.getFormNo());
			} else {
				commonResponse = new QuoteInfoResp(true, Constant.getMessageMap().get(Constant.GQI_RNS),
						utility.responseDate(LocalDateTime.now()), configList, lookupList, locationList,
						new ArrayList<>(), driverList);
				logger.info("No quote info found for given request {}.", quoteInfoReq);
			}

			return commonResponse;
		} catch (SQLException e) {
			logger.error("Exception occured while fetching quote info:{}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	@Override
	public UpdateQuoteDetailsResp updateQuoteDetails(UpdateQuoteDetailsRequest updateQuoteDetailsRequest) {
		logger.debug("Request for updateQuoteDetails: \n{}",
				utility.printJson(updateQuoteDetailsRequest) != null ? utility.printJson(updateQuoteDetailsRequest)
						: updateQuoteDetailsRequest);
		try {
			UpdateQuoteDetailsResp updateQuoteDetailsResp = null;

			List<Long> respList = quoteRepo.updateQuoteDetails(updateQuoteDetailsRequest);
			if (CollectionUtils.isNotEmpty(respList) && respList.get(0) > 0) {

				if (StringUtils.equalsAnyIgnoreCase(updateQuoteDetailsRequest.getCallform(), "QUOTE")) {

					TransportStatusReq emailPoolReq = new TransportStatusReq(updateQuoteDetailsRequest.getFormNo(),
							updateQuoteDetailsRequest.getFormId(),
							AES.encrypt(String.valueOf(updateQuoteDetailsRequest.getUserId()), Constant.SALT_AES), "",
							"", "Q", null, false, 0, 0, 0, null);

					transportFormRepo.getEmailPoolFormRoutingData(emailPoolReq);
				}
				updateQuoteDetailsResp = new UpdateQuoteDetailsResp(true,
						Constant.getMessageMap().get(Constant.UQD_RUS), utility.responseDate(LocalDateTime.now()),
						respList.get(0), respList.get(1));
				logger.info("Quote details updated successfully for formNo: {}", updateQuoteDetailsRequest.getFormNo());
				return updateQuoteDetailsResp;
			} else {
				updateQuoteDetailsResp = new UpdateQuoteDetailsResp(true,
						Constant.getMessageMap().get(Constant.UQD_UTU), utility.responseDate(LocalDateTime.now()),
						respList.get(0), respList.get(1));
				logger.info("Quote update failed for formNo: {}", updateQuoteDetailsRequest.getFormNo());
				return updateQuoteDetailsResp;
			}

		} catch (SQLException e) {
			logger.error("Exception occured while calling updateQuoteDetails: {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

}
