/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import com.form.approval.routing.response.ScreenTextResponse;

public interface IAppConfigServiceImpl {

	ScreenTextResponse getScreenTextValues(int screenId, int languageId);

	ScreenTextResponse getTransportScreenTextValues(int screenId, int languageId);

}
