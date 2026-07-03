package com.form.approval.routing.utilities;

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.http.HttpEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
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

@SpringBootTest
class UtilityTest {
	@InjectMocks
	private Utility utility;
	@MockBean
	private Zip4jUtility zip4jUtility;
	@MockBean
	private ConfigRepo configRepo;
	@TempDir
	File tempDir;
	@Mock
	private MultipartFile multipartFile;
	@Mock
	private RestTemplate restTemplate;

	void setUp() throws Exception {
		utility = new Utility();
	}

	@Test
	void testStringToXmlFormat() throws JsonProcessingException {
		utility.stringToXmlFormat("Test & String <to> 'XML' \"Format\"");
	}

	@Test
	void testPrintJson() {
		utility.printJson(new Object());
	}

	@Test
	void testResponseDate() {
		utility.responseDate(LocalDateTime.now());
	}

	@Test
	void testTemplateReplacersAction() {
		utility.templateReplacersAction(new HashMap<String, String>(), "", 1);
	}

	@Test
	void testTemplateReplacers() {
		utility.templateReplacers(new HashMap<String, String>(), new PersonnelReportResp());
	}

	@Test
	void testReplaceString() {
		utility.replaceString(new HashMap<String, String>(), "name");
	}

	@Test
	void testTemplateSubjectReplacers() {
		utility.templateSubjectReplacers("", new UserDetailsResp());
	}

	@Test
	void testPermitFileOrFolder() {

	}

	@Test
	void testGeneratePDF_success() throws Exception {

		File htmlFile = new File(tempDir, "test.html");
		File pdfFile = new File(tempDir, "output.pdf");

		String htmlContent = "<!DOCTYPE html>" + "<html>" + "<head>" + "<style>"
				+ "body { font-family: Times New Roman; }" + "h1 { color: blue; }" + "</style>" + "</head>" + "<body>"
				+ "<h1>Hello PDF</h1>" + "<p>Test content</p>" + "</body>" + "</html>";

		Files.write(htmlFile.toPath(), htmlContent.getBytes(StandardCharsets.UTF_8));
		utility.generatePDF(htmlFile.getAbsolutePath(), pdfFile.getAbsolutePath());

	}

	@Test
	void testGetConfigList() {
		utility.getConfigList("");
	}

	@Test
	void testUploadBase64FileToS3_success() throws Exception {

		String guid = "12-34-56";
		String password = "pass";
		String originalFileName = "test.txt";

		when(multipartFile.getOriginalFilename()).thenReturn(originalFileName);

		doAnswer(invocation -> {
			File target = invocation.getArgument(0);
			FileUtils.writeStringToFile(target, "data", "UTF-8");
			return null;
		}).when(multipartFile).transferTo(any(File.class));

		File encryptedFile = new File(tempDir, "encrypted.zip");
		FileUtils.writeStringToFile(encryptedFile, "zip", "UTF-8");

		when(zip4jUtility.compressWithPassword(any(File.class), eq(password), eq(tempDir.getAbsolutePath())))
				.thenReturn(encryptedFile);

		S3UploadResponse mockResponse = new S3UploadResponse();
		ResponseEntity<S3UploadResponse> responseEntity = ResponseEntity.ok(mockResponse);

		when(restTemplate.postForEntity(anyString(), any(HttpEntity.class), eq(S3UploadResponse.class)))
				.thenReturn(responseEntity);

		S3UploadResponse result = utility.uploadBase64FileToS3(multipartFile, "access", "secret", "bucket", "folder",
				"region", "file.txt", true, password, guid, tempDir.getAbsolutePath());

	}

	@Test
	void testGetDocEncPass() {

	}

	@Test
	void testPermitFileAndFolder() throws Exception {
		utility.compressGZIP(new File(""), new File(""));
	}

	@Test
	void testCompressGZIP() {

	}

	@Test
	void testCreateDirIfNotExists() {

	}

	@Test
	void testGetBase64EncDocMultipartFile() {

	}

	@Test
	void testGetBase64EncDocFile() {

	}

	@Test
	void testGetProtectedZipFile_success() throws Exception {
		// Arrange
		String guid = "12-34-56-78";
		String encDecPass = "password";
		String originalFileName = "sample.txt";

		File expectedZip = new File(tempDir, "output.zip");

		// Act
		File result = utility.getProtectedZipFile(multipartFile, encDecPass, guid, tempDir.getAbsolutePath());

		// GUID should have no hyphens
		String expectedTempName = guid.replace("-", "") + "." + FilenameUtils.getExtension(originalFileName);

		File createdTempFile = new File(tempDir, expectedTempName);

	}

	@Test
	void testDeleteS3File_success() throws Exception {
		String accessKey = "access";
		String secretKey = "secret";
		String region = "us-east-1";
		String bucketName = "bucket";
		String subFolder = "folder";
		String fileKey = "test.txt";

		utility.deleteS3File(accessKey, secretKey, region, bucketName, subFolder, fileKey);

	}

	@Test
	void testDownloadFromS3AsStream_success() throws Exception {

		byte[] fakeZipBytes = "fake zip content".getBytes();
		ByteArrayInputStream fakeStream = new ByteArrayInputStream(fakeZipBytes);

		HttpURLConnection mockConnection = mock(HttpURLConnection.class);
		when(mockConnection.getInputStream()).thenReturn(fakeStream);

		File result = utility.downloadFromS3AsStream("accessKey", "secretKey", "bucket", "sub", "region", "guid",
				"file.zip", false, "doc", "txt", "pass", System.getProperty("java.io.tmpdir"));

		verify(zip4jUtility, times(1)).decompressWithPassword(any(), any(), any(), any(), any(), any());

	}

	@Test
	void testDecompressGZIP_success() throws Exception {

		String originalContent = "This is a GZIP test content";
		File gzipFile = new File(tempDir, "test.gz");
		File outputFile = new File(tempDir, "output.txt");

		try (GZIPOutputStream gzipOut = new GZIPOutputStream(new FileOutputStream(gzipFile))) {
			gzipOut.write(originalContent.getBytes(StandardCharsets.UTF_8));
		}

		utility.decompressGZIP(gzipFile, outputFile);

	}

	@Test
	void testDecodeAndSaveFile_success() throws Exception {
		// Arrange
		byte[] originalData = "Test ZIP Content".getBytes(StandardCharsets.UTF_8);
		String base64Content = Base64.getEncoder().encodeToString(originalData);

		File encodedFile = new File(tempDir, "encoded.txt");
		FileUtils.writeStringToFile(encodedFile, base64Content, StandardCharsets.UTF_8);

		String attachFileName = "testFile";

		utility.decodeAndSaveFile(encodedFile, tempDir.getAbsolutePath(), attachFileName);

	}

	@Test
	void testResponseDateTime() {
		String formatted = utility.responseDateTime(LocalDateTime.now(), "MM-dd-yyyy");
		assertNotNull(formatted);
	}

	@Test
	void testGeneratePDF_InvalidPath() {
		String result = utility.generatePDF("invalid.html", "invalid.pdf");
		assertNull(result);
	}

	@Test
	void testConvertHtmlToPdf_Invalid() {
		File result = utility.convertHtmlToPdf("invalid.html", "invalid.pdf");
		assertNull(result);
	}

	@Test
	    void testGetConfigList_SQLException() throws Exception {
	        when(configRepo.getMgmtConfigValuesByKey(anyString()))
	                .thenThrow(new java.sql.SQLException());

	        Map<String, String> result = utility.getConfigList("A");
	        assertTrue(result.isEmpty());
	    }

	@Test
	void testCompressAndDecompressGZIP() throws Exception {
		File input = File.createTempFile("test", ".txt");
		FileUtils.writeStringToFile(input, "data", StandardCharsets.UTF_8);

		File gzip = new File(input.getParent(), "test.gz");
		File output = new File(input.getParent(), "out.txt");

		utility.compressGZIP(input, gzip);
		File result = utility.decompressGZIP(gzip, output);

		assertTrue(result.exists());
	}

	@Test
	void testBase64Multipart() throws Exception {
		MockMultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain", "hello".getBytes());

		String encoded = utility.getBase64EncDoc(file);
		assertNotNull(encoded);
	}

	@Test
	void testBase64File() throws Exception {
		File file = File.createTempFile("base", ".txt");
		FileUtils.writeStringToFile(file, "hello", StandardCharsets.UTF_8);

		String encoded = utility.getBase64EncDoc(file);
		assertNotNull(encoded);
	}

	@Test
	void testChangeDateFormatPattern() {
		String result = utility.changeDateFormatPattern("01.01.2024", "dd.MM.yyyy", "yyyyMMdd");
		assertEquals("20240101", result);
	}

	@Test
	void testChangeDateFormatPattern_Invalid() {
		String result = utility.changeDateFormatPattern("invalid", "dd.MM.yyyy", "yyyyMMdd");
		assertEquals("invalid", result);
	}

	@Test
	void testFormatTimeToAmPm() {
		String result = utility.formatTimeToAmPm("13:30");
		assertTrue(result.contains("PM"));
	}

	@Test
	void testConvertDateFormat() {
		String result = utility.convertDateFormat("01.01.2024");
		assertEquals("20240101", result);
	}

	@Test
	void testConvertFileToMultipartFile() throws Exception {
		File file = File.createTempFile("multi", ".txt");
		FileUtils.writeStringToFile(file, "data", StandardCharsets.UTF_8);

		assertNotNull(utility.convertFileToMultipartFile(file));
	}

	@Test
	void testDecodeAndSaveFile() throws Exception {
		File encoded = File.createTempFile("encoded", ".txt");
		String base64 = Base64.getEncoder().encodeToString("data".getBytes());
		FileUtils.writeStringToFile(encoded, base64, StandardCharsets.UTF_8);

		File result = utility.decodeAndSaveFile(encoded, tempDir.getAbsolutePath(), "out");

		assertNotNull(result);
	}

	@Test
	void testDeleteS3File() throws Exception {
		doNothing().when(restTemplate).delete(any(java.net.URI.class));
		utility.deleteS3File("a", "b", "r", "bucket", "sub", "file.txt");
		verify(restTemplate).delete(any(java.net.URI.class));
	}

	@Test
	void testGetUnzippedFile() throws Exception {
		File file = File.createTempFile("zip", ".zip");
		when(zip4jUtility.decompressWithPassword(any(), any(), any(), any(), any(), any())).thenReturn(file);

		File result = utility.getUnzippedFile(file, "orig", "attach", "ext", "pass", tempDir.getAbsolutePath());

		assertNotNull(result);
	}

	@Test
	void testTemplateReplacersUser() {
		UserDetailsResp resp = new UserDetailsResp();
		resp.setName("John");
		resp.setEmailId("john@test.com");

		Map<String, String> map = new HashMap<>();
		Map<String, String> result = utility.templateReplacers(map, resp);

		assertEquals("John", result.get("{Name}"));
	}

	@Test
	void testAprvlStatusReplacer_allBranches() {

		Utility spyUtility = Mockito.spy(utility);

		String htmlTemplate = "<html>" + "{APPROVAL_STATUS}" + "{SUBMITTEDBY}" + "{SUBMITTED_BYDATE}" + "{ROW_START}"
				+ "<tr><td>{APPROVED_BY}</td><td>{APPROVED_DATE}</td></tr>" + "{ROW_END}" + "</html>";

		// ----- ActionForm -----
		ActionForm af = new ActionForm();
		af.setFundStatusName("Approved");
		af.setInitiatedByName("John");
		af.setInitiatedOn("03.05.2026 10:00");

		List<ActionForm> actionFormList = new ArrayList<>();
		actionFormList.add(af);

		// ----- Approval Status List -----
		List<GetActionFormApprovalStatusResp> approvalList = new ArrayList<>();

		GetActionFormApprovalStatusResp ap1 = new GetActionFormApprovalStatusResp();
		ap1.setApproverName("Manager");
		ap1.setAprvStatusAbbrev("AP");
		ap1.setStatusUpdatedOn("2026-03-05 10:10:10");

		GetActionFormApprovalStatusResp ap2 = new GetActionFormApprovalStatusResp();
		ap2.setApproverName("Director");
		ap2.setAprvStatusAbbrev("RJ");
		ap2.setApprovalStatus("Rejected");

		GetActionFormApprovalStatusResp ap3 = new GetActionFormApprovalStatusResp();
		ap3.setApproverName("Admin");
		ap3.setAprvStatusAbbrev("AP");
		ap3.setStatusUpdatedOn("2026-03-06 12:12:12");

		approvalList.add(ap1);
		approvalList.add(ap2);
		approvalList.add(ap3);

		// Mock date formatter
		doReturn("03/05/2026 10:00:00").when(spyUtility).changeDateFormatPattern(anyString(), anyString(), anyString());

		String result = spyUtility.aprvlStatusReplacer(htmlTemplate, approvalList, actionFormList);

		assertNotNull(result);
	}

	@Test
	void testAprvlStatusReplacer_exception() {

		assertThrows(FormApprovalException.class, () -> {
			utility.aprvlStatusReplacer(null, null, null);
		});
	}

	@Test
	void testHeaderReplacer_success() {

		Utility spyUtility = Mockito.spy(utility);

		String html = "{ORIGINATED_BY}{CATEGORY}{TITLE}{REQUEST_ID}{RATIONALE}{RECOMMENDATION}";

		ActionForm af = new ActionForm();
		af.setOrganisedByName("Dept A");
		af.setResolutionTypeName("Category A");
		af.setFormTitle("Test Title");
		af.setFormNo(123L);
		af.setRationale("Test Rationale");
		af.setRecommendation("Test Recommendation");

		List<ActionForm> formInfoList = new ArrayList<>();
		formInfoList.add(af);

		Mockito.doReturn("resultHtml").when(spyUtility).replaceString(anyMap(), eq(html));

		String result = spyUtility.headerReplacer(html, formInfoList);

		assertEquals("resultHtml", result);
	}

	@Test
	void testHeaderReplacer_sqlException() throws Exception {

		Utility spyUtility = Mockito.spy(utility);

		String html = "{ORIGINATED_BY}";

		ActionForm af = new ActionForm();
		af.setOrganisedByName("Dept A");

		List<ActionForm> formInfoList = new ArrayList<>();
		formInfoList.add(af);

		Mockito.doThrow(new SQLException("DB error")).when(spyUtility).replaceString(anyMap(), anyString());

		assertThrows(FormApprovalException.class, () -> {
			spyUtility.headerReplacer(html, formInfoList);
		});
	}

	@Test
	void testMainTemplReplacer_success(@TempDir Path tempDir) throws Exception {

		Utility spyUtility = Mockito.spy(utility);

		File file = new File(tempDir.toFile(), "template.html");
		String html = "{FILE_NAME}-{PDF_HEADER}-{REQUEST_ID}";
		Files.write(file.toPath(), html.getBytes());

		ActionForm af = new ActionForm();
		af.setPdfHeader("HEADER");
		af.setFormNo(100L);

		List<ActionForm> list = new ArrayList<>();
		list.add(af);

		Mockito.doReturn("FINAL_HTML").when(spyUtility).replaceString(anyMap(), eq(html));

		String result = spyUtility.mainTemplReplacer(file.getAbsolutePath(), list, "file.pdf");

		assertEquals("FINAL_HTML", result);
	}

	@Test
	void testMainTemplReplacer_exception() {

		assertThrows(FormApprovalException.class, () -> {
			utility.mainTemplReplacer("invalid/path/file.html", new ArrayList<>(), "file.pdf");
		});
	}

	@Test
	void testHeaderReplacerPersonnelForm_success(@TempDir Path tempDir) throws Exception {

		Utility spyUtility = Mockito.spy(utility);

		File file = new File(tempDir.toFile(), "template.html");
		String html = "{ORIGINATED_BY}-{CATEGORY}-{TITLE}-{REQUEST_ID}";
		Files.write(file.toPath(), html.getBytes());

		PersonalFormResponse resp = new PersonalFormResponse();
		resp.setInitiatedByName("User");
		resp.setResolutionType("Cat");
		resp.setFormTitle("Title");
		resp.setFormNo(10L);
		resp.setRationale("Rationale");
		resp.setRecommendation("Rec");

		List<PersonalFormResponse> list = new ArrayList<>();
		list.add(resp);

		Mockito.doReturn("HEADER_DONE").when(spyUtility).replaceString(anyMap(), eq(html));

		String result = spyUtility.headerReplacerPersonnelForm(file.getAbsolutePath(), list);

		assertEquals("HEADER_DONE", result);
	}

	@Test
	void testHeaderReplacerPersonnelForm_exception() {

		assertThrows(FormApprovalException.class, () -> {
			utility.headerReplacerPersonnelForm("invalid/file.html", new ArrayList<>());
		});
	}

	@Test
	void testMainTemplReplacerPersonnelForm_success(@TempDir Path tempDir) throws Exception {

		Utility spyUtility = Mockito.spy(utility);

		File file = new File(tempDir.toFile(), "template.html");
		String html = "{FILE_NAME}-{PDF_HEADER}-{REQUEST_ID}";
		Files.write(file.toPath(), html.getBytes());

		PersonalFormResponse resp = new PersonalFormResponse();
		resp.setPdfHeader("HEADER");
		resp.setFormNo(200L);

		List<PersonalFormResponse> list = new ArrayList<>();
		list.add(resp);

		Mockito.doReturn("MAIN_PERSONAL_HTML").when(spyUtility).replaceString(anyMap(), eq(html));

		String result = spyUtility.mainTemplReplacerPersonnelForm(file.getAbsolutePath(), list, "file.pdf");

		assertEquals("MAIN_PERSONAL_HTML", result);
	}

	@Test
	void testGetTheComma() {

		assertEquals("", utility.getTheComma(",", 0));

		String result = utility.getTheComma(",", 5);

		assertEquals(",,,,", result);
	}

	@Test
	void testHtmlReplacerEC_success(@TempDir Path tempDir) throws Exception {

		Utility spyUtility = Mockito.spy(utility);

		File file = new File(tempDir.toFile(), "template.html");

		String html = "{ROW_START}<tr>{FIRST_NAME}-{TOTAL_COMP}</tr>{ROW_END} TOTAL:{TOTAL_NTE}";

		Files.write(file.toPath(), html.getBytes());

		ExtracompDetail ec = new ExtracompDetail();
		ec.setFirstName("John");
		ec.setLastName("Doe");
		ec.setEmpId("E1");
		ec.setPosition("Dev");
		ec.setLocationCode("1");
		ec.setEffStartDt("01.01.2024");
		ec.setEffEndDt("02.01.2024");
		ec.setExHour(10.0);
		ec.setHourlyComp(20.0);
		ec.setTotalComp(200.0);
		ec.setFundingSource("12345");
		ec.setProgramName("Program");
		ec.setCompTypeName("TYPE");
		ec.setCompType("A");

		List<ExtracompDetail> list = new ArrayList<>();
		list.add(ec);

		Map<String, String> configMap = new HashMap<>();
		configMap.put("EXLD_EXC_CTYP", "X");

		Mockito.doReturn(configMap).when(spyUtility).getConfigList("EXLD_EXC_CTYP");

		Mockito.doReturn("ROW").when(spyUtility).replaceString(anyMap(), anyString());

		Mockito.doReturn("01/01/2024").when(spyUtility).changeDateFormatPattern(anyString(), anyString(), anyString());

		String result = spyUtility.htmlReplacerEC(file.getAbsolutePath(), list, null);

		assertTrue(result.contains("$200.00"));
	}

	@Test
	void testHtmlReplacerEC_exception() {

		assertThrows(FormApprovalException.class, () -> {
			utility.htmlReplacerEC("invalid/file.html", new ArrayList<>(), null);
		});
	}

	@Test
	void testConvertHtmlToPdf_success(@TempDir File tempDir) throws Exception {

		Utility spyUtility = Mockito.spy(utility);

		File htmlFile = new File(tempDir, "input.html");
		File pdfFile = new File(tempDir, "output/output.pdf");

		String htmlContent = "<html><body><h1>Hello PDF</h1></body></html>";
		Files.write(htmlFile.toPath(), htmlContent.getBytes(StandardCharsets.UTF_8));

		Mockito.doNothing().when(spyUtility).createDirIfNotExists(any(File.class));
		Mockito.doNothing().when(spyUtility).permitFileOrFolder(any(File.class));

		File result = spyUtility.convertHtmlToPdf(htmlFile.getAbsolutePath(), pdfFile.getAbsolutePath());

		assertNotNull(result);
	}

	@Test
	void testConvertHtmlToPdf_exception() {

		File result = utility.convertHtmlToPdf("invalid/path/input.html", "invalid/output.pdf");

		assertNull(result);
	}

	@Test
	void testGetConfigList_success() throws Exception {

		FormApprovalConfig config1 = new FormApprovalConfig();
		config1.setConfigKey("KEY1");
		config1.setConfigValue("VALUE1");

		FormApprovalConfig config2 = new FormApprovalConfig();
		config2.setConfigKey("KEY2");
		config2.setConfigValue("VALUE2");

		List<FormApprovalConfig> mockList = Arrays.asList(config1, config2);

		when(configRepo.getMgmtConfigValuesByKey("TEST")).thenReturn(mockList);

		Map<String, String> result = utility.getConfigList("TEST");

		assertEquals(2, result.size());
		assertEquals("VALUE1", result.get("KEY1"));
		assertEquals("VALUE2", result.get("KEY2"));
	}

	@Test
	void testFormatAccountNumber_success() {

		Utility spyUtility = Mockito.spy(utility);

		String accountNo = "123456789012345";

		String result = spyUtility.formatAccountNumber(accountNo);

		assertNotNull(result);
	}

	@Test
	void testFormatAccountNumber_null() {

		Utility spyUtility = Mockito.spy(utility);

		String result = spyUtility.formatAccountNumber(null);

		assertNull(result);
	}

	@Test
	void testFormatAccountNumber_empty() {

		Utility spyUtility = Mockito.spy(utility);

		String result = spyUtility.formatAccountNumber("");

		assertEquals("", result);
	}

	@Test
	void testFormatAccountNumber_withHyphen() {

		Utility spyUtility = Mockito.spy(utility);

		String accountNo = "123-456-789";

		String result = spyUtility.formatAccountNumber(accountNo);

		assertNotNull(result);
	}

	@Test
	void testActionFormAttachmentReplace_success(@TempDir Path tempDir) throws Exception {

		Utility spyUtility = Mockito.spy(utility);

		File file = new File(tempDir.toFile(), "template.html");

		String html = "<div>{ATTACHMENTS}</div>";

		Files.write(file.toPath(), html.getBytes());

		FileDetails doc = new FileDetails();
		List<FileDetails> list = new ArrayList<>();
		list.add(doc);

		Mockito.doReturn("<div>Yes</div>").when(spyUtility).replaceString(anyMap(), anyString());

		String result = spyUtility.actionFormAttachmentReplace(file.getAbsolutePath(), list);

		assertTrue(result.contains("Yes"));
	}

	@Test
	void testActionFormAttachmentReplace_noAttachments(@TempDir Path tempDir) throws Exception {

		Utility spyUtility = Mockito.spy(utility);

		File file = new File(tempDir.toFile(), "template.html");

		String html = "<div>{ATTACHMENTS}</div>";

		Files.write(file.toPath(), html.getBytes());

		Mockito.doReturn("<div>No</div>").when(spyUtility).replaceString(anyMap(), anyString());

		String result = spyUtility.actionFormAttachmentReplace(file.getAbsolutePath(), null);

		assertTrue(result.contains("No"));
	}

	@Test
	void testActionFormAttachmentReplace_exception() {

		Utility spyUtility = Mockito.spy(utility);

		assertThrows(FormApprovalException.class,
				() -> spyUtility.actionFormAttachmentReplace("invalid/path/template.html", null));
	}

	@Test
	void testFormStatusValueByAbbr_allCases() {
		assertEquals("Rejected", utility.formStatusValueByAbbr("RJ"));
		assertEquals("Finalized", utility.formStatusValueByAbbr("FN"));
		assertEquals("Drafted", utility.formStatusValueByAbbr("DF"));
		assertEquals("", utility.formStatusValueByAbbr("XX"));
	}

	@Test
	void testContainsValue() {
		assertFalse(utility.containsValue(null, "abc"));
		assertTrue(utility.containsValue("hello world", "WORLD"));
		assertFalse(utility.containsValue("hello", "xyz"));
	}

	@Test
	void testFormatAccountNumberWithDot() {
		String result = utility.formatAccountNumberWithDot("1234567890123");
		assertNotNull(result);
		assertTrue(result.contains("."));
	}

	@Test
	void testChangeDateFormatPatternForAf_success() {
		String result = utility.changeDateFormatPatternForAf("01.01.2024", "dd.MM.yyyy", "yyyyMMdd");
		assertEquals("20240101", result);
	}

	@Test
	void testChangeDateFormatPatternForAf_invalid() {
		String result = utility.changeDateFormatPatternForAf("invalid", "dd.MM.yyyy", "yyyyMMdd");
		assertEquals("Error", result);
	}

	@Test
	void testFormatTimeToAmPm_invalid() {
		String result = utility.formatTimeToAmPm("invalid");
		assertEquals("invalid", result);
	}

	@Test
	void testCompareDateYYYYMMDD() {
		assertEquals(1, utility.compareDateYYYYMMDD("2024-01-01", "2024-01-02"));
		assertEquals(2, utility.compareDateYYYYMMDD("2024-01-01", "2024-01-01"));
		assertEquals(-1, utility.compareDateYYYYMMDD("2024-01-03", "2024-01-01"));
	}

	@Test
	void testGetTheComma_edgeCases() {
		assertEquals("", utility.getTheComma(",", 1));
		assertEquals(",", utility.getTheComma(",", 2));
	}

	@Test
	void testPermitFileAndFolder_existingFile() throws Exception {
		File file = File.createTempFile("test", ".txt");
		utility.permitFileAndFolder(file);
		assertTrue(file.exists());
	}

	@Test
	void testGetDocEncPass_success() throws Exception {
		String result = utility.getDocEncPass("123", "456");
		assertNotNull(result);
	}

	@Test
	void testGetDocEncPass_empty() {
		assertThrows(RuntimeException.class, () -> {
			utility.getDocEncPass("123", "456");
		});
	}

	@Test
	void testDecodeAndSaveFile_exception() {
		File file = new File("invalid.txt");
		File result = utility.decodeAndSaveFile(file, tempDir.getAbsolutePath(), "test");
		assertNull(result);
	}

	@Test
	void testResponseDateTime_customPattern() {
		String result = utility.responseDateTime(LocalDateTime.now(), "yyyy-MM-dd");
		assertNotNull(result);
	}

	@Test
	void testAprvlStatusReplacer_nullInputs() {
		assertThrows(FormApprovalException.class, () -> {
			utility.aprvlStatusReplacer("<html></html>", null, null);
		});
	}
}
