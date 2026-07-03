/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.form.approval.routing.model.request.ContactAdminReq;
import com.form.approval.routing.response.ContactAdminReqResp;
import com.form.approval.routing.service.IContactServiceImpl;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.utilities.Constant;

@RestController
public class ContactController {
	private IContactServiceImpl contactServiceImpl;
	private IMessageService msgService;

	@Autowired
	ContactController(IContactServiceImpl contactServiceImpl, IMessageService msgService) {
		this.contactServiceImpl = contactServiceImpl;
		this.msgService = msgService;
	}

	/*
	 * 
	 * Date: 18-Feb-2026 Method: GetContactAdmin Purpose:
	 * 
	 */
	@PostMapping(path = "/GetContactAdminInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<ContactAdminReqResp> getContactAdminInfo(@RequestBody ContactAdminReq contactAdminReq) {
		try {
			msgService.getMessage(Constant.CONT_GCA);

			ContactAdminReqResp response = contactServiceImpl.getContactAdmin(contactAdminReq);

			return new ResponseEntity<ContactAdminReqResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}
}
