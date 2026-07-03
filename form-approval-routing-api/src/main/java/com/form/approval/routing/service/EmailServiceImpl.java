/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.core.io.Resource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.form.approval.routing.config.EmailSender;
import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.AllAttchFileReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.EmailPoolReq;
import com.form.approval.routing.model.request.TransportStatusReq;
import com.form.approval.routing.repo.ConfigRepo;
import com.form.approval.routing.repo.OpraEMailRepo;
import com.form.approval.routing.repo.OpraRegistrationRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.response.FormApprovalConfig;
import com.form.approval.routing.response.MailSendData;
import com.form.approval.routing.response.MailSendProcessResponse;
import com.form.approval.routing.response.UserDetailsResp;
import com.form.approval.routing.response.UserInfoForEmail;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

/**
 * 
 * 
 * Date: 09-Dec-2022 Class: EmailServiceImpl.java Purpose:common mail send
 * process from here
 *
 */
@Service
public class EmailServiceImpl {

	private final Logger logger = LogManager.getLogger(EmailServiceImpl.class);
	private ITransportRequestImpl iTransportRequestImpl;
	private IBudgetTransferFormServcImpl budgetTransferFormServcImpl;
	private IActionFormServiceImpl actionFormServiceImpl;
	private IConnectivityFormServiceImpl connectivityFormServiceImpl;

	private OpraEMailRepo otEmailRepo;

	private ConfigRepo configRepo;
	private EmailSender emailSender;
	private OpraRegistrationRepo opraRegistrationRepo;
	private Utility utility;
	private IReportServiceImpl reportServiceImpl;
	private UserDetailsRepo userDetailsRepo;

	public EmailServiceImpl(OpraEMailRepo otEmailRepo, ConfigRepo configRepo, EmailSender emailSender,
			OpraRegistrationRepo opraRegistrationRepo, Utility utility, ITransportRequestImpl iTransportRequestImpl,
			IBudgetTransferFormServcImpl budgetTransferFormServcImpl, IActionFormServiceImpl actionFormServiceImpl,
			IConnectivityFormServiceImpl connectivityFormServiceImpl, IReportServiceImpl reportServiceImpl,
			UserDetailsRepo userDetailsRepo) {
		this.otEmailRepo = otEmailRepo;
		this.configRepo = configRepo;
		this.emailSender = emailSender;
		this.opraRegistrationRepo = opraRegistrationRepo;
		this.utility = utility;
		this.iTransportRequestImpl = iTransportRequestImpl;
		this.budgetTransferFormServcImpl = budgetTransferFormServcImpl;
		this.actionFormServiceImpl = actionFormServiceImpl;
		this.connectivityFormServiceImpl = connectivityFormServiceImpl;
		this.reportServiceImpl = reportServiceImpl;
		this.userDetailsRepo = userDetailsRepo;

	}

	/*
	 * 
	 * Date: 09-Dec-2022 Method: getMailConfigKeys Purpose:fetch mail config details
	 * from here
	 *
	 */
	public Map<String, String> getMailConfigKeys() throws SQLException {

		try {
			return getConfigKeysValues(Constant.MAIL_CONFIG_KEYS + "," + Constant.SND_CONF);
		} catch (SQLException e) {
			throw new SQLException(e.getMessage(), "Error while sending mail", e);
		}

	}

	/*
	 * 
	 * Date: 09-Dec-2022 Method: getMailDetailsProcess Purpose:send mail details to
	 * the common mail service
	 *
	 */
	public MailSendProcessResponse mailBuildProcessStart(TransportStatusReq emailPoolReq) {// NOSONAR

		MailSendProcessResponse resp = new MailSendProcessResponse();
		long emailPoolId = 0;

		EmailPoolReq req = null;
		try {
			Map<String, String> appConfigMap = getMailConfigKeys();

			if (StringUtils.equalsIgnoreCase(appConfigMap.get(Constant.MAILSENDIND), "Y")) {
				mailBuildProcess(0);
			}

			return resp;
		} catch (Exception e) {// NOSONAR
			req = new EmailPoolReq();
			resp.setSuccess(false);
			req.setEmailPoolId(emailPoolId);
			req.setIndicator("F");

			// Mail details fetch failed.
			resp.setMessage(Constant.getMessageMap().get(""));
			resp.setMailData(null);
			logger.error("Error while fetching mail details Request {} ", e.getMessage());
			return resp;
		}

	}

	@SuppressWarnings("unused")
	public MailSendProcessResponse mailBuildProcess(long emailPoolFormRoutingId) {// NOSONAR

		File attachmentPdfFile = null;
		MailSendProcessResponse resp = new MailSendProcessResponse();
		MailSendData mailData = new MailSendData();

		String mailAddress = "";
		String[] toMail = { "" };
		String[] ccMail = {};
		String[] bccMail = {};
		long emailPoolId = 0l;

		try {

			// Get email pool record based on id fn_get_email_pool_form_routing_by_id(id)
			List<EmailPoolReq> emailPoollist = opraRegistrationRepo.getEmailPoolData(emailPoolFormRoutingId);

			Map<String, String> appConfigMap = getMailConfigKeys();

			String templatePath = "";

			String mailSubject = "";

			String emailPoolDataStatus = "";

			for (EmailPoolReq emailPool : emailPoollist) {

				emailPoolDataStatus = emailPool.getStatus();
				mailData = new MailSendData();
				attachmentPdfFile = null;// NOSONAR
				resp = new MailSendProcessResponse();

				if (emailPool == null) {
					return new MailSendProcessResponse(false, "Faild", null);
				}

				String mailTypeAbbvr = emailPool.getFormAbbr() + "-" + emailPool.getMailType();

				// 'MAIL_SEND_FEP' - Send mail from eamil pool table - comma seperated - <from
				// abbreviation>-<email pool mail type>
				// Check the Form Abbreviation and Mail Type in the above config value, if found
				// then send email, otherwise bypass the record.

				if (!StringUtils.containsIgnoreCase(appConfigMap.get("MAIL_SEND_FEP"), mailTypeAbbvr)) {
					continue;
				}

				registerSendMailDataProcess(mailData, appConfigMap);

				toMail = setToMailValue(emailPool.getNextApproverEmailId());
				mailAddress = toMail.length == 0 ? "" : toMail[0];
				String emailSubject = emailPool.getFormAbbr() + "_" + StringUtils.upperCase(emailPool.getMailType())
						+ "_ES";
				mailSubject = templateSubjectReplacers(appConfigMap.get(emailSubject), emailPool);

				if (StringUtils.isEmpty(mailAddress)) {
					logger.info("No email address found for the record with email pool id: {} ",
							emailPool.getEmailPoolId());
					continue;
				}
				if (StringUtils.isEmpty(mailSubject)) {
					logger.info("No email subject not found for the record with email pool id: {} ",
							emailPool.getEmailPoolId());
					continue;
				}

				ccMail = new String[] { "" };
				Map<String, String> replacers = new HashMap<>();
				replacers = templateReplacers(replacers, emailPool);

				String emailBodytemplateName = emailPool.getFormAbbr() + "_"
						+ StringUtils.upperCase(emailPool.getMailType()) + "_ET";
				templatePath = appConfigMap.get(Constant.MAIL_TEMPLATE_PATH) + File.separator
						+ appConfigMap.get(emailBodytemplateName);

				List<File> attachmentFiles = new ArrayList<>();
				if (StringUtils.containsIgnoreCase(appConfigMap.get("MAIL_ATTACH_FORM"), mailTypeAbbvr)) {
					attachmentPdfFile = prepareAttachmentPdfForEmail(emailPool, emailPool.getFormAbbr());
					attachmentFiles.add(attachmentPdfFile);
				}
				if (StringUtils.containsIgnoreCase(appConfigMap.get("MAIL_ATTACH_DOC"), mailTypeAbbvr)) {
					AllAttchFileReq reqForAttach = new AllAttchFileReq();
					reqForAttach.setFormAbbvr(emailPool.getFormAbbr());
					reqForAttach.setFormNo(emailPool.getFormNo());
					reqForAttach.setFormId(emailPool.getFormId());
					reqForAttach.setFormStatus("");
					reqForAttach.setStartFinalizedDate("");
					reqForAttach.setEndFinalizedDate("");
					reqForAttach.setZipFileName(StringUtils.replaceIgnoreCase(appConfigMap.get("SNDML_ZIP_FN"),
							"{form_no}", String.valueOf(emailPool.getFormNo())));
					reqForAttach.setZipsubFolderName(appConfigMap.get("SNDML_UNZIP_FN"));
					Resource resource = reportServiceImpl.getAllFileAttachment(reqForAttach);
					if (resource != null) {
						attachmentPdfFile = resource.getFile();
						attachmentFiles.add(attachmentPdfFile);
					}
				}

				File templateFile = new File(templatePath);
				mailData.setToMail(toMail);
				mailData.setCcMail(ccMail);
				mailData.setBccMail(bccMail);
				mailData.setAllattachments(attachmentFiles);
				mailData.setMailSubject(mailSubject);
				mailData.setFormText(StringUtils.replaceIgnoreCase(appConfigMap.get("SNDML_FORM_TXT"), "{form_type}",
						emailPool.getFormType()));

				mailData.setAuthenticationRequired(appConfigMap.get(Constant.SNDMLRAUTH));
				mailData.setEmailTemplatePath(templateFile.getAbsolutePath().replace("%20", " "));
				mailData.setEmailPoolStsUpdate(true);

				resp.setSuccess(true);
				resp.setMessage(Constant.getMessageMap().get(""));
				resp.setMailData(mailData);
				resp = mailSendProcess(emailPool, mailData, mailSubject, mailAddress, emailPoolId, toMail,
						new File(templatePath), replacers);

				if (resp.isSuccess()) {
					logger.info("Mail send sucessfuly to: email_pool_id:{}, form_no:{},email_id :{}",
							emailPool.getEmailPoolId(), emailPool.getFormNo(), mailAddress);
				}

				// RACF-W000220 - General - Implement email on finalisation
				if (StringUtils.equalsIgnoreCase(emailPool.getMailType(), "FN")
						&& Arrays.asList(Constant.FN_EMAIL_FOR_FORM_IDS.split(","))
								.contains(String.valueOf(emailPool.getFormId()))
						&& StringUtils.equalsIgnoreCase(emailPoolDataStatus, "N")) {
					mailData.setEmailPoolStsUpdate(false);
					List<UserInfoForEmail> userInfoListEml = userDetailsRepo.getUserInfoForEmail();
					String[] ccMailTemp = {};
					String[] bccMailTemp = {};
					mailData.setCcMail(ccMailTemp);
					mailData.setBccMail(bccMailTemp);
					for (UserInfoForEmail userInfo : userInfoListEml) {
						if (!StringUtils.equalsIgnoreCase(userInfo.getEmail(), emailPool.getNextApproverEmailId())) {

							mailData.setToMail(new String[] { userInfo.getEmail() });

							toMail = setToMailValue(userInfo.getEmail());
							mailAddress = toMail.length == 0 ? "" : toMail[0];

							resp = mailSendProcess(emailPool, mailData, mailData.getMailSubject(), mailAddress,
									emailPoolId, toMail, new File(templatePath), replacers);
							if (!resp.isSuccess()) {
								logger.error(
										"Action Form -Mail to user having 'Receive Emails on Finalization' Failed: email_pool_id:{}, form_no:{},user:{},email_id :{}",
										emailPool.getEmailPoolId(), emailPool.getFormNo(), userInfo.getUserName(),
										userInfo.getEmail());
							}

						}
					}

				}

			}

			resp = new MailSendProcessResponse();
			resp.setSuccess(true);
			return resp;

		} catch (Exception e) {// NOSONAR
			resp = new MailSendProcessResponse();
			resp.setSuccess(false);
			resp.setMessage(Constant.getMessageMap().get(""));
			logger.error("Error while fetching mail details Request {} ", e.getMessage());
			return resp;
		} finally {
			attachmentPdfFile = null;// NOSONAR
			resp = null;// NOSONAR
			mailData = null;// NOSONAR
		}

	}

	public MailSendProcessResponse mailSendProcess(EmailPoolReq emailPool, MailSendData mailData, String mailSubject,
			String mailAddress, long emailPoolId, String[] toMail, File templateFile, Map<String, String> replacers // NOSONAR
	) {// NOSONAR

		MailSendProcessResponse resp = new MailSendProcessResponse();

		try {

			JavaMailSender config = mailSendProcessStart(mailData);

			// here we send the mail
			emailSender.sendMail(config, toMail, new String[0], new String[0], mailSubject, replacers,
					templateFile.getAbsolutePath().replace("%20", " "), mailData.getAllattachments(),
					mailData.getFormText());
			emailPool.setIndicator("C");
			opraRegistrationRepo.updateEmailPoolData(emailPool);
			resp.setSuccess(true);

			return resp;
		} catch (Exception e) {// NOSONAR
			resp.setSuccess(false);
			resp.setMessage(e.getMessage());
			if (mailData.isEmailPoolStsUpdate()) {
				emailPool.setIndicator("F");
				try {
					opraRegistrationRepo.updateEmailPoolData(emailPool);
				} catch (SQLException e1) {
					logger.error(
							"Error on update email-pool data: email_pool_id:{}, form_no:{},email_id :{} ,error :{}",
							emailPool.getEmailPoolId(), emailPool.getFormNo(), mailAddress, e1.getMessage());
				}
			}
			logger.error("Error on mail sending: email_pool_id:{}, form_no:{},email_id :{} ,error :{}",
					emailPool.getEmailPoolId(), emailPool.getFormNo(), mailAddress, e.getMessage());
			return resp;
		}

	}

	public String getStatusDescription(String mapType) {
		Map<String, String> statusMap = new HashMap<>();
		statusMap.put("REJ", "Rejected");
		statusMap.put("SBM", "Submitted");
		statusMap.put("QTCN", "Cancelled");
		statusMap.put("APRV", "Approved");
		statusMap.put("FN", "Finalized");

		if (mapType == null)
			return null;

		return statusMap.getOrDefault(mapType.toUpperCase(), "Unknown Status");
	}

	public void registerSendMailDataProcess(MailSendData mailData, Map<String, String> appConfigMap) {
		mailData.setEmailHost(appConfigMap.get(Constant.EMAIL_HOST));
		mailData.setEmailPort(appConfigMap.get(Constant.EMAIL_PORT));
		mailData.setSenderEmail(appConfigMap.get(Constant.SENDER_MAIL));
		mailData.setSenderMailPassword(appConfigMap.get(Constant.SENDER_MAIL_PAS));
		mailData.setAuthenticationRequired(appConfigMap.get(Constant.SNDMLRAUTH));
	}

	public void requesterSendMailDataProcess(MailSendData mailData, Map<String, String> appConfigMap) {
		mailData.setEmailHost(appConfigMap.get(Constant.REQ_EMAIL_HOST));
		mailData.setEmailPort(appConfigMap.get(Constant.REQ_EMAIL_PORT));
		mailData.setSenderEmail(appConfigMap.get(Constant.REQ_SENDER_MAIL));
		mailData.setSenderMailPassword(appConfigMap.get(Constant.REQ_SENDER_MAIL_PSW));
		mailData.setAuthenticationRequired(appConfigMap.get(Constant.REQ_AUTHENTICATION_REQUIRED));
	}

	public JavaMailSender mailSendProcessStart(MailSendData mailData) {

		boolean auth = mailData.getAuthenticationRequired().equalsIgnoreCase("Y");

		return emailSender.configureMailProperties(mailData.getEmailHost(), Integer.parseInt(mailData.getEmailPort()),
				mailData.getSenderEmail(), mailData.getSenderMailPassword(), auth);
	}

	public List<UserDetailsResp> mailSendingData(Long requesterId) {

		try {

			return otEmailRepo.getRegisterEmailDetails(requesterId);

		} catch (SQLException e) {
			logger.error("Error while fetching mail details: {} ", e.getMessage());
			return new ArrayList<UserDetailsResp>();
		}

	}

	public Map<String, String> templateReplacers(Map<String, String> replacers, EmailPoolReq emailPoolReq) {

		replacers.put("{id}", String.valueOf(emailPoolReq.getEmailPoolId()));
		replacers.put("{form_no}", String.valueOf(emailPoolReq.getFormNo()));
		replacers.put("{form_id}", String.valueOf(emailPoolReq.getFormId()));
		replacers.put("{form_routing_id}", String.valueOf(emailPoolReq.getFormRoutingId()));
		replacers.put("{transport_request_quote}", String.valueOf(emailPoolReq.getTransportRequestQuote()));
		replacers.put("{mail_type}", String.valueOf(emailPoolReq.getMailType()));
		replacers.put("{form_name}", String.valueOf(emailPoolReq.getFormName()));
		replacers.put("{contract_no}", String.valueOf(emailPoolReq.getContractNo()));
		replacers.put("{form_title}", String.valueOf(emailPoolReq.getFormTitle()));
		replacers.put("{initiated_by}", String.valueOf(emailPoolReq.getInitiatedBy()));
		replacers.put("{initiated_by_name}", String.valueOf(emailPoolReq.getInitiatedByName()));
		replacers.put("{initiated_on}",
				StringUtils.isNotEmpty(emailPoolReq.getInitiatedOn())
						? String.valueOf(StringUtils.substring(emailPoolReq.getInitiatedOn(), 0, 10))
						: "");

		replacers.put("{initiator_email_id}", String.valueOf(emailPoolReq.getInitiatorEmailId()));
		replacers.put("{approver_id}", String.valueOf(emailPoolReq.getApproverId()));
		replacers.put("{approver_name}", String.valueOf(emailPoolReq.getApproverName()));
		replacers.put("{approved_on}",
				StringUtils.isNotEmpty(emailPoolReq.getApprovedOn())
						? String.valueOf(StringUtils.substring(emailPoolReq.getApprovedOn(), 0, 10))
						: "");

		replacers.put("{next_approver_id}", String.valueOf(emailPoolReq.getNextApproverId()));
		replacers.put("{next_approver_name}", String.valueOf(emailPoolReq.getNextApproverName()));
		replacers.put("{next_approver_email_id}", String.valueOf(emailPoolReq.getNextApproverEmailId()));
		replacers.put("{copied_to}", String.valueOf(emailPoolReq.getCopiedTo()));
		replacers.put("{mailed_on}",
				StringUtils.isNotEmpty(emailPoolReq.getMailedOn())
						? String.valueOf(StringUtils.substring(emailPoolReq.getMailedOn(), 0, 10))
						: "");
		replacers.put("{last_tried_on}",
				StringUtils.isNotEmpty(emailPoolReq.getLastTriedOn())
						? String.valueOf(StringUtils.substring(emailPoolReq.getLastTriedOn(), 0, 10))
						: "");

		replacers.put("{number_of_times_tried}", String.valueOf(emailPoolReq.getNumberOfTimesTried()));
		replacers.put("{status}", String.valueOf(emailPoolReq.getStatus()));
		String wishName = LocalDateTime.now().getHour() < 12 ? "morning"// NOSONAR
				: LocalDateTime.now().getHour() < 16 ? "afternoon" : "evening";// NOSONAR
		replacers.put("{wish_name}", wishName);// NOSONAR
		LocalDateTime approvedOn = LocalDateTime.now();

		if (!StringUtils.isEmpty(emailPoolReq.getApprovedOn())) {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
			approvedOn = LocalDateTime.parse(emailPoolReq.getApprovedOn().substring(0, 19), formatter);
		}
		replacers.put("{DATE}", utility.responseDateTime(approvedOn, "MM-dd-yyyy"));
		replacers.put("{TIME}", utility.responseDateTime(approvedOn, "hh:mm a"));
		replacers.put("{CANDATE}", utility.responseDateTime(approvedOn, "MM/dd/yyyy"));
		replacers.put("{form_abbreviation}", emailPoolReq.getFormAbbr());
		replacers.put("{form_type}", emailPoolReq.getFormType());

		return replacers;
	}

	public String templateSubjectReplacers(String requesterSubject, EmailPoolReq emailPoolReq) {
		return StringUtils.replaceEach(requesterSubject,
				new String[] { "<FormNumber>", "<InitiatorName>", "{contract_no}" },
				new String[] { StringUtils.defaultString(String.valueOf(emailPoolReq.getFormNo())),
						StringUtils.defaultString(emailPoolReq.getInitiatedByName()),
						StringUtils.defaultString(emailPoolReq.getContractNo()) });

	}

	/*
	 * 
	 * Date: 09-Dec-2022 Method: setToMailValue Purpose:set the mail value with
	 * formateed
	 *
	 */
	public String[] setToMailValue(String email) {

		return StringUtils.isNotEmpty(email) ? StringUtils.split(email, ",") : new String[] {};

	}

	public Map<String, String> getConfigKeysValues(String configValues) throws SQLException {

		try {
			Map<String, String> appConfigMap = new LinkedHashMap<String, String>();
			List<FormApprovalConfig> userConfigs = configRepo.getMgmtConfigValuesByKey(configValues);

			userConfigs.forEach(config ->

			appConfigMap.put(config.getConfigKey(), config.getConfigValue())

			);
			return appConfigMap;
		} catch (SQLException e) {
			throw new SQLException(e.getMessage(), "Error while sending mail", e);
		}

	}

	public File prepareAttachmentPdfForEmail(EmailPoolReq emailPool, String formAbbreviation) {// NOSONAR

		String pdfFileLocTemp = "";
		File attachmentPdfFile = null;
		boolean processReturn = false;
		StringBuilder modifiedTemplate = new StringBuilder("");
		StringBuilder pdfFileLoc = new StringBuilder("");
		StringBuilder mainHtml = new StringBuilder("");

		try {
			DownloadPdfReq downloadPdfReq = new DownloadPdfReq();
			downloadPdfReq.setFormNo(emailPool.getFormNo());
			downloadPdfReq.setAbbreviation(formAbbreviation);
			downloadPdfReq.setReturnType("P");
			downloadPdfReq.setCalledFrom("D");

			processReturn = downloadPdfAndHtmlReport(downloadPdfReq, pdfFileLoc, modifiedTemplate, mainHtml, "");

			if (processReturn) {
				InputStream inputStream = null;
				String modifiedTemplateTemp = modifiedTemplate.toString();
				pdfFileLocTemp = pdfFileLoc.toString();
				String mainHtmlTemp = mainHtml.toString();
				FileUtils.writeStringToFile(new File(modifiedTemplateTemp), mainHtmlTemp, StandardCharsets.UTF_8);
				attachmentPdfFile = utility.convertHtmlToPdf(modifiedTemplateTemp, pdfFileLocTemp);

				try {
					IOUtils.close(inputStream);
				} catch (IOException e) {// NOSONAR
					logger.error("Exception occurred while closing resources or permitting file/folder {}",
							e.getMessage());
				}
			}

		} catch (IOException e) {
			logger.error("Exception occurred while closing resources or permitting file/folder", e);
		}

		return attachmentPdfFile;

	}

	public boolean downloadPdfAndHtmlReport(DownloadPdfReq downloadPdfReq, StringBuilder pdfFileLoc,
			StringBuilder modifiedTemplate, StringBuilder mainHtml, String subFolder) {

		boolean processReturn = false;

		try {

			switch (downloadPdfReq.getAbbreviation()) {
			case "TRRF":
				processReturn = iTransportRequestImpl.downloadTransportReport(downloadPdfReq, pdfFileLoc,
						modifiedTemplate, mainHtml, subFolder);
				break;
			case "CFRM":
				processReturn = budgetTransferFormServcImpl.downloadBudgetTransferPdf(downloadPdfReq, pdfFileLoc,
						modifiedTemplate, mainHtml, subFolder);
				break;
			case "GNRL":
			case "PSNL":
			case "GRNT":
			case "ECMP":
			case "TRVL":
			case "PRCH":
			case "PYMS":
			case "CONT":
				processReturn = actionFormServiceImpl.downloadActionFormPdf(downloadPdfReq, pdfFileLoc,
						modifiedTemplate, mainHtml, subFolder);
				break;

			case "CNVF":
				processReturn = connectivityFormServiceImpl.downloadConnectivityFormPdf(downloadPdfReq, pdfFileLoc,
						modifiedTemplate, mainHtml, subFolder);
				break;
			default:
				break;

			}
		} catch (FormApprovalException e) {
			logger.error("Exception occurred while closing resources or permitting file/folder", e);
		}
		return processReturn;

	}

}
