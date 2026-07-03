package com.form.approval.routing.service;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.io.FileUtils;
import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.BudgetTransferStatusReq;
import com.form.approval.routing.model.request.CopyBudgetTransferFormReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.FormDocumentReq;
import com.form.approval.routing.model.request.GetBudgetTransferFormReq;
import com.form.approval.routing.model.request.UpdateBudgetTransferFormReq;
import com.form.approval.routing.repo.BudgetTransferFormRepo;
import com.form.approval.routing.repo.FileUploadRepo;
import com.form.approval.routing.repo.RouteInfoRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.repo.UserFormRepo;
import com.form.approval.routing.response.BudgetTransferDetailResp;
import com.form.approval.routing.response.BudgetTransferDocResp;
import com.form.approval.routing.response.BudgetTransferInfoResp;
import com.form.approval.routing.response.CopyBudgetTransferForm;
import com.form.approval.routing.response.FileDetails;
import com.form.approval.routing.response.FormCopyResponse;
import com.form.approval.routing.response.GetBudgetApprovalStatusResp;
import com.form.approval.routing.response.GetBudgetTransferFormDetailResp;
import com.form.approval.routing.response.GetBudgetTransferFormInfoResp;
import com.form.approval.routing.response.GetBudgetTransferFormResp;
import com.form.approval.routing.response.Locations;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.UpdateBudgetTransferResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.response.UserRouteResponse;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class BudgetTransferFormServcImplTest {

	@Mock
	private Utility utility;

	@Mock
	private BudgetTransferFormRepo budgetTransferFormRepo;
	@Mock
	private UserDetailsRepo userDetailsRepo;
	@Mock
	private RouteInfoRepo routeInfoRepo;
	@Mock
	private UserFormRepo userFormRepo;

	@Mock
	private FileUploadRepo fileUploadRepo;

	@Mock
	private IFileUploadService iFileUploadService;

	@InjectMocks
	private BudgetTransferFormServcImpl budgetTransferFormServcImpl;

	@Before
	public void setUp() {
		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");
		when(utility.printJson(any())).thenReturn("json");
	}

	@Test
	public void testGetBudgetTransferFormDetails_Success_WithAllData() throws SQLException {

		GetBudgetTransferFormReq req = new GetBudgetTransferFormReq();
		req.setConfigKeys("TEST_KEY");
		req.setLookupType("LOOKUP_TYPE");
		req.setFormInfoType("FORM_INFO");

		// add these for coverage
		req.setBulkApproveUserType("APR");
		req.setAlternateApproverIds("1,2");

		when(utility.getConfigList("TEST_KEY")).thenReturn(Collections.singletonMap("K", "V"));

		when(budgetTransferFormRepo.getBudgetTransferForm(req))
				.thenReturn(Arrays.asList(new GetBudgetTransferFormResp()));

		when(budgetTransferFormRepo.getBudgetTransferFormCount(req)).thenReturn(Arrays.asList(57L));

		when(userDetailsRepo.getLookupValues("LOOKUP_TYPE")).thenReturn(Arrays.asList(new LookupDetails()));

		when(userFormRepo.getFormInfoList("FORM_INFO")).thenReturn(Arrays.asList(new UserFormInfoResp()));

		// add this mock
		when(budgetTransferFormRepo.getBulkUserList("APR", "1,2")).thenReturn(Arrays.asList(new UserResponse()));

		BudgetTransferDetailResp response = budgetTransferFormServcImpl.getBudgetTransferFormDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(57L, response.getTotalCount());
		assertFalse(response.getBudgettransferFormList().isEmpty());

		// optional extra assertion
		assertNotNull(response.getBulkApproveUserList());
	}

	@Test
	public void testgetBudgetTransferFormDetails_SQLException() throws SQLException {
		GetBudgetTransferFormReq req = new GetBudgetTransferFormReq();
		when(budgetTransferFormRepo.getBudgetTransferForm(req)).thenThrow(new SQLException());

		budgetTransferFormServcImpl.getBudgetTransferFormDetails(req);
	}

	@Test
	public void testgetBudgetTransferFormInfo_Success() throws SQLException {
		GetBudgetTransferFormReq req = new GetBudgetTransferFormReq();

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));
		when(routeInfoRepo.getUserRouteInfo("NEW", "NEW")).thenReturn(Arrays.asList(new UserRouteResponse()));
		when(userDetailsRepo.getLocationList(anyString())).thenReturn(Arrays.asList(new Locations()));
		when(budgetTransferFormRepo.getBudgetTransferForm(req))
				.thenReturn(Arrays.asList(new GetBudgetTransferFormResp()));
		when(budgetTransferFormRepo.getBudgetTransferFormDetail(56L))
				.thenReturn(Arrays.asList(new GetBudgetTransferFormDetailResp()));
		when(budgetTransferFormRepo.getBudgetTransferFormInfo(0))
				.thenReturn(Arrays.asList(new GetBudgetTransferFormInfoResp()));

		BudgetTransferInfoResp response = budgetTransferFormServcImpl.getBudgetTransferFormInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getConfigList());
		assertNotNull(response.getAccessedOn());
		assertNotNull(response.getMessage());
		assertNotNull(response.getBudgettransferFormDetailList());
		assertNotNull(response.getBudgettransferFormInfoList());
		assertNotNull(response.getLocationList());
		assertNotNull(response.getRouteList());
	}

	@Test
	public void testgetBudgetTransferFormInfo_SQLException() throws SQLException {
		GetBudgetTransferFormReq req = new GetBudgetTransferFormReq();
		req.setFormNo(100L);

		when(budgetTransferFormRepo.getBudgetTransferFormInfo(100L)).thenThrow(new SQLException("DB Error"));

		assertThrows(FormApprovalException.class, () -> budgetTransferFormServcImpl.getBudgetTransferFormInfo(req));
	}

	@Test
	public void testUpdateBudgetTransferFormDetails_Success() throws SQLException, JsonProcessingException {
		UpdateBudgetTransferFormReq req = new UpdateBudgetTransferFormReq();

		when(budgetTransferFormRepo.updateBudgetTransferForm(req)).thenReturn(Arrays.asList(57L));

		UpdateBudgetTransferResp response = budgetTransferFormServcImpl.updateBudgetTransferFormDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getId());
	}

	@Test
	public void testUpdateBudgetTransferFormDetails_SQLException() throws SQLException, JsonProcessingException {
		UpdateBudgetTransferFormReq req = new UpdateBudgetTransferFormReq();
		when(budgetTransferFormRepo.updateBudgetTransferForm(req)).thenThrow(new SQLException());

		budgetTransferFormServcImpl.updateBudgetTransferFormDetails(req);
	}

	@Test
	public void testCopyActionForm() throws SQLException {
		CopyBudgetTransferFormReq req = new CopyBudgetTransferFormReq();

		when(budgetTransferFormRepo.copyBudgetTransferFormDetail(req)).thenReturn(new ArrayList<>());

		CopyBudgetTransferForm response = budgetTransferFormServcImpl.copyBudgetTransferForm(req);

	}

	@Test
	public void testCopyBudgetTransferForm_SQLException() throws SQLException, JsonProcessingException {
		CopyBudgetTransferFormReq req = new CopyBudgetTransferFormReq();
		when(budgetTransferFormRepo.copyBudgetTransferFormDetail(req)).thenThrow(new SQLException());

		budgetTransferFormServcImpl.copyBudgetTransferForm(req);
	}

	@Test
	public void testUpdateBudgetTransferFormStatus() throws SQLException {
		BudgetTransferStatusReq req = new BudgetTransferStatusReq();

		when(budgetTransferFormRepo.updateBudgetTransferStatusRepo(req)).thenReturn(new ArrayList<>());

		CopyBudgetTransferForm response = budgetTransferFormServcImpl.updateBudgetTransferFormStatus(req);

	}

	@Test
	public void testUpdateBudgetTransferFormStatus_SQLException() throws SQLException, JsonProcessingException {
		BudgetTransferStatusReq req = new BudgetTransferStatusReq();
		when(budgetTransferFormRepo.updateBudgetTransferStatusRepo(req)).thenThrow(new SQLException());

		budgetTransferFormServcImpl.updateBudgetTransferFormStatus(req);
	}

	@Test
	public void testDownloadBudgetTransferPdf_Success() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1001L);

		StringBuilder pdfLoc = new StringBuilder();
		StringBuilder modifiedTemplate = new StringBuilder();
		StringBuilder html = new StringBuilder();

		// ---- Mock Form Info ----
		GetBudgetTransferFormInfoResp formInfo = new GetBudgetTransferFormInfoResp();
		formInfo.setFormNo(1001L);
		formInfo.setFormType("BT");
		formInfo.setFormStatus("APP");
		formInfo.setRoutingId(200L);
		formInfo.setFormTitle("Test Title");

		when(budgetTransferFormRepo.getBudgetTransferFormInfo(1001L)).thenReturn(Arrays.asList(formInfo));

		when(budgetTransferFormRepo.getBudgetTransferFormDetail(1001L)).thenReturn(Collections.emptyList());

		when(budgetTransferFormRepo.getBudgetTransferFormRouting(1001L)).thenReturn(Collections.emptyList());

		// ---- Mock Config ----
		Map<String, String> config = new HashMap<>();
		String tempDir = System.getProperty("java.io.tmpdir");
		config.put("FILETMPL", tempDir);
		config.put("TEMPL_PATH", tempDir);
		config.put("AFBUDGTTRNSRPT_INS_TEMPT", "template.html");
		config.put("AFBUDGTTRNSRPT_APPROVAL_STATUS_TEMPT", "approval.html");

		when(utility.getConfigList(anyString())).thenReturn(config);
		when(utility.printJson(any())).thenReturn("{}");
		when(utility.replaceString(anyMap(), anyString())).thenReturn("processed");

		// ---- Mock FileUtils static call ----
		FileUtils.writeStringToFile(
				new File(config.get("TEMPL_PATH") + File.separator + config.get("AFBUDGTTRNSRPT_INS_TEMPT")),
				"\"<html>{ACCOUNT_SECTION_START}{ACCOUNT_SECTION_END}</html>\"", true);

		boolean result = budgetTransferFormServcImpl.downloadBudgetTransferPdf(req, pdfLoc, modifiedTemplate, html,
				"reports/");

		assertTrue(result);
		assertTrue(pdfLoc.length() > 0);
		assertTrue(modifiedTemplate.length() > 0);
		assertTrue(html.length() > 0);
		FileUtils.deleteQuietly(
				new File(config.get("TEMPL_PATH") + File.separator + config.get("AFBUDGTTRNSRPT_INS_TEMPT")));
	}

	@Test
	public void testDownloadBudgetTransferPdf_NoFormFound() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1001L);

		when(budgetTransferFormRepo.getBudgetTransferFormInfo(1001L)).thenReturn(Collections.emptyList());

		boolean result = budgetTransferFormServcImpl.downloadBudgetTransferPdf(req, new StringBuilder(),
				new StringBuilder(), new StringBuilder(), "reports/");

		assertFalse(result);
	}

	public void testDownloadBudgetTransferPdf_Exception() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1001L);

		when(budgetTransferFormRepo.getBudgetTransferFormInfo(1001L)).thenThrow(new SQLException("DB Error"));

		budgetTransferFormServcImpl.downloadBudgetTransferPdf(req, new StringBuilder(), new StringBuilder(),
				new StringBuilder(), "reports/");
	}

	@Test
	public void testGetBudgetTransferFormDetails_NoDataFound() throws SQLException {

		GetBudgetTransferFormReq req = new GetBudgetTransferFormReq();

		req.setConfigKeys("TEST_KEY");
		req.setLookupType("LOOKUP_TYPE");
		req.setFormInfoType("FORM_INFO");
		req.setBulkApproveUserType("APR");
		req.setAlternateApproverIds("1,2");

		when(utility.getConfigList("TEST_KEY")).thenReturn(Collections.singletonMap("K", "V"));

		// important for ELSE block
		when(budgetTransferFormRepo.getBudgetTransferForm(req)).thenReturn(Collections.emptyList());

		when(budgetTransferFormRepo.getBudgetTransferFormCount(req)).thenReturn(Arrays.asList(0L));

		when(userDetailsRepo.getLookupValues("LOOKUP_TYPE")).thenReturn(Arrays.asList(new LookupDetails()));

		when(userFormRepo.getFormInfoList("FORM_INFO")).thenReturn(Arrays.asList(new UserFormInfoResp()));

		when(budgetTransferFormRepo.getBulkUserList("APR", "1,2")).thenReturn(Arrays.asList(new UserResponse()));

		BudgetTransferDetailResp response = budgetTransferFormServcImpl.getBudgetTransferFormDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());

		// verifies ELSE block values
		assertEquals(0, response.getTotalCount());
		assertTrue(response.getBudgettransferFormList().isEmpty());

		assertNotNull(response.getLookupList());
		assertNotNull(response.getFormList());
		assertNotNull(response.getBulkApproveUserList());
	}

	@Test
	public void testUpdateBudgetTransferFormDetails_SubmitSuccess() throws SQLException, JsonProcessingException {

		UpdateBudgetTransferFormReq req = new UpdateBudgetTransferFormReq();

		req.setFormStatus("SV");
		req.setFormNumber(101L);

		when(budgetTransferFormRepo.updateBudgetTransferForm(req)).thenReturn(Arrays.asList(57L));

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		UpdateBudgetTransferResp response = budgetTransferFormServcImpl.updateBudgetTransferFormDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(57L, response.getId());
	}

	@Test
	public void testUpdateBudgetTransferFormDetails_UpdateFailed() throws SQLException, JsonProcessingException {

		UpdateBudgetTransferFormReq req = new UpdateBudgetTransferFormReq();

		when(budgetTransferFormRepo.updateBudgetTransferForm(req)).thenReturn(Arrays.asList(0L));

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		UpdateBudgetTransferResp response = budgetTransferFormServcImpl.updateBudgetTransferFormDetails(req);

		assertNotNull(response);
		assertFalse(response.isSuccess());
		assertEquals(0L, response.getId());
	}

	@Test
	public void testCopyBudgetTransferForm_Success() throws Exception {

		CopyBudgetTransferFormReq req = new CopyBudgetTransferFormReq();
		req.setFormNo(100L);
		req.setFormId(1L);
		req.setInitiatedBy(10L);

		// ---- Copy response ----
		FormCopyResponse copyResp = new FormCopyResponse();
		copyResp.setFormNo(200L);
		copyResp.setFormType("BTF");

		when(budgetTransferFormRepo.copyBudgetTransferFormDetail(req)).thenReturn(Arrays.asList(copyResp));

		// ---- File details ----
		FileDetails fileDetails = new FileDetails();
		fileDetails.setId(1L);
		fileDetails.setFormNo(100L);

		when(fileUploadRepo.getBudgetTransferFileDetails(0, 100L)).thenReturn(Arrays.asList(fileDetails));

		// ---- Temp file ----
		File tempFile = File.createTempFile("test", ".txt");
		FileUtils.writeStringToFile(tempFile, "data", StandardCharsets.UTF_8);

		org.springframework.core.io.Resource resource = (org.springframework.core.io.Resource) org.mockito.Mockito
				.mock(Resource.class);

		when(((org.springframework.core.io.Resource) resource).getFilename()).thenReturn("test.txt");
		when(((org.springframework.core.io.Resource) resource).getFile()).thenReturn(tempFile);

		when(iFileUploadService.getFilesForDownload(1L, 100L, "CFRM")).thenReturn(resource);

		MultipartFile multipartFile = org.mockito.Mockito.mock(MultipartFile.class);

		when(utility.convertFileToMultipartFile(tempFile)).thenReturn(multipartFile);

		// ---- Upload response ----
		FormDocumentReq uploadResp = new FormDocumentReq();
		uploadResp.setSuccess(true);

		when(iFileUploadService.uploadAndParseFile(any(MultipartFile.class), any(FormDocumentReq.class)))
				.thenReturn(uploadResp);

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		CopyBudgetTransferForm response = budgetTransferFormServcImpl.copyBudgetTransferForm(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(200L, response.getId());
	}

	@Test
	public void testUpdateBudgetTransferFormStatus_MultipleApprove() throws SQLException {

		BudgetTransferStatusReq req = new BudgetTransferStatusReq();

		req.setIndicator("A");
		req.setFormNos("101,102");
		req.setFormNo(0);

		when(budgetTransferFormRepo.updateBudgetTransferFormStatusMultipleRepo(req)).thenReturn(Arrays.asList(2L));

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		CopyBudgetTransferForm response = budgetTransferFormServcImpl.updateBudgetTransferFormStatus(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(2L, response.getId());
	}

	@Test
	public void testUpdateBudgetTransferFormStatus_DeleteSuccess() throws SQLException {

		BudgetTransferStatusReq req = new BudgetTransferStatusReq();

		req.setIndicator("D");
		req.setFormNo(100L);

		when(budgetTransferFormRepo.updateBudgetTransferStatusRepo(req)).thenReturn(Arrays.asList(1L));

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		CopyBudgetTransferForm response = budgetTransferFormServcImpl.updateBudgetTransferFormStatus(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(1L, response.getId());
	}

	@Test
	public void testUpdateBudgetTransferFormStatus_RejectSuccess() throws SQLException {

		BudgetTransferStatusReq req = new BudgetTransferStatusReq();

		req.setIndicator("R");
		req.setFormNo(100L);

		when(budgetTransferFormRepo.updateBudgetTransferStatusRepo(req)).thenReturn(Arrays.asList(1L));

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		CopyBudgetTransferForm response = budgetTransferFormServcImpl.updateBudgetTransferFormStatus(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(1L, response.getId());
	}

	@Test
	public void testUpdateBudgetTransferFormStatus_WithBudgetTransferFormData() throws Exception {

		BudgetTransferFormServcImpl spyService = org.mockito.Mockito.spy(budgetTransferFormServcImpl);

		BudgetTransferStatusReq req = new BudgetTransferStatusReq();

		req.setIndicator("A");
		req.setFormNo(100L);

		req.setGetBudgetTransferFormData(true);
		req.setPageSize(10);
		req.setPageNumber(1);
		req.setUserId(1L);
		req.setCallFrom("WEB");

		when(budgetTransferFormRepo.updateBudgetTransferStatusRepo(req)).thenReturn(Arrays.asList(1L));

		BudgetTransferDetailResp detailResp = new BudgetTransferDetailResp();

		org.mockito.Mockito.doReturn(detailResp).when(spyService)
				.getBudgetTransferFormDetails(any(GetBudgetTransferFormReq.class));

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		CopyBudgetTransferForm response = spyService.updateBudgetTransferFormStatus(req);

		assertNotNull(response);
		assertNotNull(response.getBudgetTransferDetailResp());
	}

	@Test
	public void testDownloadBudgetTransferPdf_FullCoverage() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1001L);
		req.setCalledFrom("P");

		StringBuilder pdfLoc = new StringBuilder();
		StringBuilder modifiedTemplate = new StringBuilder();
		StringBuilder htmlRet = new StringBuilder();

		// -------------------------------------------------
		// Form info
		// -------------------------------------------------

		GetBudgetTransferFormInfoResp formInfo = new GetBudgetTransferFormInfoResp();

		formInfo.setFormNo(1001L);
		formInfo.setFormType("BT");
		formInfo.setFormStatus("AP");
		formInfo.setRoutingId(200L);
		formInfo.setFormTitle("Budget Test");
		formInfo.setBudgetTransferDatetime("01.01.2026");
		formInfo.setInitiatedOn("01.01.2026 10:10");
		formInfo.setLocationName("KOL");
		formInfo.setRequestor("REQ");
		formInfo.setInitiatedByName("ADMIN");
		formInfo.setJustification("JUSTIFIED");

		when(budgetTransferFormRepo.getBudgetTransferFormInfo(1001L)).thenReturn(Arrays.asList(formInfo));

		// -------------------------------------------------
		// Account details
		// -------------------------------------------------

		GetBudgetTransferFormDetailResp detail = new GetBudgetTransferFormDetailResp();

		detail.setAccount("12-345-678");
		detail.setDescription("DESC");
		detail.setAcBalance("100");
		detail.setToAmount("50");
		detail.setFromAmount("50");

		when(budgetTransferFormRepo.getBudgetTransferFormDetail(1001L)).thenReturn(Arrays.asList(detail));

		// -------------------------------------------------
		// Approval details
		// -------------------------------------------------

		GetBudgetApprovalStatusResp approval = new GetBudgetApprovalStatusResp();

		approval.setAprvStatusAbbrev("RJ");
		approval.setApprovalStatus("Rejected");
		approval.setApproverName("Manager");
		approval.setStatusUpdatedOn("2026-01-01 10:10:10");

		when(budgetTransferFormRepo.getBudgetTransferFormRouting(1001L)).thenReturn(Arrays.asList(approval));

		// -------------------------------------------------
		// Attachment docs
		// -------------------------------------------------

		when(budgetTransferFormRepo.budgetTransferDocument(0, 1001L))
				.thenReturn(Arrays.asList(new BudgetTransferDocResp()));

		// -------------------------------------------------
		// Lookup values
		// -------------------------------------------------

		LookupDetails lookup = new LookupDetails();
		lookup.setLookupabbreviation("RJ");
		lookup.setLookupvalue("Rejected");

		when(userDetailsRepo.getLookupValues("APRVSTS")).thenReturn(Arrays.asList(lookup));

		// -------------------------------------------------
		// Config
		// -------------------------------------------------

		Map<String, String> config = new HashMap<>();

		String tempDir = System.getProperty("java.io.tmpdir");

		config.put("FILETMPL", tempDir);
		config.put("TEMPL_PATH", tempDir);

		config.put("AFBUDGTTRNSRPT_INS_TEMPT", "main.html");
		config.put("AFBUDGTTRNSRPT_APPROVAL_STATUS_TEMPT", "approval.html");
		config.put("AFBDGTPRPT_ATTACHMENT_TMPL", "attachment.html");

		when(utility.getConfigList(anyString())).thenReturn(config);

		// -------------------------------------------------
		// Main template
		// -------------------------------------------------

		String mainTemplate = "{ATTACHMENT}" + "{ACCOUNT_SECTION_START}" + "{ACCOUNT_ROW_START}"
				+ "{ACCOUNT_NO}{DESCRIPTION}{BALANCE}{TO_AMOUNT}{FROM_AMOUNT}" + "{ACCOUNT_ROW_END}"
				+ "{TOTAL_TO_AMOUNT}" + "{TOTAL_FROM_AMOUNT}" + "{ACCOUNT_SECTION_END}"
				+ "{AMOUNT_START}AMOUNT{AMOUNT_END}" + "{APPROVAL_STATUS}";

		FileUtils.writeStringToFile(new File(tempDir + File.separator + "main.html"), mainTemplate,
				StandardCharsets.UTF_8);

		// -------------------------------------------------
		// Approval template
		// -------------------------------------------------

		String approvalTemplate = "{APPROVAL_STATUS_VALUE}" + "{ROW_START}" + "{APPROVED_BY}{APPROVED_DATE}"
				+ "{ROW_END}";

		FileUtils.writeStringToFile(new File(tempDir + File.separator + "approval.html"), approvalTemplate,
				StandardCharsets.UTF_8);

		// -------------------------------------------------
		// Attachment template
		// -------------------------------------------------

		FileUtils.writeStringToFile(new File(tempDir + File.separator + "attachment.html"), "{ATTACHMENT_VALUE}",
				StandardCharsets.UTF_8);

		// -------------------------------------------------
		// Utility mocks
		// -------------------------------------------------

		when(utility.replaceString(anyMap(), anyString())).thenAnswer(invocation -> invocation.getArgument(1));

		when(utility.changeDateFormatPattern(anyString(), anyString(), anyString())).thenReturn("2026-01-01");

		when(utility.printJson(any())).thenReturn("{}");

		// -------------------------------------------------
		// Execute
		// -------------------------------------------------

		boolean result = budgetTransferFormServcImpl.downloadBudgetTransferPdf(req, pdfLoc, modifiedTemplate, htmlRet,
				"reports/");

		// -------------------------------------------------
		// Verify
		// -------------------------------------------------

		assertTrue(result);

		assertTrue(pdfLoc.length() > 0);
		assertTrue(modifiedTemplate.length() > 0);
		assertTrue(htmlRet.length() > 0);
	}

	@Test
	void testPrintPageConectivity_Success() throws Exception {

		GetBudgetTransferFormReq req = new GetBudgetTransferFormReq();

		GetBudgetTransferFormResp resp = new GetBudgetTransferFormResp();
		resp.setFormNo(1L);
		resp.setRoutingNo(10L);
		resp.setFormType("TYPE");
		resp.setFormTitle("TITLE");
		resp.setInitiatedByName("USER");
		resp.setFormStatus("OPEN");

		when(budgetTransferFormRepo.getBudgetTransferForm(req)).thenReturn(Arrays.asList(resp));

		Map<String, String> config = new HashMap<>();
		config.put("TEMPL_PATH", System.getProperty("java.io.tmpdir"));
		config.put("CF_PRINT_PAGE", "print.html");

		when(utility.getConfigList(anyString())).thenReturn(config);
		when(utility.replaceString(anyMap(), anyString())).thenReturn("HTML");

		StringBuilder pdf = new StringBuilder();
		StringBuilder mod = new StringBuilder();
		StringBuilder html = new StringBuilder();

		boolean result = budgetTransferFormServcImpl.printBudgetTransfer(req, pdf, mod, html, "sub/");

		assertTrue(result);
	}

}
