/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.ContactAdminReq;
import com.form.approval.routing.response.ContactAdminReqResp;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Service
public class ContactServiceImpl implements IContactServiceImpl {

	private final Logger logger = LogManager.getLogger(ContactServiceImpl.class);

	private Utility utility;

	ContactServiceImpl(Utility utility) {
		this.utility = utility;
	}

	@Override
	public ContactAdminReqResp getContactAdmin(ContactAdminReq contactAdminReq) {
		logger.debug("Request for getContactAdmin: \n{}",
				utility.printJson(contactAdminReq) != null ? utility.printJson(contactAdminReq) : contactAdminReq);
		try {
			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(contactAdminReq.getConfigKeys())) {
				configList = utility.getConfigList(contactAdminReq.getConfigKeys());
			}

			ContactAdminReqResp commonResponse = null;

			if (configList == null || configList.isEmpty()) {
				commonResponse = new ContactAdminReqResp(true, Constant.getMessageMap().get(Constant.GCA_RNS),
						utility.responseDate(LocalDateTime.now()), configList);
			} else {
				commonResponse = new ContactAdminReqResp(true, Constant.getMessageMap().get(Constant.GCA_RFS),
						utility.responseDate(LocalDateTime.now()), configList);
			}

			return commonResponse;
		} catch (Exception e) {// NOSONAR
			logger.error("Exception occured while calling get Contact Admin:{}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}
}
