/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.repo.AppConfigRepo;
import com.form.approval.routing.response.IdsKeyValue;
import com.form.approval.routing.response.ScreenTextResponse;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Service
public class AppConfigServiceImpl implements IAppConfigServiceImpl {
	private final Logger logger = LogManager.getLogger(AppConfigServiceImpl.class);

	private Utility utility;
	private AppConfigRepo appConfigRepo;

	@Autowired
	public AppConfigServiceImpl(Utility utility, AppConfigRepo appConfigRepo) {
		this.utility = utility;
		this.appConfigRepo = appConfigRepo;
	}

	/*
	 * 
	 * 
	 * Date: 16-Dec-2022 Method: getScreenTextValues Purpose: For getting Screen
	 * text values
	 *
	 */
	@Override
	public ScreenTextResponse getScreenTextValues(int screenId, int languageId) {

		if (screenId == 0) {
			return new ScreenTextResponse(false, Constant.getMessageMap().get(Constant.APP_SIM),
					utility.responseDate(LocalDateTime.now()), new HashMap<String, String>());
		}
		try {
			List<IdsKeyValue> screenTextVal = appConfigRepo.getScreenTextDetails(screenId, languageId);
			ScreenTextResponse response = new ScreenTextResponse();
			if (screenTextVal != null && !screenTextVal.isEmpty()) {
				Map<String, String> fieldKeyValues = new LinkedHashMap<String, String>();
				if (!StringUtils.equalsAny(screenTextVal.get(0).getKey(), "-1")
						&& !StringUtils.equalsAny(screenTextVal.get(0).getKey(), "-2")) {
					for (IdsKeyValue idsKeyValue : screenTextVal) {
						fieldKeyValues.put(idsKeyValue.getKey(), idsKeyValue.getValue());
					}
					response.setScreenTexts(fieldKeyValues);
					response.setSuccess(true);
					response.setMessage(Constant.getMessageMap().get(Constant.APP_RFS));
					response.setAccessedOn(utility.responseDate(LocalDateTime.now()));
					return response;
				}
				return new ScreenTextResponse(false, Constant.getMessageMap().get(Constant.APP_NRF),
						utility.responseDate(LocalDateTime.now()), new HashMap<String, String>());

			} else {
				return new ScreenTextResponse(false, Constant.getMessageMap().get(Constant.APP_NRF),
						utility.responseDate(LocalDateTime.now()), new HashMap<String, String>());
			}
		} catch (SQLException e) {
			logger.error("Request for GetScreenTextValues: Screen ID>> {}, LanguageID>> {}", screenId, languageId);
			throw new FormApprovalException(Constant.DATABASE_ERROR_MSG, Constant.DATABASE_ERROR_CODE, e);
		}
	}

	@Override
	public ScreenTextResponse getTransportScreenTextValues(int screenId, int languageId) {

		if (screenId == 0) {
			return new ScreenTextResponse(false, Constant.getMessageMap().get(Constant.APP_SIM),
					utility.responseDate(LocalDateTime.now()), new HashMap<String, String>());
		}
		try {
			List<IdsKeyValue> screenTextVal = appConfigRepo.getTransportScreenTextDetails(screenId, languageId);
			ScreenTextResponse response = new ScreenTextResponse();
			if (screenTextVal != null && !screenTextVal.isEmpty()) {
				Map<String, String> fieldKeyValues = new LinkedHashMap<String, String>();
				if (!StringUtils.equalsAny(screenTextVal.get(0).getKey(), "-1")
						&& !StringUtils.equalsAny(screenTextVal.get(0).getKey(), "-2")) {
					for (IdsKeyValue idsKeyValue : screenTextVal) {
						fieldKeyValues.put(idsKeyValue.getKey(), idsKeyValue.getValue());
					}
					response.setScreenTexts(fieldKeyValues);
					response.setSuccess(true);
					response.setMessage(Constant.getMessageMap().get(Constant.APP_RFS));
					response.setAccessedOn(utility.responseDate(LocalDateTime.now()));
					return response;
				}
				return new ScreenTextResponse(false, Constant.getMessageMap().get(Constant.APP_NRF),
						utility.responseDate(LocalDateTime.now()), new HashMap<String, String>());

			} else {
				return new ScreenTextResponse(false, Constant.getMessageMap().get(Constant.APP_NRF),
						utility.responseDate(LocalDateTime.now()), new HashMap<String, String>());
			}
		} catch (SQLException e) {
			logger.error("Request for GetScreenTextValues: Screen ID>> {}, LanguageID>> {}", screenId, languageId);
			throw new FormApprovalException(Constant.DATABASE_ERROR_MSG, Constant.DATABASE_ERROR_CODE, e);
		}
	}

}
