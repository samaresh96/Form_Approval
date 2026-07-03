/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.io.File;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.form.approval.routing.config.EmailSender;
import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.ForgetPswReq;
import com.form.approval.routing.model.request.LogInReq;
import com.form.approval.routing.model.request.RegsiterUserReq;
import com.form.approval.routing.repo.LoginRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.repo.UserFormRepo;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.response.EmailResponse;
import com.form.approval.routing.response.JCBOEApplicationDTO;
import com.form.approval.routing.response.LogInResponseDTO;
import com.form.approval.routing.response.LoginResp;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.MenuResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.response.UserInfoUpdatePasswordResp;
import com.form.approval.routing.response.VerifyUserEmailResp;
import com.form.approval.routing.utilities.AES;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@Service
public class LoginImpl implements ILoginService {

	private final Logger logger = LogManager.getLogger(LoginImpl.class);

	private LoginRepo loginRepo;
	private Utility utility;
	private UserDetailsRepo userDetailsRepo;
	private UserFormRepo userFormRepo;
	private EmailSender emailSender;

	@Autowired
	LoginImpl(LoginRepo loginRepo, Utility utility, UserDetailsRepo userDetailsRepo, UserFormRepo userFormRepo,
			EmailSender emailSender) {
		this.loginRepo = loginRepo;
		this.utility = utility;
		this.userDetailsRepo = userDetailsRepo;
		this.userFormRepo = userFormRepo;
		this.emailSender = emailSender;
	}

	@Override
	public CommonResponseDTO checkLogin(LogInReq logInReq) { // NOSONAR
		try {
			logger.debug("Request for checkLogin: \n{}",
					utility.printJson(logInReq) != null ? utility.printJson(logInReq) : logInReq);
			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(logInReq.getConfigKeys())) {
				configList = utility.getConfigList(logInReq.getConfigKeys());
			}

			List<LoginResp> dbResp = StringUtils.equalsIgnoreCase(logInReq.getLoginType(), "E")
					? loginRepo.checkEmployeeLoginData(logInReq)
					: loginRepo.checkLoginData(logInReq);

			CommonResponseDTO resp = null;

			if (CollectionUtils.isNotEmpty(dbResp) && dbResp.get(0).isValid()) {

				logger.info("Login successful. For User: {}", dbResp.get(0).getLoggedInUserName());

				if (StringUtils.isNotEmpty(dbResp.get(0).getLoggedInUserType())) {
					logInReq.setLoginType("U");
				} else {
					logInReq.setLoginType("E");
				}

				List<MenuResp> menuList = loginRepo.menuListByUserType(dbResp.get(0).getLoggedInUserType(),
						dbResp.get(0).getLoggedInUserId(), logInReq.getLoginType());
				List<LookupDetails> lookupList = StringUtils.isBlank(logInReq.getLookupType()) ? new ArrayList<>()
						: userDetailsRepo.getLookupValues(logInReq.getLookupType());

				List<UserFormInfoResp> formList = StringUtils.isBlank(logInReq.getFormInfoType()) ? new ArrayList<>()
						: userFormRepo.getFormInfoList(logInReq.getFormInfoType());

				resp = new CommonResponseDTO(true, Constant.getMessageMap().get(Constant.LOG_LGS),
						utility.responseDate(LocalDateTime.now()), configList, dbResp);

				resp.setMenuList(menuList);
				resp.setLookupList(lookupList);
				resp.setFormList(formList);
				return resp;
			}
			if (CollectionUtils.isNotEmpty(dbResp) && dbResp.get(0).getStatusCode() == 1) {

				logger.info("Unable to login. Invalid user id.");
				return new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.LOG_WUSR),
						utility.responseDate(LocalDateTime.now()), null, dbResp);

			}
			if (CollectionUtils.isNotEmpty(dbResp) && dbResp.get(0).getStatusCode() == -1) {

				logger.info("Disable true.");
				return new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.LOG_DSL),
						utility.responseDate(LocalDateTime.now()), null, dbResp);

			}
			if (CollectionUtils.isNotEmpty(dbResp) && dbResp.get(0).getStatusCode() == -2) {

				logger.info("Not registered.");
				return new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.LOG_NTR),
						utility.responseDate(LocalDateTime.now()), null, dbResp);

			}
			if (CollectionUtils.isNotEmpty(dbResp) && dbResp.get(0).getStatusCode() == 2) {

				logger.info("Unable to login. Invalid password.");
				return new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.LOG_WPSW),
						utility.responseDate(LocalDateTime.now()), null, dbResp);

			}

			else {
				logger.info("Unable to register due to id does not exists.");

				return new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.LOG_UNG),
						utility.responseDate(LocalDateTime.now()), null, dbResp);

			}

		} catch (SQLException e) {
			logger.error("Request for checkLogin: {}\n", utility.printJson(logInReq));
			logger.error("Error while interacting with database for LoginCheck API: {} {} ", e.getMessage(), e);
			throw new FormApprovalException(Constant.DATABASE_ERROR_MSG, Constant.DATABASE_ERROR_CODE);
		}

	}

	@Override
	public LogInResponseDTO registerUser(RegsiterUserReq regsiterUserReq) {// NOSONAR
		try {
			logger.debug("Request for checkParentLogin API: \n{} ",
					utility.printJson(regsiterUserReq) != null ? utility.printJson(regsiterUserReq)
							: regsiterUserReq.toString());

			LogInResponseDTO resp = null;

			if (StringUtils.contains(regsiterUserReq.getIndicator(), "R")) {
				String otp = regsiterUserReq.getOtp();
				if (StringUtils.isEmpty(otp)) {
					otp = String.valueOf(new DecimalFormat("000000").format(new Random().nextInt(999999)));// NOSONAR
				}

				int resultCode = loginRepo.registerUser(regsiterUserReq, otp);

				if (resultCode == -30) {
					logger.info("Invalid OTP");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get("WOTP"),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
					return resp;
				} else if (resultCode == -40) {
					logger.info("Invalid First name");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get("INFN"),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
					return resp;
				} else if (resultCode == -50) {
					logger.info("Already registration link sent to your email");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get("ALRG"),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
					resp.setReRegistered(true);
					return resp;
				} else if (resultCode == -60) {
					logger.info("Already registired ");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get("UALR"),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
					resp.setReRegistered(true);
					return resp;
				} else if (resultCode == -70) {
					logger.info("User Already registired ");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get("UAU"),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
					return resp;
				} else if (resultCode == -1) {
					logger.info("Invalid OTP");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get("INVE"),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
					return resp;
				}

				EmailResponse result = sendEmailForRegistration(
						AES.decryptToString(regsiterUserReq.getUserId(), Constant.SALT_AES), regsiterUserReq.getEmail(),
						otp, regsiterUserReq.getIndicator(), StringUtils.isBlank(""), regsiterUserReq.getUserId(), "");

				if (resultCode > 0 && StringUtils.equalsIgnoreCase(result.getOtpSendOn(), "1")) {

					logger.info("Employee registration successful.");
					String message = StringUtils.replaceIgnoreCase(Constant.getMessageMap().get("SUS"),
							"<RegisteredEmail>", regsiterUserReq.getEmail());

					resp = new LogInResponseDTO(true, message, utility.responseDate(LocalDateTime.now()),
							Collections.emptyMap(), null, true);
					logger.info(message);
				} else {
					logger.info("Error while sending registration mail.");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get(""),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
				}

			} else if (StringUtils.contains(regsiterUserReq.getIndicator(), "O")) {
				String otp = regsiterUserReq.getOtp();

				int resultCode = loginRepo.registerUser(regsiterUserReq, otp);

				if (resultCode > 0) {

					logger.info("Employee registration successful.");

					String message = StringUtils.replaceIgnoreCase(Constant.getMessageMap().get("SUOS"),
							"<RegisteredEmail>", regsiterUserReq.getEmail());

					resp = new LogInResponseDTO(true, message, utility.responseDate(LocalDateTime.now()),
							Collections.emptyMap(), null, true);
					logger.info(message);
				} else if (resultCode == -30) {
					logger.info("Invalid OTP");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get("WOTP"),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
				} else if (resultCode == -1) {
					logger.info("Invalid OTP");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get("INVE"),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
				} else if (resultCode == -40) {
					logger.info("Invalid First name");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get("INFN"),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
				} else if (resultCode == -50) {
					logger.info("Invalid First name");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get("ALRG"),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
				} else {
					logger.info("Error while sending registration mail.");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get(""),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
				}

			}

			return resp;

		} catch (SQLException e) {
			logger.error("Request for EmployeeRegistration: {}\n", utility.printJson(regsiterUserReq));
			logger.error("Error while calling submit Registration: {} {} ", e.getMessage(), e);
			throw new FormApprovalException(Constant.DATABASE_ERROR_MSG, Constant.DATABASE_ERROR_CODE);
		}

	}

	public EmailResponse sendEmailForRegistration(String employeeId, String email, String otp, String indicator,
			boolean isVerifiedOn, String encryptedEmployeeId, String userFName) {

		EmailResponse resp = new EmailResponse();

		try {
			// Required Config Keys
			String mailConfigkeys = Constant.CONFIG_MAIL;

			Map<String, String> APP_CONFIG_MAP = new LinkedHashMap<>();// NOSONAR

			APP_CONFIG_MAP = utility.getConfigList(mailConfigkeys);

			String appUrl = "";
			String appName = "";
			int appId = 0;// NOSONAR
			JavaMailSender config = null;

			// Get Application Name
			List<JCBOEApplicationDTO> applications = loginRepo.getApplicationByAbbr(APP_CONFIG_MAP.get("APPLN_ABRV"));
			if (applications != null && !applications.isEmpty()) {
				appName = applications.get(0).getApplicationName();
				appUrl = applications.get(0).getApplicationUrl();
				appId = applications.get(0).getApplicationId();// NOSONAR
			}

			boolean auth = false;
			if (APP_CONFIG_MAP.get(Constant.AUTHENTICATION_REQUIRED).equalsIgnoreCase("N")) {
				auth = false;
			} else {
				auth = true;
			}
			try {
				logger.info("Configuring mail properties for sending email.");
				config = emailSender.configureMailProperties(APP_CONFIG_MAP.get(Constant.EMAIL_HOST),
						Integer.parseInt(APP_CONFIG_MAP.get(Constant.EMAIL_PORT)),
						APP_CONFIG_MAP.get(Constant.SENDER_MAIL), APP_CONFIG_MAP.get(Constant.SENDER_MAIL_PAS), auth);
			} catch (Exception e) {// NOSONAR
				logger.error("Error while configuring mail properties: ", e);
				resp.setOtpSendOn("-1");
				return resp;
			}

			if (StringUtils.equalsIgnoreCase(indicator, "R")) {

				String templatePath = isVerifiedOn
						? APP_CONFIG_MAP.get(Constant.MAIL_TEMPLATE_PATH) + File.separator
								+ APP_CONFIG_MAP.get("USER_EMAIL_TMPL")
						: APP_CONFIG_MAP.get(Constant.MAIL_TEMPLATE_PATH) + File.separator
								+ APP_CONFIG_MAP.get("USER_EMAIL_RGSTRD_TMPL");

				String mailSubject = APP_CONFIG_MAP.get("REG_EMAIL_SUB");

				mailSubject = utility.replaceSubjectRegistration(mailSubject, employeeId);

				String urlSuffix = APP_CONFIG_MAP.get(Constant.UREG_URL_SUFFIX);// NOSONAR

				// Generate Verification Link
				String link = APP_CONFIG_MAP.get("REG_USER_LINK");
				link = StringUtils.replaceEach(link, new String[] { "<URL>", "<EMPLOYEE_ID>" },
						new String[] { StringUtils.defaultString(appUrl),
								StringUtils.defaultString(utility.encodeURIComponent(encryptedEmployeeId)) });// NOSONAR

				String[] toMail = new String[] { email };

				Map<String, String> replacers = new HashMap<>();
				replacers.put("{EMPLOYEE_ID}", employeeId);
				replacers.put("{ONE_TIME_CODE}", otp);
				replacers.put("{APPLICATION_NAME}", appName);
				replacers.put("{APPLICATION_HYPER_LINK}", isVerifiedOn ? link : "");

				File templateFile = new File(templatePath);
				emailSender.sendMailOnly(config, toMail, new String[0], new String[0], mailSubject, replacers,
						templateFile.getAbsolutePath().replace("%20", " "));

				logger.info("Verification mail sent successfully to: {}", email);

				resp.setOtpSendOn("1");
				resp.setEmailId(email);

			} else if (StringUtils.equalsIgnoreCase(indicator, "F")) {

				String templatePath = APP_CONFIG_MAP.get(Constant.MAIL_TEMPLATE_PATH) + File.separator
						+ APP_CONFIG_MAP.get("FRGT_PW_USER_EMAIL_TMPL");

				String mailSubject = APP_CONFIG_MAP.get("FRGT_PW_USER_EMAIL_SUB");

				mailSubject = utility.replaceSubjectUser(mailSubject, employeeId, userFName, email);

				String urlSuffix = APP_CONFIG_MAP.get(Constant.UREG_URL_SUFFIX);// NOSONAR

				// Generate Verification Link
				String link = APP_CONFIG_MAP.get("FRGT_PW_USER_LINK");
				link = StringUtils.replaceEach(link, new String[] { "<URL>", "<empID>" },
						new String[] { StringUtils.defaultString(appUrl),
								StringUtils.defaultString(utility.encodeURIComponent(encryptedEmployeeId)) });// NOSONAR
				String[] toMail = new String[] { email };

				Map<String, String> replacers = new HashMap<>();
				replacers.put("{EMP_ID}", employeeId);
				replacers.put("{EMPLOYEE_ID}", employeeId);
				replacers.put("{FIRST_NAME}", userFName);
				replacers.put("{EMAIL_ID}", email);
				replacers.put("{APPLICATION_NAME}", appName);
				replacers.put("{APPLICATION_FORGOT_HYPER_LINK}", link);

				File templateFile = new File(templatePath);
				emailSender.sendMailOnly(config, toMail, new String[0], new String[0], mailSubject, replacers,
						templateFile.getAbsolutePath().replace("%20", " "));

				logger.info("Password reset mail sent successfully to: {}", email);

				resp.setOtpSendOn("0");
				resp.setEmailId(email);
			} else {
				logger.info("Invalid indicator value provided: {}", indicator);
				resp.setOtpSendOn("-1");
			}

		} catch (Exception e) {
			logger.error("Error while sending verification mail: {}", e);// NOSONAR
			resp.setOtpSendOn("-1");
		}

		return resp;
	}

	@Override
	public LogInResponseDTO forgetPasswordUser(ForgetPswReq forgetPswReq) {// NOSONAR
		try {
			logger.debug("Request for forgetPasswordUser API: \n{} ",
					utility.printJson(forgetPswReq) != null ? utility.printJson(forgetPswReq)
							: forgetPswReq.toString());
			LogInResponseDTO resp = null;
			if (StringUtils.contains(forgetPswReq.getIndicator(), "F")) {

				List<VerifyUserEmailResp> resultList = loginRepo.verifyUserEmail(forgetPswReq);

				boolean checkValidMail = false;

				if (resultList != null && !resultList.isEmpty()) {
					checkValidMail = resultList.get(0).isStatus();
					if (!checkValidMail) {
						resp = new LogInResponseDTO(false, Constant.getMessageMap().get("Constant.PAPW_FAL4"),
								utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
								false);
						return resp;
					}
				}

				EmailResponse result = checkValidMail
						? sendEmailForRegistration(String.valueOf(resultList.get(0).getEmployeeID()),
								resultList.get(0).getEmailID(), "", forgetPswReq.getIndicator(), true,
								AES.encrypt(String.valueOf(resultList.get(0).getEmployeeID()), Constant.SALT_AES),
								resultList.get(0).getFirstName())
						: new EmailResponse();

				if (!StringUtils.equalsIgnoreCase(result.getOtpSendOn(), "-1")) {

					logger.info("Password reset mail sent successful.");

					resp = new LogInResponseDTO(true,
							StringUtils.replace(Constant.getMessageMap().get("SUCS"), "{EMAIL}",
									resultList.get(0).getEmailID()), // NOSONAR
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(), true);
				} else {
					logger.info("Error while sending password reset mail.");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get("UNSF"),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
				}

			} else if (StringUtils.contains(forgetPswReq.getIndicator(), "U")) {

				List<UserInfoUpdatePasswordResp> importUserResp = loginRepo.getUpdatePasswordUserData(forgetPswReq);

				if (CollectionUtils.isNotEmpty(importUserResp) && importUserResp.get(0).getTagId() > 0) {

					logger.info("Password is changed successfully.");

					resp = new LogInResponseDTO(true, Constant.getMessageMap().get("FPRS"),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), importUserResp, true);
				} else {

					logger.info("Error while changing password.");

					resp = new LogInResponseDTO(false, Constant.getMessageMap().get("UNSF"),
							utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(),
							false);
				}

			} else {
				logger.info("Invalid Email ID.");
				resp = new LogInResponseDTO(true, Constant.getMessageMap().get("UNSF"),
						utility.responseDate(LocalDateTime.now()), Collections.emptyMap(), new ArrayList<>(), false);
			}

			return resp;

		} catch (Exception e) {// NOSONAR
			logger.error("Request for forgetPasswordUser: {}\n", utility.printJson(forgetPswReq));
			logger.error("Error while calling forget Password User: {} {} ", e.getMessage(), e);
			throw new FormApprovalException(Constant.DATABASE_ERROR_MSG, Constant.DATABASE_ERROR_CODE);
		}

	}
}
