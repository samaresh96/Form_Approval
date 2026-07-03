/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.service;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.output.FileWriterWithEncoding;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.supercsv.cellprocessor.Optional;
import org.supercsv.cellprocessor.ift.CellProcessor;
import org.supercsv.io.CsvBeanWriter;
import org.supercsv.io.ICsvBeanWriter;
import org.supercsv.prefs.CsvPreference;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.ActionFormReportReq;
import com.form.approval.routing.model.request.AllAttchFileReq;
import com.form.approval.routing.model.request.BudgetTransferReportReq;
import com.form.approval.routing.model.request.ExtraCompReportReq;
import com.form.approval.routing.model.request.PersonnelReportReq;
import com.form.approval.routing.model.request.ReportInfoReq;
import com.form.approval.routing.repo.ActionFormRepo;
import com.form.approval.routing.repo.BudgetTransferFormRepo;
import com.form.approval.routing.repo.FileUploadRepo;
import com.form.approval.routing.repo.ReportRepo;
import com.form.approval.routing.repo.RouteInfoRepo;
import com.form.approval.routing.repo.TransportFormRepo;
import com.form.approval.routing.repo.UserFormRepo;
import com.form.approval.routing.response.ActionFormReportResp;
import com.form.approval.routing.response.AttachFileResp;
import com.form.approval.routing.response.BTCsvReportQuote;
import com.form.approval.routing.response.BudgetTransferRespReportResp;
import com.form.approval.routing.response.CsvForDetailsReportCsv;
import com.form.approval.routing.response.ExtraCompReportResp;
import com.form.approval.routing.response.ExtracompReportDownloadQuote;
import com.form.approval.routing.response.ExtracompReportFormNo;
import com.form.approval.routing.response.ExtracompSummaryReport;
import com.form.approval.routing.response.FormSubFolderResp;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.PersonnelReportResp;
import com.form.approval.routing.response.ReportInfoResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;
import com.form.approval.routing.utilities.Zip4jUtility;

@Service
public class ReportServiceImpl implements IReportServiceImpl {
	private final Logger logger = LogManager.getLogger(ReportServiceImpl.class);

	private Utility utility;
	private ReportRepo reportRepo;
	private RouteInfoRepo routeInfoRepo;
	private Zip4jUtility zip4jUtility;
	private UserFormRepo userFormRepo;
	private FileUploadRepo fileUploadRepo;
	private TransportFormRepo transportFormRepo;
	private BudgetTransferFormRepo budgetTransferFormRepo;
	private ActionFormRepo actionFormRepo;

	@Autowired
	ReportServiceImpl(Utility utility, ReportRepo reportRepo, RouteInfoRepo routeInfoRepo, Zip4jUtility zip4jUtility,
			UserFormRepo userFormRepo, FileUploadRepo fileUploadRepo, TransportFormRepo transportFormRepo,
			BudgetTransferFormRepo budgetTransferFormRepo, ActionFormRepo actionFormRepo) {
		this.utility = utility;
		this.reportRepo = reportRepo;
		this.routeInfoRepo = routeInfoRepo;
		this.zip4jUtility = zip4jUtility;
		this.userFormRepo = userFormRepo;
		this.fileUploadRepo = fileUploadRepo;
		this.transportFormRepo = transportFormRepo;
		this.budgetTransferFormRepo = budgetTransferFormRepo;
		this.actionFormRepo = actionFormRepo;
	}

	@Override
	public ReportInfoResp getReportInfo(ReportInfoReq reportInfoReq) {

		logger.debug("Request for getReportInfo: \n{}",
				utility.printJson(reportInfoReq) != null ? utility.printJson(reportInfoReq) : reportInfoReq);
		try {

			Map<String, String> configList = Collections.emptyMap();
			if (StringUtils.isNotBlank(reportInfoReq.getConfigKeys())) {
				configList = utility.getConfigList(reportInfoReq.getConfigKeys());
			}

			List<LookupDetails> lookupList = routeInfoRepo.getLookupValues(reportInfoReq.getLookupType());

			List<UserFormInfoResp> formList = new ArrayList<>();
			if (!StringUtils.isEmpty(reportInfoReq.getFormInfoType())) {
				formList = userFormRepo.getFormInfoList(reportInfoReq.getFormInfoType());
			}

			if (!lookupList.isEmpty() || !configList.isEmpty()) {
				logger.info("Report info fetched successfully. FormInfoType: {}, FormCount: {}",
						reportInfoReq.getFormInfoType(), formList != null ? formList.size() : 0);
				return new ReportInfoResp(true, Constant.getMessageMap().get(Constant.GRI_RFS),
						utility.responseDate(LocalDateTime.now()), configList, lookupList, formList);
			} else {
				logger.info("No report info data found. FormInfoType: {}, FormCount: {}",
						reportInfoReq.getFormInfoType(), formList != null ? formList.size() : 0);
				return new ReportInfoResp(true, Constant.getMessageMap().get(Constant.GRI_RNS),
						utility.responseDate(LocalDateTime.now()), configList, lookupList, formList);
			}

		} catch (SQLException e) {
			logger.error("Exception occured while calling getReportInfo  : {} {}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	@Override
	public Resource downloadPersonnelReport(PersonnelReportReq personnelReportReq) {

		logger.debug("Request for downloadPersonnelReport: \n{}",
				utility.printJson(personnelReportReq) != null ? utility.printJson(personnelReportReq)
						: personnelReportReq);
		try {
			String afIns = "";

			List<PersonnelReportResp> personnelReportList = reportRepo.getPersonnelReport(personnelReportReq);

			Map<String, List<PersonnelReportResp>> groupedByActionItem = personnelReportList.stream()
					.collect(Collectors.groupingBy(PersonnelReportResp::getActionItem));

			int count = 1;

			Map<String, String> configList = utility
					.getConfigList("FILETMPL,TEMPL_PATH,AFPERSRPT_INS_TEMPT,PSNL_INST_RPT_NAME,PSNL_NINST_RPT_NAME");

			if (StringUtils.equalsIgnoreCase(personnelReportReq.getReportType(), "INST")) {
				afIns = configList.get("FILETMPL") + File.separator + configList.get("PSNL_INST_RPT_NAME");
			} else {
				afIns = configList.get("FILETMPL") + File.separator + configList.get("PSNL_NINST_RPT_NAME");
			}

			String templatePath = "";
			String pdfFileLoc = "";

			templatePath = configList.get("TEMPL_PATH") + File.separator + File.separator
					+ configList.get("AFPERSRPT_INS_TEMPT");
			pdfFileLoc = afIns;

			String fileOriginalContentString = FileUtils.readFileToString(new File(templatePath),
					StandardCharsets.UTF_8);

			String templatePathModified = configList.get("FILETMPL") + File.separator + File.separator
					+ "ModFied_Template.html";

			StringBuilder mainReplceBuilder = new StringBuilder();

			Map<String, String> replacers = new HashMap<>();

			Map<String, String> parentReplacers = new HashMap<>();

			if (!groupedByActionItem.entrySet().isEmpty()) {
				for (Entry<String, List<PersonnelReportResp>> entrySet : groupedByActionItem.entrySet()) {

					String actionItem = StringUtils.substringBetween(fileOriginalContentString, "{START_BODY}",
							"{END_BODY}");

					parentReplacers = utility.templateReplacersAction(parentReplacers, entrySet.getKey(), count);

					String parentString = utility.replaceString(parentReplacers, actionItem);

					List<PersonnelReportResp> personnelRepList = entrySet.getValue();
					StringBuilder childData = new StringBuilder();
					for (PersonnelReportResp personalObj : personnelRepList) {
						String childItem = StringUtils.substringBetween(parentString, "{ROW_START}", "{ROW_END}");
						replacers = utility.templateReplacers(replacers, personalObj);
						String content = utility.replaceString(replacers, childItem);
						childData.append(content);
					}
					String afterReplace = StringUtils.replace(parentString,
							StringUtils.substringBetween(parentString, "{ROW_START}", "{ROW_END}"),
							childData.toString());
					mainReplceBuilder.append(afterReplace);

					count = count + 1;

				}
			} else {
				String bodySection = StringUtils.substringBetween(fileOriginalContentString, "{START_BODY}",
						"{END_BODY}");

				if (bodySection != null) {
					fileOriginalContentString = StringUtils.replace(fileOriginalContentString,
							"{START_BODY}" + bodySection + "{END_BODY}", "");
				}
			}

			fileOriginalContentString = replaceCommon(fileOriginalContentString, mainReplceBuilder, personnelReportReq);

			FileUtils.writeStringToFile(new File(templatePathModified), fileOriginalContentString,
					StandardCharsets.UTF_8);

			utility.generatePDF(templatePathModified, pdfFileLoc);

			FileUtils.deleteQuietly(new File(templatePathModified));

			logger.info("Personnel report generated successfully. ReportType: {}, OutputFile: {}",
					personnelReportReq.getReportType(), pdfFileLoc);
			return new UrlResource(new File(pdfFileLoc).toURI());

		} catch (SQLException | IOException e) {
			logger.error("Exception occured while calling downloadPersonnelReport data: {}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	public String replaceCommon(String fileOriginalContentString, StringBuilder mainReplceBuilder,
			PersonnelReportReq personnelReportReq) {
		logger.debug("Request for replaceCommon: \n{}",
				utility.printJson(personnelReportReq) != null ? utility.printJson(personnelReportReq)
						: personnelReportReq);
		fileOriginalContentString = StringUtils.replace(fileOriginalContentString,
				StringUtils.substringBetween(fileOriginalContentString, "{START_BODY}", "{END_BODY}"),
				mainReplceBuilder.toString());
		String header = "";
		String headerTag = "";
		if (StringUtils.equalsAnyIgnoreCase(personnelReportReq.getReportType(), "INST")) {
			header = StringUtils.substringBetween(fileOriginalContentString, "{INS_START}", "{INS_END}");
		} else {
			header = StringUtils.substringBetween(fileOriginalContentString, "{NON_INS_START}", "{NON_INS_END}");
		}
		headerTag = StringUtils.substringBetween(fileOriginalContentString, "{STR_HEADER}", "{END_HEADER}");

		fileOriginalContentString = StringUtils.replace(fileOriginalContentString, headerTag, header);

		fileOriginalContentString = StringUtils.replace(fileOriginalContentString, "{STR_HEADER}", "");
		fileOriginalContentString = StringUtils.replace(fileOriginalContentString, "{END_HEADER}", "");

		fileOriginalContentString = StringUtils.replace(fileOriginalContentString, "{START_BODY}", "");
		fileOriginalContentString = StringUtils.replace(fileOriginalContentString, "{END_BODY}", "");
		fileOriginalContentString = StringUtils.replace(fileOriginalContentString, "{ROW_START}", "");
		fileOriginalContentString = StringUtils.replace(fileOriginalContentString, "{ROW_END}", "");
		return fileOriginalContentString;
	}

	@Override
	public Resource downloadActionFormReport(ActionFormReportReq actionFormReportReq) throws MalformedURLException {

		logger.debug("Request for downloadActionFormReport: \n{}",
				utility.printJson(actionFormReportReq) != null ? utility.printJson(actionFormReportReq)
						: actionFormReportReq);
		Resource r = null;
		String csvFilePath = "";
		String fileName = "";
		Map<String, String> configList = utility.getConfigList("FILETMPL,AF_RPT_NAME");

		String tempDir = configList.get("FILETMPL");

		fileName = configList.get("AF_RPT_NAME").replace("<FORM_TYPE>", actionFormReportReq.getDescription());

		try {

			List<ActionFormReportResp> aFReportList = reportRepo.getActionFormReport(actionFormReportReq);

			csvFilePath = tempDir + File.separator + fileName;

			writeToCsvAF(csvFilePath, aFReportList);

			File csvFile = new File(csvFilePath);

			r = new UrlResource(csvFile.toURI());

		} catch (SQLException e) {
			logger.error("Exception occured while fetching downloadActionFormReport data:{}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
		logger.info("Action form report generated successfully. FormType: {}, FormId: {}, FilePath: {}",
				actionFormReportReq.getFormType(), actionFormReportReq.getFormId(), csvFilePath);
		return r;

	}

	public void writeToCsvAF(String csvFilePath, List<ActionFormReportResp> items) {
		logger.debug("Request for writeToCsvAF: \n{}",
				utility.printJson(items) != null ? utility.printJson(items) : items);
		File file = new File(csvFilePath);

		File csvParent = new File(new File(csvFilePath).getParent());

		if (!csvParent.exists()) {
			csvParent.mkdirs();
			logger.debug(csvParent.setExecutable(true));
			logger.debug(csvParent.setReadable(true));
			logger.debug(csvParent.setWritable(true));

		}

		try (FileWriterWithEncoding fileWriter = new FileWriterWithEncoding(file, Constant.WINDOWS_1250_CHAR_SET,
				false);
				ICsvBeanWriter csvWriter = new CsvBeanWriter(fileWriter, new CsvPreference.Builder('"', ',', "\r\n")
						.useQuoteMode(new ExtracompReportDownloadQuote()).build());) {

			String[] header = getHeaderAF();

			String[] columnHeader = getColumnHeaderAF();

			fileWriter.write(getTheSpaceHeader("                        ", columnHeader));
			fileWriter.write("\r\n");

			CellProcessor[] processors = new CellProcessor[] { new Optional(), // afType
					new Optional(), // afNo
					new Optional(), // routingNo
					new Optional(), // submitUser
					new Optional(), // submitDateTime
					new Optional(), // Final Date & Time (blank column)
					new Optional(), // afDesc
					new Optional(), // afStatus
					new Optional(), // afAttch
			};

			for (ActionFormReportResp item : items) {
				ActionFormReportResp resp = new ActionFormReportResp();

				resp.setAfType((item.getAfType()));
				resp.setAfNo((item.getAfNo()));
				resp.setRoutingNo((item.getRoutingNo()));
				resp.setSubmitUser((item.getSubmitUser()));
				resp.setSubmitDateTime((item.getSubmitDateTime()));
				resp.setFinalizedDateTime((item.getFinalizedDateTime()));
				resp.setAfDesc((item.getAfDesc()));
				resp.setAfStatus((item.getAfStatus()));
				resp.setAfAttch((item.getAfAttch()));

				csvWriter.write(resp, header, processors);
			}
		} catch (IOException e) {
			logger.error("Error while creating csv:{} {}", e.getMessage(), e);
		}
	}

	private static String[] getColumnHeaderAF() {

		return new String[] { "AF Type", "AF No#", "Routing No", "Submit User", "Submit Date & Time",
				"Final Date & Time", "AF Desc", "AF Status", "AF Attch" };
	}

	private static String[] getHeaderAF() {

		return new String[] { "afType", "afNo", "routingNo", "submitUser", "submitDateTime", "finalizedDateTime",
				"afDesc", "afStatus", "afAttch" };

	}

	@Override
	public Resource downloadBudgetTransferReport(BudgetTransferReportReq budgetTransferReportReq)
			throws MalformedURLException {

		logger.debug("Request for downloadBudgetTransferReport: \n{}",
				utility.printJson(budgetTransferReportReq) != null ? utility.printJson(budgetTransferReportReq)
						: budgetTransferReportReq);
		Resource r = null;
		String csvFilePath = "";
		String fileName = "";
		Map<String, String> configList = utility.getConfigList("FILETMPL,OF_RPT_NAME");

		String tempDir = configList.get("FILETMPL");
		fileName = configList.get("OF_RPT_NAME");

		try {

			List<BudgetTransferRespReportResp> bTReportList = reportRepo
					.getBudgetTransferReport(budgetTransferReportReq);

			csvFilePath = tempDir + File.separator + fileName;

			writeToCsvBT(csvFilePath, bTReportList);

			File csvFile = new File(csvFilePath);

			r = new UrlResource(csvFile.toURI());
		} catch (SQLException e) {
			logger.error("Exception occurred while generating budget transfer report. Error: {}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

		logger.info("Budget transfer report generated successfully. FormId: {}, FilePath: {}",
				budgetTransferReportReq.getFormId(), csvFilePath);
		return r;

	}

	public void writeToCsvBT(String csvFilePath, List<BudgetTransferRespReportResp> items) {
		logger.debug("Request for writeToCsvBT: \n{}",
				utility.printJson(items) != null ? utility.printJson(items) : items);
		File file = new File(csvFilePath);

		File csvParent = new File(new File(csvFilePath).getParent());

		if (!csvParent.exists()) {
			csvParent.mkdirs();
			logger.debug(csvParent.setExecutable(true));
			logger.debug(csvParent.setReadable(true));
			logger.debug(csvParent.setWritable(true));

		}

		try (FileWriterWithEncoding fileWriter = new FileWriterWithEncoding(file, Constant.WINDOWS_1250_CHAR_SET,
				false);
				ICsvBeanWriter csvWriter = new CsvBeanWriter(fileWriter,
						(new CsvPreference.Builder('"', ',', "\r\n").useQuoteMode(new BTCsvReportQuote())).build());) {

			String[] header = getHeaderBT();

			String[] columnHeader = getColumnHeaderBT();

			fileWriter.write(getTheSpaceHeader("                        ", columnHeader));

			fileWriter.write("\r\n");

			CellProcessor[] processors = new CellProcessor[] { new Optional(), new Optional(), new Optional(),
					new Optional(), new Optional(), new Optional(), new Optional(), new Optional(), };

			for (BudgetTransferRespReportResp item : items) {
				BudgetTransferRespReportResp resp = new BudgetTransferRespReportResp();

				resp.setFormtype((item.getFormtype()));
				resp.setId((item.getId()));
				resp.setTitle((item.getTitle()));
				resp.setJustification((item.getJustification()));
				resp.setAccountnumber(utility.formatAccountNumber(item.getAccountnumber()));
				resp.setAccountdescription((item.getAccountdescription()));
				resp.setFromamount((item.getFromamount()));
				resp.setToamount((item.getToamount()));

				csvWriter.write(resp, header, processors);
			}
		} catch (IOException e) {
			logger.error("Error while creating csv:{} {}", e.getMessage(), e);
		}
	}

	String getTheSpaceHeader(String space, String[] columnHeader) {
		return space + String.join(",", Arrays.stream(columnHeader).map(h -> {
			if (StringUtils.contains(h, " ")) {
				return "\"" + h + "\"";
			} else {
				return h;
			}
		}

		).toArray(String[]::new));

	}

	private static String[] getColumnHeaderBT() {

		return new String[] { "FormType", "ID#", "Title", "Justification", "Account Number", "Account Description",
				"From Amount", "To Amount" };
	}

	private static String[] getHeaderBT() {

		return new String[] { "formtype", "id", "title", "justification", "accountnumber", "accountdescription",
				"fromamount", "toamount" };

	}

	@Override
	public Resource downloadExtraCompReport(ExtraCompReportReq extraCompReportReq) throws MalformedURLException {

		logger.debug("Request for downloadExtraCompReport API: \n{}",
				utility.printJson(extraCompReportReq) != null ? utility.printJson(extraCompReportReq)
						: extraCompReportReq);
		Resource r = null;
		String csvFilePath = "";
		String fileName = "";
		Map<String, String> configList = utility
				.getConfigList("FILETMPL,EXC_SUM_RPT_NAME,EXC_RPT_SUB_FOLDER,EXCOMP_SUM_NM,ECMP_DTL_RPT_NAME");

		String tempDir = configList.get("FILETMPL");
		fileName = configList.get("ECMP_DTL_RPT_NAME").replace("<END_DATE>",
				!StringUtils.isAllBlank(extraCompReportReq.getEndDate())
						? utility.convertDateFormat(extraCompReportReq.getEndDate())
						: extraCompReportReq.getEndDate());

		try {

			if (StringUtils.equalsIgnoreCase(extraCompReportReq.getReportType(), "SHHRT")) {
				File csvFile = processCsvSummeryReport(extraCompReportReq, tempDir, configList);
				return csvFile != null ? new UrlResource(csvFile.toURI()) : null;
			} else {

				List<ExtraCompReportResp> eCReportList = reportRepo.getExtraCompReport(extraCompReportReq);

				csvFilePath = tempDir + File.separator + fileName;

				if (CollectionUtils.isNotEmpty(eCReportList)) {
					writeToCsvEC(csvFilePath, eCReportList);

					File csvFile = new File(csvFilePath);

					r = new UrlResource(csvFile.toURI());
					logger.info("Extra compensation detail report generated successfully. ReportType: {}, FilePath: {}",
							extraCompReportReq.getReportType(), csvFilePath);
				} else {
					r = null;
					logger.info("No data found for Extra Compensation Report. ReportType: {}",
							extraCompReportReq.getReportType());
				}

			}
		} catch (SQLException e) {
			logger.error("Exception occurred while generating extra compensation report. Error:{}{} ", e.getMessage(),
					e);
			throw new FormApprovalException("", "");
		}
		return r;

	}

	public File processCsvSummeryReport(ExtraCompReportReq extraCompReportReq, String tempDir,
			Map<String, String> configList) {
		logger.debug("Request for processCsvSummeryReport: \n{}",
				utility.printJson(extraCompReportReq) != null ? utility.printJson(extraCompReportReq)
						: extraCompReportReq);
		List<AttachFileResp> downloadableFiles = generationOfSummeryReport(extraCompReportReq, tempDir, configList);

		String zipfilePath = tempDir + File.separator;
		String zipFileName = configList.get("EXC_SUM_RPT_NAME");
		String zipSubfolderName = configList.get("EXC_RPT_SUB_FOLDER");
		try {
			if (CollectionUtils.isNotEmpty(downloadableFiles)) {
				return zip4jUtility.zipMultipleFiles(downloadableFiles, zipfilePath, zipFileName, zipSubfolderName,
						configList);
			}
		} catch (IOException e) {
			logger.error("Exception occured while peocessing csv data:{}{} ", e.getMessage(), e);
			return null;
		}
		return null;

	}

	public List<AttachFileResp> generationOfSummeryReport(ExtraCompReportReq extraCompReportReq, String tempDir,
			Map<String, String> configList) {
		logger.debug("Request for generationOfSummeryReport: \n{}",
				utility.printJson(extraCompReportReq) != null ? utility.printJson(extraCompReportReq)
						: extraCompReportReq);
		List<AttachFileResp> downloadableFiles = new ArrayList<>();
		try {
			List<ExtracompReportFormNo> forNoResp = reportRepo.getExtraCompFormNoSummaryReport(extraCompReportReq);

			if (CollectionUtils.isNotEmpty(forNoResp)) {
				StringBuilder forAllCsv = new StringBuilder("");

				String csvName = configList.get("EXCOMP_SUM_NM");

				String syntex = StringUtils.substringBetween(csvName, "ALL", "NOT");

				String syntexNot = StringUtils.substringBefore(syntex, "/");
				String syntexAll = StringUtils.substringAfter(syntex, "/");

				String allCsvName = allCsvFileName(csvName, syntexAll);

				for (ExtracompReportFormNo extracompReportFormNo : forNoResp) {
					extraCompReportReq.setFormNumber(extracompReportFormNo.getFormNo());

					String allActionFormCsv = Constant.getMessageMap().get(Constant.DEC_ECDF);

					allActionFormCsv = StringUtils.replaceIgnoreCase(allActionFormCsv, "{FORM_NO}",
							String.valueOf(extracompReportFormNo.getFormNo()));

					String singleName = StringUtils.replaceIgnoreCase(csvName, "{FORM_NO}",
							String.valueOf(extracompReportFormNo.getFormNo()));

					singleName = StringUtils.replaceIgnoreCase(singleName, "{ALL-/_NOT}", String.valueOf(syntexNot));
					singleName = StringUtils.replaceIgnoreCase(singleName, "{START_HR}", "");
					singleName = StringUtils.replaceIgnoreCase(singleName, "{END_HR}", "");

					List<ExtracompSummaryReport> summeryResp = reportRepo.getExtraCompSummaryReport(extraCompReportReq);
					if (!summeryResp.isEmpty()) {
						singleName = StringUtils.replaceIgnoreCase(singleName, "{LOC_ID}",
								String.valueOf(summeryResp.get(0).getLocationCode()));
						String csvFilePath = tempDir + File.separator + singleName;

						writeToCsvECSummery(csvFilePath, summeryResp);

						File csvFile = new File(csvFilePath);

						AttachFileResp resp = new AttachFileResp(singleName, csvFile);

						downloadableFiles.add(resp);

						List<String> lines = FileUtils.readLines(csvFile, StandardCharsets.UTF_8);

						while (!lines.isEmpty() && lines.get(lines.size() - 1).trim().isEmpty()) {
							lines.remove(lines.size() - 1);
						}
						String content = String.join(System.lineSeparator(), lines);
						forAllCsv.append(allActionFormCsv);
						forAllCsv.append("\n");
						forAllCsv.append(content);
						forAllCsv.append("\n");
						forAllCsv.append(utility.getTheComma(",", getColumnHeaderECSummery().length));
						forAllCsv.append("\n");
					}
				}

				String allCsvFilePath = tempDir + File.separator + allCsvName;

				File allcsvFile = new File(allCsvFilePath);

				FileUtils.writeStringToFile(allcsvFile, forAllCsv.toString(), StandardCharsets.UTF_8);

				AttachFileResp resp = new AttachFileResp(allCsvName, allcsvFile);

				downloadableFiles.add(resp);

			}
		} catch (SQLException | IOException e) {
			logger.error("Exception occured while fetching data:{}{} ", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

		return downloadableFiles;

	}

	public String allCsvFileName(String csvName, String syntexAll) {
		String allCsvName = "";
		allCsvName = StringUtils.replaceIgnoreCase(csvName, "{FORM_NO}", String.valueOf(""));
		allCsvName = StringUtils.replaceIgnoreCase(allCsvName, "{ALL-/_NOT}", String.valueOf(syntexAll));

		allCsvName = StringUtils.replaceIgnoreCase(allCsvName, "{LOC_ID}",
				String.valueOf(Constant.getMessageMap().get(Constant.DEC_ECDA)));
		allCsvName = StringUtils.replaceIgnoreCase(allCsvName,
				StringUtils.substringBetween(allCsvName, "{START_HR}", "{END_HR}"), "");
		allCsvName = StringUtils.replaceIgnoreCase(allCsvName, "{END_HR}", "");
		allCsvName = StringUtils.replaceIgnoreCase(allCsvName, "{START_HR}_", "");

		return allCsvName;

	}

	public void writeToCsvEC(String csvFilePath, List<ExtraCompReportResp> items) {
		logger.debug("Request for writeToCsvEC: \n{}",
				utility.printJson(items) != null ? utility.printJson(items) : items);
		File file = new File(csvFilePath);

		File csvParent = new File(new File(csvFilePath).getParent());

		if (!csvParent.exists()) {
			csvParent.mkdirs();
			logger.debug(csvParent.setExecutable(true));
			logger.debug(csvParent.setReadable(true));
			logger.debug(csvParent.setWritable(true));

		}

		try (FileWriterWithEncoding fileWriter = new FileWriterWithEncoding(file, Constant.WINDOWS_1250_CHAR_SET,
				false);
				ICsvBeanWriter csvWriter = new CsvBeanWriter(fileWriter, new CsvPreference.Builder('"', ',', "\r\n")
						.useQuoteMode(new ExtracompReportDownloadQuote()).build());) {

			String[] header = getHeaderEC();

			String[] columnHeader = getColumnHeaderEC();

			// Write CSV header
			fileWriter.write(getTheSpaceHeader("                        ", columnHeader));
			fileWriter.write("\r\n");

			CellProcessor[] processors = new CellProcessor[] { new Optional(), new Optional(), new Optional(),
					new Optional(), new Optional(), new Optional(), new Optional(), new Optional(), new Optional(),
					new Optional(), new Optional(), new Optional(), new Optional(), new Optional(), new Optional(),
					new Optional(), new Optional() };

			for (ExtraCompReportResp item : items) {
				ExtraCompReportResp resp = new ExtraCompReportResp();

				resp.setFormNo((item.getFormNo()));
				resp.setTypeOfCompensation((item.getTypeOfCompensation()));
				resp.setLastName((item.getLastName()));
				resp.setFirstName((item.getFirstName()));
				resp.setEmployeeId((item.getEmployeeId()));
				resp.setPosition((item.getPosition()));
				resp.setLocation((item.getLocation()));
				resp.setEffectiveDateStart((item.getEffectiveDateStart()));
				resp.setEffectiveDateEnd((item.getEffectiveDateEnd()));
				resp.setHours((item.getHours()));
				resp.setHourlyCompensation((item.getHourlyCompensation()));
				resp.setTotalCompensation((item.getTotalCompensation()));
				resp.setFundingsource(item.getFundingsource().isEmpty() ? ""
						: utility.formatAccountNumberWithDot(item.getFundingsource()));
				resp.setProgramName((item.getProgramName()));
				resp.setStatus((item.getStatus()));
				resp.setFinalizedDatetime((item.getFinalizedDatetime()));
				resp.setSubmittedby((item.getSubmittedby()));

				csvWriter.write(resp, header, processors);
			}
		} catch (IOException e) {
			logger.error("Error while creating csv:{} {}", e.getMessage(), e);
		}
	}

	private static String[] getColumnHeaderEC() {

		return new String[] { "Form no", "Type of Compensation#", "Last Name", "First Name", "Employee ID", "Position",
				"Location", "Effective Date Start", "Effective Date End", "Hours",
				"Hourly Compensation/ Stipend Amount", "Total Compensation", "Funding Source (Full Account Number)",
				"Program Name", "Status", "Finalized Date Time", "Submitted By" };
	}

	private static String[] getHeaderEC() {

		return new String[] { "formno", "typeofcompensation", "lastname", "firstname", "employeeid", "position",
				"location", "effectiveDateStart", "effectiveDateEnd", "hours", "hourlyCompensation",
				"totalCompensation", "fundingsource", "programname", "status", "finalizeddatetime", "submittedby" };

	}

	public void writeToCsvECSummery(String csvFilePath, List<ExtracompSummaryReport> items) {
		logger.debug("Request for writeToCsvECSummery: \n{}",
				utility.printJson(items) != null ? utility.printJson(items) : items);
		File file = new File(csvFilePath);

		File csvParent = new File(new File(csvFilePath).getParent());

		if (!csvParent.exists()) {
			csvParent.mkdirs();
			logger.debug(csvParent.setExecutable(true));
			logger.debug(csvParent.setReadable(true));
			logger.debug(csvParent.setWritable(true));

		}

		try (ICsvBeanWriter csvWriter = new CsvBeanWriter(
				new FileWriterWithEncoding(file, Constant.WINDOWS_1250_CHAR_SET, true),
				(new CsvPreference.Builder('"', ',', "\r\n")).useQuoteMode(new CsvForDetailsReportCsv()).build());) {

			String[] header = getHeaderECSummery();

			String[] columnHeader = getColumnHeaderECSummery();

			// Write CSV header
			csvWriter.writeHeader(columnHeader);

			CellProcessor[] processors = new CellProcessor[] { new Optional(), new Optional(), new Optional(),
					new Optional(), new Optional(), new Optional(), new Optional() };

			for (ExtracompSummaryReport item : items) {
				ExtracompSummaryReport resp = new ExtracompSummaryReport();
				resp.setEffectiveDate((item.getEffectiveDate()));
				resp.setFundingSource((item.getFundingSource().isEmpty() ? ""
						: utility.formatAccountNumberWithDot(item.getFundingSource())));
				resp.setLocation((item.getLocation()));
				resp.setName((item.getName()));
				resp.setPosition((item.getPosition()));
				resp.setSalary((item.getSalary()));
				resp.setSubmittedBy((item.getSubmittedBy()));
				csvWriter.write(resp, header, processors);
			}
		} catch (IOException e) {
			logger.error("Error while creating csv:{} {}", e.getMessage(), e);
		}
	}

	private static String[] getColumnHeaderECSummery() {

		return new String[] { "Name", "Position", "Location", "Effective Date", "Salary", "Funding Source",
				"Submitted By" };
	}

	private static String[] getHeaderECSummery() {

		return new String[] { "name", "position", "location", "effectiveDate", "salary", "fundingSource",
				"submittedBy" };

	}

	@Override
	public Resource getAllFileAttachment(AllAttchFileReq allAttchFileReq) throws SQLException {// NOSONAR
		logger.debug("Request for getAllFileAttachment:\n{}",
				utility.printJson(allAttchFileReq) != null ? utility.printJson(allAttchFileReq) : allAttchFileReq);
		boolean isCompressed = false;

		Map<String, String> configKeyValuesForF = utility.getConfigList("FPATH,"
				+ "S3LIBBKTNAME,S3ACCESSKEY,S3SECRETKEY,S3BUCKETREGION,S3BUCKETFOLDER," + "FILEUPLOAD,"
				+ "FILEEXTN,FILEMSZ,FILECOM,FILETMPL,ALL_ATCH_RPT_NAME,ALL_ATCH_SUB_FOLDER,ALL_ATCH_SUB_FOLDER_APVR");
		configKeyValuesForF.put("FILECOM", "false");
		if (StringUtils.equalsIgnoreCase(configKeyValuesForF.get("FILECOM"), "true")) {
			isCompressed = true;
		}

		List<AttachFileResp> allAttchfile = new ArrayList<>();

		allAttchfile = fetchAllFileResp(allAttchFileReq, allAttchfile);

		if (CollectionUtils.isEmpty(allAttchfile)) {
			logger.info("No record found in database:");
			return null;
		}

		String temporaryPath = configKeyValuesForF.get("FILETMPL");
		String zipFileName = "";
		String zipSubfolderName = "";
		if (StringUtils.isNotEmpty(allAttchFileReq.getZipFileName())) {
			zipFileName = allAttchFileReq.getZipFileName();
		} else {
			zipFileName = configKeyValuesForF.get("ALL_ATCH_RPT_NAME");
		}
		if (StringUtils.isNotEmpty(allAttchFileReq.getZipsubFolderName())) {
			zipSubfolderName = allAttchFileReq.getZipsubFolderName();
		} else {
			zipSubfolderName = configKeyValuesForF.get("ALL_ATCH_SUB_FOLDER");
		}

		List<AttachFileResp> downloadableFiles = new ArrayList<>();

		for (AttachFileResp file : allAttchfile) {

			try {

				String encryptionPass = utility.getDocEncPass(String.valueOf(file.getFormNo()),
						String.valueOf(file.getFormId()));

				String storageInd = file.getFileIndicator();
				String originalExt = file.getFileExtn();
				String fileGuid = file.getFileGuid();
				String originalName = file.getFileName();

				if (StringUtils.isNotEmpty(StringUtils.strip(storageInd))
						&& StringUtils.isNotEmpty(StringUtils.strip(originalExt))
						&& StringUtils.isNotEmpty(StringUtils.strip(fileGuid))
						&& StringUtils.isNotEmpty(StringUtils.strip(originalName))) {

					fileGuid = fileGuid.replace(".txt", "");

					List<FormSubFolderResp> subFolderResp = fileUploadRepo.getFormSubfolder(file.getFormId());
					FormSubFolderResp subObj = CollectionUtils.size(subFolderResp) > 0 ? subFolderResp.get(0)
							: new FormSubFolderResp();
					String formSubfolder = subObj.getSubFolder();

					if (StringUtils.equalsIgnoreCase(storageInd, "S")) {

						String s3SubFolder = configKeyValuesForF.get("S3BUCKETFOLDER");

						if (StringUtils.isNotEmpty(StringUtils.strip(formSubfolder))) {
							s3SubFolder += "/" + formSubfolder;
						}

						File decodedFile = utility.downloadFromS3AsStream(configKeyValuesForF.get("S3ACCESSKEY"),
								configKeyValuesForF.get("S3SECRETKEY"), configKeyValuesForF.get("S3LIBBKTNAME"),
								s3SubFolder, configKeyValuesForF.get("S3BUCKETREGION"), fileGuid, file.getFileName(),
								isCompressed, file.getFileGuid() + "." + file.getFileExtn(), file.getFileExtn(),
								encryptionPass, temporaryPath);

						if (decodedFile != null && decodedFile.exists()) {
							File renameFile = new File(temporaryPath + File.separator + file.getRenameFile());
							decodedFile.renameTo(renameFile); // NOSONAR
							file.setDownloadedFile(renameFile);
							downloadableFiles.add(file);
						} else {
							logger.info("File not decoded: {}", originalName);
						}

					} else {

						File fPath = new File(configKeyValuesForF.get("FPATH") + File.separator + formSubfolder
								+ File.separator + fileGuid + ".txt");

						if (isCompressed) {
							File compressedFilePath = new File(configKeyValuesForF.get("FPATH") + File.separator
									+ formSubfolder + File.separator + fileGuid + ".txt.gz");

							utility.decompressGZIP(compressedFilePath, fPath);
						}

						File decodedFile = utility.decodeAndSaveFile(fPath, temporaryPath,
								file.getFileGuid() + "." + file.getFileExtn());
						if (decodedFile != null) {

							File unzippedFile = utility.getUnzippedFile(decodedFile,
									file.getFileGuid() + "." + file.getFileExtn(), file.getFileName(),
									file.getFileExtn(), encryptionPass, temporaryPath);
							File renameFile = new File(temporaryPath + File.separator + file.getRenameFile());
							unzippedFile.renameTo(renameFile); // NOSONAR
							file.setDownloadedFile(renameFile);
							downloadableFiles.add(file);

							try {
								utility.permitFileAndFolder(decodedFile);
								FileUtils.forceDelete(decodedFile);
							} catch (Exception e) {// NOSONAR
								logger.info("File not deleted due to : {} ", e.getMessage());
							}
						} else {
							logger.info("File not decoded: {} ", originalName);
						}

					}

				}

			} catch (Exception e) {
				logger.error("Exception occured while downloading file: {}{}", file.getFileName(), e);
			}

		}

		Resource r = null;

		try {
			if (!downloadableFiles.isEmpty()) {

				String zipfilePath = temporaryPath + File.separator;
				File zipFilePath = zip4jUtility.zipMultipleFiles(downloadableFiles, zipfilePath, zipFileName,
						zipSubfolderName, configKeyValuesForF);
				r = new UrlResource(zipFilePath.toURI());

			}

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occured while downloading file: {}{}", downloadableFiles.get(0), e.getMessage());
			throw new FormApprovalException(e.getMessage(), "Internal server error", e);
		}
		return r;

	}

	public List<AttachFileResp> fetchAllFileResp(AllAttchFileReq allAttchFileReq, List<AttachFileResp> allAttchfile) {
		logger.debug("Request for fetchAllFileResp:\n{}",
				utility.printJson(allAttchfile) != null ? utility.printJson(allAttchfile) : allAttchfile);
		List<AttachFileResp> fileDetails = null;
		try {
			if (StringUtils.equalsAnyIgnoreCase(allAttchFileReq.getFormAbbvr(), "TRRF")
					|| allAttchFileReq.getFormNo() == 0) {
				fileDetails = transportFormRepo.getTransAttachReport(allAttchFileReq);
				allAttchfile.addAll(fileDetails);
			}
			if (StringUtils.equalsAnyIgnoreCase(allAttchFileReq.getFormAbbvr(), "CFRM")
					|| allAttchFileReq.getFormNo() == 0) {
				fileDetails = budgetTransferFormRepo.getBudetAttachReport(allAttchFileReq);
				allAttchfile.addAll(fileDetails);
			}
			if ((!StringUtils.equalsAnyIgnoreCase(allAttchFileReq.getFormAbbvr(), "TRRF")
					&& !StringUtils.equalsAnyIgnoreCase(allAttchFileReq.getFormAbbvr(), "CFRM"))
					|| allAttchFileReq.getFormNo() == 0) {

				fileDetails = actionFormRepo.getAttachReport(allAttchFileReq);
				allAttchfile.addAll(fileDetails);
			}

		} catch (DataAccessException | SQLException e) {
			logger.error("File fetching exception occuer: {}", e.getMessage());
		}
		return allAttchfile;

	}

}
