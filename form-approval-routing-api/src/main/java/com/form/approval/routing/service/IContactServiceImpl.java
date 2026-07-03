/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.form.approval.routing.model.request.ContactAdminReq;
import com.form.approval.routing.response.ContactAdminReqResp;

public interface IContactServiceImpl {

	ContactAdminReqResp getContactAdmin(ContactAdminReq contactAdminReq);

}
