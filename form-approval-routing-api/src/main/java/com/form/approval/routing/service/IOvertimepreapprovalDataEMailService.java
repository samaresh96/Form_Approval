/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.form.approval.routing.response.MailSendProcessResponse;

public interface IOvertimepreapprovalDataEMailService {
	MailSendProcessResponse getMailDetails(Long processId, Long mailQueueId, Integer applicationId, String mailType);
}
