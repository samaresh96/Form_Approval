package com.form.approval.routing.service;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.File;
import java.nio.charset.StandardCharsets;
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
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.CopyTransportFormReq;
import com.form.approval.routing.model.request.DashboardDetailsReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.GetDriverInfoRequest;
import com.form.approval.routing.model.request.GetTransportRequest;
import com.form.approval.routing.model.request.TransportStatusReq;
import com.form.approval.routing.model.request.UpAssignReq;
import com.form.approval.routing.model.request.UpdateDriverDetailRequest;
import com.form.approval.routing.model.request.UpdateTransportRequestFormReq;
import com.form.approval.routing.model.request.UserLogin;
import com.form.approval.routing.repo.RouteInfoRepo;
import com.form.approval.routing.repo.TransportFormRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.repo.UserFormRepo;
import com.form.approval.routing.response.CopyTransportFormResp;
import com.form.approval.routing.response.DashboardCountResp;
import com.form.approval.routing.response.DashboardDataResp;
import com.form.approval.routing.response.DashboardDetailsResp;
import com.form.approval.routing.response.DriverDetailsResp;
import com.form.approval.routing.response.DriverInfoResp;
import com.form.approval.routing.response.GetApprovalStatusResp;
import com.form.approval.routing.response.GetTransportInfoFormResp;
import com.form.approval.routing.response.GetTransportRequestFormResp;
import com.form.approval.routing.response.Locations;
import com.form.approval.routing.response.LoginResponse;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.PaymentDetailsResponse;
import com.form.approval.routing.response.TransportDetailResp;
import com.form.approval.routing.response.TransportRequestResp;
import com.form.approval.routing.response.UpcAssngResp;
import com.form.approval.routing.response.UpdateDriverDetailsResp;
import com.form.approval.routing.response.UpdateTransportationRequestResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.response.UserRouteResponse;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class TransportRequestImplTest {
	@Mock
	private Utility utility;

	@Mock
	private TransportFormRepo transportFormRepo;
	@Mock
	private UserDetailsRepo userDetailsRepo;
	@Mock
	private RouteInfoRepo routeInfoRepo;
	@Mock
	private UserFormRepo userFormRepo;
	@InjectMocks
	private TransportRequestImpl transportRequestImpl;

	@Before
    public void setUp() {
        when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");
        when(utility.printJson(any())).thenReturn("json");
    }

	@Test
	public void testgetTransportRequest_Success() throws SQLException {
		GetTransportRequest req = new GetTransportRequest();

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));
		when(userDetailsRepo.getLocationList(anyString())).thenReturn(Arrays.asList(new Locations()));
		when(routeInfoRepo.getUserRouteInfo("NEW", "NEW")).thenReturn(Arrays.asList(new UserRouteResponse()));
		when(transportFormRepo.getTransPortRequestFormInfoList(req))
				.thenReturn(Arrays.asList(new GetTransportInfoFormResp()));

		TransportRequestResp response = transportRequestImpl.getTransportInfoRequest(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getConfigList());
		assertNotNull(response.getAccessedOn());
		assertNotNull(response.getMessage());
		assertNotNull(response.getLocationList());
		assertNotNull(response.getRouteList());
		assertNotNull(response.getTransportRequestForm());
	}

	@Test
	public void testgetTransportRequest_SQLException() throws SQLException {
		GetTransportRequest req = new GetTransportRequest();
		when(transportFormRepo.getTransPortRequestFormInfoList(req)).thenThrow(new SQLException());

		transportRequestImpl.getTransportInfoRequest(req);
	}

	@Test
	public void testgetGetTransportFormDetails_Success() throws SQLException {
		GetTransportRequest req = new GetTransportRequest();

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));
		when(transportFormRepo.getTransPortRequestFormInfoList(req))
				.thenReturn(Arrays.asList(new GetTransportInfoFormResp()));
		when(transportFormRepo.getTransportFormCount(req)).thenReturn(Arrays.asList(56L));

		TransportDetailResp response = transportRequestImpl.getGetTransportFormDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getConfigList());
		assertNotNull(response.getAccessedOn());
		assertNotNull(response.getMessage());
		assertNotNull(response.getTransportRequestForm());
		assertNotNull(response.getTransportRequestForm());
	}

//	@Test
//	public void testgetGetTransportFormDetails_SQLException() throws SQLException {
//		GetTransportRequest req = new GetTransportRequest();
//		when(transportFormRepo.getTransPortRequestFormInfoList(req)).thenThrow(new SQLException());
//
//		transportRequestImpl.getGetTransportFormDetails(req);
//	}

	@Test
	public void testupdateTransportFormDetails_Success() throws SQLException, JsonProcessingException {
		UpdateTransportRequestFormReq req = new UpdateTransportRequestFormReq();

		when(transportFormRepo.updateTransportRequestFromDetails(req)).thenReturn(Arrays.asList(56L));

		UpdateTransportationRequestResp response = transportRequestImpl.updateTransportFormDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getAccessedOn());
		assertNotNull(response.getMessage());
	}

	@Test
	public void testupdateTransportFormDetails_SQLException() throws SQLException, JsonProcessingException {
		UpdateTransportRequestFormReq req = new UpdateTransportRequestFormReq();
		when(transportFormRepo.updateTransportRequestFromDetails(req)).thenThrow(new SQLException());

		transportRequestImpl.updateTransportFormDetails(req);
	}

	@Test
	public void testgGetDriverInfo() throws SQLException {
		GetDriverInfoRequest req = new GetDriverInfoRequest();

		when(transportFormRepo.getDriverInfo(req)).thenReturn(new ArrayList<>());

		DriverInfoResp response = transportRequestImpl.getDriverInfo(req);

	}

	@Test
	public void testgetDriverInfo_SQLException() throws SQLException, JsonProcessingException {
		GetDriverInfoRequest req = new GetDriverInfoRequest();
		when(transportFormRepo.getDriverInfo(req)).thenThrow(new SQLException());

		transportRequestImpl.getDriverInfo(req);
	}

	@Test
	public void testgetDriverDetails() throws SQLException {
		GetDriverInfoRequest req = new GetDriverInfoRequest();

		when(transportFormRepo.getDriverInfo(req)).thenReturn(new ArrayList<>());

		DriverDetailsResp response = transportRequestImpl.getDriverDetails(req);

	}

	@Test
	public void testgetDriverDetails_SQLException() throws SQLException, JsonProcessingException {
		GetDriverInfoRequest req = new GetDriverInfoRequest();
		when(transportFormRepo.getDriverInfo(req)).thenThrow(new SQLException());

		transportRequestImpl.getDriverDetails(req);
	}

	@Test
	public void testcopyTransportForm() throws SQLException {
		CopyTransportFormReq req = new CopyTransportFormReq();

		when(transportFormRepo.copyTransportFormRepo(req)).thenReturn(new ArrayList<>());

		CopyTransportFormResp response = transportRequestImpl.copyTransportForm(req);

	}

	@Test
	public void testcopyTransportForm_SQLException() throws SQLException, JsonProcessingException {
		CopyTransportFormReq req = new CopyTransportFormReq();
		when(transportFormRepo.copyTransportFormRepo(req)).thenThrow(new SQLException());

		transportRequestImpl.copyTransportForm(req);
	}

	@Test
	public void testupdateDriverDetails() throws SQLException, JsonProcessingException {
		UpdateDriverDetailRequest req = new UpdateDriverDetailRequest();

		when(transportFormRepo.updateDriverDetails(req)).thenReturn(new ArrayList<>());

		UpdateDriverDetailsResp response = transportRequestImpl.updateDriverDetails(req);

	}

	@Test
	public void testupdateDriverDetails_SQLException() throws SQLException, JsonProcessingException {
		UpdateDriverDetailRequest req = new UpdateDriverDetailRequest();
		when(transportFormRepo.updateDriverDetails(req)).thenThrow(new SQLException());

		transportRequestImpl.updateDriverDetails(req);
	}

	@Test
	public void testUpdateTransportFormStatus_Approved() throws Exception {

		TransportStatusReq req = new TransportStatusReq();
		req.setIndicator("A");
		req.setFormNos("1,2");
		req.setFormNo(0);

		when(transportFormRepo.updateTransportRequestFormStatusMultipleRepo(req)).thenReturn(Arrays.asList(1L));

		when(utility.responseDate(any())).thenReturn("DATE");

		CopyTransportFormResp response = transportRequestImpl.updateTransportFormStatus(req);

		assertTrue(response.isSuccess());
		assertEquals(1L, response.getId());

		verify(transportFormRepo).getEmailPoolFormRoutingData(req);
	}

	@Test
	public void testUpdateTransportFormStatus_Rejected() throws Exception {

		TransportStatusReq req = new TransportStatusReq();
		req.setIndicator("R");
		req.setFormNos("1,2");
		req.setFormNo(0);

		when(transportFormRepo.updateTransportRequestFormStatusMultipleRepo(req)).thenReturn(Arrays.asList(2L));

		when(utility.responseDate(any())).thenReturn("DATE");

		CopyTransportFormResp response = transportRequestImpl.updateTransportFormStatus(req);

		assertTrue(response.isSuccess());
		assertEquals(2L, response.getId());

		verify(transportFormRepo).getEmailPoolFormRoutingData(req);
	}

	@Test
	public void testUpdateTransportFormStatus_Deleted() throws Exception {

		TransportStatusReq req = new TransportStatusReq();
		req.setIndicator("D");
		req.setFormNo(100L);

		when(transportFormRepo.updateTransportFormStatusRepo(req)).thenReturn(Arrays.asList(3L));

		when(utility.responseDate(any())).thenReturn("DATE");

		CopyTransportFormResp response = transportRequestImpl.updateTransportFormStatus(req);

		assertTrue(response.isSuccess());
		assertEquals(3L, response.getId());

		verify(transportFormRepo, never()).getEmailPoolFormRoutingData(any());
	}

	@Test
	public void testUpdateTransportFormStatus_Unsuccessful() throws Exception {

		TransportStatusReq req = new TransportStatusReq();
		req.setIndicator("A");
		req.setFormNo(100L);

		when(transportFormRepo.updateTransportFormStatusRepo(req)).thenReturn(Collections.emptyList());

		when(utility.responseDate(any())).thenReturn("DATE");

		CopyTransportFormResp response = transportRequestImpl.updateTransportFormStatus(req);

		assertFalse(response.isSuccess());
		assertEquals(0L, response.getId());
	}

	@Test
	public void testUpdateTransportFormStatus_WithTransportData() throws Exception {

		TransportStatusReq req = new TransportStatusReq();
		req.setIndicator("D");
		req.setFormNo(100L);
		req.setTransportRequestFormData(true);
		req.setPageSize(10);
		req.setPageNumber(1);
		req.setUserId(1L);

		when(transportFormRepo.updateTransportFormStatusRepo(req)).thenReturn(Arrays.asList(1L));

		when(utility.responseDate(any())).thenReturn("DATE");

		TransportDetailResp mockResp = new TransportDetailResp();

		TransportRequestImpl spy = Mockito.spy(transportRequestImpl);
		doReturn(mockResp).when(spy).getGetTransportFormDetails(any());

		CopyTransportFormResp response = spy.updateTransportFormStatus(req);

		assertNotNull(response.getTransportDetailResp());
	}

	@Test
	public void testupdateTransportFormStatus_SQLException() throws SQLException, JsonProcessingException {
		TransportStatusReq req = new TransportStatusReq();
		req.setIndicator("A");
		req.setFormNos("1,2");
		req.setFormNo(0);
		when(transportFormRepo.updateTransportFormStatusRepo(req)).thenThrow(new SQLException());

		transportRequestImpl.updateTransportFormStatus(req);
	}

	@Test
	public void testDownloadTransportReport_Success_FN() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1001L);
		req.setCalledFrom("P");

		StringBuilder pdfLoc = new StringBuilder();
		StringBuilder modifiedTemplate = new StringBuilder();
		StringBuilder html = new StringBuilder();

		// ---- Mock Main Form Data ----
		GetTransportInfoFormResp resp = new GetTransportInfoFormResp();
		resp.setFormNo(1001L);
		resp.setFormType("TR");
		resp.setFormStatusAbbrev("FN"); // NOT FN, NOT DF → hits APPROVAL BLOCK
		resp.setRouteNo(10L);
		resp.setRouteName("Route1");
		resp.setFormTitle("Test Transport");
		resp.setOrganisationName("Org");
		resp.setRequestorFname("John");
		resp.setRequestorLname("Doe");
		resp.setTripType("ONE");
		resp.setAccountNo("123456789");
		resp.setInitiatedByName("Admin");
		resp.setSubmittedDatetime("01.01.2024 10:00");

		when(transportFormRepo.getTransPortRequestReportInfoList(req)).thenReturn(Arrays.asList(resp));

		// ---- Approval List (IMPORTANT for coverage) ----
		List<GetApprovalStatusResp> approvalList = new ArrayList<>();

		GetApprovalStatusResp ap1 = new GetApprovalStatusResp();
		ap1.setApproverName("User1");
		ap1.setStatusUpdatedOn("2024-01-01 10:00:00");
		ap1.setApprovalStatus("Approved");

		approvalList.add(ap1);

		when(transportFormRepo.getTransportRequestFormRouting(1001L)).thenReturn(approvalList);

		// ---- Lookup Mock ----
		LookupDetails lookup = new LookupDetails();
		lookup.setLookupabbreviation("ONE");
		lookup.setLookupvalue("One Way");

		when(userDetailsRepo.getLookupValues("TRIPTYP")).thenReturn(Arrays.asList(lookup));

		// ---- Config ----
		Map<String, String> config = new HashMap<>();
		String tempDir = System.getProperty("java.io.tmpdir");

		config.put("FILETMPL", tempDir);
		config.put("TEMPL_PATH", tempDir);
		config.put("AFTRANSPRPT_INS_TEMPT", "main.html");
		config.put("AFTRANSPRPT_QUOTE_TEMPT", "quote.html");
		config.put("AFTRANSPRPT_CONTRACT_TEMPT", "contract.html");
		config.put("AFTRANSPRPT_PAYMENT_TEMPT", "payment.html");
		config.put("AFTRANSPRPT_OTHER_TEMPT", "other.html");
		config.put("AFTRANSPRPT_APPROVAL_STATUS_TEMPT", "approval.html");

		when(utility.getConfigList(anyString())).thenReturn(config);
		when(utility.printJson(any())).thenReturn("{}");

		// keep logic alive
		when(utility.replaceString(anyMap(), anyString())).thenAnswer(invocation -> invocation.getArgument(1));

		when(utility.changeDateFormatPattern(anyString(), anyString(), anyString())).thenReturn("01-01-2024 10:00:00");

		when(utility.formatTimeToAmPm(anyString())).thenReturn("10:00 AM");

		// ---- Create Template Files ----
		File main = new File(tempDir, "main.html");
		File quote = new File(tempDir, "quote.html");
		File contract = new File(tempDir, "contract.html");
		File payment = new File(tempDir, "payment.html");
		File other = new File(tempDir, "other.html");
		File approval = new File(tempDir, "approval.html");

		FileUtils.writeStringToFile(main, "<html>{APPROVAL_STATUS}</html>", StandardCharsets.UTF_8);
		FileUtils.writeStringToFile(quote, "<html>QUOTE</html>", StandardCharsets.UTF_8);
		FileUtils.writeStringToFile(contract, "<html>CONTRACT</html>", StandardCharsets.UTF_8);
		FileUtils.writeStringToFile(payment, "{ROW_START}{QUANTITY}-{BUS_TYPE}-{HOURS}{ROW_END}",
				StandardCharsets.UTF_8);
		FileUtils.writeStringToFile(other, "<html>OTHER</html>", StandardCharsets.UTF_8);

		// IMPORTANT for approval loop
		FileUtils.writeStringToFile(approval, "{ROW_START}{APPROVED_BY}-{APPROVED_DATE}{ROW_END}",
				StandardCharsets.UTF_8);

		PaymentDetailsResponse paymentList = new PaymentDetailsResponse();
		paymentList.setBusQty(1);
		paymentList.setBusType("test");
		paymentList.setBusTypeName("school");
		paymentList.setCostRate(10);
		paymentList.setNoOfHour(72);
		paymentList.setTotalAmt(100);
		when(transportFormRepo.getTransportRequestPayment(anyLong())).thenReturn(Arrays.asList(paymentList));

		// ---- Execute ----
		boolean result = transportRequestImpl.downloadTransportReport(req, pdfLoc, modifiedTemplate, html, "reports/");

		// ---- Assertions ----
		assertTrue(result);
		assertTrue(pdfLoc.length() > 0);
		assertTrue(modifiedTemplate.length() > 0);
		assertTrue(html.length() > 0);
		assertTrue(pdfLoc.toString().contains("reports"));

		// ---- Cleanup ----
		FileUtils.deleteQuietly(main);
		FileUtils.deleteQuietly(quote);
		FileUtils.deleteQuietly(contract);
		FileUtils.deleteQuietly(payment);
		FileUtils.deleteQuietly(other);
		FileUtils.deleteQuietly(approval);
	}

	@Test
	public void testDownloadTransportReport_Success_SV() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1001L);
		req.setCalledFrom("P");

		StringBuilder pdfLoc = new StringBuilder();
		StringBuilder modifiedTemplate = new StringBuilder();
		StringBuilder html = new StringBuilder();

		// ---- Mock Main Form Data ----
		GetTransportInfoFormResp resp = new GetTransportInfoFormResp();
		resp.setFormNo(1001L);
		resp.setFormType("TR");
		resp.setFormStatusAbbrev("SV"); // NOT FN, NOT DF → hits APPROVAL BLOCK
		resp.setRouteNo(10L);
		resp.setRouteName("Route1");
		resp.setFormTitle("Test Transport");
		resp.setOrganisationName("Org");
		resp.setRequestorFname("John");
		resp.setRequestorLname("Doe");
		resp.setTripType("ONE");
		resp.setAccountNo("123456789");
		resp.setInitiatedByName("Admin");
		resp.setSubmittedDatetime("01.01.2024 10:00");

		when(transportFormRepo.getTransPortRequestReportInfoList(req)).thenReturn(Arrays.asList(resp));

		// ---- Approval List (IMPORTANT for coverage) ----
		List<GetApprovalStatusResp> approvalList = new ArrayList<>();

		GetApprovalStatusResp ap1 = new GetApprovalStatusResp();
		ap1.setApproverName("User1");
		ap1.setStatusUpdatedOn("2024-01-01 10:00:00");
		ap1.setApprovalStatus("Approved");

		approvalList.add(ap1);

		when(transportFormRepo.getTransportRequestFormRouting(1001L)).thenReturn(approvalList);

		// ---- Lookup Mock ----
		LookupDetails lookup = new LookupDetails();
		lookup.setLookupabbreviation("ONE");
		lookup.setLookupvalue("One Way");

		when(userDetailsRepo.getLookupValues("TRIPTYP")).thenReturn(Arrays.asList(lookup));

		// ---- Config ----
		Map<String, String> config = new HashMap<>();
		String tempDir = System.getProperty("java.io.tmpdir");

		config.put("FILETMPL", tempDir);
		config.put("TEMPL_PATH", tempDir);
		config.put("AFTRANSPRPT_INS_TEMPT", "main.html");
		config.put("AFTRANSPRPT_QUOTE_TEMPT", "quote.html");
		config.put("AFTRANSPRPT_CONTRACT_TEMPT", "contract.html");
		config.put("AFTRANSPRPT_PAYMENT_TEMPT", "payment.html");
		config.put("AFTRANSPRPT_OTHER_TEMPT", "other.html");
		config.put("AFTRANSPRPT_APPROVAL_STATUS_TEMPT", "approval.html");

		when(utility.getConfigList(anyString())).thenReturn(config);
		when(utility.printJson(any())).thenReturn("{}");

		// keep logic alive
		when(utility.replaceString(anyMap(), anyString())).thenAnswer(invocation -> invocation.getArgument(1));

		when(utility.changeDateFormatPattern(anyString(), anyString(), anyString())).thenReturn("01-01-2024 10:00:00");

		when(utility.formatTimeToAmPm(anyString())).thenReturn("10:00 AM");

		// ---- Create Template Files ----
		File main = new File(tempDir, "main.html");
		File quote = new File(tempDir, "quote.html");
		File contract = new File(tempDir, "contract.html");
		File payment = new File(tempDir, "payment.html");
		File other = new File(tempDir, "other.html");
		File approval = new File(tempDir, "approval.html");

		FileUtils.writeStringToFile(main, "<html>{APPROVAL_STATUS}</html>", StandardCharsets.UTF_8);
		FileUtils.writeStringToFile(quote, "<html>QUOTE</html>", StandardCharsets.UTF_8);
		FileUtils.writeStringToFile(contract, "<html>CONTRACT</html>", StandardCharsets.UTF_8);
		FileUtils.writeStringToFile(payment, "{ROW_START}{QUANTITY}-{BUS_TYPE}-{HOURS}{ROW_END}",
				StandardCharsets.UTF_8);
		FileUtils.writeStringToFile(other, "<html>OTHER</html>", StandardCharsets.UTF_8);

		// IMPORTANT for approval loop
		FileUtils.writeStringToFile(approval, "{ROW_START}{APPROVED_BY}-{APPROVED_DATE}{ROW_END}",
				StandardCharsets.UTF_8);

		PaymentDetailsResponse paymentList = new PaymentDetailsResponse();
		paymentList.setBusQty(1);
		paymentList.setBusType("test");
		paymentList.setBusTypeName("school");
		paymentList.setCostRate(10);
		paymentList.setNoOfHour(72);
		paymentList.setTotalAmt(100);
		when(transportFormRepo.getTransportRequestPayment(anyLong())).thenReturn(Arrays.asList(paymentList));

		// ---- Execute ----
		boolean result = transportRequestImpl.downloadTransportReport(req, pdfLoc, modifiedTemplate, html, "reports/");

		// ---- Assertions ----
		assertTrue(result);
		assertTrue(pdfLoc.length() > 0);
		assertTrue(modifiedTemplate.length() > 0);
		assertTrue(html.length() > 0);
		assertTrue(pdfLoc.toString().contains("reports"));

		// ---- Cleanup ----
		FileUtils.deleteQuietly(main);
		FileUtils.deleteQuietly(quote);
		FileUtils.deleteQuietly(contract);
		FileUtils.deleteQuietly(payment);
		FileUtils.deleteQuietly(other);
		FileUtils.deleteQuietly(approval);
	}

	@Test
	public void getDashboardDetails() throws SQLException {
		DashboardDetailsReq dashboardDetailsReq = new DashboardDetailsReq();

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));
		List<DashboardDetailsResp> list = new ArrayList<>();
		list.add(new DashboardDetailsResp());

		when(transportFormRepo.getDashboardDetails(dashboardDetailsReq)).thenReturn(new ArrayList<DashboardDataResp>());
		when(transportFormRepo.getDashboardCount(dashboardDetailsReq)).thenReturn(new ArrayList<DashboardCountResp>());

		transportRequestImpl.getDashboardDetails(dashboardDetailsReq);

	}

	@Test
	public void testgetDashboardDetails_SQLException() throws SQLException {
		DashboardDetailsReq dashboardDetailsReq = new DashboardDetailsReq();
		when(transportFormRepo.getDashboardDetails(dashboardDetailsReq)).thenThrow(new SQLException());
		when(transportFormRepo.getDashboardCount(dashboardDetailsReq)).thenThrow(new SQLException());

		transportRequestImpl.getDashboardDetails(dashboardDetailsReq);
	}

	@Test
	void testLogin_resultNull() {

		UserLogin request = buildRequest(null);

		when(transportFormRepo.userLogin(anyString(), anyString())).thenReturn(null);

		LoginResponse resp = transportRequestImpl.logInService(request);

		assertFalse(resp.isValid());
		assertEquals(3, resp.getResultCode());
		assertNotNull(resp.getMessage());
		assertEquals(0L, resp.getLoggedInUserId());
	}

	// ---------- 2. RESULT CODE 1 ----------
	@Test
	void testLogin_resultCode1() {

		UserLogin request = buildRequest(null);

		when(transportFormRepo.userLogin(anyString(), anyString())).thenReturn(buildResult(true, 1, "User", 10L));

		LoginResponse resp = transportRequestImpl.logInService(request);

		assertTrue(resp.isValid());
		assertEquals(1, resp.getResultCode());
		assertEquals("User", resp.getUserName());
		assertNotNull(resp.getMessage());
	}

	// ---------- 3. RESULT CODE 2 ----------
	@Test
	void testLogin_resultCode2() {

		UserLogin request = buildRequest(null);

		when(transportFormRepo.userLogin(anyString(), anyString())).thenReturn(buildResult(false, 2, "User", 20L));

		LoginResponse resp = transportRequestImpl.logInService(request);

		assertFalse(resp.isValid());
		assertEquals(2, resp.getResultCode());
		assertNotNull(resp.getMessage());
	}

	// ---------- 4. RESULT CODE 3 ----------
	@Test
	void testLogin_resultCode3() {

		UserLogin request = buildRequest(null);

		when(transportFormRepo.userLogin(anyString(), anyString())).thenReturn(buildResult(false, 3, "User", 30L));

		LoginResponse resp = transportRequestImpl.logInService(request);

		assertFalse(resp.isValid());
		assertEquals(3, resp.getResultCode());
		assertNotNull(resp.getMessage());
	}

	// ---------- 5. RESULT CODE 4 ----------
	@Test
	void testLogin_resultCode4() {

		UserLogin request = buildRequest(null);

		when(transportFormRepo.userLogin(anyString(), anyString())).thenReturn(buildResult(true, 4, "User", 40L));

		LoginResponse resp = transportRequestImpl.logInService(request);

		assertTrue(resp.isValid());
		assertEquals(4, resp.getResultCode());
		assertNotNull(resp.getMessage());
	}

	// ---------- 6. DEFAULT CASE ----------
	@Test
	void testLogin_defaultCase() {

		UserLogin request = buildRequest(null);

		when(transportFormRepo.userLogin(anyString(), anyString())).thenReturn(buildResult(false, 99, "User", 50L));

		LoginResponse resp = transportRequestImpl.logInService(request);

		assertEquals(99, resp.getResultCode());
		assertEquals("Unknown error", resp.getMessage());
	}

	// ---------- 7. logged_in_user_id NULL ----------
	@Test
	void testLogin_loggedInUserIdNull() {

		UserLogin request = buildRequest(null);

		Map<String, Object> result = new HashMap<>();
		result.put("is_valid", true);
		result.put("result_code", 1);
		result.put("user_name", "User");
		result.put("logged_in_user_id", null);

		when(transportFormRepo.userLogin(anyString(), anyString())).thenReturn(result);

		LoginResponse resp = transportRequestImpl.logInService(request);

		assertEquals(0L, resp.getLoggedInUserId());
	}

	// ---------- 8. CONFIG KEYS BLANK ----------
	@Test
	void testLogin_configKeysBlank() {

		UserLogin request = buildRequest("");

		when(transportFormRepo.userLogin(anyString(), anyString())).thenReturn(buildResult(true, 1, "User", 60L));

		LoginResponse resp = transportRequestImpl.logInService(request);

		assertNotNull(resp);
		assertTrue(resp.getConfigList().isEmpty());

		verify(utility, never()).getTrnsConfigList(anyString());
	}

	// ---------- 9. CONFIG KEYS PRESENT ----------
	@Test
	void testLogin_configKeysPresent() {

		UserLogin request = buildRequest("KEY1,KEY2");

		Map<String, String> configMap = new HashMap<>();
		configMap.put("KEY1", "VAL1");

		when(utility.getTrnsConfigList("KEY1,KEY2")).thenReturn(configMap);
		when(transportFormRepo.userLogin(anyString(), anyString())).thenReturn(buildResult(true, 4, "User", 100L));

		LoginResponse resp = transportRequestImpl.logInService(request);

		assertEquals(configMap, resp.getConfigList());

		verify(utility).getTrnsConfigList("KEY1,KEY2");
	}

	private UserLogin buildRequest(String configKeys) {
		UserLogin req = new UserLogin();
		req.setUserId("user1");
		req.setPassword("pass");
		req.setConfigKeys(configKeys);
		return req;
	}

	private Map<String, Object> buildResult(boolean valid, int code, String name, Long id) {
		Map<String, Object> result = new HashMap<>();
		result.put("is_valid", valid);
		result.put("result_code", code);
		result.put("user_name", name);
		result.put("logged_in_user_id", id);
		return result;
	}

	@Test
	public void testGetUpcomingAssignments() throws SQLException {
		UpAssignReq req = new UpAssignReq();

		when(transportFormRepo.getUpcomingAssignmentsList(req.getDriverId())).thenReturn(new ArrayList<UpcAssngResp>());

		transportRequestImpl.getUpcomingAssignments(req);

	}

	@Test
	public void testGetUpcomingAssignments_SQLException() throws SQLException {
		UpAssignReq req = new UpAssignReq();
		when(transportFormRepo.getUpcomingAssignmentsList(req.getDriverId())).thenThrow(new SQLException());

		transportRequestImpl.getUpcomingAssignments(req);
	}

	@Test
	public void testgetTransportInfoRequest_elseBranch_noRecords() throws SQLException {

		GetTransportRequest req = new GetTransportRequest();
		req.setConfigKeys("KEY1");

		// config mock
		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("K", "V"));

		// location list mock
		when(userDetailsRepo.getLocationList(anyString())).thenReturn(Arrays.asList(new Locations()));

		// route list mock
		when(routeInfoRepo.getUserRouteInfo(anyString(), anyString()))
				.thenReturn(Arrays.asList(new UserRouteResponse()));

		// IMPORTANT -> empty transport request list
		when(transportFormRepo.getTransPortRequestFormInfoList(any(GetTransportRequest.class)))
				.thenReturn(Collections.emptyList());

		// other required mocks
		when(utility.responseDate(any())).thenReturn("2026-01-16");

		TransportRequestResp response = transportRequestImpl.getTransportInfoRequest(req);

		assertNotNull(response);

		// else block still returns success=true
		assertTrue(response.isSuccess());

		// empty list validation
		assertTrue(response.getTransportRequestForm().isEmpty());

		verify(transportFormRepo).getTransPortRequestFormInfoList(any(GetTransportRequest.class));
	}

	@Test
	public void testgetGetTransportFormDetails_SQLException() throws SQLException {

		GetTransportRequest req = new GetTransportRequest();

		when(transportFormRepo.getTransPortRequestFormInfoList(req)).thenThrow(new SQLException("DB error"));

		assertThrows(FormApprovalException.class, () -> {
			transportRequestImpl.getGetTransportFormDetails(req);
		});

		verify(transportFormRepo).getTransPortRequestFormInfoList(req);
	}

	@Test
	void test_printPageTransport_noData() throws SQLException {

		GetTransportRequest req = new GetTransportRequest();

		when(transportFormRepo.getTransPortRequestFormDetails(any())).thenReturn(Collections.emptyList());

		when(utility.getConfigList(anyString())).thenReturn(Collections.singletonMap("TEMPL_PATH", "path"));

		boolean result = transportRequestImpl.printPageTransport(req, new StringBuilder(), new StringBuilder(),
				new StringBuilder(), "subFolder");

		assertFalse(result);
	}

	@Test
	void test_printPageTransport_success() throws SQLException {

		GetTransportRequest req = new GetTransportRequest();

		GetTransportRequestFormResp resp = new GetTransportRequestFormResp();
		resp.setTfNo(1L);
		resp.setRouteId(10L);

		when(transportFormRepo.getTransPortRequestFormDetails(any())).thenReturn(Arrays.asList(resp));

		Map<String, String> config = new HashMap<>();
		config.put("TEMPL_PATH", "src/test/resources");
		config.put("TF_PRINT_PAGE", "template.html");
		config.put("FILETMPL", "target");

		when(utility.getConfigList(anyString())).thenReturn(config);

		when(utility.replaceString(anyMap(), anyString())).thenReturn("rowHtml");

		boolean result = transportRequestImpl.printPageTransport(req, new StringBuilder(), new StringBuilder(),
				new StringBuilder(), "subFolder");

		assertTrue(result);
	}

	@Test
	void test_printPageTransport_exception() throws SQLException {

		GetTransportRequest req = new GetTransportRequest();

		when(transportFormRepo.getTransPortRequestFormDetails(any())).thenThrow(new RuntimeException("DB ERROR"));

		assertThrows(FormApprovalException.class, () -> transportRequestImpl.printPageTransport(req,
				new StringBuilder(), new StringBuilder(), new StringBuilder(), "subFolder"));
	}

	@Test
	void test_getTransportFormDetails_sqlException() throws SQLException {

		GetTransportRequest req = new GetTransportRequest();
		req.setConfigKeys("KEY");

		when(transportFormRepo.getTransPortRequestFormDetails(any())).thenThrow(new SQLException("DB ERROR"));

		assertThrows(FormApprovalException.class, () -> transportRequestImpl.getGetTransportFormDetails(req));
	}

	@Test
	void test_getTransportFormDetails_lookupBranch() throws SQLException {

		GetTransportRequest req = new GetTransportRequest();
		req.setLookupType("TYPE");

		when(transportFormRepo.getTransPortRequestFormDetails(any())).thenReturn(Collections.emptyList());

		when(transportFormRepo.getTransportFormCount(any())).thenReturn(Arrays.asList(0L));

		when(userDetailsRepo.getLookupValues(anyString())).thenReturn(Collections.singletonList(new LookupDetails()));

		when(userFormRepo.getFormInfoList(anyString())).thenReturn(Collections.singletonList(new UserFormInfoResp()));

		TransportDetailResp resp = transportRequestImpl.getGetTransportFormDetails(req);

		assertNotNull(resp);
		assertNotNull(resp.getLookupList());
	}
	@Test
	void testDownloadTransportReport_SQLException() throws SQLException {
	    DownloadPdfReq req = new DownloadPdfReq();
	    req.setFormNo(1L);
	    req.setCalledFrom("P");

	    when(transportFormRepo.getTransPortRequestReportInfoList(req))
	            .thenThrow(new SQLException("DB error"));

	    assertThrows(FormApprovalException.class, () ->
	    transportRequestImpl.downloadTransportReport(
	                    req,
	                    new StringBuilder(),
	                    new StringBuilder(),
	                    new StringBuilder(),
	                    "subFolder"
	            )
	    );
	}
}
