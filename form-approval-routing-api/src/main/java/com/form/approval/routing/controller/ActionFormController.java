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

import com.form.approval.routing.model.request.AFCommentReq;
import com.form.approval.routing.model.request.ActionFormDataReq;
import com.form.approval.routing.model.request.ActionFormRequestParams;
import com.form.approval.routing.model.request.CopyActionFormReq;
import com.form.approval.routing.model.request.FormInfoReq;
import com.form.approval.routing.model.request.GetActionFormReq;
import com.form.approval.routing.model.request.PersonalFormReq;
import com.form.approval.routing.model.request.UpdExtraCompDetailsList;
import com.form.approval.routing.model.request.UpdateActionFormReq;
import com.form.approval.routing.response.AFCommentResp;
import com.form.approval.routing.response.ActionForm;
import com.form.approval.routing.response.ActionFormDetailsFinalResp;
import com.form.approval.routing.response.ActionFormWrapper;
import com.form.approval.routing.response.CopyActionFormResp;
import com.form.approval.routing.response.FormInfoListResp;
import com.form.approval.routing.response.PersonalFormResp;
import com.form.approval.routing.response.PersonalFormResponse;
import com.form.approval.routing.response.UpdateTravelResp;
import com.form.approval.routing.service.IActionFormServiceImpl;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.utilities.Constant;

@RestController
public class ActionFormController {
	private IActionFormServiceImpl actionFormServiceImpl;
	private IMessageService msgService;

	@Autowired
	ActionFormController(IActionFormServiceImpl actionFormServiceImpl, IMessageService msgService) {
		this.actionFormServiceImpl = actionFormServiceImpl;
		this.msgService = msgService;
	}

	/*
	 * 
	 * Date: 20-Jan-2026 Method: GetPersonnelFormInfo Purpose:
	 * 
	 */
	@PostMapping(path = "/GetPersonnelFormInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<PersonalFormResp> getPersonnelFormInfo(@RequestBody PersonalFormReq personalFormReq) {

		PersonalFormResp response = actionFormServiceImpl.getPersonalFormInfo(personalFormReq);

		return new ResponseEntity<PersonalFormResp>(response, HttpStatus.OK);

	}

	/*
	 * 
	 * Date: 20-Jan-2026 Method: UpdatePersonnelFormDetails Purpose: For API Ref:
	 * UPF
	 * 
	 */
	@PostMapping(path = "/UpdatePersonnelFormDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<UpdateTravelResp> updatePersonnelFormDetails(@RequestBody PersonalFormResponse personalFormReq) {
		try {
			msgService.getMessage(Constant.AFU_API);

			UpdateTravelResp response = actionFormServiceImpl.updatePersonnelFormDetails(personalFormReq);

			return new ResponseEntity<UpdateTravelResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 20-Jan-2026 Method: getFormInfo Purpose: For API Ref: UTF
	 * 
	 */
	@PostMapping(path = "/GetFormInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<FormInfoListResp> getFormInfo(@RequestBody FormInfoReq formInfoReq) {
		try {
			msgService.getMessage(Constant.ACFO_GFI);

			FormInfoListResp response = actionFormServiceImpl.getFormInfo(formInfoReq);

			return new ResponseEntity<FormInfoListResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	@PostMapping(path = "/GetActionFormInfo", consumes = "application/json", produces = "application/json")
	ResponseEntity<ActionForm> getActionFormInfo(@RequestBody GetActionFormReq getActionFormReq) {
		try {
			msgService.getMessage(Constant.ACFO_GAF);

			ActionForm response = actionFormServiceImpl.getActionForm(getActionFormReq);

			return new ResponseEntity<ActionForm>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	@PostMapping(path = "/UpdateActionForm", consumes = "application/json", produces = "application/json")
	ResponseEntity<ActionForm> updateActionForm(@RequestBody ActionForm updateActionForm) {
		try {
			msgService.getMessage(Constant.AFU_API);

			ActionForm response = actionFormServiceImpl.updateActionForm(updateActionForm);

			return new ResponseEntity<ActionForm>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}

	}

	/*
	 * 
	 * Date: 22-January-2026 Method: GetActionFormDetails Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetActionFormDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<ActionFormDetailsFinalResp> getActionFormDetails(
			@RequestBody ActionFormRequestParams actionFormRequestParams) {
		try {
			msgService.getMessage(Constant.ACFO_GPFI);

			ActionFormDetailsFinalResp response = actionFormServiceImpl.getActionFormDetails(actionFormRequestParams);

			return new ResponseEntity<ActionFormDetailsFinalResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 24-January-2026 Method: CopyActionForm Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/CopyActionForm", consumes = "application/json", produces = "application/json")
	ResponseEntity<CopyActionFormResp> copyActionForm(@RequestBody CopyActionFormReq copyActionFormReq) {
		try {
			msgService.getMessage(Constant.ACFO_CAF);

			CopyActionFormResp response = actionFormServiceImpl.copyActionForm(copyActionFormReq);

			return new ResponseEntity<CopyActionFormResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 24-January-2026 Method: UpdateActionFormStatus Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/UpdateActionFormStatus", consumes = "application/json", produces = "application/json")
	ResponseEntity<CopyActionFormResp> updateActionFormStatus(@RequestBody UpdateActionFormReq updateActionFormReq) {
		try {
			msgService.getMessage(Constant.ACFO_UAFS);

			CopyActionFormResp response = actionFormServiceImpl.updateActionFormStatus(updateActionFormReq);

			return new ResponseEntity<CopyActionFormResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 20-Feb-2026 Method: GetActionFormComment Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetActionFormComment", consumes = "application/json", produces = "application/json")
	ResponseEntity<AFCommentResp> getActionFormComment(@RequestBody AFCommentReq afCommentReq) {
		try {
			msgService.getMessage(Constant.ACFO_GAFC);

			AFCommentResp response = actionFormServiceImpl.getActionFormComment(afCommentReq);

			return new ResponseEntity<AFCommentResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

	/*
	 * 
	 * Date: 22-APR-2026 Method: GetActionFormReport Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetExtraCompDataFromActionForm", produces = "application/json")
	ResponseEntity<ActionFormWrapper> getActionFormReport(@RequestBody ActionFormDataReq actionFormDataReq) {

		ActionFormWrapper response = actionFormServiceImpl.getActionFormReport(actionFormDataReq.getStatus(),
				actionFormDataReq.getStart(), actionFormDataReq.getEnd());

		return new ResponseEntity<>(response, HttpStatus.OK);

	}

	/*
	 * 
	 * Date: 24-January-2026 Method: UpdateActionFormStatus Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/UpdateExtraCompDetails", consumes = "application/json", produces = "application/json")
	ResponseEntity<CopyActionFormResp> updateExtraCompDetails(
			@RequestBody UpdExtraCompDetailsList updExtraCompDetailsList) {
		try {
			msgService.getMessage(Constant.ACFO_UAFS);

			CopyActionFormResp response = actionFormServiceImpl.updateExtraCompDetails(updExtraCompDetailsList);

			return new ResponseEntity<CopyActionFormResp>(response, HttpStatus.OK);
		} finally {
			Constant.getMessageMap().clear();
		}
	}

}
