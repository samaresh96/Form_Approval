/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.form.approval.routing.model.request.GenerateCodeRequest;
import com.form.approval.routing.model.request.TransportStatusReq;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.utilities.Utility;

@Service
public class OpraRegistrationServiceImpl implements IRegistrationService {

	private final Logger logger = LogManager.getLogger(OpraRegistrationServiceImpl.class);

	private Utility utility;
	private EmailServiceImpl emailServiceImpl;

	@Autowired
	OpraRegistrationServiceImpl(Utility utility, EmailServiceImpl emailServiceImpl) {
		this.utility = utility;
		this.emailServiceImpl = emailServiceImpl;
	}

	@SuppressWarnings("unused")
	@Override
	public CommonResponseDTO sendFormEmail(GenerateCodeRequest userRegReq, TransportStatusReq transportStatusReq) {
		logger.info("Request for sendFormEmail API: \n{} ",
				utility.printJson(userRegReq) != null ? utility.printJson(userRegReq) : userRegReq.toString());

		if (true) {

			emailServiceImpl.mailBuildProcessStart(transportStatusReq);

			return new CommonResponseDTO();
		} else {
			logger.info("Unable to register due to id does not exists.");
			return new CommonResponseDTO();
		}

	}

}
