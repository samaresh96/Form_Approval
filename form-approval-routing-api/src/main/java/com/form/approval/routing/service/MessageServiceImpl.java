/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.repo.MessageRepo;
import com.form.approval.routing.response.Message;
import com.form.approval.routing.utilities.Constant;

/**
 * 
 * 
 * Date: 02-June-2025 Class: MessageServiceImpl.java Purpose:fetch the message
 * details
 * 
 *
 */

@Service
public class MessageServiceImpl implements IMessageService {
	private MessageRepo messageRepo;

	@Autowired
	public MessageServiceImpl(final MessageRepo messageRepo) {
		this.messageRepo = messageRepo;
	}

	public MessageServiceImpl() {

	}

	/*
	 * 
	 * Date: 26-May-2023 Method: getMessage Purpose:fetch message details
	 *
	 */

	@Override
	public void getMessage(String apiRef) {
		try {
			List<Message> messgaes = messageRepo.getMessages(apiRef);
			LinkedHashMap<String, String> msgMap = new LinkedHashMap<String, String>();

			// here we put message data list to map
			messgaes.forEach(msg -> msgMap.put(msg.getMessageRef(), msg.getMessageText())

			);

			Constant.setMessageMap(msgMap);

		} catch (SQLException e) {
			throw new FormApprovalException(e.getMessage(), "Database access error", e);
		}

	}

}
