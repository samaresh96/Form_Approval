/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.form.approval.routing.response.ScreenTextResponse;
import com.form.approval.routing.service.IAppConfigServiceImpl;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.utilities.Constant;

@RestController
public class AppController {
	private IAppConfigServiceImpl appCofigService;
	private IMessageService iMessageService;

	@Autowired
	public AppController(final IAppConfigServiceImpl appCofigService, final IMessageService iMessageService) {
		this.appCofigService = appCofigService;
		this.iMessageService = iMessageService;
	}

	/*
	 * 
	 * Date: 06-Dec-2022 Method: getScreenTextValues Purpose: get screen text values
	 * from ScreenText table
	 *
	 */
	@GetMapping(value = "/GetScreenTextValues", produces = "application/json")
	public ResponseEntity<ScreenTextResponse> getScreenTextValues(
			@RequestParam(name = "screenId", required = true) int screenId,
			@RequestParam(name = "languageId", required = false, defaultValue = "1") int languageId) {
		try {
			iMessageService.getMessage(Constant.APP_CONFIG_API_REF);
			ScreenTextResponse response = appCofigService.getScreenTextValues(screenId, languageId);

			return new ResponseEntity<ScreenTextResponse>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	@GetMapping(value = "/GetTransportScreenTextValues", produces = "application/json")
	public ResponseEntity<ScreenTextResponse> getTransportScreenTextValues(
			@RequestParam(name = "screenId", required = true) int screenId,
			@RequestParam(name = "languageId", required = false, defaultValue = "1") int languageId) {
		try {
			iMessageService.getMessage(Constant.APP_CONFIG_API_REF);
			ScreenTextResponse response = appCofigService.getTransportScreenTextValues(screenId, languageId);

			return new ResponseEntity<ScreenTextResponse>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}
}
