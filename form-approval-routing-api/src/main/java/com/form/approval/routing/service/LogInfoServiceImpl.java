/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.form.approval.routing.model.request.GetLogDataReq;
import com.form.approval.routing.response.GetLogDataResp;

@Service
public class LogInfoServiceImpl {

	private final Logger logger = LogManager.getLogger(LogInfoServiceImpl.class);

	public GetLogDataResp getLogData(GetLogDataReq getLogDataReq) {

		if (getLogDataReq != null) {
			logger.info("Function Name : {}", getLogDataReq.getFunctionName());
			logger.info("Error: {}", getLogDataReq.getError());
			logger.info("Date Time : {}", getLogDataReq.getDateTime());
			logger.info("Error From : {}", getLogDataReq.getErrorFrom());

			return new GetLogDataResp(true, "Record found successful.");
		}
		logger.error("Log not found.");
		return new GetLogDataResp(false, "Log not found");
	}
}
