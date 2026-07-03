/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.utilities;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.compress.compressors.gzip.GzipCompressorInputStream;
import org.apache.commons.compress.compressors.gzip.GzipCompressorOutputStream;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriComponentsBuilder;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.repo.ConfigRepo;
import com.form.approval.routing.response.ActionForm;
import com.form.approval.routing.response.ExtracompDetail;
import com.form.approval.routing.response.FileDetails;
import com.form.approval.routing.response.FormApprovalConfig;
import com.form.approval.routing.response.GetActionFormApprovalStatusResp;
import com.form.approval.routing.response.PersonalFormResponse;
import com.form.approval.routing.response.PersonnelReportResp;
import com.form.approval.routing.response.S3UploadResponse;
import com.form.approval.routing.response.UserDetailsResp;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.itextpdf.html2pdf.ConverterProperties;
import com.itextpdf.html2pdf.HtmlConverter;
import com.itextpdf.html2pdf.resolver.font.DefaultFontProvider;
import com.itextpdf.layout.font.FontProvider;

/*
 * 
 * Date: 06-Dec-2022
 * Class: Utility.java
 * Purpose: Utility class use for all application common methods.
 *
 */
@Component
public class Utility {

	private final Logger logger = LogManager.getLogger(Utility.class);

	@Value("${awsUtility.commonUrl:}")
	private String commonUrl;

	@Value("${awsUtility.username:}")
	private String username;

	@Value("${awsUtility.password:}")
	private String password;

	public Utility() {
		// default constructor
	}

	private ConfigRepo configRepo;
	private RestTemplate restTemplate;
	private Zip4jUtility zip4jUtility;
	private static final Pattern ACCOUNT_PATTERN = Pattern
			.compile("^(\\d{0,2})(\\d{0,3})(\\d{0,3})(\\d{0,3})(\\d{0,3})(\\d{0,2})(\\d{0,4}).*");

	@Autowired
	public Utility(ConfigRepo configRepo, Zip4jUtility zip4jUtility, RestTemplate restTemplate) {
		this.configRepo = configRepo;
		this.zip4jUtility = zip4jUtility;
		this.restTemplate = restTemplate;
	}

	/*
	 * 
	 * Date: 06-Dec-2022 Method: stringToXmlFormat Purpose: stringToXmlFormat method
	 * use for convert a list to xml format.
	 *
	 */
	public String stringToXmlFormat(Object object) throws JsonProcessingException {

		XmlMapper xmlMapper = new XmlMapper();
		return xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(object);

	}

	/*
	 * 
	 * Date: 06-Dec-2022 Method: printJson Purpose: printJson method use for print
	 * into a json data.
	 *
	 */
	public String printJson(Object response) {
		ExclusionStrategy strategy = new ExclusionStrategy() {
			@Override
			public boolean shouldSkipField(FieldAttributes field) {
				return false;
			}

			@Override
			public boolean shouldSkipClass(Class<?> clazz) {
				return false;
			}
		};

		Gson gson = new GsonBuilder().addSerializationExclusionStrategy(strategy).setPrettyPrinting().create();

		return gson.toJson(response);

	}

	/*
	 * 
	 * Date: 06-Dec-2022 Method: responseDate Purpose: responseDate method formatted
	 * date.
	 *
	 */
	public String responseDate(LocalDateTime now) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
		return now.format(formatter);

	}

	/*
	 * 
	 * Date: 06-Dec-2022 Method: responseDate Purpose: responseDate method formatted
	 * date.
	 *
	 */
	// "MM-dd-yyyy hh:mm a"
	public String responseDateTime(LocalDateTime now, String pattern) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
		return now.format(formatter);

	}

	public Map<String, String> templateReplacersAction(Map<String, String> replacers, String action, int count) {

		replacers.put("{ACTION_ITEM}", StringUtils.defaultString(String.valueOf(action)));
		replacers.put("{COUNT}", StringUtils.defaultString(String.valueOf(count)));

		return replacers;
	}

	public Map<String, String> templateReplacers(Map<String, String> replacers, PersonnelReportResp userDetailsResp) {

		replacers.put("{NAME}", StringUtils.defaultString(String.valueOf(userDetailsResp.getName())));
		replacers.put("{POSITION}", StringUtils.defaultString(userDetailsResp.getEmpPosition()));
		replacers.put("{LOCATION}", StringUtils.defaultString(userDetailsResp.getLocation()));
		replacers.put("{DATE}", StringUtils.defaultString(userDetailsResp.getEffectiveDate()));
		replacers.put("{SALARY}", StringUtils.defaultString(String.valueOf(userDetailsResp.getSalary())));
		replacers.put("{FUNDING_SOURCE}",
				!StringUtils.isAllBlank(userDetailsResp.getFundingSource())
						? formatAccountNumberWithDot(StringUtils.defaultString(userDetailsResp.getFundingSource()))
						: "");

		return replacers;
	}

	public String replaceString(Map<String, String> replacers, String fileContent) {

		String[] replacedContent = { fileContent };
		replacers.forEach((key, val) -> replacedContent[0] = StringUtils.replace(replacedContent[0], key, val));
		return replacedContent[0];

	}

	public String templateSubjectReplacers(String requesterSubject, UserDetailsResp userDetailsResp) {
		return StringUtils.replaceEach(requesterSubject, new String[] { "<REQUESTER>", "<MM>", "<YYYY>" },
				new String[] { StringUtils.defaultString(userDetailsResp.getName()),
						StringUtils.defaultString(userDetailsResp.getMonths()),
						StringUtils.defaultString(userDetailsResp.getYear()) });

	}

	public void permitFileOrFolder(File f) {

		if (f.exists()) {
			f.setExecutable(true, false);// NOSONAR
			f.setReadable(true, false);// NOSONAR
			f.setWritable(true, false);// NOSONAR
		}

	}

	public String generatePDF(String inputHtmlPath, String outputPdfPath) {

		try {

			File parent = new File(new File(outputPdfPath).getParent());

			createDirIfNotExists(parent);
			permitFileOrFolder(parent);
			ConverterProperties converterProperties = new ConverterProperties();
			FontProvider fontProvider = new DefaultFontProvider(true, true, true);
			converterProperties.setFontProvider(fontProvider);

			HtmlConverter.convertToPdf(new File(inputHtmlPath), new File(outputPdfPath), converterProperties);

			File pdfOriginalFile = new File(outputPdfPath);
			return pdfOriginalFile.getAbsolutePath();
		} catch (IOException e) {
			logger.error(e.getMessage(), e);
			return null;
		}
	}

	public File convertHtmlToPdf(String inputHtmlPath, String outputPdfPath) {

		try {

			File parent = new File(new File(outputPdfPath).getParent());

			createDirIfNotExists(parent);
			permitFileOrFolder(parent);
			ConverterProperties converterProperties = new ConverterProperties();
			FontProvider fontProvider = new DefaultFontProvider(true, true, true);
			converterProperties.setFontProvider(fontProvider);

			HtmlConverter.convertToPdf(new File(inputHtmlPath), new File(outputPdfPath), converterProperties);

			File pdfOriginalFile = new File(outputPdfPath);// NOSONAR
			return pdfOriginalFile;
		} catch (IOException e) {
			logger.error(e.getMessage(), e);
			return null;
		}
	}

	public Map<String, String> getConfigList(String configKeys) {
		Map<String, String> appConfigMap = new LinkedHashMap<>();

		List<FormApprovalConfig> configList;
		try {
			configList = configRepo.getMgmtConfigValuesByKey(configKeys);
			configList.forEach(config -> appConfigMap.put(config.getConfigKey(), config.getConfigValue()));
		} catch (SQLException e) {
			logger.error(e.getMessage(), e);
		}

		return appConfigMap;
	}

	public Map<String, String> getTrnsConfigList(String configKeys) {
		Map<String, String> appConfigMap = new LinkedHashMap<>();

		List<FormApprovalConfig> configList;
		try {
			configList = configRepo.getTrnsptConfigValuesByKey(configKeys);
			configList.forEach(config -> appConfigMap.put(config.getConfigKey(), config.getConfigValue()));
		} catch (SQLException e) {
			logger.error(e.getMessage(), e);
		}

		return appConfigMap;
	}

	// Fileupload
	public S3UploadResponse uploadBase64FileToS3(MultipartFile multipartFile, String accessKey, String secretKey,
			String bucketName, String subFolder, String region, String attachFileName, boolean isCompressed,
			String fileEncDecPass, String guid, String tempFilePath) throws Exception {

		try {
			guid = StringUtils.replace(guid, "-", "");
			File tempFile = new File(tempFilePath + File.separator + guid + "."
					+ FilenameUtils.getExtension(multipartFile.getOriginalFilename()));

			multipartFile.transferTo(tempFile);

			File encryptedFile = zip4jUtility.compressWithPassword(tempFile, fileEncDecPass, tempFilePath);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.MULTIPART_FORM_DATA);

			MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();

			body.add("accessKey", accessKey);
			body.add("secretKey", secretKey);
			body.add("region", region);
			body.add("bucketName", bucketName);
			body.add("bucketSubfolder", subFolder);
			body.add("multipartFile", new FileSystemResource(encryptedFile));
			body.add("encoded", true);
			body.add("compressed", isCompressed);
			body.add("guidGeneration", false);
			body.add("fileOriginalName", guid);

			HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);
			String url = commonUrl + "/S3FileUpload";
			url = new URI(url).normalize().toString();

			ResponseEntity<S3UploadResponse> response = restTemplate.postForEntity(url, requestEntity,
					S3UploadResponse.class);

			permitFileAndFolder(tempFile);

			FileUtils.deleteQuietly(tempFile);

			permitFileAndFolder(encryptedFile);
			FileUtils.deleteQuietly(encryptedFile);

			return response.getBody();
		} catch (Exception e) {
			logger.error("{}{}", e, attachFileName);
			throw new Exception(e);// NOSONAR
		}

	}

	// Fileupload
	public String getDocEncPass(String studentRegnAutoId, String registrationDocumentId) throws Exception {// NOSONAR
		String concatenatedStr = studentRegnAutoId + registrationDocumentId;

		String encPass = AES.encrypt(concatenatedStr, Constant.ZIP_ENCRYPTION_PASSWORD); // NOSONAR

		if (StringUtils.isEmpty(encPass)) {
			throw new RuntimeException("Document Encryption failed due to password is empty or null");// NOSONAR

		}

		return encPass;
	}

	// Fileupload
	public void permitFileAndFolder(File f) {

		if (f.exists()) {
			f.setReadable(true, false);// NOSONAR
			f.setWritable(true, false);// NOSONAR
			f.setExecutable(true, false);// NOSONAR
		}

	}

	// Fileupload
	public File compressGZIP(File input, File output) throws Exception {// NOSONAR
		try {
			InputStream in = new FileInputStream(input);// NOSONAR
			GzipCompressorOutputStream out = new GzipCompressorOutputStream(new FileOutputStream(output));// NOSONAR
			IOUtils.copy(in, out);

			try {
				in.close();
				out.close();
			} catch (Exception e) {// NOSONAR
				logger.error(e.getMessage());
			}

			return output;
		} catch (Exception e) {// NOSONAR
			throw new Exception(e);// NOSONAR
		}
	}

	// Fileupload
	public void createDirIfNotExists(File dir) {

		if (!dir.exists()) {
			dir.mkdirs();
			dir.setReadable(true, false);// NOSONAR
			dir.setWritable(true, false);// NOSONAR
			dir.setExecutable(true, false);// NOSONAR
		}

	}

	// Fileupload
	public String getBase64EncDoc(MultipartFile file) {

		try {
			return Base64.encodeBase64String(file.getBytes());
		} catch (IOException e) {
			return "";
		}
	}

	// Fileupload
	public String getBase64EncDoc(File file) throws IOException {

		return Base64.encodeBase64String(FileUtils.readFileToByteArray(file));

	}

//Fileupload
	public File getProtectedZipFile(MultipartFile multipartFile, String encDecPass, String guid, String tempFilePath)
			throws Exception {// NOSONAR

//		Generate the file with guid name
		guid = StringUtils.replace(guid, "-", "");
		File tempFile = new File(tempFilePath + File.separator + guid + "."
				+ FilenameUtils.getExtension(multipartFile.getOriginalFilename()));

		multipartFile.transferTo(tempFile);

		File zipFile = zip4jUtility.compressWithPassword(tempFile, encDecPass, tempFilePath);
		permitFileAndFolder(tempFile);

		if (!StringUtils.equalsIgnoreCase(FilenameUtils.getExtension(tempFile.getName()), "zip")) {
			FileUtils.deleteQuietly(tempFile);

		}

		return zipFile;
	}

	// FileUpload
	public void deleteS3File(String accessKey, String secretKey, String region, String bucketName, String subFolder,
			String fileKey) throws Exception {// NOSONAR

		String url = commonUrl + "/S3FileDelete?accessKey=" + URLEncoder.encode(accessKey, "UTF-8") + "&bucketName="
				+ URLEncoder.encode(bucketName, "UTF-8") + "&bucketSubfolder=" + URLEncoder.encode(subFolder, "UTF-8")
				+ "&region=" + URLEncoder.encode(region, "UTF-8") + "&secretKey="
				+ URLEncoder.encode(secretKey, "UTF-8") + "&uploadedFileNameWithExt="
				+ URLEncoder.encode(fileKey, "UTF-8");

		url = new URI(url).normalize().toString();

		URI uri = UriComponentsBuilder.fromUriString(url).build(true).toUri();

		restTemplate.delete(uri);

	}

	// FileUpload
	public File downloadFromS3AsStream(String accessKey, String secretKey, String bucketName, String subFolder,
			String region, String guidFile, String attachFileName, boolean compress, String originalDocName,
			String originalExtension, String encDecPass, String temporaryPath) {// NOSONAR

		try {

			String url = commonUrl + "/S3FileDownload?accessKey=" + URLEncoder.encode(accessKey, "UTF-8")
					+ "&bucketName=" + URLEncoder.encode(bucketName, "UTF-8") + "&bucketSubfolder="
					+ URLEncoder.encode(subFolder, "UTF-8") + "&encoded=true&originalFileExtension="
					+ FilenameUtils.getExtension(attachFileName) + "&region=" + URLEncoder.encode(region, "UTF-8")
					+ "&secretKey=" + URLEncoder.encode(secretKey, "UTF-8") + "&uploadedFileNameWithExt="
					+ URLEncoder.encode(guidFile, "UTF-8") + ".txt" + "&compressed=" + compress;

			url = new URI(url).normalize().toString();

			String basicAuth = "Basic " + Base64.encodeBase64String((username + ":" + password).getBytes());

			URI uri = UriComponentsBuilder.fromUriString(url).build(true).toUri();

			HttpURLConnection connection = (HttpURLConnection) new URL(uri.toString()).openConnection();
			connection.setRequestProperty("Authorization", basicAuth);

			InputStream inputStream = connection.getInputStream();
			File targetFile = new File(temporaryPath/* System.getProperty("java.io.tmpdir") */ + File.separator
					+ FilenameUtils.removeExtension(attachFileName) + ".zip");

			FileUtils.copyInputStreamToFile(inputStream, targetFile);

			File unzippedFile = zip4jUtility.decompressWithPassword(targetFile, originalDocName, attachFileName,
					originalExtension, encDecPass, temporaryPath);

			permitFileAndFolder(targetFile);
			if (!StringUtils.equalsIgnoreCase(FilenameUtils.getExtension(targetFile.getName()), "zip")) {

				FileUtils.deleteQuietly(targetFile);
			}

			return unzippedFile;

		} catch (Exception e) {// NOSONAR
			logger.error(e);
			return null;
		}

	}

	// FileUpload
	public File getUnzippedFile(File decodedFile, String fileOriginalName, String attachFileName, String originalExtn,
			String encDecPass, String temporaryPath) throws Exception {

		return zip4jUtility.decompressWithPassword(decodedFile, fileOriginalName, attachFileName, originalExtn,
				encDecPass, temporaryPath);
	}

	// FileUpload
	public File decompressGZIP(File input, File output) throws Exception {// NOSONAR
		try {
			OutputStream os = new FileOutputStream(output);// NOSONAR
			GzipCompressorInputStream in = new GzipCompressorInputStream(new FileInputStream(input));// NOSONAR
			IOUtils.copy(in, os);

			try {
				in.close();
				os.close();
			} catch (Exception e) {// NOSONAR
				logger.error(e);
			}

			return output;

		} catch (Exception e) {// NOSONAR
			throw new Exception(e);// NOSONAR
		}
	}

	// FileUpload
	public File decodeAndSaveFile(File encodedFile, String tempFilePath, String attachFileName) {

		try {

			String content = FileUtils.readFileToString(encodedFile, StandardCharsets.UTF_8);

			File outFile = new File(tempFilePath + File.separator + attachFileName + ".zip");

			byte[] data = Base64.decodeBase64(content);

			OutputStream os = new BufferedOutputStream(new FileOutputStream(outFile));

			IOUtils.write(data, os);

			try {
				os.close();
			} catch (Exception e) {// NOSONAR
				logger.error(e);
			}

			try {
				outFile.setExecutable(true);// NOSONAR
				outFile.setReadable(true);// NOSONAR
				outFile.setWritable(true);// NOSONAR
			} catch (Exception e) {// NOSONAR
				logger.error(e);
			}

			return outFile;

		} catch (Exception e) {// NOSONAR
			logger.error(e);
			return null;
		}

	}

	public String aprvlStatusReplacer(String mainHtml, List<GetActionFormApprovalStatusResp> approvalStatusList, // NOSONAR
			List<ActionForm> actionFormList) {

		String html = mainHtml;
		try {
			ActionForm af = actionFormList.get(0);
			html = html.replace("{APPROVAL_STATUS}", StringUtils.defaultString(af.getFundStatusName()));
			html = html.replace("{SUBMITTEDBY}", StringUtils.defaultString(af.getInitiatedByName()));
			html = html.replace("{SUBMITTED_BYDATE}", StringUtils.defaultString(
					changeDateFormatPattern(af.getInitiatedOn(), "MM.dd.yyyy HH:mm", "MM/dd/yyyy HH:mm:ss")));

			String rowTemplate = StringUtils.substringBetween(html, "{ROW_START}", "{ROW_END}");

			StringBuilder approvalRows = new StringBuilder();
			boolean rejectedFound = false;
			if (rowTemplate != null && approvalStatusList != null && !approvalStatusList.isEmpty()) {

				for (GetActionFormApprovalStatusResp ap : approvalStatusList) {
					boolean checkIfRejected = "RJ".equalsIgnoreCase(ap.getAprvStatusAbbrev());
					Map<String, String> rowReplacers = new HashMap<>();
					rowReplacers.put("{APPROVED_BY}", StringUtils.defaultString(ap.getApproverName()));
					if (rejectedFound) {
						// After a rejected record, blank the APPROVED_DATE
						rowReplacers.put("{APPROVED_DATE}", "");
					} else {
						if (StringUtils.isNotBlank(ap.getStatusUpdatedOn())) {
							ap.setStatusUpdatedOn(changeDateFormatPattern(ap.getStatusUpdatedOn(),
									"yyyy-MM-dd HH:mm:ss", "MM-dd-yyyy HH:mm:ss"));
						}
						rowReplacers.put("{APPROVED_DATE}",
								!checkIfRejected
										? StringUtils.defaultIfBlank(ap.getStatusUpdatedOn(),
												Constant.getMessageMap().get(Constant.DEC_PNDG))
										: ap.getApprovalStatus());
					}

					if (checkIfRejected) {
						rejectedFound = true;
					}

					approvalRows.append(replaceString(rowReplacers, rowTemplate));
				}
			}

			html = html.replace("{ROW_START}" + rowTemplate + "{ROW_END}", approvalRows.toString());

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occurred while fetching data", e);
			throw new FormApprovalException("", "");
		}
		return html;
	}

	public String headerReplacer(String mainHtml, List<ActionForm> formInfoList) {

		try {
			String html = mainHtml;

			if (html != null && formInfoList != null && !formInfoList.isEmpty()) {

				ActionForm af = formInfoList.get(0);

				Map<String, String> replacers = new HashMap<>();

				replacers.put("{ORIGINATED_BY}", formatForPdf(af.getOrganisedByName()));
				replacers.put("{CATEGORY}", formatForPdf(af.getResolutionTypeName()));
				replacers.put("{TITLE}", formatForPdf(af.getFormTitle()));
				replacers.put("{REQUEST_ID}", formatForPdf(String.valueOf(af.getFormNo())));
				replacers.put("{RATIONALE}", formatForPdf(af.getRationale()));
				replacers.put("{RECOMMENDATION}", formatForPdf(af.getRecommendation()));

				String populatedHeader = replaceString(replacers, html);// NOSONAR

				return populatedHeader;
			}

			return html;

		} catch (Exception e) {// NOSONAR
			logger.error("Exception occured while fetching data:{}{}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	private String formatForPdf(String value) {

		if (value == null) {
			return "";
		}

		return value.replaceAll("\\r\\n", "<br/>").replaceAll("\\n", "<br/>").replaceAll("\\r", "<br/>");// NOSONAR
	}

	public String mainTemplReplacer(String mainHtml, List<ActionForm> formInfoList, String fileName) {

		try {
			String html = FileUtils.readFileToString(new File(mainHtml), StandardCharsets.UTF_8);

			if (html != null && formInfoList != null && !formInfoList.isEmpty()) {

				ActionForm af = formInfoList.get(0);

				Map<String, String> replacers = new HashMap<>();
				replacers.put("{FILE_NAME}", StringUtils.defaultString(fileName));
				replacers.put("{PDF_HEADER}", StringUtils.defaultString(af.getPdfHeader()));
				replacers.put("{REQUEST_ID}", String.valueOf(af.getFormNo()));

				String populatedHeader = replaceString(replacers, html);

				return html.replace(html, populatedHeader);
			}

			return html;

		} catch (IOException e) {
			logger.error("Exception occured while fetching data:{}{}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	public String headerReplacerPersonnelForm(String templatePath, List<PersonalFormResponse> formInfoList) {
		try {
			String html = FileUtils.readFileToString(new File(templatePath), StandardCharsets.UTF_8);

			if (html != null && formInfoList != null && !formInfoList.isEmpty()) {

				PersonalFormResponse af = formInfoList.get(0);

				Map<String, String> replacers = new HashMap<>();
				replacers.put("{ORIGINATED_BY}", StringUtils.defaultString(af.getInitiatedByName()));
				replacers.put("{CATEGORY}", StringUtils.defaultString(af.getResolutionType()));
				replacers.put("{TITLE}", StringUtils.defaultString(af.getFormTitle()));
				replacers.put("{REQUEST_ID}", String.valueOf(af.getFormNo()));
				replacers.put("{RATIONALE}", StringUtils.defaultString(af.getRationale()));
				replacers.put("{RECOMMENDATION}", StringUtils.defaultString(af.getRecommendation()));
				String populatedHeader = replaceString(replacers, html);
				return html.replace(html, populatedHeader);
			}

			return html;

		} catch (IOException e) {
			logger.error("Exception occured while fetching data:{}{}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	public String mainTemplReplacerPersonnelForm(String mainHtml, List<PersonalFormResponse> formInfoList,
			String fileName) {

		try {
			String html = FileUtils.readFileToString(new File(mainHtml), StandardCharsets.UTF_8);

			if (html != null && formInfoList != null && !formInfoList.isEmpty()) {

				PersonalFormResponse af = formInfoList.get(0);

				Map<String, String> replacers = new HashMap<>();
				replacers.put("{FILE_NAME}", StringUtils.defaultString(fileName));
				replacers.put("{PDF_HEADER}", StringUtils.defaultString(af.getPdfHeader()));
				replacers.put("{REQUEST_ID}", String.valueOf(af.getFormNo()));

				String populatedHeader = replaceString(replacers, html);
				return html.replace(html, populatedHeader);
			}

			return html;

		} catch (IOException e) {
			logger.error("Exception occured while fetching data:{}{}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}
	}

	public String getTheComma(String charr, int length) {
		if (length <= 0) {
			return "";
		}

		StringBuilder sb = new StringBuilder();

		for (long i = 0; i < length; i++) {
			if (i < length - 1) {
				sb.append(charr);
			}
		}

		return sb.toString();
	}

	public boolean containsValue(String dbValue, String searchValue) {

		if (StringUtils.isEmpty(dbValue)) {
			return false;
		}

		return StringUtils.containsIgnoreCase(StringUtils.strip(dbValue), StringUtils.strip(searchValue));

	}

	public String htmlReplacerEC(String templatePath, List<ExtracompDetail> extraCompList, String fileName) {

		String html;
		try {

			Map<String, String> configList = getConfigList("EXLD_EXC_CTYP");

			html = FileUtils.readFileToString(new File(templatePath), StandardCharsets.UTF_8);

			String rowTemplate = StringUtils.substringBetween(html, "{ROW_START}", "{ROW_END}");

			StringBuilder approvalRows = new StringBuilder();
			double totalNteSum = 0.0;

			if (rowTemplate != null && extraCompList != null && !extraCompList.isEmpty()) {

				for (ExtracompDetail ec : extraCompList) {

					Map<String, String> rowReplacers = new HashMap<>();
					rowReplacers.put("{TYPE_OF_COMP}", StringUtils.defaultString(ec.getCompTypeName()));
					rowReplacers.put("{LAST_NAME}", StringUtils.defaultString(ec.getLastName()));
					rowReplacers.put("{FIRST_NAME}", StringUtils.defaultString(ec.getFirstName()));
					rowReplacers.put("{EMPLOYEE_ID}", StringUtils.defaultString(ec.getEmpId()));
					rowReplacers.put("{POSITION}", StringUtils.defaultString(ec.getPosition()));
					rowReplacers.put("{LOCATION}", StringUtils.defaultString(String.valueOf(ec.getLocationCode())));
					rowReplacers.put("{EFFECTIVE_START}",
							StringUtils.isNotEmpty(ec.getEffStartDt())
									? StringUtils.defaultString(
											changeDateFormatPattern(ec.getEffStartDt(), "dd.MM.yyyy", "MM/dd/yyyy"))
									: "");
					rowReplacers.put("{EFFECTIVE_END}",
							StringUtils.isNotEmpty(ec.getEffEndDt())
									? StringUtils.defaultString(
											changeDateFormatPattern(ec.getEffEndDt(), "dd.MM.yyyy", "MM/dd/yyyy"))
									: "");
					rowReplacers.put("{HOURS}",
							StringUtils.defaultString(String.valueOf(String.format("%.2f", ec.getExHour()))));
					rowReplacers.put("{HOURLY_AMOUNT}",
							"$" + StringUtils.defaultString(String.valueOf(String.format("%.2f", ec.getHourlyComp()))));
					rowReplacers.put("{TOTAL_COMP}",
							"$" + StringUtils.defaultString(String.valueOf(String.format("%.2f", ec.getTotalComp()))));
					rowReplacers.put("{FUNDING_SOURCE}",
							StringUtils.defaultString(formatAccountNumberWithDot(ec.getFundingSource())));
					rowReplacers.put("{PROGRAM_NAME}", StringUtils.defaultString(ec.getProgramName()));

					totalNteSum += containsValue(configList.get("EXLD_EXC_CTYP"),
							StringUtils.defaultString(ec.getCompType())) ? 0 : ec.getTotalComp();

					approvalRows.append(replaceString(rowReplacers, rowTemplate));
				}
			}

			html = html.replace("{ROW_START}" + rowTemplate + "{ROW_END}", approvalRows.toString());

			html = html.replace("{TOTAL_NTE}", "$" + String.valueOf(String.format("%,.2f", totalNteSum)));// NOSONAR

			html = html.replace("{FILE_TITLE}", StringUtils.defaultString(fileName));

		} catch (IOException e) {
			logger.error("Exception occurred while fetching data", e);
			throw new FormApprovalException("", "");
		}

		return html;
	}

	public MultipartFile convertFileToMultipartFile(File file) throws IOException {
		FileInputStream input = new FileInputStream(file); // NOSONAR
		String contentType = Files.probeContentType(file.toPath());

		MultipartFile multipartFile = new MockMultipartFile("file", file.getName(), contentType, input); // NOSONAR

		return multipartFile;
	}

	/*
	 * 
	 * Date: 13-Feb-2026 Method: changeDateFormatPattern Purpose:
	 * changeDateFormatPattern method checking the date format
	 *
	 */
	public String changeDateFormatPattern(String startDateString, String inputPattern, String opPattern) {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat(inputPattern);
			SimpleDateFormat sdf2 = new SimpleDateFormat(opPattern);
			return sdf2.format(sdf.parse(startDateString));
		} catch (ParseException e) {
			return startDateString;
		}
	}

	/*
	 * 
	 * Date: 13-Feb-2026 Method: changeDateFormatPattern Purpose:
	 * changeDateFormatPattern method checking the date format
	 *
	 */
	public String changeDateFormatPatternForAf(String startDateString, String inputPattern, String opPattern) {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat(inputPattern);
			sdf.setLenient(false);
			SimpleDateFormat sdf2 = new SimpleDateFormat(opPattern);
			return sdf2.format(sdf.parse(startDateString));
		} catch (ParseException e) {
			return "Error";
		}
	}

	public String formatTimeToAmPm(String timeString) {
		try {
			SimpleDateFormat inputFormatter = new SimpleDateFormat("HH:mm");
			SimpleDateFormat outputFormatter = new SimpleDateFormat("hh:mm a");
			return outputFormatter.format(inputFormatter.parse(timeString));
		} catch (ParseException e) {
			return timeString;
		}
	}

	public String convertDateFormat(String date) {
		final DateTimeFormatter inputFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		final DateTimeFormatter outputFormat = DateTimeFormatter.ofPattern("yyyyMMdd");
		LocalDate localDate = LocalDate.parse(date, inputFormat);
		return localDate.format(outputFormat);
	}

	public String actionFormAttachmentReplace(String templatePath, List<FileDetails> documentList) {
		try {
			String html = FileUtils.readFileToString(new File(templatePath), StandardCharsets.UTF_8);

			if (html != null) {

				Map<String, String> replacers = new HashMap<>();
				replacers.put("{ATTACHMENTS}", (documentList != null && !documentList.isEmpty()) ? "Yes" : "No");

				String populatedBody = replaceString(replacers, html);

				return html.replace(html, populatedBody);
			}

			return html;

		} catch (IOException e) {
			logger.error("Exception occured while fetching data:{}{}", e.getMessage(), e);
			throw new FormApprovalException("", "");
		}

	}

	public Map<String, String> templateReplacers(Map<String, String> replacers, UserDetailsResp userDetailsResp) {

		replacers.put("{Name}", StringUtils.defaultString(String.valueOf(userDetailsResp.getName())));
		replacers.put("{email}", StringUtils.defaultString(userDetailsResp.getEmailId()));
		replacers.put("{phone}", StringUtils.defaultString(userDetailsResp.getPhone()));
		replacers.put("{address}", StringUtils.defaultString(userDetailsResp.getAddress()));
		replacers.put("{request}", StringUtils.defaultString(userDetailsResp.getRequest()));

		return replacers;
	}

	/**
	 * public String geFormAbbrvByFormId(long formId) { String formAbbvr = "";
	 * switch ((int) formId) { case 1: formAbbvr = "GNRL"; break; case 2: formAbbvr
	 * = "PSNL"; break; case 3: formAbbvr = "TRVL"; break; case 4: formAbbvr =
	 * "GRNT"; break; case 5: formAbbvr = "PRCH"; break; case 6: formAbbvr = "CONT";
	 * break; case 7: formAbbvr = "PYMS"; break; case 8: formAbbvr = "ECMP"; break;
	 * case 9: formAbbvr = "CFRM"; break; case 10: formAbbvr = "TRRF"; break;
	 * default: formAbbvr = ""; break; }
	 * 
	 * return formAbbvr; }
	 */

	public String formatAccountNumber(String accountNo) {

		if (accountNo == null || accountNo.trim().isEmpty()) {
			return accountNo;
		}

		String accountStr = accountNo.replace("-", "").trim();

		Matcher matcher = ACCOUNT_PATTERN.matcher(accountStr);

		if (matcher.matches()) {
			String formattedAccount = matcher.replaceFirst("$1-$2-$3-$4-$5-$6-$7");

			formattedAccount = formattedAccount.replaceAll("-+$", "");// NOSONAR

			return formattedAccount;
		}

		return accountStr;
	}

	public String formatAccountNumberWithDot(String accountNo) {

		String accountStr = String.valueOf(accountNo);
		accountStr = accountStr.replace("-", "");
		accountStr = accountStr.replaceAll("\\D", "");
		Pattern pattern = Pattern.compile("^(\\d{0,2})(\\d{0,3})(\\d{0,3})(\\d{0,3})(\\d{0,3})(\\d{0,2})(\\d{0,4})");
		Matcher matcher = pattern.matcher(accountStr);
		String formattedAccount = accountStr;
		if (matcher.find()) {
			formattedAccount = matcher.replaceFirst("$1.$2.$3.$4.$5.$6.$7").replaceAll("-+$", "");// NOSONAR
		}
		return formattedAccount;
	}

	public String formStatusValueByAbbr(String abbr) {

		String value = "";

		switch (abbr) {
		case "RJ":
			value = "Rejected";
			break;
		case "FN":
			value = "Finalized";
			break;
		case "DF":
			value = "Drafted";
			break;
		default:
			break;
		}

		return value;
	}

	public int compareDateYYYYMMDD(String startDate, String endDate) {
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		Date startDateDt = null;
		Date endDateDt = null;
		try {
			startDateDt = formatter.parse(startDate);
			endDateDt = formatter.parse(endDate);
		} catch (ParseException e) {
			e.printStackTrace(); // NOSONAR
		}
		if (startDateDt.before(endDateDt)) {// NOSONAR
			return 1;
		} else if (startDateDt.equals(endDateDt)) {
			return 2;
		} else {
			return -1;
		}

	}

	public String replaceSubjectRegistration(String subject, String employeeId) {
		try {

			return StringUtils.replaceEach(subject, new String[] { "{EMPLOYEE_ID}" },
					new String[] { StringUtils.defaultString(employeeId) });

		} catch (Exception e) {// NOSONAR
			return "";
		}
	}

	public static String encodeURIComponent(String s) {
		try {
			return URLEncoder.encode(s, StandardCharsets.UTF_8.toString()).replace("+", "%20").replace("%21", "!")
					.replace("%27", "'").replace("%28", "(").replace("%29", ")").replace("%7E", "~");
		} catch (UnsupportedEncodingException e) {
			return s;
		}
	}

	public String replaceSubjectUser(String subject, String empId, String userFName, String userEmail) {
		try {

			return StringUtils.replaceEach(subject, new String[] { "{EMP_ID}", "{FIRST_NAME}", "{EMAIL_ID}" },
					new String[] { StringUtils.defaultString(empId), StringUtils.defaultString(userFName),
							StringUtils.defaultString(userEmail) });

		} catch (Exception e) {// NOSONAR
			return "";
		}
	}
}
