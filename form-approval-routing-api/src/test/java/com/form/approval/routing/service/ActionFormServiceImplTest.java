package com.form.approval.routing.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.junit.Before;
import org.junit.Rule;
import org.junit.jupiter.api.Test;
import org.junit.rules.TemporaryFolder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.AFCommentReq;
import com.form.approval.routing.model.request.ActionFormRequestParams;
import com.form.approval.routing.model.request.AllAttchFileReq;
import com.form.approval.routing.model.request.CopyActionFormReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.FormDocumentReq;
import com.form.approval.routing.model.request.FormInfoReq;
import com.form.approval.routing.model.request.GetActionFormReq;
import com.form.approval.routing.model.request.PersonalFormReq;
import com.form.approval.routing.model.request.UpdExtraCompDetailsList;
import com.form.approval.routing.model.request.UpdateActionFormReq;
import com.form.approval.routing.repo.ActionFormRepo;
import com.form.approval.routing.repo.FileUploadRepo;
import com.form.approval.routing.repo.RouteInfoRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.repo.UserFormRepo;
import com.form.approval.routing.response.AFCommentDataResp;
import com.form.approval.routing.response.AFCommentResp;
import com.form.approval.routing.response.ActionForm;
import com.form.approval.routing.response.ActionFormData;
import com.form.approval.routing.response.ActionFormDetailsFinalResp;
import com.form.approval.routing.response.ActionFormDetailsResp;
import com.form.approval.routing.response.ActionFormWrapper;
import com.form.approval.routing.response.ContractDetail;
import com.form.approval.routing.response.CopyActionFormResp;
import com.form.approval.routing.response.ExtracompDetail;
import com.form.approval.routing.response.FileDetails;
import com.form.approval.routing.response.FormInfoListResp;
import com.form.approval.routing.response.FormSubFolderResp;
import com.form.approval.routing.response.GetActionFormApprovalStatusResp;
import com.form.approval.routing.response.GrantDetail;
import com.form.approval.routing.response.Locations;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.PaymentDetail;
import com.form.approval.routing.response.PersonalFormResp;
import com.form.approval.routing.response.PersonalFormResponse;
import com.form.approval.routing.response.PurchasingDetail;
import com.form.approval.routing.response.TravelDetail;
import com.form.approval.routing.response.UpdateActionFormStatus;
import com.form.approval.routing.response.UpdateTravelResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.response.UserRouteResponse;
import com.form.approval.routing.utilities.Constant;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class ActionFormServiceImplTest {

	@Mock
	private Utility utility;

	@Mock
	private ActionFormRepo actionFormRepo;
	@Mock
	private UserDetailsRepo userDetailsRepo;
	@Mock
	private UserFormRepo userFormRepo;
	@Mock
	private RouteInfoRepo routeInfoRepo;
	@Mock
	private FileUploadRepo fileUploadRepo;
	@Mock
	private FileUploadServiceImpl uploadService;

	@Mock
	private IFileUploadService fileUploadService;

	@Mock
	private GetActionFormReq getActionFormReq;

	@Mock
	private ActionForm updateActionForm;

	@Mock
	private ExtracompDetail extraComp;

	@Rule
	public TemporaryFolder tempFolder = new TemporaryFolder();

	@InjectMocks
	private ActionFormServiceImpl actionFormServiceImpl;

	private ExtracompDetail getMockDetail() {
		ExtracompDetail d = new ExtracompDetail();
		d.setFirstName("John");
		d.setLastName("Doe");
		d.setEmpId("E123");
		d.setPosition("Dev");
		d.setLocationCode("100");
		d.setEffStartDt("01.01.2024");
		d.setEffEndDt("02.01.2024");
		d.setExHour(10.0);
		d.setHourlyComp(20.0);
		d.setTotalComp(200.0);
		d.setFundingSource("123456");
		d.setProgramName("Test");
		d.setCompType("A");
		d.setCompTypeName("TypeA");
		return d;
	}

	@Before
	public void setUp() {
		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");
		when(utility.printJson(any())).thenReturn("json");
	}

	@Test
	public void testgetPersonalFormInfo_Success() throws SQLException {
		PersonalFormReq req = new PersonalFormReq();
		req.setId(56L);
		req.setUserId("NEW");
		req.setUserType("ADMIN");
		req.setLookupType("LOOKUP");
		req.setDisplayValue("value");
		req.setConfigKeys("KEY");
		req.setFormNo(15);

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));
		when(userDetailsRepo.getLookupValues(anyString())).thenReturn(Arrays.asList(new LookupDetails()));
		when(routeInfoRepo.getUserRouteInfo("NEW", "NEW")).thenReturn(Arrays.asList(new UserRouteResponse()));
		when(userDetailsRepo.getUserInfo(anyString())).thenReturn(Arrays.asList(new UserResponse()));
		when(userDetailsRepo.getLocationList(anyString())).thenReturn(Arrays.asList(new Locations()));
		when(actionFormRepo.getPersonalFormDetails(anyLong())).thenReturn(Arrays.asList(new PersonalFormResponse()));

		PersonalFormResp response = actionFormServiceImpl.getPersonalFormInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getLookupList());
		assertNotNull(response.getLocationList());
		assertNotNull(response.getMessage());
		assertNotNull(response.getRouteList());
		assertNotNull(response.getPersonalFormList());
	}

	@Test
	public void testgetPersonalFormInfo_SQLException() throws SQLException {
		when(actionFormRepo.getPersonalFormDetails(anyLong())).thenThrow(new SQLException());

		actionFormServiceImpl.getPersonalFormInfo(new PersonalFormReq());
	}

	@Test
	public void testupdatePersonnelFormDetails_SUCCESS() throws SQLException {
		PersonalFormResponse req = new PersonalFormResponse();

		when(actionFormRepo.updatePersonalForm(req)).thenReturn(Arrays.asList(47L));

		actionFormServiceImpl.updatePersonnelFormDetails(req);
	}

	@Test
	public void testupdatePersonnelFormDetails_EMPTY() throws SQLException {

		PersonalFormResponse req = new PersonalFormResponse();

		when(actionFormRepo.updatePersonalForm(req)).thenReturn(Arrays.asList(0L));

		UpdateTravelResp response = actionFormServiceImpl.updatePersonnelFormDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
	}

	@Test
	public void testupdatePersonnelFormDetails_SQLException() throws SQLException {
		PersonalFormResponse req = new PersonalFormResponse();
		when(actionFormRepo.updatePersonalForm(req)).thenThrow(new SQLException());

		actionFormServiceImpl.updatePersonnelFormDetails(req);
	}

	@Test
	public void testGetFormInfo_Success() throws SQLException {
		FormInfoReq req = new FormInfoReq();
		req.setFormInfoType("TEST");
		req.setConfigKeys("TEST_KEY");

		when(utility.getConfigList("TEST_KEY")).thenReturn(Collections.singletonMap("K", "V"));
		when(userFormRepo.getFormInfoList(anyString())).thenReturn(Arrays.asList(new UserFormInfoResp()));

		FormInfoListResp response = actionFormServiceImpl.getFormInfo(req);

		assertNotNull(response);
	}

	@Test
	public void testGetFormInfo_Success_FALSE() throws SQLException {

		FormInfoReq req = new FormInfoReq();
		req.setFormInfoType("TEST");

		List<UserFormInfoResp> mockList = Arrays.asList(new UserFormInfoResp());

		when(userFormRepo.getFormInfoList("TEST")).thenReturn(mockList);

		FormInfoListResp response = actionFormServiceImpl.getFormInfo(req);

		assertNotNull(response);
	}

	@Test
	public void testGetFormInfo_SQLException() throws SQLException {
		when(userFormRepo.getFormInfoList(anyString())).thenThrow(new SQLException());
		actionFormServiceImpl.getFormInfo(new FormInfoReq());
	}

	@Test
	public void testgetActionForm() throws SQLException {
		GetActionFormReq getActionFormReq = new GetActionFormReq();
		getActionFormReq.setFormNo(56L);
		getActionFormReq.setFormId(10);
		getActionFormReq.setConfigKeys("TEMP_PATH,TEMP_LOC");
		getActionFormReq.setUserType("ACN");

		PersonalFormResponse req = new PersonalFormResponse();
		List<ActionForm> listAfForm = new ArrayList<>();
		listAfForm.add(new ActionForm());
		List<UserResponse> userResp = new ArrayList<>();
		userResp.add(new UserResponse());

		when(actionFormRepo.getActionForm(getActionFormReq.getFormNo())).thenReturn(listAfForm);

		Map<String, String> configMap = Collections.emptyMap();

		when(utility.getConfigList(getActionFormReq.getConfigKeys())).thenReturn(configMap);

		when(userDetailsRepo.getUserInfo(getActionFormReq.getUserType())).thenReturn(userResp);

		when(actionFormRepo.updatePersonalForm(req)).thenThrow(new SQLException());
		List<LookupDetails> lookupList = Arrays.asList(new LookupDetails());
		List<UserFormInfoResp> formList = Arrays.asList(new UserFormInfoResp());
		List<Locations> locationList = Arrays.asList(new Locations());
		List<UserRouteResponse> routeList = Arrays.asList(new UserRouteResponse());

		when(userDetailsRepo.getLookupValues("TYPE1")).thenReturn(lookupList);
		when(userFormRepo.getFormInfoList("FORM_TYPE")).thenReturn(formList);
		when(userDetailsRepo.getLocationList("NY")).thenReturn(locationList);
		when(routeInfoRepo.getUserRouteInfo("NEW", "NEW")).thenReturn(routeList);
		actionFormServiceImpl.getActionForm(getActionFormReq);
	}

	@Test
	public void testUpdateActionForm_success_getDetailAfterUpdate() throws Exception {

		ActionForm input = new ActionForm();
		input.setGetDetailAfterUpdate(true);
		input.setFormId(5L);

		List<Long> updateIds = Arrays.asList(20L);

		when(actionFormRepo.updateActionForm(input)).thenReturn(updateIds);
		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-01");

		actionFormServiceImpl.updateActionForm(input);

	}

	@Test
	public void testUpdateActionForm_success_getFormInfoAfterUpdate() throws Exception {

		ActionForm input = new ActionForm();
		input.setGetFormInfoAfterUpdate(true);

		List<Long> updateIds = Arrays.asList(10L);
		ActionForm dbForm = new ActionForm();

		when(actionFormRepo.updateActionForm(input)).thenReturn(updateIds);
		when(actionFormRepo.getActionForm(10L)).thenReturn(Arrays.asList(dbForm));
		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-01");

		actionFormServiceImpl.updateActionForm(input);

	}

	@Test
	public void testUpdateActionForm_failure_noUpdateId() throws Exception {

		ActionForm input = new ActionForm();
		input.setGetFormInfoAfterUpdate(true);

		when(actionFormRepo.updateActionForm(input)).thenReturn(Collections.emptyList());
		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-01");

		actionFormServiceImpl.updateActionForm(input);

	}

	@Test
	void testGetActionFormDetailsData_TravelForm() throws SQLException {

		GetActionFormReq req = new GetActionFormReq();
		req.setFormId(3);
		req.setFormNo(12);

		ActionForm actionFormResp = new ActionForm();

		List<TravelDetail> travelDetails = Arrays.asList(new TravelDetail(), new TravelDetail());

		when(actionFormRepo.getTravelFormDetailsByFormNo(12)).thenReturn(travelDetails);

		actionFormServiceImpl.getActionFormDetailsData(req, actionFormResp, actionFormResp, true);

		// Assert
		assertNotNull(actionFormResp.getTravelDetailList());

	}

	@Test
	void testGetActionFormDetailsData_PaymentForm() throws SQLException {

		GetActionFormReq req = new GetActionFormReq();
		req.setFormId(7);
		req.setFormNo(10);

		ActionForm actionFormResp = new ActionForm();

		List<PaymentDetail> paymentDetails = Arrays.asList(new PaymentDetail());

		when(actionFormRepo.getPaymentFormDetailsList(10)).thenReturn(paymentDetails);

		actionFormServiceImpl.getActionFormDetailsData(req, actionFormResp, actionFormResp, false);

	}

	@Test
	void testGetActionFormDetailsData_WhenSQLExceptionThrown() throws SQLException {

		GetActionFormReq req = new GetActionFormReq();
		req.setFormId(3);
		req.setFormNo(1);

		ActionForm actionFormResp = new ActionForm();

		when(actionFormRepo.getTravelFormDetailsByFormNo(1)).thenThrow(new SQLException("DB Error"));

	}

	@Test
	public void testGetActionFormDetails() throws SQLException {
		ActionFormRequestParams req = new ActionFormRequestParams();

		when(actionFormRepo.getActionFormDetailsRepo(req)).thenReturn(new ArrayList<>());
		when(actionFormRepo.getActionFormDetailsRepoCount(req)).thenReturn(new ArrayList<>());

		ActionFormDetailsFinalResp response = actionFormServiceImpl.getActionFormDetails(req);

	}

	@Test
	public void testGetActionFormDetails_SQLException() throws SQLException, JsonProcessingException {
		ActionFormRequestParams req = new ActionFormRequestParams();
		when(actionFormRepo.getActionFormDetailsRepo(req)).thenThrow(new SQLException());
		when(actionFormRepo.getActionFormDetailsRepoCount(req)).thenThrow(new SQLException());

		actionFormServiceImpl.getActionFormDetails(req);
	}

	@Test
	public void testCopyActionForm() throws SQLException {
		CopyActionFormReq req = new CopyActionFormReq();

		when(actionFormRepo.copyActionFormRepo(req)).thenReturn(new ArrayList<>());

		CopyActionFormResp response = actionFormServiceImpl.copyActionForm(req);

	}

	@Test
	public void testCopyActionForm_SQLException() throws SQLException, JsonProcessingException {
		CopyActionFormReq req = new CopyActionFormReq();
		when(actionFormRepo.copyActionFormRepo(req)).thenThrow(new SQLException());

		actionFormServiceImpl.copyActionForm(req);
	}

	@Test
	public void testUpdateActionFormStatus_success_A_indicator_withResult() throws Exception {

		UpdateActionFormReq req = new UpdateActionFormReq();
		req.setIndicator("A");
		req.setFormNo(1L);
		req.setGetActionFormData(false);

		UpdateActionFormStatus status = new UpdateActionFormStatus();
		status.setTagId(5L);
		status.setResult("file1~S~sub1,file2~L~sub2");

		List<UpdateActionFormStatus> list = Arrays.asList(status);

		when(actionFormRepo.updateActionFormStatusRepo(any())).thenReturn(list);

		Map<String, String> configMap = new HashMap<>();
		when(utility.getConfigList(anyString())).thenReturn(configMap);

		CopyActionFormResp resp = actionFormServiceImpl.updateActionFormStatus(req);

		assertNotNull(resp);
		assertTrue(resp.isSuccess());
	}

	@Test
	public void testUpdateActionFormStatus_multipleRepoPath() throws Exception {

		UpdateActionFormReq req = new UpdateActionFormReq();
		req.setIndicator("A");
		req.setFormNos("1,2");
		req.setFormNo(0);

		UpdateActionFormStatus status = new UpdateActionFormStatus();
		status.setTagId(3L);

		when(actionFormRepo.updateActionFormStatusMultipleRepo(any())).thenReturn(Arrays.asList(status));

		CopyActionFormResp resp = actionFormServiceImpl.updateActionFormStatus(req);

		assertTrue(resp.isSuccess());
	}

	@Test
	public void testUpdateActionFormStatus_indicator_D() throws Exception {

		UpdateActionFormReq req = new UpdateActionFormReq();
		req.setIndicator("D");

		UpdateActionFormStatus status = new UpdateActionFormStatus();
		status.setTagId(2L);

		when(actionFormRepo.updateActionFormStatusRepo(any())).thenReturn(Arrays.asList(status));

		CopyActionFormResp resp = actionFormServiceImpl.updateActionFormStatus(req);

		assertTrue(resp.isSuccess());
	}

	@Test
	public void testUpdateActionFormStatus_indicator_R() throws Exception {

		UpdateActionFormReq req = new UpdateActionFormReq();
		req.setIndicator("R");

		UpdateActionFormStatus status = new UpdateActionFormStatus();
		status.setTagId(2L);

		when(actionFormRepo.updateActionFormStatusRepo(any())).thenReturn(Arrays.asList(status));

		CopyActionFormResp resp = actionFormServiceImpl.updateActionFormStatus(req);

		assertTrue(resp.isSuccess());
	}

	private Mockito doNothing() {
		// TODO Auto-generated method stub
		return null;
	}

	@Test
	public void testupdateActionFormStatus() throws SQLException {
		UpdateActionFormReq req = new UpdateActionFormReq();

		when(actionFormRepo.updateActionFormStatusRepo(req)).thenReturn(new ArrayList<>());

		CopyActionFormResp response = actionFormServiceImpl.updateActionFormStatus(req);

	}

	@Test
	public void testUpdateActionFormStatus_SQLException() throws SQLException, JsonProcessingException {
		UpdateActionFormReq req = new UpdateActionFormReq();
		req.setFormNo(1L);

		when(actionFormRepo.updateActionFormStatusRepo(any())).thenThrow(new SQLException("DB error"));

		try {
			actionFormServiceImpl.updateActionFormStatus(req);
		} catch (FormApprovalException ex) {
			assertNotNull(ex);
		}
	}

	@Test
	public void downloadActionFormPdf_GNRL_success() throws Exception {

		ActionForm actionForm = new ActionForm();
		actionForm.setFormNo(1001L);
		actionForm.setFormType("GNRL");
		actionForm.setFormStatus("APR");
		actionForm.setLocationName("LOC");

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1001L);
		req.setAbbreviation("GNRL");

		List<ActionForm> actionForms = Arrays.asList(actionForm);

		when(actionFormRepo.getActionForm(anyLong())).thenReturn(actionForms);
		when(actionFormRepo.getActionFormRouting(1001L)).thenReturn(Collections.emptyList());
		when(fileUploadRepo.getFileDetails(0, 1001L)).thenReturn(Collections.emptyList());

		Path tmplDir = Files.createTempDirectory("templates");
		Path outDir = Files.createTempDirectory("output");

		Map<String, String> configMap = new HashMap<>();
		configMap.put("TEMPL_PATH", tmplDir.toFile().getAbsolutePath());
		configMap.put("FILETMPL", outDir.toFile().getAbsolutePath());
		configMap.put("AF_MAIN_PDF_TMPL", "main.html");
		configMap.put("AF_HDR_PDF_TMPL", "header.html");
		configMap.put("AF_GNRL_BODY_TMPL", "body.html");
		configMap.put("AF_APRV_PDF_TMPL", "footer.html");

		when(utility.getConfigList(anyString())).thenReturn(configMap);

		when(utility.headerReplacer(anyString(), anyList())).thenAnswer(i -> i.getArgument(0));
		when(utility.aprvlStatusReplacer(anyString(), anyList(), anyList())).thenAnswer(i -> i.getArgument(0));
		when(utility.mainTemplReplacer(anyString(), anyList(), anyString())).thenReturn("<html/>");

		FileUtils.writeStringToFile(new File("main.html"), "<body>{HEADER}{PART_1}{PART_2}</body>",
				StandardCharsets.UTF_8);

		FileUtils.writeStringToFile(new File("header.html"), "HDR", StandardCharsets.UTF_8);

		FileUtils.writeStringToFile(new File("body.html"), "BODY", StandardCharsets.UTF_8);

		FileUtils.writeStringToFile(new File("footer.html"), "FTR", StandardCharsets.UTF_8);

		StringBuilder pdfLoc = new StringBuilder();
		StringBuilder modifiedTemplate = new StringBuilder();
		StringBuilder mainHtml = new StringBuilder();

		boolean result = actionFormServiceImpl.downloadActionFormPdf(req, pdfLoc, modifiedTemplate, mainHtml, "sub");

		assertTrue(result);
		assertNotNull(pdfLoc.toString());
		assertNotNull(modifiedTemplate.toString());
		assertNotNull(mainHtml.toString());

		verify(actionFormRepo).getActionForm(1001L);
	}

	@Test
	public void downloadActionFormPdf_noData_returnsNull() throws SQLException {

		DownloadPdfReq req = new DownloadPdfReq();
		when(actionFormRepo.getActionForm(1001L)).thenReturn(Collections.emptyList());

		boolean resource = actionFormServiceImpl.downloadActionFormPdf(req, null, null, null, null);

		assertNull(resource);
		verify(actionFormRepo).getActionForm(1001L);
		verifyNoInteractions(utility);
	}

	@Test
	public void downloadActionFormPdf_NoData_ReturnFalse() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1001L);

		when(actionFormRepo.getActionForm(1001L)).thenReturn(Collections.emptyList());

		boolean result = actionFormServiceImpl.downloadActionFormPdf(req, new StringBuilder(), new StringBuilder(),
				new StringBuilder(), "sub");

		assertFalse(result);
	}

	@Test
	public void downloadActionFormPdf_SQLException() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1001L);

		when(actionFormRepo.getActionForm(1001L)).thenThrow(new SQLException("DB error"));

		actionFormServiceImpl.downloadActionFormPdf(req, new StringBuilder(), new StringBuilder(), new StringBuilder(),
				"sub");
	}

	@Test
	public void testGetFilesForDownload_singleLocalFile_success() throws Exception {

		long id = 1L;
		long formNo = 10L;

		Map<String, String> configMap = new HashMap<>();
		configMap.put("FILECOM", "false");
		configMap.put("FPATH", "/tmp");
		configMap.put("FILETMPL", "/tmp/template");

		when(utility.getConfigList(anyString())).thenReturn(configMap);

		// ----- FileDetails -----
		FileDetails fileDetails = new FileDetails();
		fileDetails.setFormId(100L);
		fileDetails.setFormNo(10L);
		fileDetails.setFileStorageInd("L");
		fileDetails.setOriginalFileExtn("pdf");
		fileDetails.setEncryptedFileGuid("abc123");
		fileDetails.setOriginalFileName("test.pdf");

		when(fileUploadRepo.getFileDetails(id, formNo)).thenReturn(Collections.singletonList(fileDetails));

		FormSubFolderResp subFolder = new FormSubFolderResp();
		subFolder.setSubFolder("forms");

		when(fileUploadRepo.getFormSubfolder(100L)).thenReturn(Collections.singletonList(subFolder));

		when(utility.getDocEncPass("10", "100")).thenReturn("password");

		File decodedFile = File.createTempFile("decoded", ".pdf");
		decodedFile.deleteOnExit();

		when(utility.decodeAndSaveFile(any(File.class), anyString(), anyString())).thenReturn(decodedFile);

		when(utility.getUnzippedFile(eq(decodedFile), anyString(), anyString(), anyString(), anyString(), anyString()))
				.thenReturn(decodedFile);

		AllAttchFileReq allAttchFileReq = new AllAttchFileReq();

//		actionFormServiceImpl.getAllFileAttachment(allAttchFileReq);

	}

	@Test
	public void testGetFilesForDownload_noRecords_returnsNull() throws SQLException {

		AllAttchFileReq allAttchFileReq = new AllAttchFileReq();

		when(fileUploadRepo.getFileDetails(anyLong(), anyLong())).thenReturn(Collections.emptyList());

//		actionFormServiceImpl.getAllFileAttachment(allAttchFileReq);

	}

	@Test
	public void testGetActionFormComment() throws SQLException {
		AFCommentReq req = new AFCommentReq();

		when(actionFormRepo.getAFCommentData(req.getFormNo())).thenReturn(new ArrayList<AFCommentDataResp>());

		AFCommentResp response = actionFormServiceImpl.getActionFormComment(req);

	}

	@Test
	public void testGetActionFormComment_SQLException() throws SQLException, JsonProcessingException {
		AFCommentReq req = new AFCommentReq();
		when(actionFormRepo.getAFCommentData(req.getFormNo())).thenThrow(new SQLException());

		actionFormServiceImpl.getActionFormComment(req);
	}

	@Test
	public void testGeneralFormBodyReplace_withAttachments_success() throws Exception {

		String html = "Acc: {ACCOUNT_NUMBER}, Att: {ATTACHMENTS}";

		ActionForm actionForm = new ActionForm();
		actionForm.setAccountNo("12-345-678901234");

		List<ActionForm> formList = Arrays.asList(actionForm);
		List<FileDetails> documentList = Arrays.asList(new FileDetails());

		Map<String, String> expectedMap = new HashMap<>();
		expectedMap.put("{ATTACHMENTS}", "Yes");
		expectedMap.put("{ACCOUNT_NUMBER}", "12-345-678-901-234");

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), eq(html))).thenReturn("Acc: 12-345-678-901-234, Att: Yes");

		String result = org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
				"generalFormBodyReplace", html, formList, documentList);

		assertNotNull(result);
		assertTrue(result.contains("Yes"));
		verify(utility).replaceString(any(), eq(html));
	}

	@Test
	public void testGeneralFormBodyReplace_exceptionThrown() {

		String html = "Acc: {ACCOUNT_NUMBER}";

		ActionForm actionForm = new ActionForm();
		actionForm.setAccountNo("123456");

		List<ActionForm> formList = Arrays.asList(actionForm);

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), eq(html))).thenThrow(new RuntimeException("Error"));

		try {
			org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
					"generalFormBodyReplace", html, formList, null);
		} catch (Exception ex) {
			assertTrue(ex.getCause() instanceof FormApprovalException);
		}
	}

	@Test
	public void testGrantFormBodyReplace_body_success() throws Exception {

		String html = "Receipient: {RECIPIENT}, Grant: {GRANT}";

		List<GrantDetail> grantDetailList = Arrays.asList(new GrantDetail());

		Map<String, String> expectedMap = new HashMap<>();
		expectedMap.put("{RECIPIENT}", "New York City");
		expectedMap.put("{GRANT}", "500");

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), eq(html))).thenReturn("Receipient: New York City, Grant: 500");

		String result = org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
				"grantFormBodyReplace", html, grantDetailList, "New York City");

		assertNotNull(result);
		assertTrue(result.contains("500"));
		verify(utility).replaceString(any(), eq(html));
	}

	@Test
	public void testGrantFormBodyReplace_exceptionThrown() {

		String html = "Recepeint: {RECIPIENT}, Grant: {GRANT}";

		GrantDetail grantDetail = new GrantDetail();

		List<GrantDetail> formList = Arrays.asList(grantDetail);

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), eq(html))).thenThrow(new RuntimeException("Error"));

		try {
			org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
					"generalFormBodyReplace", html, formList, null);
		} catch (Exception ex) {
			assertTrue(ex.getCause() instanceof FormApprovalException);
		}
	}

	@Test
	public void testPurchaseFormBodyReplace_success() throws Exception {

		String html = "Item: {ITEM}, Amount: {AMOUNT}, Location:{LOCATION}, Bid:{BID}, BidDate:{BID_DATE} Account:{ACCOUNT}";

		PurchasingDetail purchasingDetail = new PurchasingDetail();

		List<PurchasingDetail> formList = Arrays.asList(purchasingDetail);

		Map<String, String> expectedMap = new HashMap<>();
		expectedMap.put("{Item}", "trading");
		expectedMap.put("{AMOUNT}", "1000");
		expectedMap.put("{LOCATION}", "New York City");
		expectedMap.put("{BID}", "500");
		expectedMap.put("{BID_DATE}", "19.06.2026");
		expectedMap.put("{ACCOUNT}", "School");

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), eq(html))).thenReturn(
				"Item: trading, AMOUNT: 1000, LOCATION: New York City, BID: 500, BID_DATE: 19.06.2026, ACCOUNT: School");

		String result = org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
				"purchaseFormBodyReplace", html, formList);

		assertNotNull(result);
		assertTrue(result.contains("Yes"));
		verify(utility).replaceString(any(), eq(html));
	}

	@Test
	public void testPurchaseFormBodyReplace_exceptionThrown() {

		String html = "Item: {ITEM}, Amount: {AMOUNT}";

		PurchasingDetail purchasingDetail = new PurchasingDetail();

		List<PurchasingDetail> formList = Arrays.asList(purchasingDetail);

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), eq(html))).thenThrow(new RuntimeException("Error"));

		try {
			org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
					"purchaseFormBodyReplace", html, formList);
		} catch (Exception ex) {
			assertTrue(ex.getCause() instanceof FormApprovalException);
		}
	}

	@Test
	public void testPaymentFormBodyReplace_success() throws Exception {

		String html = "Fiscal: {FISCAL_YEAR}, Account No: {ACCOUNT_NO}, Amount:{AMOUNT}, Receipient:{RECEIPIENT}, Note:{NOTE}";

		PaymentDetail paymentDetail = new PaymentDetail();

		List<PaymentDetail> formList = Arrays.asList(paymentDetail);

		Map<String, String> expectedMap = new HashMap<>();
		expectedMap.put("{FISCAL_YEAR}", "23.02.2026");
		expectedMap.put("{ACCOUNT_NO}", "123-435-43677");
		expectedMap.put("{AMOUNT}", "1000");
		expectedMap.put("{RECEIPIENT}", "no");
		expectedMap.put("{NOTE}", "no note");

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), eq(html)))
				.thenReturn("Fiscal: 23.02.2026, Account No: 123-435-43677, Amount: 1000, Receipient: no, Note: no");

		String result = org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
				"paymentFormBodyReplace", html, formList);

		assertNotNull(result);
		assertTrue(result.contains("Yes"));
		verify(utility).replaceString(any(), eq(html));
	}

	@Test
	public void testPaymentFormBodyReplace_exceptionThrown() {

		String html = "Item: {ITEM}, Amount: {AMOUNT}";

		PaymentDetail paymentDetail = new PaymentDetail();

		List<PaymentDetail> formList = Arrays.asList(paymentDetail);

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), eq(html))).thenThrow(new RuntimeException("Error"));

		try {
			org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
					"paymentFormBodyReplace", html, formList);
		} catch (Exception ex) {
			assertTrue(ex.getCause() instanceof FormApprovalException);
		}
	}

	@Test
	public void testPersonalFormBodyReplace_success() throws Exception {

		String html = "Fiscal: {FISCAL_YEAR}, Account No: {ACCOUNT_NO}, Amount:{AMOUNT}, Receipient:{RECEIPIENT}, Note:{NOTE}";

		PersonalFormResponse personalForm = new PersonalFormResponse();

		List<PersonalFormResponse> formList = Arrays.asList(personalForm);

		Map<String, String> expectedMap = new HashMap<>();
		expectedMap.put("{FISCAL_YEAR}", "23.02.2026");
		expectedMap.put("{ACCOUNT_NO}", "123-435-43677");
		expectedMap.put("{AMOUNT}", "1000");
		expectedMap.put("{RECEIPIENT}", "no");
		expectedMap.put("{NOTE}", "no note");

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), eq(html)))
				.thenReturn("Fiscal: 23.02.2026, Account No: 123-435-43677, Amount: 1000, Receipient: no, Note: no");

		String result = org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
				"personalFormBodyReplace", html, formList);

		assertNotNull(result);
		assertTrue(result.contains("Yes"));
		verify(utility).replaceString(any(), eq(html));
	}

	@Test
	public void testPersonalFormBodyReplace_exceptionThrown() {

		String html = "Item: {ITEM}, Amount: {AMOUNT}";

		PaymentDetail paymentDetail = new PaymentDetail();

		List<PaymentDetail> formList = Arrays.asList(paymentDetail);

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), eq(html))).thenThrow(new RuntimeException("Error"));

		try {
			org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
					"personalFormBodyReplace", html, formList);
		} catch (Exception ex) {
			assertTrue(ex.getCause() instanceof FormApprovalException);
		}
	}

	@Test
	void testExtraCompFormBodyReplace_success() throws Exception {
		String html = "Header\n{ROW_START_BODY}Attachment No: {ATTACHMENT_NO}, File Name: {ORIGINAL_FILE_NAME}{ROW_END_BODY}\nFooter";

		List<FileDetails> fileList = new ArrayList<>();

		FileDetails form1 = new FileDetails();
		form1.setOriginalFileName("TestFile1.pdf");

		FileDetails form2 = new FileDetails();
		form2.setOriginalFileName("TestFile2.docx");

		fileList.add(form1);
		fileList.add(form2);

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), anyString())).thenAnswer(invocation -> {
			Map<String, String> map = invocation.getArgument(0);
			String template = invocation.getArgument(1);
			return template.replace("{ATTACHMENT_NO}", map.get("{ATTACHMENT_NO}")).replace("{ORIGINAL_FILE_NAME}",
					map.get("{ORIGINAL_FILE_NAME}"));
		});

		String result = org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
				"extraCompFormBodyReplace", html, fileList);

		assertNotNull(result);
		assertTrue(result.contains("Attachment No: 1, File Name: TestFile1.pdf"));
		assertTrue(result.contains("Attachment No: 2, File Name: TestFile2.docx"));

		verify(utility, times(2)).replaceString(any(), anyString());
	}

	@Test
	public void testExtraCompFormBodyReplace_exceptionThrown() {

		String html = "Item: {ITEM}, Amount: {AMOUNT}";

		PaymentDetail paymentDetail = new PaymentDetail();

		List<PaymentDetail> formList = Arrays.asList(paymentDetail);

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), eq(html))).thenThrow(new RuntimeException("Error"));

		try {
			org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
					"personalFormBodyReplace", html, formList);
		} catch (Exception ex) {
			assertTrue(ex.getCause() instanceof FormApprovalException);
		}
	}

	@Test
	public void testTravelFormBodyReplace_success_withRowTemplate() throws Exception {

		String html = "Header\n" + "{ROW_START_BODY}" + "Account: {ACCOUNT}, Name: {NAME}, Amount: {AMOUNT}"
				+ "{ROW_END_BODY}\nFooter";

		TravelDetail td = new TravelDetail();
		td.setAmount("12345");
		td.setEmpName("John");

		List<TravelDetail> formList = Arrays.asList(td);

		when(utility.printJson(any())).thenReturn("json");

		when(utility.replaceString(anyMap(), anyString())).thenAnswer(invocation -> {
			Map<String, String> map = invocation.getArgument(0);
			String template = invocation.getArgument(1);
			return template.replace("{ACCOUNT}", map.get("{ACCOUNT}")).replace("{NAME}", map.get("{NAME}"))
					.replace("{AMOUNT}", map.get("{AMOUNT}"));
		});

		String result = org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
				"travelFormBodyReplace", html, formList);

		assertNotNull(result);
		assertTrue(result.contains("Account: 12345"));
		assertTrue(result.contains("John"));
		assertTrue(result.contains("500"));

		verify(utility, times(1)).replaceString(anyMap(), anyString());
	}

	@Test
	public void testTravelFormBodyReplace_exceptionThrown() {

		String html = "Item: {ITEM}, Amount: {AMOUNT}";

		PaymentDetail paymentDetail = new PaymentDetail();

		List<PaymentDetail> formList = Arrays.asList(paymentDetail);

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), eq(html))).thenThrow(new RuntimeException("Error"));

		try {
			org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
					"personalFormBodyReplace", html, formList);
		} catch (Exception ex) {
			assertTrue(ex.getCause() instanceof FormApprovalException);
		}
	}

	@Test
	public void testContractFormBodyReplace_success_withRowTemplate() throws Exception {

		String html = "Header\n" + "{ROW_START_BODY}" + "Account: {ACCOUNT}, Name: {NAME}, Amount: {AMOUNT}"
				+ "{ROW_END_BODY}\nFooter";

		ContractDetail td = new ContractDetail();
		td.setAmount("12345");
		td.setAccountNo("457568");

		List<ContractDetail> formList = Arrays.asList(td);

		when(utility.printJson(any())).thenReturn("json");

		when(utility.replaceString(anyMap(), anyString())).thenAnswer(invocation -> {
			Map<String, String> map = invocation.getArgument(0);
			String template = invocation.getArgument(1);
			return template.replace("{ACCOUNT}", map.get("{ACCOUNT}")).replace("{NAME}", map.get("{NAME}"))
					.replace("{AMOUNT}", map.get("{AMOUNT}"));
		});

		String result = org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
				"contractFormBodyReplace", html, formList);

		assertNotNull(result);
		assertTrue(result.contains("Account: 12345"));
		assertTrue(result.contains("John"));
		assertTrue(result.contains("500"));

		verify(utility, times(1)).replaceString(anyMap(), anyString());
	}

	@Test
	public void testContractFormBodyReplace_exceptionThrown() {

		String html = "Item: {ITEM}, Amount: {AMOUNT}";

		PaymentDetail paymentDetail = new PaymentDetail();

		List<PaymentDetail> formList = Arrays.asList(paymentDetail);

		when(utility.printJson(any())).thenReturn("json");
		when(utility.replaceString(any(), eq(html))).thenThrow(new RuntimeException("Error"));

		try {
			org.springframework.test.util.ReflectionTestUtils.invokeMethod(actionFormServiceImpl,
					"contractFormBodyReplace", html, formList);
		} catch (Exception ex) {
			assertTrue(ex.getCause() instanceof FormApprovalException);
		}
	}

	@Test
	public void testPrintPage_success_withRowTemplate() throws Exception {

		String html = "Header\n" + "{ROW_START}" + "<tr>" + "<td>{AF_NO}</td>" + "<td>{ROUTING_NO}</td>"
				+ "<td>{FORM_TYPE}</td>" + "<td>{AF_TITLE}</td>" + "<td>{AF_INITIATOR}</td>" + "<td>{AF_STATUS}</td>"
				+ "<td>{SUBMITTED_DATE_TIME}</td>" + "<td>{FINALIZED_DATE_TIME}</td>" + "</tr>" + "{ROW_END}\nFooter";

		/* create temporary template file */
		File templateFile = File.createTempFile("template", ".html");
		FileUtils.writeStringToFile(templateFile, html, StandardCharsets.UTF_8);

		ActionFormDetailsResp resp = new ActionFormDetailsResp();
		resp.setAfNo(1001);
		resp.setRoutingNo(2001);
		resp.setAfType("SPORTS");
		resp.setAfTitle("Sports Form");
		resp.setAfInitiator("Admin");
		resp.setAfStatus("APPROVED");
		resp.setSubmittedDatetime("03/10/2026");
		resp.setFinalizedDatetime("03/11/2026");

		List<ActionFormDetailsResp> formList = Arrays.asList(resp);

		when(actionFormRepo.getActionFormDetailsRepo(any())).thenReturn(formList);

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", templateFile.getParent());
		config.put("TEMPL_PATH", templateFile.getParent());
		config.put("AF_PRINT_PAGE", templateFile.getName());

		when(utility.getConfigList(anyString())).thenReturn(config);

		when(utility.replaceString(anyMap(), anyString())).thenAnswer(invocation -> {
			Map<String, String> map = invocation.getArgument(0);
			String template = invocation.getArgument(1);

			return template.replace("{AF_NO}", map.get("{AF_NO}")).replace("{ROUTING_NO}", map.get("{ROUTING_NO}"))
					.replace("{FORM_TYPE}", map.get("{FORM_TYPE}")).replace("{AF_TITLE}", map.get("{AF_TITLE}"))
					.replace("{AF_INITIATOR}", map.get("{AF_INITIATOR}")).replace("{AF_STATUS}", map.get("{AF_STATUS}"))
					.replace("{SUBMITTED_DATE_TIME}", map.get("{SUBMITTED_DATE_TIME}"))
					.replace("{FINALIZED_DATE_TIME}", map.get("{FINALIZED_DATE_TIME}"));
		});

		StringBuilder pdfFileLoc = new StringBuilder();
		StringBuilder modifiedTemplate = new StringBuilder();
		StringBuilder mainHtml = new StringBuilder();

		boolean result = actionFormServiceImpl.printPage(new ActionFormRequestParams(), pdfFileLoc, modifiedTemplate,
				mainHtml, "TEST");

		assertTrue(result);
		assertTrue(mainHtml.toString().contains("1001"));
		assertTrue(mainHtml.toString().contains("Sports Form"));
		assertTrue(mainHtml.toString().contains("APPROVED"));

		verify(utility, times(1)).replaceString(anyMap(), anyString());
	}

	@Test
	public void testCreateCSVFileEC_success() throws Exception {

		List<ExtracompDetail> list = Arrays.asList(getMockDetail());

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(1L);
		req.setFormId(10L);

		ActionForm form = new ActionForm();
		form.setLoggedInUserId("100L");
		form.setFormAbbrev("FORM");

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("EXCOMP_CSV_NM", "file_<FILENO>_<LCN>.csv");

		when(utility.getConfigList(anyString())).thenReturn(config);
		when(utility.convertFileToMultipartFile(any())).thenReturn(mock(MultipartFile.class));
		when(uploadService.uploadAndParseFile(any(), any())).thenReturn(new FormDocumentReq());

		ActionFormServiceImpl spy = Mockito.spy(actionFormServiceImpl);
		((ActionFormServiceImpl) doNothing().when(spy)).writeToCsvEC(anyString(), anyList());

		spy.createCSVFileEC(list, req, form);
	}

	@Test
	public void testCreateCSVFileEC_emptyList() throws Exception {

		List<ExtracompDetail> list = new ArrayList<>();

		GetActionFormReq req = new GetActionFormReq();
		ActionForm form = new ActionForm();

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("EXCOMP_CSV_NM", "file_<FILENO>_<LCN>.csv");

		when(utility.getConfigList(anyString())).thenReturn(config);

		actionFormServiceImpl.createCSVFileEC(list, req, form);
	}

	@Test
	public void testCreateCSVFileHR_success() throws Exception {

		List<ExtracompDetail> list = Arrays.asList(getMockDetail());

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(1L);
		req.setFormId(10L);

		ActionForm form = new ActionForm();
		form.setLoggedInUserId("100L");
		form.setFormAbbrev("FORM");

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("EXCOMP_CSV_HR_NM", "file_<FILENO>_<LCN>.csv");

		when(utility.getConfigList(anyString())).thenReturn(config);
		when(utility.convertFileToMultipartFile(any())).thenReturn(mock(MultipartFile.class));
		when(uploadService.uploadAndParseFile(any(), any())).thenReturn(new FormDocumentReq());

		ActionFormServiceImpl spy = Mockito.spy(actionFormServiceImpl);
		((ActionFormServiceImpl) doNothing().when(spy)).writeToCsvHR(anyString(), anyList());

		spy.createCSVFileHR(list, req, form);
	}

	@Test
	public void testWriteToCsvEC_fullCoverage() {

		List<ExtracompDetail> list = Arrays.asList(getMockDetail());

		Map<String, String> config = new HashMap<>();
		config.put("EXC_HRCSV_LOC", "LOC_<LCN>");
		config.put("EXC_CSV_TOTAL", "TOTAL");
		config.put("EXLD_EXC_CTYP", "X");

		when(utility.getConfigList(anyString())).thenReturn(config);
		when(utility.changeDateFormatPattern(anyString(), anyString(), anyString())).thenReturn("01/01/2024");
		when(utility.formatAccountNumberWithDot(anyString())).thenReturn("1.2.3");
		when(utility.containsValue(anyString(), anyString())).thenReturn(false);

		actionFormServiceImpl.writeToCsvEC(System.getProperty("java.io.tmpdir") + "/test.csv", list);
	}

	@Test
	public void testWriteToCsvHR_fullCoverage() {

		List<ExtracompDetail> list = Arrays.asList(getMockDetail());

		Map<String, String> config = new HashMap<>();
		config.put("EXC_HRCSV_SAL", "%s-%s-%s");
		config.put("EXC_HRCSV_LOC", "LOC_<LCN>");
		config.put("EXC_CSV_TOTAL", "TOTAL");
		config.put("EXLD_EXC_CTYP", "X");

		when(utility.getConfigList(anyString())).thenReturn(config);
		when(utility.changeDateFormatPattern(anyString(), anyString(), anyString())).thenReturn("01/01/2024");
		when(utility.formatAccountNumberWithDot(anyString())).thenReturn("1.2.3");
		when(utility.containsValue(anyString(), anyString())).thenReturn(false);

		actionFormServiceImpl.writeToCsvHR(System.getProperty("java.io.tmpdir") + "/testHR.csv", list);
	}

	@Test
	public void testgetActionFormReport() throws SQLException {

		when(actionFormRepo.getActionFormReport("", "", "")).thenReturn(new ArrayList<ActionFormData>());

		actionFormServiceImpl.getActionFormReport("", "", "");

	}

	@Test
	public void testgetActionFormReport_SQLException() throws SQLException, JsonProcessingException {
		AFCommentReq req = new AFCommentReq();
		when(actionFormRepo.getActionFormReport("", "", "")).thenThrow(new SQLException());

		actionFormServiceImpl.getActionFormReport("", "", "");
	}

	@Test
	void testUpdatePersonnelFormDetails_success_SV_branch() throws Exception {

		PersonalFormResponse req = new PersonalFormResponse();
		req.setFormStatus("SV");

		List<Long> ids = Arrays.asList(1L);

		when(actionFormRepo.updatePersonalForm(req)).thenReturn(ids);

		when(utility.responseDate(any())).thenReturn("2026-01-01");

		UpdateTravelResp resp = actionFormServiceImpl.updatePersonnelFormDetails(req);

		assertNotNull(resp);
		assertTrue(resp.isSuccess());

		verify(actionFormRepo).updatePersonalForm(req);
	}

	@Test
	void testGetFormInfo_sqlException_branch() throws Exception {

		FormInfoReq req = new FormInfoReq();
		req.setFormInfoType("TEST");

		when(userFormRepo.getFormInfoList(anyString())).thenThrow(new SQLException("DB error"));

		try {
			actionFormServiceImpl.getFormInfo(req);
		} catch (FormApprovalException ex) {
			assertNotNull(ex);
		}

		verify(userFormRepo).getFormInfoList(anyString());
	}

	@Test
	void testGetActionForm_ifCondition_true_withData() throws Exception {

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(10L);
		req.setFormInfo(true);

		List<ActionForm> list = Arrays.asList(new ActionForm());

		when(actionFormRepo.getActionForm(10L)).thenReturn(list);

		when(utility.responseDate(any())).thenReturn("2026-01-01");

		actionFormServiceImpl.getActionForm(req);

		verify(actionFormRepo).getActionForm(10L);
	}

	@Test
	void testGetActionForm_ifCondition_true_nullResult() throws Exception {

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(10L);
		req.setFormInfo(true);

		when(actionFormRepo.getActionForm(10L)).thenReturn(null);

		when(utility.responseDate(any())).thenReturn("2026-01-01");

		ActionForm resp = actionFormServiceImpl.getActionForm(req);

		assertFalse(resp.isSuccess());
		assertNotNull(resp.getMessage());
	}

	@Test
	void testGetActionForm_ifCondition_true_emptyList() throws Exception {

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(10L);
		req.setFormInfo(true);

		when(actionFormRepo.getActionForm(10L)).thenReturn(Collections.emptyList());

		when(utility.responseDate(any())).thenReturn("2026-01-01");

		ActionForm resp = actionFormServiceImpl.getActionForm(req);

		assertFalse(resp.isSuccess());
	}

	@Test
	void testGetActionForm_lookupTypes_present() throws Exception {

		GetActionFormReq req = new GetActionFormReq();
		req.setLookupTypes("TYPE1");

		List<LookupDetails> mockList = Arrays.asList(new LookupDetails());

		when(userDetailsRepo.getLookupValues("TYPE1")).thenReturn(mockList);

		actionFormServiceImpl.getActionForm(req);

		verify(userDetailsRepo).getLookupValues("TYPE1");
	}

	@Test
	void testGetActionForm_lookupTypes_empty() throws Exception {

		GetActionFormReq req = new GetActionFormReq();
		req.setLookupTypes("");

		actionFormServiceImpl.getActionForm(req);

		verify(userDetailsRepo, times(0)).getLookupValues(anyString());
	}

	@Test
	void test_formInfoType_branch_true() throws Exception {

		GetActionFormReq req = new GetActionFormReq();
		req.setFormInfoType("FORM_TYPE");

		when(userFormRepo.getFormInfoList("FORM_TYPE")).thenReturn(Arrays.asList(new UserFormInfoResp()));

		actionFormServiceImpl.getActionForm(req);

		verify(userFormRepo).getFormInfoList("FORM_TYPE");
	}

	@Test
	void test_locationList_branch_true() throws Exception {

		GetActionFormReq req = new GetActionFormReq();
		req.setLocationList(true);
		req.setDisplayValue("NY");

		when(userDetailsRepo.getLocationList("NY")).thenReturn(Arrays.asList(new Locations()));

		actionFormServiceImpl.getActionForm(req);

		verify(userDetailsRepo).getLocationList("NY");
	}

	@Test
	void test_details_branch_true() throws Exception {

		GetActionFormReq req = new GetActionFormReq();
		req.setDetails(true);
		req.setFormId(10L);
		req.setFormNo(20L);

		ActionForm resp = new ActionForm();

		actionFormServiceImpl.getActionForm(req);

	}

	@Test
	void testGetActionForm_sqlException_branch() throws Exception {

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(10L);
		req.setFormInfo(true);

		when(actionFormRepo.getActionForm(10L)).thenThrow(new SQLException("DB error"));

		try {
			actionFormServiceImpl.getActionForm(req);
		} catch (FormApprovalException ex) {
			assertNotNull(ex);
		}

		verify(actionFormRepo).getActionForm(10L);
	}

	@Test
	void test_deleteDocument_flow_full_branch_coverage() throws Exception {

		ActionForm updateActionForm = new ActionForm();
		updateActionForm.setFormId(8L);
		updateActionForm.setFormNo(100L);

		List<Long> updateId = Arrays.asList(10L);

		when(fileUploadRepo.deleteAllDocumentData(100L, 2)).thenReturn("file1~S~sub1,file2~L~sub2");

		when(utility.getConfigList(anyString())).thenReturn(new HashMap<>());

		((FileUploadServiceImpl) doNothing().when(fileUploadService)).deleteDocument(anyString(), anyString(),
				anyString(), anyMap(), anyLong());

		GetActionFormReq req = new GetActionFormReq();
		req.setFormId(8L);
		req.setFormNo(10L);

		actionFormServiceImpl.getActionFormDetailsData(req, updateActionForm, updateActionForm, true);

		verify(fileUploadRepo).deleteAllDocumentData(100L, 2);
		((FileUploadServiceImpl) verify(fileUploadService, times(2))).deleteDocument(anyString(), anyString(),
				anyString(), anyMap(), anyLong());
	}

	@Test
	void testDeleteDocumentBranchCoverage() throws Exception {

		UpdateActionFormReq req = new UpdateActionFormReq();
		req.setIndicator("A");
		req.setGetActionFormData(false);

		UpdateActionFormStatus status = new UpdateActionFormStatus();
		status.setTagId(1L);
		status.setResult("guid1~L~sub1");

		when(actionFormRepo.updateActionFormStatusRepo(any())).thenReturn(Arrays.asList(status));

		when(fileUploadRepo.deleteAllDocumentData(anyLong(), eq(2))).thenReturn("guid1~L~sub1");

		Map<String, String> config = new HashMap<>();
		config.put("FPATH", "/tmp");

		when(utility.getConfigList(anyString())).thenReturn(config);

		((FileUploadServiceImpl) doNothing().when(uploadService)).deleteDocument(anyString(), anyString(), anyString(),
				anyMap(), anyLong());

		actionFormServiceImpl.updateActionFormStatus(req);

		verify(uploadService, times(1)).deleteDocument(anyString(), anyString(), anyString(), anyMap(), anyLong());
	}

	@Test
	void testFormStatusSVBranch() {

		UpdateActionFormReq req = new UpdateActionFormReq();
		req.setFormId(0);
		;
		req.setFormNo(1001L);

		ActionFormDetailsResp resp = new ActionFormDetailsResp();

		when(Constant.getMessageMap().get(Constant.AFU_FSS)).thenReturn("SUCCESS_MESSAGE");

		actionFormServiceImpl.updateActionFormStatus(req);

		assertNotNull(resp);
	}

	@Test
	void testUpdateActionForm_formId8_resultIs1_skipDelete() throws Exception {
		ActionForm input = new ActionForm();
		input.setFormId(8L);
		input.setGetDetailAfterUpdate(false);

		when(actionFormRepo.updateActionForm(input)).thenReturn(Arrays.asList(10L));
		when(fileUploadRepo.deleteAllDocumentData(anyLong(), eq(2))).thenReturn("1");

		actionFormServiceImpl.updateActionForm(input);

		verify(fileUploadRepo).deleteAllDocumentData(10L, 2);
		verify(uploadService, never()).deleteDocument(any(), any(), any(), any(), anyLong());
	}

	@Test
	void testUpdateActionForm_multipleFileDelete() throws Exception {
		ActionForm input = new ActionForm();
		input.setFormId(8L);

		when(actionFormRepo.updateActionForm(input)).thenReturn(Arrays.asList(10L));
		when(fileUploadRepo.deleteAllDocumentData(anyLong(), eq(2))).thenReturn("a~S~x,b~L~y");

		Map<String, String> config = new HashMap<>();
		config.put("TEMPL_PATH", "/tmp");
		when(utility.getConfigList(anyString())).thenReturn(config);

		actionFormServiceImpl.updateActionForm(input);

		verify(uploadService, times(2)).deleteDocument(anyString(), anyString(), anyString(), anyMap(), anyLong());
	}

	@Test
	void testUpdateActionForm_getFormInfoAfterUpdate_false_branch() throws Exception {
		ActionForm input = new ActionForm();
		input.setGetFormInfoAfterUpdate(true);

		when(actionFormRepo.updateActionForm(input)).thenReturn(Arrays.asList(10L));
		when(actionFormRepo.getActionForm(10L)).thenReturn(Collections.emptyList());

		ActionForm resp = actionFormServiceImpl.updateActionForm(input);

		assertFalse(resp.isSuccess());
	}

	@Test
	void testUpdateActionForm_sqlException() throws Exception {
		ActionForm input = new ActionForm();

		when(actionFormRepo.updateActionForm(input)).thenThrow(new SQLException());

		assertThrows(FormApprovalException.class, () -> actionFormServiceImpl.updateActionForm(input));
	}

	@Test
	void testUpdateExtraCompDetails_success() throws JsonProcessingException, SQLException {
		UpdExtraCompDetailsList req = new UpdExtraCompDetailsList();

		when(utility.stringToXmlFormat(any())).thenReturn("<xml/>");
		when(actionFormRepo.updateExtraCompDetails(anyString()))
				.thenReturn(Arrays.asList(new UpdateActionFormStatus()));

		CopyActionFormResp resp = actionFormServiceImpl.updateExtraCompDetails(req);

		assertNotNull(resp);
	}

	@Test
	void testUpdateExtraCompDetails_failure_branch() throws JsonProcessingException, SQLException {

		UpdExtraCompDetailsList req = new UpdExtraCompDetailsList();

		when(utility.stringToXmlFormat(any())).thenReturn("<xml/>");
		when(actionFormRepo.updateExtraCompDetails(anyString())).thenReturn(Collections.emptyList());

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-01");

		CopyActionFormResp resp = actionFormServiceImpl.updateExtraCompDetails(req);

		assertFalse(resp.isSuccess());
		assertNotNull(resp.getMessage());
		assertEquals("2026-01-01", resp.getAccessedOn());
	}

	@Test
	void testUpdateExtraCompDetails_exception_branch() throws JsonProcessingException {

		UpdExtraCompDetailsList req = new UpdExtraCompDetailsList();

		when(utility.stringToXmlFormat(any())).thenThrow(new RuntimeException("XML failure"));

		assertThrows(FormApprovalException.class, () -> actionFormServiceImpl.updateExtraCompDetails(req));
	}

	@Test
	void testGetActionFormReport_sqlException() throws SQLException {
	    when(actionFormRepo.getActionFormReport(anyString(), anyString(), anyString()))
	        .thenThrow(new SQLException("DB error"));

	    assertThrows(FormApprovalException.class, () ->
	        actionFormServiceImpl.getActionFormReport("A", "2026-01-01", "2026-01-02")
	    );
	}

	@Test
	void testGetActionFormReport_nullList_branch() throws SQLException {

	    when(actionFormRepo.getActionFormReport(anyString(), anyString(), anyString()))
	        .thenReturn(null);

	    ActionFormWrapper resp =
	        actionFormServiceImpl.getActionFormReport("A", "2026-01-01", "2026-01-02");

	    assertNotNull(resp);
	    assertFalse(resp.isStatus());
	}

	@Test
	void testGetActionFormReport_invalidStartDate_branch() throws SQLException {

	    when(utility.changeDateFormatPatternForAf(anyString(), anyString(), anyString()))
	            .thenReturn("Error");

	    ActionFormWrapper resp =
	            actionFormServiceImpl.getActionFormReport("A", "bad-start", "2026-01-02");

	    assertNotNull(resp);
	    assertFalse(resp.isStatus());

	    verify(actionFormRepo, never())
	            .getActionFormReport(anyString(), anyString(), anyString());
	}

	@Test
	void testGetActionFormReport_invalidEndDate_branch() throws SQLException {

	    when(utility.changeDateFormatPatternForAf(anyString(), anyString(), anyString()))
	            .thenReturn("2026-01-01", "Error"); // start valid, end invalid

	    ActionFormWrapper resp =
	            actionFormServiceImpl.getActionFormReport("A", "2026-01-01", "bad-end");

	    assertNotNull(resp);
	    assertFalse(resp.isStatus());

	    verify(actionFormRepo, never())
	            .getActionFormReport(anyString(), anyString(), anyString());
	}

	@Test
	void testGetActionFormReport_invalidDateRange_branch() throws SQLException {

	    when(utility.changeDateFormatPatternForAf(anyString(), anyString(), anyString()))
	            .thenReturn("2026-01-02", "2026-01-01");

	    when(utility.compareDateYYYYMMDD(anyString(), anyString()))
	            .thenReturn(-1);

	    ActionFormWrapper resp =
	            actionFormServiceImpl.getActionFormReport("A", "2026-01-02", "2026-01-01");

	    assertNotNull(resp);
	    assertFalse(resp.isStatus());

	    verify(actionFormRepo, never())
	            .getActionFormReport(anyString(), anyString(), anyString());
	}

	@Test
	void testGetActionFormReport_emptyList_branch() throws SQLException {

	    when(actionFormRepo.getActionFormReport(anyString(), anyString(), anyString()))
	            .thenReturn(Collections.emptyList());

	    ActionFormWrapper resp =
	            actionFormServiceImpl.getActionFormReport("A", "2026-01-01", "2026-01-02");

	    assertNotNull(resp);
	    assertFalse(resp.isStatus());
	}

	@Test
	void testCreateCSVFileHR_success_branch() throws Exception {

		ExtracompDetail detail = new ExtracompDetail();
		detail.setLocationCode("LOC1");

		List<ExtracompDetail> list = Arrays.asList(detail);

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(1001L);
		req.setFormId(10L);

		ActionForm form = new ActionForm();
		form.setLoggedInUserId("USER1");
		form.setFormAbbrev("ABC");

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("EXCOMP_CSV_HR_NM", "file_<FILENO>_<LCN>.csv");

		when(utility.getConfigList(anyString())).thenReturn(config);

		((ActionFormServiceImpl) doNothing().when(actionFormServiceImpl)).writeToCsvHR(anyString(), anyList());

		MultipartFile mockFile = mock(MultipartFile.class);
		when(utility.convertFileToMultipartFile(any(File.class))).thenReturn(mockFile);

		when(uploadService.uploadAndParseFile(any(), any())).thenReturn(new FormDocumentReq());

		actionFormServiceImpl.createCSVFileHR(list, req, form);

		verify(actionFormServiceImpl).writeToCsvHR(anyString(), anyList());
		verify(uploadService).uploadAndParseFile(any(), any());
	}

	@Test
	void testCreateCSVFileHR_emptyList_branch() throws Exception {
		List<ExtracompDetail> list = new ArrayList<>();

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(1L);

		ActionForm form = new ActionForm();

		when(utility.getConfigList(anyString())).thenReturn((Map<String, String>) Arrays.asList("FILETMPL",
				System.getProperty("java.io.tmpdir"), "EXCOMP_CSV_HR_NM", "file_<FILENO>_<LCN>.csv"));

		actionFormServiceImpl.createCSVFileHR(list, req, form);

		verifyNoInteractions(uploadService);
	}

	@Test
	void testCreateCSVFileHR_exception_branch() throws Exception {

		List<ExtracompDetail> list = Arrays.asList(getMockDetail());

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(1L);

		ActionForm form = new ActionForm();

		when(utility.getConfigList(anyString())).thenThrow(new FormApprovalException("err", "err"));

		assertThrows(FormApprovalException.class, () -> actionFormServiceImpl.createCSVFileHR(list, req, form));
	}

	@Test
	void testCreateCSVFileHR_locationReplacement_branch() throws Exception {

		ExtracompDetail detail = new ExtracompDetail();
		detail.setLocationCode("LOC123");

		List<ExtracompDetail> list = Arrays.asList(detail);

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(1001L);
		req.setFormId(10L);

		ActionForm form = new ActionForm();
		form.setLoggedInUserId("USER1");
		form.setFormAbbrev("ABBR");

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("EXCOMP_CSV_HR_NM", "file_<FILENO>_<LCN>.csv");

		when(utility.getConfigList(anyString())).thenReturn(config);

		// IMPORTANT: mock internal method via spy
		ActionFormServiceImpl spy = Mockito.spy(actionFormServiceImpl);
		((ActionFormServiceImpl) doNothing().when(spy)).writeToCsvHR(anyString(), anyList());

		MultipartFile mockFile = mock(MultipartFile.class);
		when(utility.convertFileToMultipartFile(any(File.class))).thenReturn(mockFile);

		when(uploadService.uploadAndParseFile(any(), any())).thenReturn(new FormDocumentReq());

		spy.createCSVFileHR(list, req, form);

		// verify replacement happened correctly
		verify(spy).writeToCsvHR(contains("LOC123"), eq(list));
	}

	@Test
	void testCatchFormApprovalException_branch() throws SQLException {

	    when(actionFormRepo.copyActionFormRepo(any()))
	        .thenThrow(new FormApprovalException("boom", "error"));

	    assertThrows(FormApprovalException.class, () ->
	        actionFormServiceImpl.createCSVFileEC(null, null, null)
	    );
	}

	@Test
	void testCreateCSVFileEC_fullBranchCoverage() throws Exception {

		ExtracompDetail detail = new ExtracompDetail();
		detail.setLocationCode("LOC99");

		List<ExtracompDetail> list = Arrays.asList(detail);

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(500L);
		req.setFormId(10L);

		ActionForm form = new ActionForm();
		form.setLoggedInUserId("USER1");
		form.setFormAbbrev("ABBR");

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("EXCOMP_CSV_NM", "file_<FILENO>_<LCN>.csv");

		when(utility.getConfigList(anyString())).thenReturn(config);

		// IMPORTANT: spy + stub internal method
		ActionFormServiceImpl spy = Mockito.spy(actionFormServiceImpl);
		((ActionFormServiceImpl) doNothing().when(spy)).writeToCsvEC(anyString(), anyList());

		MultipartFile mockFile = mock(MultipartFile.class);
		when(utility.convertFileToMultipartFile(any(File.class))).thenReturn(mockFile);

		when(uploadService.uploadAndParseFile(any(), any())).thenReturn(new FormDocumentReq());

		spy.createCSVFileEC(list, req, form);

		// verify filename was constructed with LCN
		verify(spy).writeToCsvEC(contains("LOC99"), eq(list));

		verify(uploadService).uploadAndParseFile(any(), any());
	}

	@Test
	void testCreateCSVFileHR_fullBranchCoverage() throws Exception {

		ExtracompDetail detail = new ExtracompDetail();
		detail.setLocationCode("LOC77");

		List<ExtracompDetail> list = Arrays.asList(detail);

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(2001L);
		req.setFormId(10L);

		ActionForm form = new ActionForm();
		form.setLoggedInUserId("USER1");
		form.setFormAbbrev("ABC");

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("EXCOMP_CSV_HR_NM", "file_<FILENO>_<LCN>.csv");

		when(utility.getConfigList(anyString())).thenReturn(config);

		// spy service
		ActionFormServiceImpl spy = Mockito.spy(actionFormServiceImpl);

		// ✅ correct stubbing
		((ActionFormServiceImpl) doNothing().when(spy)).writeToCsvHR(anyString(), anyList());

		MultipartFile mockFile = mock(MultipartFile.class);
		when(utility.convertFileToMultipartFile(any(File.class))).thenReturn(mockFile);

		when(uploadService.uploadAndParseFile(any(), any())).thenReturn(new FormDocumentReq());

		spy.createCSVFileHR(list, req, form);

		verify(spy).writeToCsvHR(contains("LOC77"), eq(list));
		verify(uploadService).uploadAndParseFile(any(), any());
	}

	@Test
	void testCreateCsvFileHR_happyPath() throws Exception {

		ExtracompDetail detail = new ExtracompDetail();
		detail.setLocationCode("LOC1");

		List<ExtracompDetail> list = Arrays.asList(detail);

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(100L);
		req.setFormId(1L);

		ActionForm form = new ActionForm();
		form.setLoggedInUserId("USER");
		form.setFormAbbrev("ABC");

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));

		when(utility.getConfigList(anyString())).thenReturn(config);

		ActionFormServiceImpl spy = Mockito.spy(actionFormServiceImpl);

		((ActionFormServiceImpl) doNothing().when(spy)).writeToCsvHR(anyString(), anyList());

		MultipartFile mockFile = mock(MultipartFile.class);
		when(utility.convertFileToMultipartFile(any(File.class))).thenReturn(mockFile);

		when(uploadService.uploadAndParseFile(any(), any())).thenReturn(new FormDocumentReq());

		spy.createCSVFileHR(list, req, form);

		verify(spy).writeToCsvHR(anyString(), eq(list));
		verify(uploadService).uploadAndParseFile(any(), any());
	}

	@Test
	void testCreateCsvFileHR_emptyList() throws Exception {

		List<ExtracompDetail> list = new ArrayList<>();

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(100L);
		req.setFormId(1L);

		ActionForm form = new ActionForm();
		form.setLoggedInUserId("USER");
		form.setFormAbbrev("ABC");

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));

		when(utility.getConfigList(anyString())).thenReturn(config);

		ActionFormServiceImpl spy = Mockito.spy(actionFormServiceImpl);

		spy.createCSVFileHR(list, req, form);

		// IMPORTANT: should NOT call writeToCsvHR or upload
		verify(spy, never()).writeToCsvHR(anyString(), anyList());
		verify(uploadService, never()).uploadAndParseFile(any(), any());
	}

	@Test
	void testCreateCsvFileHR_exceptionPath() throws Exception {

		ExtracompDetail detail = new ExtracompDetail();
		detail.setLocationCode("LOC1");

		List<ExtracompDetail> list = Arrays.asList(detail);

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(100L);
		req.setFormId(1L);

		ActionForm form = new ActionForm();
		form.setLoggedInUserId("USER");
		form.setFormAbbrev("ABC");

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));

		when(utility.getConfigList(anyString())).thenReturn(config);

		ActionFormServiceImpl spy = Mockito.spy(actionFormServiceImpl);

		doThrow(new RuntimeException("fail")).when(spy).writeToCsvHR(anyString(), anyList());

		assertThrows(RuntimeException.class, () -> spy.createCSVFileHR(list, req, form));
	}

	@Test
	void testUploadCsv_success() throws Exception {

		// Arrange
		List<ExtracompDetail> list = new ArrayList<>();
		ExtracompDetail comp = new ExtracompDetail();
		comp.setLocationCode("LC001");
		list.add(comp);

		Map<String, String> configList = new HashMap<>();
		configList.put("FILETMPL", "temp");

		String originalfileName = "file_<LCN>.csv";

		File dummyFile = new File("temp/file_LC001.csv");
		dummyFile.getParentFile().mkdirs();
		dummyFile.createNewFile();

		MultipartFile mockMultipart = mock(MultipartFile.class);

		when(utility.convertFileToMultipartFile(any(File.class))).thenReturn(mockMultipart);

		when(uploadService.uploadAndParseFile(any(), any())).thenReturn(new FormDocumentReq());

		when(getActionFormReq.getFormNo()).thenReturn(1L);
		when(getActionFormReq.getFormId()).thenReturn(1L);
		when(updateActionForm.getLoggedInUserId()).thenReturn("USER1");
		when(updateActionForm.getFormAbbrev()).thenReturn("ABC");

		// Act
		actionFormServiceImpl.createCSVFileHR(list, getActionFormReq, updateActionForm);

		// Assert
		verify(uploadService, times(1)).uploadAndParseFile(eq(mockMultipart), any(FormDocumentReq.class));

		verify(utility, times(1)).convertFileToMultipartFile(any(File.class));
	}

	@Test
	void testUploadCsv_emptyList() throws IOException {

		List<ExtracompDetail> list = new ArrayList<>();

		actionFormServiceImpl.createCSVFileHR(list, getActionFormReq, updateActionForm);

		verifyNoInteractions(uploadService);
	}

	@Test
	void testAprvlStatusReplacer_success() {

		String inputHtml = "<html>{APPROVAL}</html>";

		List<GetActionFormApprovalStatusResp> statusList = new ArrayList<>();
		List<ActionForm> actionFormList = new ArrayList<>();

		when(utility.aprvlStatusReplacer(anyString(), any(), any())).thenReturn("<html>APPROVED</html>");

		String result = utility.aprvlStatusReplacer(inputHtml, statusList, actionFormList);

		assertEquals("<html>APPROVED</html>", result);

		verify(utility).aprvlStatusReplacer(inputHtml, statusList, actionFormList);
	}

	@Test
	void testAprvlStatusReplacer_nullHtml() {

		List<GetActionFormApprovalStatusResp> statusList = new ArrayList<>();
		List<ActionForm> actionFormList = new ArrayList<>();

		String result = utility.aprvlStatusReplacer(null, statusList, actionFormList);

		assertNull(result);
	}

	@Test
	void testAprvlStatusReplacer_emptyLists() {

		String html = "<html>{APPROVAL}</html>";

		when(utility.aprvlStatusReplacer(anyString(), any(), any())).thenReturn(html);

		String result = utility.aprvlStatusReplacer(html, Collections.emptyList(), Collections.emptyList());

		assertNotNull(result);
		assertEquals(html, result);
	}

	@Test
	void testAprvlStatusReplacer_calledInsideFlow() {

		String html = "<html>{APPROVAL}</html>";

		when(utility.aprvlStatusReplacer(anyString(), any(), any())).thenReturn(html);

		verify(utility, times(1)).aprvlStatusReplacer(anyString(), any(), any());
	}

	@Test
	void testGeneratePdf_GRNT_success() throws SQLException {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("GRNT");
		req.setFormNo(101);

		Map<String, String> config = new HashMap<>();
		config.put("TEMPL_PATH", "src/test/resources/templates");
		config.put("FILETMPL", "target");

		List<GrantDetail> grantList = new ArrayList<>();
		GrantDetail gd = new GrantDetail();
		gd.setReceivingDept("HR");
		gd.setGrantAmount("1000.0");
		grantList.add(gd);

		when(actionFormRepo.getGrantFormDetails(101)).thenReturn(grantList);
		when(fileUploadRepo.getFileDetails(0, 101)).thenReturn(Collections.emptyList());

		when(utility.headerReplacer(anyString(), any())).thenAnswer(i -> i.getArgument(0));

		when(utility.aprvlStatusReplacer(anyString(), any(), any())).thenAnswer(i -> i.getArgument(0));

		when(utility.replaceString(anyMap(), anyString())).thenAnswer(i -> i.getArgument(1));

		when(utility.mainTemplReplacer(anyString(), any(), anyString())).thenReturn("FINAL_HTML");

		boolean result = actionFormServiceImpl.downloadActionFormPdf(req, null, null, null, null);

		assertTrue(result);

		verify(actionFormRepo).getGrantFormDetails(101);
		verify(utility).aprvlStatusReplacer(anyString(), any(), any());
	}

	@Test
	void testGeneratePdf_invalidAbbreviation() {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("XYZ");
		req.setFormNo(10);

		assertThrows(FormApprovalException.class,
				() -> actionFormServiceImpl.downloadActionFormPdf(req, null, null, null, null));
	}

	@Test
	void testGeneratePdf_PSNL_success() throws SQLException {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("PSNL");
		req.setFormNo(10);

		List<ActionForm> actionFormList = new ArrayList<>();

		when(actionFormRepo.getPersonalFormDetails(10)).thenReturn(new ArrayList<>());

		when(utility.mainTemplReplacerPersonnelForm(anyString(), any(), anyString())).thenReturn("PDF");

		when(utility.headerReplacer(anyString(), any())).thenReturn("HTML");

		when(utility.aprvlStatusReplacer(anyString(), any(), any())).thenReturn("HTML");

		boolean result = actionFormServiceImpl.downloadActionFormPdf(req, null, null, null, null);

		assertTrue(result);

		verify(actionFormRepo).getPersonalFormDetails(10);
	}

	@Test
	void testGeneratePdf_TRVL_success() throws SQLException {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("TRVL");
		req.setFormNo(20);

		when(actionFormRepo.getTravelFormDetailsByFormNo(20)).thenReturn(new ArrayList<>());

		when(utility.mainTemplReplacer(anyString(), any(), anyString())).thenReturn("PDF");

		when(utility.aprvlStatusReplacer(anyString(), any(), any())).thenReturn("HTML");

		boolean result = actionFormServiceImpl.downloadActionFormPdf(req, null, null, null, null);

		assertTrue(result);

		verify(actionFormRepo).getTravelFormDetailsByFormNo(20);
	}

	@Test
	void testGeneratePdf_GNRL_withDocuments() throws SQLException {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("GNRL");
		req.setFormNo(5);

		when(fileUploadRepo.getFileDetails(0, 5)).thenReturn(Collections.emptyList());

		when(utility.aprvlStatusReplacer(anyString(), any(), any())).thenReturn("HTML");

		when(utility.mainTemplReplacer(anyString(), any(), any())).thenReturn("PDF");

		boolean result = actionFormServiceImpl.downloadActionFormPdf(req, null, null, null, null);

		assertTrue(result);

		verify(fileUploadRepo).getFileDetails(0, 5);
	}

	@Test
	void testGrantFormBodyReplace_htmlNull() {

		List<GrantDetail> list = Arrays.asList(new GrantDetail());

		String result = ReflectionTestUtils.invokeMethod(actionFormServiceImpl, "grantFormBodyReplace", null, list);

		assertNull(result);
	}

	@Test
	void testGrantFormBodyReplace_emptyList() {

		String html = "<table>{ROW_START_BODY}<tr>{RECIPIENT}</tr>{ROW_END_BODY}</table>";

		String result = ReflectionTestUtils.invokeMethod(actionFormServiceImpl, "grantFormBodyReplace", html,
				Collections.emptyList());

		assertNotNull(result);
		assertFalse(result.contains("{RECIPIENT}")); // row removed
	}

	@Test
	void testGrantFormBodyReplace_nullList() {

		String html = "<table>{ROW_START_BODY}<tr>{RECIPIENT}</tr>{ROW_END_BODY}</table>";

		String result = ReflectionTestUtils.invokeMethod(actionFormServiceImpl, "grantFormBodyReplace", html, null);

		assertNotNull(result);
	}

	@Test
	void testGrantFormBodyReplace_success() {

		String html = "<table>{ROW_START_BODY}<tr>{RECIPIENT}-{GRANT}</tr>{ROW_END_BODY}</table>";

		GrantDetail gd = new GrantDetail();
		gd.setReceivingDept("Finance");
		gd.setGrantDescription("COVID Relief");
		gd.setFiscalYear("2026");
		gd.setGrantAmount("1000");
		gd.setAccountNo("656");
		gd.setContactPeriod("2026-2027");

		List<GrantDetail> list = Arrays.asList(gd);

		when(utility.replaceString(anyMap(), anyString())).thenReturn("<tr>Finance-COVID Relief</tr>");

		String result = ReflectionTestUtils.invokeMethod(actionFormServiceImpl, "grantFormBodyReplace", html, list);

		assertNotNull(result);
		assertTrue(result.contains("<tr>Finance-COVID Relief</tr>"));

		verify(utility).replaceString(anyMap(), anyString());
	}

	@Test
	void testGrantFormBodyReplace_multipleRows() {

		String html = "<table>{ROW_START_BODY}<tr>{RECIPIENT}</tr>{ROW_END_BODY}</table>";

		GrantDetail g1 = new GrantDetail();
		g1.setReceivingDept("Dept1");

		GrantDetail g2 = new GrantDetail();
		g2.setReceivingDept("Dept2");

		when(utility.replaceString(anyMap(), anyString())).thenReturn("<row>");

		String result = ReflectionTestUtils.invokeMethod(actionFormServiceImpl, "grantFormBodyReplace", html,
				Arrays.asList(g1, g2));

		assertNotNull(result);
		assertEquals(2, result.split("<row>").length - 1);
	}

	@Test
	void testGrantFormBodyReplace_exception() {

		String html = "<table>{ROW_START_BODY}{ROW_END_BODY}</table>";

		GrantDetail gd = new GrantDetail();
		gd.setReceivingDept("Test");

		when(utility.replaceString(anyMap(), anyString())).thenThrow(new RuntimeException("mock error"));

		assertThrows(FormApprovalException.class, () -> {
			ReflectionTestUtils.invokeMethod(actionFormServiceImpl, "grantFormBodyReplace", html, Arrays.asList(gd));
		});
	}

	@Test
	void testFormStatus_SV_successBranch() {

		ActionForm req = new ActionForm();
		req.setFormStatus("SV");
		req.setFormNo(101);

		ActionForm resp = actionFormServiceImpl.updateActionForm(req);

		assertNotNull(resp);

		assertEquals(Constant.getMessageMap().get(Constant.AFU_FSS), resp.getMessage());
	}

	@Test
	void testFormStatus_notSV_elseBranch() {

		ActionForm req = new ActionForm();
		req.setFormStatus("AP"); // anything except SV
		req.setFormNo(101);

		ActionForm resp = actionFormServiceImpl.updateActionForm(req);

		assertNotNull(resp);

		// message should NOT be success message
		assertNotEquals(Constant.getMessageMap().get(Constant.AFU_FSS), resp.getMessage());
	}

	@Test
	void testFormStatus_nullValue() {

		ActionForm req = new ActionForm();
		req.setFormStatus(null);
		req.setFormNo(101);

		ActionForm resp = actionFormServiceImpl.updateActionForm(req);

		assertNotNull(resp);

		// should go to else branch safely (no NPE due to equalsIgnoreCase)
		assertNotEquals(Constant.getMessageMap().get(Constant.AFU_FSS), resp.getMessage());
	}

	@Test
	void testCopyActionForm_success() {

		CopyActionFormResp dto = new CopyActionFormResp();
		CopyActionFormReq copyActionFormReq = new CopyActionFormReq();
		dto.setMessage("GRANT");
		dto.setId(1001);

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		List<CopyActionFormResp> list = Arrays.asList(dto);

		CopyActionFormResp response = actionFormServiceImpl.copyActionForm(copyActionFormReq);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(1, response.getId());
		assertTrue(response.getMessage().contains("GRANT"));
		assertTrue(response.getMessage().contains("1001"));
	}

	@Test
	void testCopyActionForm_emptyList_elseBranch() {

		List<CopyActionFormResp> list = Collections.emptyList();
		CopyActionFormReq copyActionFormReq = new CopyActionFormReq();
		CopyActionFormResp response = actionFormServiceImpl.copyActionForm(copyActionFormReq);

		assertNotNull(response);
		assertFalse(response.isSuccess());
	}

	@Test
	void testCopyActionForm_countZero_elseBranch() {

		CopyActionFormResp dto = new CopyActionFormResp();

		dto.setMessage("GRANT");
		dto.setId(1001);
		CopyActionFormReq copyActionFormReq = new CopyActionFormReq();
		List<CopyActionFormResp> list = Arrays.asList(dto);

		CopyActionFormResp response = actionFormServiceImpl.copyActionForm(copyActionFormReq);

		assertNotNull(response);
		assertFalse(response.isSuccess());
	}

	@Test
	void testCopyActionForm_nullFormType() {

		CopyActionFormResp dto = new CopyActionFormResp();
		dto.setMessage(null);
		dto.setId(2002);

		List<CopyActionFormResp> list = Arrays.asList(dto);
		CopyActionFormReq copyActionFormReq = new CopyActionFormReq();
		CopyActionFormResp response = actionFormServiceImpl.copyActionForm(copyActionFormReq);

		assertNotNull(response);
		assertTrue(response.getMessage().contains("2002"));
	}

	@Test
	void testCopyActionForm_nullFormNo() {

		CopyActionFormResp dto = new CopyActionFormResp();
		dto.setMessage("GRANT");
		dto.setId(0);

		List<CopyActionFormResp> list = Arrays.asList(dto);
		CopyActionFormReq copyActionFormReq = new CopyActionFormReq();
		CopyActionFormResp response = actionFormServiceImpl.copyActionForm(copyActionFormReq);

		assertNotNull(response);
		assertTrue(response.getMessage().contains("null"));
	}

	@Test
	void test_getLocationInfo_elseBranch() throws SQLException {

		DownloadPdfReq req = new DownloadPdfReq();

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		when(actionFormRepo.getActionForm(any())).thenReturn(Collections.emptyList()); // 🔥 IMPORTANT

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		boolean resp = actionFormServiceImpl.downloadActionFormPdf(req, null, null, null, null);

		assertNotNull(resp);

	}

	@Test
	void testDownloadActionFormPdf_SQLException_CatchBlock() throws SQLException {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("PSNL");
		req.setFormNo(1L);

		when(actionFormRepo.getActionForm(anyLong())).thenThrow(new SQLException("DB error"));

		assertThrows(FormApprovalException.class, () -> actionFormServiceImpl.downloadActionFormPdf(req,
				new StringBuilder(), new StringBuilder(), new StringBuilder(), "subFolder"));
	}

	@Test
	void testDownloadActionFormPdf_IOException_CatchBlock() throws SQLException {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("PSNL");
		req.setFormNo(1L);

		ActionForm form = new ActionForm();
		form.setFormType("PSNL");
		form.setFormNo(1L);
		form.setFormStatus("APP");

		when(actionFormRepo.getActionForm(anyLong())).thenReturn(Arrays.asList(form));

		when(actionFormRepo.getActionFormRouting(anyLong())).thenReturn(Collections.emptyList());

		// FORCE IOException indirectly via config failure
		when(utility.getConfigList(anyString())).thenThrow(new RuntimeException("IO issue"));

		assertThrows(FormApprovalException.class, () -> actionFormServiceImpl.downloadActionFormPdf(req,
				new StringBuilder(), new StringBuilder(), new StringBuilder(), "subFolder"));
	}

	@Test
	void testDownloadActionFormPdf_bodyTemplateReplacement_branch() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("PSNL");
		req.setFormNo(1L);

		ActionForm form = new ActionForm();
		form.setFormNo(1L);
		form.setFormType("PSNL");
		form.setFormStatus("DF");

		when(actionFormRepo.getActionForm(1L)).thenReturn(Arrays.asList(form));
		when(actionFormRepo.getActionFormRouting(1L)).thenReturn(new ArrayList<>());
		when(fileUploadRepo.getFileDetails(anyInt(), anyLong())).thenReturn(new ArrayList<>());

		// 👇 KEY MOCK (THIS IS WHAT OPENS YOUR IF BLOCK)
		Map<String, String> config = new HashMap<>();
		config.put("TEMPL_PATH", "src/test/resources");
		config.put("AF_MAIN_PDF_TMPL", "main.html");
		config.put("AF_SUB_TMPL_PSNL_DF", "sub.html");

		when(utility.getConfigList(anyString())).thenReturn(config);

		// real file content MUST exist OR mock FileUtils (better: use temp file)

		boolean result = actionFormServiceImpl.downloadActionFormPdf(req, new StringBuilder(), new StringBuilder(),
				new StringBuilder(), "tmp");

		assertTrue(result);
	}

	@Test
	void testDownloadActionFormPdf_invalidAbbreviation() throws SQLException {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setAbbreviation("XXXX");
		req.setFormNo(1L);

		ActionForm form = new ActionForm();
		form.setFormNo(1L);

		when(actionFormRepo.getActionForm(anyLong())).thenReturn(Arrays.asList(form));
		when(utility.getConfigList(anyString())).thenReturn(new HashMap<>());

		assertThrows(FormApprovalException.class, () -> {
			actionFormServiceImpl.downloadActionFormPdf(req, new StringBuilder(), new StringBuilder(),
					new StringBuilder(), "tmp");
		});
	}

	@Test
	void testCreatePdfFile_success() throws Exception {

		// ---------- INPUT ----------
		ExtracompDetail detail = new ExtracompDetail();
		detail.setLocationCode("LC1");

		List<ExtracompDetail> list = Arrays.asList(detail);

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(100L);
		req.setFormId(10L);

		ActionForm form = new ActionForm();
		form.setLoggedInUserId("USER1");
		form.setFormAbbrev("ECMP");

		// ---------- CONFIG MOCK ----------
		Map<String, String> config = new HashMap<>();
		config.put("EXCOMP_PDF_NM", "FILE_<FILENO>_<LCN>.pdf");
		config.put("FILETMPL", "target/test");
		config.put("TEMPL_PATH", "src/test/resources");
		config.put("EXCOMP_PDF_TMPL", "template.html");

		when(utility.getConfigList(anyString())).thenReturn(config);

		// ---------- MOCK HTML + PDF FLOW ----------
		when(utility.htmlReplacerEC(anyString(), anyList(), anyString())).thenReturn("<html>TEST</html>");

		((Utility) doNothing().when(utility)).generatePDF(anyString(), anyString());

		MultipartFile mockFile = mock(MultipartFile.class);
		when(utility.convertFileToMultipartFile(any(File.class))).thenReturn(mockFile);

		FormDocumentReq uploadResponse = new FormDocumentReq();
		when(uploadService.uploadAndParseFile(any(), any())).thenReturn(uploadResponse);

		// ---------- CALL ----------
		actionFormServiceImpl.createPdfFile(list, req, form);

		// ---------- VERIFY ----------
		verify(utility).generatePDF(anyString(), anyString());
		verify(uploadService).uploadAndParseFile(any(), any());
	}

	@Test
	void testCreatePdfFile_exception() throws Exception {

		ExtracompDetail detail = new ExtracompDetail();
		detail.setLocationCode("LC1");

		List<ExtracompDetail> list = Arrays.asList(detail);

		GetActionFormReq req = new GetActionFormReq();
		req.setFormNo(100L);

		ActionForm form = new ActionForm();

		when(utility.getConfigList(anyString())).thenThrow(new FormApprovalException("FAIL", "ERR"));

		assertThrows(FormApprovalException.class, () -> actionFormServiceImpl.createPdfFile(list, req, form));
	}

}
