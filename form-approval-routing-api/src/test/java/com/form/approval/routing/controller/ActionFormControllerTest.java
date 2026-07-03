package com.form.approval.routing.controller;

import static org.mockito.Mockito.when;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.form.approval.routing.model.request.ActionFormDataReq;
import com.form.approval.routing.model.request.UpdExtraCompDetailsList;
import com.form.approval.routing.response.AFCommentResp;
import com.form.approval.routing.response.ActionForm;
import com.form.approval.routing.response.ActionFormDetailsFinalResp;
import com.form.approval.routing.response.ActionFormWrapper;
import com.form.approval.routing.response.CopyActionFormResp;
import com.form.approval.routing.response.FormInfoListResp;
import com.form.approval.routing.response.PersonalFormResp;
import com.form.approval.routing.response.UpdateTravelResp;
import com.form.approval.routing.service.ActionFormServiceImpl;
import com.form.approval.routing.service.MessageServiceImpl;

@SpringBootTest
class ActionFormControllerTest {

	@InjectMocks
	private ActionFormController actionFormController;
	@MockBean
	private ActionFormServiceImpl iActionFormServiceImpl;
	@MockBean
	private MessageServiceImpl msgService;
	@MockBean
	private HttpServletResponse response;
	@MockBean
	private ServletOutputStream outputStream;

	@BeforeEach
	void setUp() {
		actionFormController = new ActionFormController(iActionFormServiceImpl, msgService);
	}

	@Test
	void testgetPersonnelFormInfo() {
		when(iActionFormServiceImpl.getPersonalFormInfo(null)).thenReturn(new PersonalFormResp());
		actionFormController.getPersonnelFormInfo(null);
	}

	@Test
	void testgetFormInfo() {
		when(iActionFormServiceImpl.getFormInfo(null)).thenReturn(new FormInfoListResp());
		actionFormController.getFormInfo(null);
	}

	@Test
	void testgetActionForm() {
		when(iActionFormServiceImpl.getActionForm(null)).thenReturn(new ActionForm());
		actionFormController.getActionFormInfo(null);
	}

	@Test
	void testgetActionFormDetails() {
		when(iActionFormServiceImpl.getActionFormDetails(null)).thenReturn(new ActionFormDetailsFinalResp());
		actionFormController.getActionFormDetails(null);
	}

	@Test
	void testcopyActionForm() {
		when(iActionFormServiceImpl.copyActionForm(null)).thenReturn(new CopyActionFormResp());
		actionFormController.copyActionForm(null);
	}

	@Test
	void testupdateActionFormStatus() {
		when(iActionFormServiceImpl.updateActionFormStatus(null)).thenReturn(new CopyActionFormResp());
		actionFormController.updateActionFormStatus(null);
	}

	@Test
	void testupdateActionForm() {
		when(iActionFormServiceImpl.updateActionForm(null)).thenReturn(new ActionForm());
		actionFormController.updateActionForm(null);
	}

	@Test
	void testupdatePersonnelFormDetails() {
		when(iActionFormServiceImpl.updatePersonnelFormDetails(null)).thenReturn(new UpdateTravelResp());
		actionFormController.updatePersonnelFormDetails(null);
	}

	@Test
	void testgetActionFormComment() {
		when(iActionFormServiceImpl.getActionFormComment(null)).thenReturn(new AFCommentResp());
		actionFormController.getActionFormComment(null);
	}

	@Test
	void testgetActionFormReport() {
		when(iActionFormServiceImpl.getActionFormReport("", "", "")).thenReturn(new ActionFormWrapper());
		actionFormController.getActionFormReport(new ActionFormDataReq());
	}

	@Test
	void testupdateExtraCompDetails() {
		UpdExtraCompDetailsList updExtraCompDetailsList = new UpdExtraCompDetailsList();
		when(iActionFormServiceImpl.updateExtraCompDetails(updExtraCompDetailsList))
				.thenReturn(new CopyActionFormResp());
		actionFormController.updateExtraCompDetails(updExtraCompDetailsList);
	}
}
