package com.form.approval.routing.service;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.mail.MessagingException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import com.form.approval.routing.config.EmailSender;
import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.EmailPoolReq;
import com.form.approval.routing.model.request.TransportStatusReq;
import com.form.approval.routing.repo.ConfigRepo;
import com.form.approval.routing.repo.OpraEMailRepo;
import com.form.approval.routing.repo.OpraRegistrationRepo;
import com.form.approval.routing.response.FormApprovalConfig;
import com.form.approval.routing.response.MailSendData;
import com.form.approval.routing.response.MailSendProcessResponse;
import com.form.approval.routing.utilities.Utility;

@ExtendWith(MockitoExtension.class)
public class EmailServiceImplTest {

	@Mock
	private OpraEMailRepo otEmailRepo;
	@Mock
	private ConfigRepo configRepo;
	@Mock
	private EmailSender emailSender;
	@Mock
	private OpraRegistrationRepo opraRegistrationRepo;
	@Mock
	private Utility utility;
	@Mock
	private ITransportRequestImpl iTransportRequestImpl;
	@Mock
	private IBudgetTransferFormServcImpl budgetTransferFormServcImpl;
	@Mock
	private IActionFormServiceImpl actionFormServiceImpl;
	@Mock
	private JavaMailSenderImpl javaMailSender;

	@InjectMocks
	private EmailServiceImpl emailService;
	@Mock
	private IReportServiceImpl reportServiceImpl;

	private Map<String, String> configMap;

	@BeforeEach
	public void setup() throws Exception {

		configMap = new HashMap<>();
		configMap.put("MAILSENDIND", "Y");
		configMap.put("EMAIL_HOST", "smtp.test.com");
		configMap.put("EMAIL_PORT", "25");
		configMap.put("SENDER_MAIL", "sender@test.com");
		configMap.put("SENDER_MAIL_PAS", "pass");
		configMap.put("SNDMLRAUTH", "Y");
		configMap.put("MAIL_TEMPLATE_PATH", System.getProperty("java.io.tmpdir"));
		configMap.put("TRRF_APPROVED_ES", "Subject <FormNumber>");
		configMap.put("TRRF_APPROVED_ET", "template.html");
		configMap.put("MAIL_SEND_FEP", "TRRF-APPROVED");
		configMap.put("MAIL_ATTACH_FORM", "TRRF-APPROVED");
		configMap.put("MAIL_ATTACH_DOC", "TRRF-APPROVED");

		List<FormApprovalConfig> configs = new ArrayList<>();

		for (Map.Entry<String, String> entry : configMap.entrySet()) {
			FormApprovalConfig c = new FormApprovalConfig();
			c.setConfigKey(entry.getKey());
			c.setConfigValue(entry.getValue());
			configs.add(c);
		}

		when(configRepo.getMgmtConfigValuesByKey(anyString())).thenReturn(configs);

		when(emailSender.configureMailProperties(anyString(), anyInt(), anyString(), anyString(), anyBoolean()))
				.thenReturn(javaMailSender);

//		when(utility.geFormAbbrvByFormId(anyLong())).thenReturn("TRRF");

		when(utility.responseDateTime(any(), anyString())).thenReturn("01-01-2025");

		when(utility.convertHtmlToPdf(anyString(), anyString())).thenReturn(new File("test.pdf"));
	}

	private EmailPoolReq buildEmailPool() {
		EmailPoolReq req = new EmailPoolReq();
		req.setEmailPoolId(1L);
		req.setFormId(100L);
		req.setFormNo(0L);
		req.setMailType("APPROVED");
		req.setNextApproverEmailId("user@test.com");
		req.setFormRoutingId(10L);
		return req;
	}

	@Test
	public void testGetMailConfigKeys() throws Exception {
		Map<String, String> map = emailService.getMailConfigKeys();
		assertFalse(map.isEmpty());
	}

	@Test
	public void testMailSendingDataSQLException() throws Exception {
		when(otEmailRepo.getRegisterEmailDetails(anyLong())).thenThrow(new SQLException("error"));

		assertTrue(emailService.mailSendingData(1L).isEmpty());
	}

	@Test
	public void testSetToMailValue() {
		assertEquals(2, emailService.setToMailValue("a@test.com,b@test.com").length);
		assertEquals(0, emailService.setToMailValue("").length);
	}

	@Test
	public void testMailSendProcessSuccess() throws SQLException {

		EmailPoolReq req = buildEmailPool();

		MailSendData data = new MailSendData();
		data.setEmailHost("smtp.test.com");
		data.setEmailPort("25");
		data.setSenderEmail("sender@test.com");
		data.setSenderMailPassword("pass");
		data.setAuthenticationRequired("Y");

		MailSendProcessResponse resp = emailService.mailSendProcess(req, data, "Subject", "user@test.com", 1L,
				new String[] { "user@test.com" }, new File("template.html"), new HashMap<>());

		assertTrue(resp.isSuccess());
		verify(opraRegistrationRepo).updateEmailPoolData(req);
	}

	@Test
	public void testMailSendProcessFailure() throws IOException, MessagingException {

		doThrow(new RuntimeException("mail fail")).when(emailSender).sendMail(any(), any(), any(), any(), any(), any(),
				any(), any(), any());

		EmailPoolReq req = buildEmailPool();

		MailSendData data = new MailSendData();
		data.setEmailHost("smtp.test.com");
		data.setEmailPort("25");
		data.setSenderEmail("sender@test.com");
		data.setSenderMailPassword("pass");
		data.setAuthenticationRequired("Y");

		MailSendProcessResponse resp = emailService.mailSendProcess(req, data, "Subject", "user@test.com", 1L,
				new String[] { "user@test.com" }, new File("template.html"), new HashMap<>());

		assertFalse(resp.isSuccess());
	}

	@Test
	public void testDownloadPdfAndHtmlReport_TRRF() {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("TRRF");

		when(iTransportRequestImpl.downloadTransportReport(any(), any(), any(), any(), any())).thenReturn(true);

		boolean result = emailService.downloadPdfAndHtmlReport(req, new StringBuilder(), new StringBuilder(),
				new StringBuilder(), "");

		assertTrue(result);
	}

	@Test
	public void testDownloadPdfAndHtmlReport_Exception() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("TRRF");

		when(iTransportRequestImpl.downloadTransportReport(any(), any(), any(), any(), any()))
				.thenThrow(new FormApprovalException("error", null));

		boolean result = emailService.downloadPdfAndHtmlReport(req, new StringBuilder(), new StringBuilder(),
				new StringBuilder(), "");

		assertFalse(result);
	}

	@Test
	public void testMailBuildProcessStart_MailSendEnabled() throws Exception {

		Map<String, String> config = new HashMap<>();
		config.put("MAILSENDIND", "Y");

		EmailServiceImpl spyService = Mockito.spy(emailService);

		doReturn(config).when(spyService).getMailConfigKeys();
		doReturn(new MailSendProcessResponse()).when(spyService).mailBuildProcess(0);

		// Act
		MailSendProcessResponse response = spyService.mailBuildProcessStart(new TransportStatusReq());

		// Assert
		verify(spyService, times(1)).mailBuildProcess(0);
		assertNotNull(response);
	}

	@Test
	public void testMailBuildProcessStart_Exception() throws Exception {

		EmailServiceImpl spyService = Mockito.spy(emailService);

		doThrow(new RuntimeException("config error")).when(spyService).getMailConfigKeys();

		MailSendProcessResponse response = spyService.mailBuildProcessStart(new TransportStatusReq());

		assertFalse(response.isSuccess());
		assertNull(response.getMailData());
	}

	private EmailPoolReq buildValidEmailPool() {
		EmailPoolReq req = new EmailPoolReq();
		req.setEmailPoolId(1L);
		req.setFormId(100L);
		req.setFormNo(1L);
		req.setMailType("APPROVED");
		req.setNextApproverEmailId("user@test.com");
		req.setFormRoutingId(10L);
		req.setApprovedOn("01-01-2025 10:00:00");
		req.setFormType("TRRF");
		req.setFormAbbr("TRRF");
		return req;
	}

	@Test
	public void testMailBuildProcess_Success() throws Exception {

		EmailPoolReq req = buildValidEmailPool();

		EmailServiceImpl spyService = Mockito.spy(emailService);

		when(opraRegistrationRepo.getEmailPoolData(anyLong())).thenReturn(Collections.singletonList(req));

		doReturn(configMap).when(spyService).getMailConfigKeys();
		doReturn(new File("test.pdf")).when(spyService).prepareAttachmentPdfForEmail(any(), anyString());

		doReturn(new MailSendProcessResponse(true, "OK", null)).when(spyService).mailSendProcess(any(), any(),
				anyString(), anyString(), anyLong(), any(), any(), any());

		MailSendProcessResponse response = spyService.mailBuildProcess(1L);

		assertTrue(response.isSuccess());
	}

	@Test
	public void testMailBuildProcess_NullEmailPool() throws Exception {

		EmailServiceImpl spyService = Mockito.spy(emailService);

		when(opraRegistrationRepo.getEmailPoolData(anyLong())).thenReturn(Collections.singletonList(null));

		doReturn(configMap).when(spyService).getMailConfigKeys();

		MailSendProcessResponse response = spyService.mailBuildProcess(1L);

		assertFalse(response.isSuccess());
	}

	@Test
	public void testMailBuildProcess_EmptyEmail() throws Exception {

		EmailPoolReq req = buildValidEmailPool();
		req.setNextApproverEmailId(""); // force empty

		EmailServiceImpl spyService = Mockito.spy(emailService);

		when(opraRegistrationRepo.getEmailPoolData(anyLong())).thenReturn(Collections.singletonList(req));

		doReturn(configMap).when(spyService).getMailConfigKeys();

		MailSendProcessResponse response = spyService.mailBuildProcess(1L);

		assertTrue(response.isSuccess());
	}

	@Test
	public void testMailBuildProcess_EmptySubject() throws Exception {

		EmailPoolReq req = buildValidEmailPool();

		EmailServiceImpl spyService = Mockito.spy(emailService);

		when(opraRegistrationRepo.getEmailPoolData(anyLong())).thenReturn(Collections.singletonList(req));

		doReturn(configMap).when(spyService).getMailConfigKeys();

		doReturn("").when(spyService).templateSubjectReplacers(anyString(), any());

		MailSendProcessResponse response = spyService.mailBuildProcess(1L);

		assertTrue(response.isSuccess());
	}

	@Test
	public void testMailBuildProcess_MailSendFailure() throws Exception {

		EmailPoolReq req = buildValidEmailPool();

		EmailServiceImpl spyService = Mockito.spy(emailService);

		when(opraRegistrationRepo.getEmailPoolData(anyLong())).thenReturn(Collections.singletonList(req));

		doReturn(configMap).when(spyService).getMailConfigKeys();

		doReturn(new MailSendProcessResponse(false, "FAIL", null)).when(spyService).mailSendProcess(any(), any(),
				anyString(), anyString(), anyLong(), any(), any(), any());

		MailSendProcessResponse response = spyService.mailBuildProcess(1L);

		assertTrue(response.isSuccess());
	}

	@Test
	public void testMailBuildProcess_Exception() throws Exception {

		EmailServiceImpl spyService = Mockito.spy(emailService);

		when(opraRegistrationRepo.getEmailPoolData(anyLong())).thenThrow(new RuntimeException("DB error"));

		MailSendProcessResponse response = spyService.mailBuildProcess(1L);

		assertFalse(response.isSuccess());
	}

	@Test
	public void testregisterSendMailDataProcess() throws Exception {

		EmailServiceImpl spyService = Mockito.spy(emailService);

		MailSendData mailData = new MailSendData();

		Map<String, String> appConfigMap = new HashMap<>();

		spyService.registerSendMailDataProcess(mailData, appConfigMap);

	}

	@Test
	public void testrequesterSendMailDataProcess() throws Exception {

		EmailServiceImpl spyService = Mockito.spy(emailService);

		MailSendData mailData = new MailSendData();

		Map<String, String> appConfigMap = new HashMap<>();

		spyService.requesterSendMailDataProcess(mailData, appConfigMap);

	}

	@Test
	public void testtemplateReplacers() throws Exception {

		EmailServiceImpl spyService = Mockito.spy(emailService);

		EmailPoolReq emailPoolReq = new EmailPoolReq();

		Map<String, String> appConfigMap = new HashMap<>();

		spyService.templateReplacers(appConfigMap, emailPoolReq);

	}

	@Test
	public void testtemplateSubjectReplacers() throws Exception {

		EmailServiceImpl spyService = Mockito.spy(emailService);

		EmailPoolReq emailPoolReq = new EmailPoolReq();

		spyService.templateSubjectReplacers("", emailPoolReq);

	}

	@Test
	public void testPrepareAttachmentPdfForEmail_whenProcessFails() throws Exception {

		EmailServiceImpl spyService = Mockito.spy(emailService);
		EmailPoolReq emailPoolReq = new EmailPoolReq();
		emailPoolReq.setFormNo(12345L);
		Mockito.when(iTransportRequestImpl.downloadTransportReport(any(), any(), any(), any(), any())).thenReturn(true);

		File result = emailService.prepareAttachmentPdfForEmail(emailPoolReq, "TRRF");

	}

	@Test
	public void testPrepareAttachmentPdfForEmail_whenIOExceptionOccurs() throws Exception {

		EmailServiceImpl spyService = Mockito.spy(emailService);
		EmailPoolReq emailPoolReq = new EmailPoolReq();

		Mockito.when(emailPoolReq.getFormNo()).thenThrow(new IOException("Test Exception"));

		File result = emailService.prepareAttachmentPdfForEmail(emailPoolReq, "FORM1");

	}

	@Test
	void testDownloadPdfAndHtmlReport_CFRM() {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("CFRM");

		when(budgetTransferFormServcImpl.downloadBudgetTransferPdf(any(), any(), any(), any(), any())).thenReturn(true);

		boolean result = emailService.downloadPdfAndHtmlReport(req, new StringBuilder(), new StringBuilder(),
				new StringBuilder(), "");

		assertTrue(result);
		verify(budgetTransferFormServcImpl, times(1)).downloadBudgetTransferPdf(any(), any(), any(), any(), any());
	}

	@Test
	void testDownloadPdfAndHtmlReport_ActionForm() {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("GNRL");

		when(actionFormServiceImpl.downloadActionFormPdf(any(), any(), any(), any(), any())).thenReturn(true);

		boolean result = emailService.downloadPdfAndHtmlReport(req, new StringBuilder(), new StringBuilder(),
				new StringBuilder(), "");

		assertTrue(result);

		verify(actionFormServiceImpl, times(1)).downloadActionFormPdf(any(), any(), any(), any(), any());
	}

	@Test
	void testDownloadPdfAndHtmlReport_CNVF() {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("CNVF");

		when(emailService.downloadPdfAndHtmlReport(any(), any(), any(), any(), any())).thenReturn(true);

		boolean result = emailService.downloadPdfAndHtmlReport(req, new StringBuilder(), new StringBuilder(),
				new StringBuilder(), "");

		assertTrue(result);

		verify(emailService, times(1)).downloadPdfAndHtmlReport(any(), any(), any(), any(), any());
	}

	@Test
	void testDownloadPdfAndHtmlReport_Default() {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("UNKNOWN");

		boolean result = emailService.downloadPdfAndHtmlReport(req, new StringBuilder(), new StringBuilder(),
				new StringBuilder(), "");

		assertFalse(result);
	}

	@Test
	void testGetConfigKeysValues_SQLException() throws SQLException {

	    when(configRepo.getMgmtConfigValuesByKey(anyString()))
	            .thenThrow(new SQLException("DB error"));

	    assertThrows(SQLException.class, () -> {
	    	emailService.getConfigKeysValues("ANY_KEY");
	    });
	}
}