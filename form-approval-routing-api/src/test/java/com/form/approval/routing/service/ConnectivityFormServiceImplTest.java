package com.form.approval.routing.service;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.ConnectivityFormRequestParams;
import com.form.approval.routing.model.request.ConnectivityStatusReq;
import com.form.approval.routing.model.request.CopyConnectivityFormReq;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.model.request.GetConnectivityFormReq;
import com.form.approval.routing.model.request.UpdateConnectivityFormReq;
import com.form.approval.routing.repo.ConnectivityFormRepo;
import com.form.approval.routing.repo.RouteInfoRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.repo.UserFormRepo;
import com.form.approval.routing.response.ConnectivityFormDetailsFinalResp;
import com.form.approval.routing.response.ConnectivityFormDetailsResp;
import com.form.approval.routing.response.ConnectivityFormInfoResp;
import com.form.approval.routing.response.CopyConnectivityForm;
import com.form.approval.routing.response.FormCopyResponse;
import com.form.approval.routing.response.GetAdditionalAccessDetailsResp;
import com.form.approval.routing.response.GetClerkAccessDetailsResp;
import com.form.approval.routing.response.GetConnectivityApprovalStatusResp;
import com.form.approval.routing.response.GetConnectivityFormInfoResp;
import com.form.approval.routing.response.GetEmpLocDetailsResp;
import com.form.approval.routing.response.GetNurseAccessDetailsResp;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.UpdateConnectivityResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.response.UserResponse;
import com.form.approval.routing.response.UserRouteResponse;
import com.form.approval.routing.utilities.Utility;
import com.itextpdf.layout.element.List;

@ExtendWith(MockitoExtension.class)
class ConnectivityFormServiceImplTest {

	@Mock
	private Utility utility;

	@Mock
	private ConnectivityFormRepo connectivityFormRepo;

	@Mock
	private UserDetailsRepo userDetailsRepo;

	@Mock
	private RouteInfoRepo routeInfoRepo;

	@Mock
	private UserFormRepo userFormRepo;

	@Mock
	private NamedParameterJdbcTemplate jdbcTemplate;

	@InjectMocks
	private ConnectivityFormServiceImpl connectivityFormServiceImpl;

	@BeforeEach
	void setUp() {

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		when(utility.printJson(any())).thenReturn("json");

		when(utility.formStatusValueByAbbr(any())).thenReturn("Submitted");
	}

	@Test
	void testGetConnectivityFormDetails_Success_WithAllData() throws Exception {

		ConnectivityFormRequestParams req = new ConnectivityFormRequestParams();

		req.setConfigKeys("TEST_KEY");
		req.setLookupType("LOOKUP_TYPE");
		req.setFormInfoType("FORM_INFO");
		req.setBulkApproveUserType("ALT");
		req.setAlternateApproverIds("101,102");

		when(utility.getConfigList("TEST_KEY")).thenReturn(Collections.singletonMap("K", "V"));

		when(connectivityFormRepo.getConnectivityFormDetailsRepo(req))
				.thenReturn(Arrays.asList(new ConnectivityFormDetailsResp()));

		when(connectivityFormRepo.getConnectivityFormDetailsRepoCount(req)).thenReturn(Arrays.asList(57L));

		when(userDetailsRepo.getLookupValues("LOOKUP_TYPE")).thenReturn(Arrays.asList(new LookupDetails()));

		when(userFormRepo.getFormInfoList("FORM_INFO")).thenReturn(Arrays.asList(new UserFormInfoResp()));

		when(connectivityFormRepo.getBulkUserList("ALT", "101,102")).thenReturn(Arrays.asList(new UserResponse()));

		ConnectivityFormDetailsFinalResp response = connectivityFormServiceImpl.getConnectivityFormDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(57L, response.getTotalCount());
		assertFalse(response.getConnectivityFormDetailsResp().isEmpty());
	}

	@Test
	void testGetConnectivityFormDetails_NoRecords() throws Exception {

		ConnectivityFormRequestParams req = new ConnectivityFormRequestParams();

		when(connectivityFormRepo.getConnectivityFormDetailsRepo(req)).thenReturn(Collections.emptyList());

		when(connectivityFormRepo.getConnectivityFormDetailsRepoCount(req)).thenReturn(Collections.emptyList());

		ConnectivityFormDetailsFinalResp response = connectivityFormServiceImpl.getConnectivityFormDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(0L, response.getTotalCount());
		assertTrue(response.getConnectivityFormDetailsResp().isEmpty());
	}

	@Test
	void testGetConnectivityFormDetails_Exception() throws Exception {

		ConnectivityFormRequestParams req = new ConnectivityFormRequestParams();

		when(connectivityFormRepo.getConnectivityFormDetailsRepo(any())).thenThrow(new RuntimeException("DB Error"));

		assertThrows(Exception.class, () -> {
			connectivityFormServiceImpl.getConnectivityFormDetails(req);
		});
	}

	@Test
	void testGetConnectivityFormInfo_Success() throws Exception {

		GetConnectivityFormReq req = new GetConnectivityFormReq();

		req.setConfigKeys("TEST_KEY");
		req.setLookupType("LOOKUP_TYPE");
		req.setRouteType("FORM_INFO");
		req.setFormNo(85L);
		req.setLoggedInUserId("101102");

		when(utility.getConfigList("TEST_KEY")).thenReturn(Collections.singletonMap("K", "V"));

		when(connectivityFormRepo.getConnectivityFormInfo(req.getFormNo()))
				.thenReturn(Arrays.asList(new GetConnectivityFormInfoResp()));

		when(userDetailsRepo.getLookupValues("LOOKUP_TYPE")).thenReturn(Arrays.asList(new LookupDetails()));

		when(routeInfoRepo.getUserRouteInfo(req.getRouteType(), req.getLoggedInUserId()))
				.thenReturn(Arrays.asList(new UserRouteResponse()));

		when(connectivityFormRepo.getNurseAccessDetails(req.getFormNo()))
				.thenReturn(Arrays.asList(new GetNurseAccessDetailsResp()));

		when(connectivityFormRepo.getClerkAccessDetails(req.getFormNo()))
				.thenReturn(Arrays.asList(new GetClerkAccessDetailsResp()));

		when(connectivityFormRepo.getAdditionalAccessDetails(req.getFormNo()))
				.thenReturn(Arrays.asList(new GetAdditionalAccessDetailsResp()));

		when(connectivityFormRepo.getEmpLocDetails(req.getFormNo()))
				.thenReturn(Arrays.asList(new GetEmpLocDetailsResp()));

		ConnectivityFormInfoResp response = connectivityFormServiceImpl.getConnectivityFormInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertFalse(response.getConnectivityFormInfo().isEmpty());
	}

	@Test
	void testUpdateConnectivityFormFormDetails_Success_SV() throws Exception {

		UpdateConnectivityFormReq req = new UpdateConnectivityFormReq();

		req.setFormStatus("SV");
		req.setFormNumber(100L);

		when(connectivityFormRepo.updateConnectivityForm(req)).thenReturn(Arrays.asList(1L));

		UpdateConnectivityResp response = connectivityFormServiceImpl.updateConnectivityFormFormDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
	}

	@Test
	void testUpdateConnectivityFormFormDetails_Success_NonSV() throws Exception {

		UpdateConnectivityFormReq req = new UpdateConnectivityFormReq();

		req.setFormStatus("DR");
		req.setFormNumber(100L);

		when(connectivityFormRepo.updateConnectivityForm(req)).thenReturn(Arrays.asList(1L));

		UpdateConnectivityResp response = connectivityFormServiceImpl.updateConnectivityFormFormDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
	}

	@Test
	void testUpdateConnectivityFormFormDetails_Failure() throws Exception {

		UpdateConnectivityFormReq req = new UpdateConnectivityFormReq();

		when(connectivityFormRepo.updateConnectivityForm(req)).thenReturn(Arrays.asList(0L));

		UpdateConnectivityResp response = connectivityFormServiceImpl.updateConnectivityFormFormDetails(req);

		assertNotNull(response);
		assertFalse(response.isSuccess());
	}

	@Test
	void testUpdateConnectivityFormStatus_Approve() throws Exception {

		ConnectivityStatusReq req = new ConnectivityStatusReq();

		req.setIndicator("A");
		req.setFormNo(1L);

		when(connectivityFormRepo.updateConnectivityStatusRepo(req)).thenReturn(Arrays.asList(1L));

		CopyConnectivityForm response = connectivityFormServiceImpl.updateConnectivityFormStatus(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
	}

	@Test
	void testUpdateConnectivityFormStatus_Delete() throws Exception {

		ConnectivityStatusReq req = new ConnectivityStatusReq();

		req.setIndicator("D");
		req.setFormNo(1L);

		when(connectivityFormRepo.updateConnectivityStatusRepo(req)).thenReturn(Arrays.asList(1L));

		CopyConnectivityForm response = connectivityFormServiceImpl.updateConnectivityFormStatus(req);

		assertTrue(response.isSuccess());
	}

	@Test
	void testUpdateConnectivityFormStatus_Reject() throws Exception {

		ConnectivityStatusReq req = new ConnectivityStatusReq();

		req.setIndicator("R");
		req.setFormNo(1L);

		when(connectivityFormRepo.updateConnectivityStatusRepo(req)).thenReturn(Arrays.asList(1L));

		CopyConnectivityForm response = connectivityFormServiceImpl.updateConnectivityFormStatus(req);

		assertTrue(response.isSuccess());
	}

	@Test
	void testUpdateConnectivityFormStatus_MultipleApprove() throws Exception {

		ConnectivityStatusReq req = new ConnectivityStatusReq();

		req.setIndicator("A");
		req.setFormNos("1,2");
		req.setFormNo(0L);

		when(connectivityFormRepo.updateConnectivityFormStatusMultipleRepo(req)).thenReturn(Arrays.asList(2L));

		CopyConnectivityForm response = connectivityFormServiceImpl.updateConnectivityFormStatus(req);

		assertTrue(response.isSuccess());
	}

	@Test
	void testUpdateConnectivityFormStatus_Unsuccessful() throws Exception {

		ConnectivityStatusReq req = new ConnectivityStatusReq();

		req.setIndicator("A");

		when(connectivityFormRepo.updateConnectivityStatusRepo(req)).thenReturn(Arrays.asList(0L));

		CopyConnectivityForm response = connectivityFormServiceImpl.updateConnectivityFormStatus(req);

		assertFalse(response.isSuccess());
	}

	@Test
	void testCopyConnectivityForm_Success() throws Exception {

		CopyConnectivityFormReq req = new CopyConnectivityFormReq();

		req.setFormNo(1L);

		FormCopyResponse dto = new FormCopyResponse();
		dto.setFormNo(100L);
		dto.setFormType("ACCESS");

		when(connectivityFormRepo.copyConnectivityFormDetail(req)).thenReturn(Arrays.asList(dto));

		CopyConnectivityForm response = connectivityFormServiceImpl.copyConnectivityForm(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
	}

	@Test
	void testCopyConnectivityForm_Failure() throws Exception {

		CopyConnectivityFormReq req = new CopyConnectivityFormReq();

		when(connectivityFormRepo.copyConnectivityFormDetail(req)).thenReturn(Collections.emptyList());

		CopyConnectivityForm response = connectivityFormServiceImpl.copyConnectivityForm(req);

		assertNotNull(response);
		assertFalse(response.isSuccess());
	}

	@Test
	void testCopyConnectivityForm_Exception() throws Exception {

		CopyConnectivityFormReq req = new CopyConnectivityFormReq();

		when(connectivityFormRepo.copyConnectivityFormDetail(req)).thenThrow(new RuntimeException());

		assertThrows(Exception.class, () -> {
			connectivityFormServiceImpl.copyConnectivityForm(req);
		});
	}

	@Test
	void testGetConnectivityFormInfo_NoConnectivityFormData() throws Exception {

		GetConnectivityFormReq req = new GetConnectivityFormReq();

		req.setFormNo(100L);
		req.setRouteType("ROUTE");
		req.setLoggedInUserId("USER1");
		req.setLookupType("LOOKUP");

		when(connectivityFormRepo.getConnectivityFormInfo(req.getFormNo())).thenReturn(Collections.emptyList());

		when(routeInfoRepo.getUserRouteInfo(req.getRouteType(), req.getLoggedInUserId()))
				.thenReturn(Arrays.asList(new UserRouteResponse()));

		when(userDetailsRepo.getLookupValues(req.getLookupType())).thenReturn(Arrays.asList(new LookupDetails()));

		when(connectivityFormRepo.getNurseAccessDetails(req.getFormNo()))
				.thenReturn(Arrays.asList(new GetNurseAccessDetailsResp()));

		when(connectivityFormRepo.getClerkAccessDetails(req.getFormNo()))
				.thenReturn(Arrays.asList(new GetClerkAccessDetailsResp()));

		when(connectivityFormRepo.getAdditionalAccessDetails(req.getFormNo()))
				.thenReturn(Arrays.asList(new GetAdditionalAccessDetailsResp()));

		when(connectivityFormRepo.getEmpLocDetails(req.getFormNo()))
				.thenReturn(Arrays.asList(new GetEmpLocDetailsResp()));

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		ConnectivityFormInfoResp response = connectivityFormServiceImpl.getConnectivityFormInfo(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());

		assertNotNull(response.getConnectivityFormInfo());
		assertTrue(response.getConnectivityFormInfo().isEmpty());

		assertNotNull(response.getRouteList());
		assertNotNull(response.getLookupList());
		assertNotNull(response.getNurseAccessList());
		assertNotNull(response.getClerkAccessList());
		assertNotNull(response.getAdditionalAccessList());
		assertNotNull(response.getEmpLocList());
	}

	@Test
	void testUpdateConnectivityFormFormDetails_Exception() throws Exception {

		UpdateConnectivityFormReq req = new UpdateConnectivityFormReq();

		when(connectivityFormRepo.updateConnectivityForm(req)).thenThrow(new RuntimeException("DB Error"));

		assertThrows(Exception.class, () -> {
			connectivityFormServiceImpl.updateConnectivityFormFormDetails(req);
		});
	}

	@Test
	void testUpdateConnectivityFormStatus_WithConnectivityFormData() throws Exception {

		ConnectivityStatusReq req = new ConnectivityStatusReq();

		req.setIndicator("A");
		req.setFormNo(1L);

		req.setConnectivityFormData(true);

		req.setPageSize(10);
		req.setPageNumber(1);
		req.setUserId(1);
		req.setCallFrom("DASHBOARD");

		when(connectivityFormRepo.updateConnectivityStatusRepo(req)).thenReturn(Arrays.asList(1L));

		when(connectivityFormRepo.getConnectivityFormDetailsRepo(any()))
				.thenReturn(Arrays.asList(new ConnectivityFormDetailsResp()));

		when(connectivityFormRepo.getConnectivityFormDetailsRepoCount(any())).thenReturn(Arrays.asList(1L));

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		when(utility.printJson(any())).thenReturn("json");

		ConnectivityFormDetailsFinalResp detailsResp = connectivityFormServiceImpl
				.getConnectivityFormDetails(new ConnectivityFormRequestParams());

		assertNotNull(detailsResp);

		CopyConnectivityForm response = connectivityFormServiceImpl.updateConnectivityFormStatus(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getConnectivityFormDetailsResp());
	}

	@Test
	void testUpdateConnectivityFormStatus_Exception() throws Exception {

		ConnectivityStatusReq req = new ConnectivityStatusReq();

		req.setIndicator("A");
		req.setFormNo(1L);

		when(connectivityFormRepo.updateConnectivityStatusRepo(req)).thenThrow(new RuntimeException("DB Error"));

		assertThrows(Exception.class, () -> {
			connectivityFormServiceImpl.updateConnectivityFormStatus(req);
		});
	}

	@Test
	void testGetConnectivityFormInfo_Exception() throws Exception {

		GetConnectivityFormReq req = new GetConnectivityFormReq();

		when(connectivityFormRepo.getConnectivityFormInfo(any(Long.class))).thenThrow(new RuntimeException("DB Error"));

		assertThrows(FormApprovalException.class, () -> {
			connectivityFormServiceImpl.getConnectivityFormInfo(req);
		});
	}

	@Test
	void testCopyConnectivityForm_Success_MessageReplacement() throws Exception {

		CopyConnectivityFormReq req = new CopyConnectivityFormReq();

		req.setFormNo(1L);

		FormCopyResponse dto = new FormCopyResponse();
		dto.setFormNo(999L);
		dto.setFormType("ACCESS");

		when(connectivityFormRepo.copyConnectivityFormDetail(req)).thenReturn(Arrays.asList(dto));

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		CopyConnectivityForm response = connectivityFormServiceImpl.copyConnectivityForm(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertNotNull(response.getMessage());

		assertTrue(response.getMessage().contains("ACCESS"));
		assertTrue(response.getMessage().contains("999"));
	}

	@Test
	void testDownloadConnectivityFormPdf_NWHR() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1L);

		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();
		resp.setRequestType("NWHR");
		resp.setFormStatus("AP");
		resp.setFormType("FORM");
		resp.setFormNo(1L);
		resp.setEmployeeName("John");
		resp.setEmployeeEmail("john@test.com");
		resp.setEmployeeId(100L);
		resp.setTitleTypeName("Nurse");

		when(connectivityFormRepo.getConnectivityFormInfo(1L)).thenReturn(Arrays.asList(resp));

		when(connectivityFormRepo.getEmpLocDetails(1L)).thenReturn(Collections.emptyList());

		when(connectivityFormRepo.getNurseAccessDetails(1L)).thenReturn(Collections.emptyList());

		when(connectivityFormRepo.getAdditionalAccessDetails(1L)).thenReturn(Collections.emptyList());

		when(connectivityFormRepo.getClerkAccessDetails(1L)).thenReturn(Collections.emptyList());

		when(connectivityFormRepo.getConnectivityFormRouting(1L)).thenReturn(Collections.emptyList());

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", "C:/TEMP");
		config.put("TEMPL_PATH", "C:/TEMP");
		config.put("CF_MAIN_PDF_TMPL", "MAIN.html");
		config.put("CF_NWHR_PDF_TMPL", "NWHR.html");
		config.put("CF_APRV_PDF_TMPL", "APRV.html");

		when(utility.getConfigList(any())).thenReturn(config);
		when(utility.replaceString(anyMap(), anyString())).thenReturn("FINAL_HTML");

	}

	@Test
	void testDownloadConnectivityFormPdf_Success_NWHR() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1L);

		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();
		resp.setFormNo(1L);
		resp.setFormType("CF");
		resp.setFormStatus("AP");
		resp.setRequestType("NWHR");
		resp.setRequestTypeName("New Hire");
		resp.setFormTitle("Test Form");
		resp.setRouteName("Route1");
		resp.setInitiatedByName("User1");
		resp.setInitiatedOn("01.01.2025 10:00");

		when(connectivityFormRepo.getConnectivityFormInfo(1L)).thenReturn((Arrays.asList(resp)));

		when(connectivityFormRepo.getEmpLocDetails(1L)).thenReturn(Collections.emptyList());
		when(connectivityFormRepo.getNurseAccessDetails(1L)).thenReturn(Collections.emptyList());
		when(connectivityFormRepo.getAdditionalAccessDetails(1L)).thenReturn(Collections.emptyList());
		when(connectivityFormRepo.getClerkAccessDetails(1L)).thenReturn(Collections.emptyList());
		when(connectivityFormRepo.getConnectivityFormRouting(1L)).thenReturn(Collections.emptyList());

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("TEMPL_PATH", System.getProperty("java.io.tmpdir"));
		config.put("CF_MAIN_PDF_TMPL", "main.html");
		config.put("CF_APRV_PDF_TMPL", "approval.html");

		when(utility.getConfigList(anyString())).thenReturn(config);
		when(utility.replaceString(anyMap(), anyString())).thenReturn("HTML");

		StringBuilder pdf = new StringBuilder();
		StringBuilder mod = new StringBuilder();
		StringBuilder html = new StringBuilder();

		boolean result = connectivityFormServiceImpl.downloadConnectivityFormPdf(req, pdf, mod, html, "sub/");

		assertTrue(result);
	}

	@Test
	void testDownloadConnectivityFormPdf_NoData() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1L);

		when(connectivityFormRepo.getConnectivityFormInfo(1L)).thenReturn(Collections.emptyList());

		StringBuilder pdf = new StringBuilder();
		StringBuilder mod = new StringBuilder();
		StringBuilder html = new StringBuilder();

		boolean result = connectivityFormServiceImpl.downloadConnectivityFormPdf(req, pdf, mod, html, "sub/");

		assertFalse(result);
	}

	@Test
	void testHandleNewHire() throws Exception {

		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();
		resp.setEmployeeName("John");
		resp.setEmployeeEmail("john@test.com");
		resp.setEmployeeId(100L);
		resp.setTitleTypeName("Nurse");

		Map<String, String> config = new HashMap<>();
		config.put("TEMPL_PATH", System.getProperty("java.io.tmpdir"));
		config.put("CF_NWHR_PDF_TMPL", "template.html");

		String html = "NEW_HIRE:{NEW_HIRE}";

		String result = connectivityFormServiceImpl.handleNewHire(html, resp, config);

		assertNotNull(result);
	}

	@Test
	void testHandleLocationTransfer() throws Exception {

		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();
		resp.setEmployeeName("John");
		resp.setEmployeeEmail("john@test.com");
		resp.setEmployeeId(10L);

		GetEmpLocDetailsResp loc = new GetEmpLocDetailsResp();
		loc.setLocationTypeName("Delhi");

		Map<String, String> config = new HashMap<>();
		config.put("TEMPL_PATH", System.getProperty("java.io.tmpdir"));
		config.put("CF_LOTO_PDF_TMPL", "template.html");

		String html = "LOCATION:{LOCATION_TRANSFER}";

		String result = connectivityFormServiceImpl.handleLocationTransfer(html, resp, Arrays.asList(loc), config);

		assertNotNull(result);
	}

	@Test
	void testHandleChangeOfTitle_NurseBranch() throws Exception {

		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();
		resp.setNewTitleType("NRSE");

		Map<String, String> config = new HashMap<>();
		config.put("TEMPL_PATH", System.getProperty("java.io.tmpdir"));
		config.put("CF_COTD_PDF_TMPL", "cotd.html");
		config.put("CF_ADAR_PDF_TMPL", "adar.html");

		String html = "{CHANGE_OF_TITLE}";

		String result = connectivityFormServiceImpl.handleChangeOfTitle(html, resp, Collections.emptyList(),
				Collections.emptyList(), Collections.emptyList(), config);

		assertNotNull(result);
	}

	@Test
	void testHandleClerk() throws Exception {

		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();
		resp.setPreviousTitleTypeName("Old");
		resp.setNewTitleTypeName("New");

		GetClerkAccessDetailsResp clerk = new GetClerkAccessDetailsResp();
		clerk.setAccessTypeName("ACCESS1");

		Map<String, String> config = new HashMap<>();

		String html = "{CHANGE_OF_TITLE}";

		String result = connectivityFormServiceImpl.handleClerk(html, resp, Collections.emptyList(),
				Collections.emptyList(), Arrays.asList(clerk), "template", "additional");

		assertNotNull(result);
	}

	@Test
	void testHandleApprovalStatus_ApprovedFlow() throws Exception {

		GetConnectivityApprovalStatusResp ap = new GetConnectivityApprovalStatusResp();
		ap.setAprvStatusAbbrev("AP");
		ap.setApproverName("Manager");
		ap.setStatusUpdatedOn("2025-01-01 10:00:00");

		when(userDetailsRepo.getLookupValues("APRVSTS")).thenReturn(Collections.emptyList());

		String template = "{APPROVAL_STATUS_VALUE}{ROW_START}<tr>{APPROVED_BY}{APPROVED_DATE}</tr>{ROW_END}";

		String result = connectivityFormServiceImpl.handleApprovalStatus("AP", template, Arrays.asList(ap), null,
				"Pending");

		assertNotNull(result);
	}

	@Test
	void testPrintPageConectivity_Success() throws Exception {

		ConnectivityFormRequestParams req = new ConnectivityFormRequestParams();

		ConnectivityFormDetailsResp resp = new ConnectivityFormDetailsResp();
		resp.setFormNo(1L);
		resp.setRouteNo(10L);
		resp.setFormType("TYPE");
		resp.setTitle("TITLE");
		resp.setInitiatedByName("USER");
		resp.setStatus("OPEN");

		when(connectivityFormRepo.getConnectivityFormDetailsRepo(req)).thenReturn(Arrays.asList(resp));

		Map<String, String> config = new HashMap<>();
		config.put("TEMPL_PATH", System.getProperty("java.io.tmpdir"));
		config.put("CF_PRINT_PAGE", "print.html");

		when(utility.getConfigList(anyString())).thenReturn(config);
		when(utility.replaceString(anyMap(), anyString())).thenReturn("HTML");

		StringBuilder pdf = new StringBuilder();
		StringBuilder mod = new StringBuilder();
		StringBuilder html = new StringBuilder();

		boolean result = connectivityFormServiceImpl.printPageConectivity(req, pdf, mod, html, "sub/");

		assertTrue(result);
	}

	@Test
	void testHandleOther_success() throws Exception {
		String html = "HTML {CHANGE_OF_TITLE} {ADDITIONAL_ACCESS} {NEW_HIRE} {LOCATION_TRANSFER}";

		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();
		resp.setPreviousTitleTypeName("Prev");
		resp.setNewTitleTypeName("New");
		resp.setPreviousLocation("Loc");
		resp.setOtherTitle("Other");
		resp.setSystemAccessName("Sys");
		resp.setAdditionalAccessName("AddOpt");
		resp.setHomeroomProgram("Home");
		resp.setRationale("Reason");

		GetAdditionalAccessDetailsResp acc = new GetAdditionalAccessDetailsResp();
		acc.setAccessTypeName("ACCESS1");

		java.util.List<GetAdditionalAccessDetailsResp> list = new ArrayList<>();

		String changeTemplate = "{CLERK_START}X{NURSE_END}";

		String result = connectivityFormServiceImpl.handleOther(html, resp, list, changeTemplate,
				"ADDITIONAL_TEMPLATE");

		assertNotNull(result);
		assertTrue(result.contains("ADDITIONAL_TEMPLATE"));

		verify(utility).replaceString(anyMap(), anyString());
	}

	@Test
	void testHandleElseChngTitl_success() throws Exception {
		String html = "HTML {CHANGE_OF_TITLE} {ADDITIONAL_ACCESS} {NEW_HIRE} {LOCATION_TRANSFER}";

		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();
		resp.setPreviousTitleTypeName("PrevTitle");
		resp.setNewTitleTypeName("NewTitle");
		resp.setPreviousLocation("PrevLoc");

		String changeTemplate = "{CHANGE_OF_TITLE_START}PART{CHANGE_OF_TITLE_END}";
		String additionalTemplate = "ADD";

		String result = connectivityFormServiceImpl.handleElseChngTitl(html, resp, changeTemplate, additionalTemplate);

		assertNotNull(result);
		assertTrue(result.contains("PART"));
		assertTrue(result.contains("PrevTitle"));

		verify(utility).replaceString(anyMap(), anyString());
	}

	@Test
	void testHandleAdditionalAccess_NRSE_branch() throws Exception {

		String html = "HTML {NEW_HIRE} {CHANGE_OF_TITLE}";

		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();
		resp.setEmployeeName("Emp");
		resp.setEmployeeEmail("emp@test.com");
		resp.setEmployeeId(1);
		resp.setTitleType("NRSE");
		resp.setTitleTypeName("Nurse");

		GetNurseAccessDetailsResp nurse = new GetNurseAccessDetailsResp();
		nurse.setAccessTypeName("NurseAccess");

		GetAdditionalAccessDetailsResp add = new GetAdditionalAccessDetailsResp();
		add.setAccessTypeName("AddAccess");

		java.util.List<GetNurseAccessDetailsResp> nurseList = Arrays.asList(nurse);
		java.util.List<GetAdditionalAccessDetailsResp> addList = Arrays.asList(add);

		java.util.List<GetClerkAccessDetailsResp> clerkList = Arrays.asList();

		Map<String, String> config = new HashMap<>();
		config.put("TEMPL_PATH", "src/test/resources");
		config.put("CF_NWHR_PDF_TMPL", "newhire.html");
		config.put("CF_COTD_PDF_TMPL", "cotd.html");
		config.put("CF_ADAR_PDF_TMPL", "adar.html");

		// spy stubbing helper (avoid real file read if needed)
		doReturn("NEW_HIRE_TEMPLATE").when(connectivityFormServiceImpl).handleNurse(anyString(), any(), anyList(),
				anyList(), anyString(), anyString());

		String result = connectivityFormServiceImpl.handleAdditionalAccess(html, resp, nurseList, addList, clerkList,
				config);

		assertNotNull(result);

		verify(connectivityFormServiceImpl).handleNurse(anyString(), eq(resp), anyList(), anyList(), anyString(),
				anyString());
	}

	@Test
	void testHandleAdditionalAccess_CLRK_branch() throws Exception {

		String html = "HTML";

		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();
		resp.setTitleType("CLRK");
		resp.setTitleTypeName("Clerk");

		Map<String, String> config = (Map<String, String>) Arrays.asList("TEMPL_PATH", "src/test/resources", "CF_NWHR_PDF_TMPL", "newhire.html",
				"CF_COTD_PDF_TMPL", "cotd.html", "CF_ADAR_PDF_TMPL", "adar.html");

		doReturn("CLERK_RESULT").when(connectivityFormServiceImpl).handleClerk(anyString(), any(), anyList(), anyList(),
				anyList(), anyString(), anyString());

		String result = connectivityFormServiceImpl.handleAdditionalAccess(html, resp, Arrays.asList(), Arrays.asList(),
				Arrays.asList(), config);

		assertNotNull(result);

		verify(connectivityFormServiceImpl).handleClerk(anyString(), eq(resp), anyList(), anyList(), anyList(),
				anyString(), anyString());
	}

	@Test
	void testHandleAdditionalAccess_default_branch() throws Exception {

		String html = "HTML";

		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();
		resp.setTitleType("UNKNOWN");

		Map<String, String> config = (Map<String, String>) Arrays.asList("TEMPL_PATH", "src/test/resources", "CF_NWHR_PDF_TMPL", "newhire.html",
				"CF_COTD_PDF_TMPL", "cotd.html", "CF_ADAR_PDF_TMPL", "adar.html");

		doReturn("DEFAULT").when(connectivityFormServiceImpl).handleElseAddiAcss(anyString(), anyString(), anyMap());

		String result = connectivityFormServiceImpl.handleAdditionalAccess(html, resp, Arrays.asList(), Arrays.asList(),
				Arrays.asList(), config);

		assertNotNull(result);

		verify(connectivityFormServiceImpl).handleElseAddiAcss(anyString(), anyString(), anyMap());
	}

	void testHandleElseAddiAcss_success() throws Exception {

		String html = "{NEW_HIRE} {LOCATION_TRANSFER} {CHANGE_OF_TITLE} {ADDITIONAL_ACCESS}";

		String newHireTemplate = "NEW_HIRE_TEMPLATE";

		Map<String, String> replacer = new HashMap<>();
		replacer.put("{EMPLOYEE_NAME}", "John Doe");

		when(utility.replaceString(eq(replacer), anyString())).thenAnswer(invocation -> {
			String inputHtml = invocation.getArgument(1);
			return inputHtml.replace("{EMPLOYEE_NAME}", "John Doe");
		});

		String result = connectivityFormServiceImpl.handleElseAddiAcss(html, newHireTemplate, replacer);

		assertNotNull(result);

		assertTrue(result.contains("NEW_HIRE_TEMPLATE"));

		assertFalse(result.contains("{LOCATION_TRANSFER}"));
		assertFalse(result.contains("{CHANGE_OF_TITLE}"));
		assertFalse(result.contains("{ADDITIONAL_ACCESS}"));

		verify(utility, times(1)).replaceString(eq(replacer), anyString());
	}

	@Test
	void testHandleNurse_success() throws Exception {

		String html = "{CHANGE_OF_TITLE} {ADDITIONAL_ACCESS} {NEW_HIRE} {LOCATION_TRANSFER}";

		String changeOfTitleTemplate = "{CLERK_START}REMOVE_THIS{CLERK_END}" + "{PREVIOUS_TITLE}" + "{NEW_TITLE}"
				+ "{STD_SYS_REQ_ACCESS}";

		String additionalAccessTemplate = "{ADDITIONAL_ACCESS}";

		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();

		resp.setPreviousTitleTypeName("OldTitle");
		resp.setNewTitleTypeName("NewTitle");
		resp.setPreviousLocation("Kolkata");
		resp.setOtherTitle("Other");
		resp.setSystemAccessName("SystemAccess");
		resp.setAdditionalAccessName("AdditionalOption");
		resp.setHomeroomProgram("Program");
		resp.setRationale("Testing");

		// Nurse Access
		GetNurseAccessDetailsResp nurse = new GetNurseAccessDetailsResp();

		nurse.setAccessTypeName("NURSE_ACCESS");

		// Additional Access
		GetAdditionalAccessDetailsResp additional = new GetAdditionalAccessDetailsResp();

		additional.setAccessTypeName("ADDITIONAL_ACCESS");

		java.util.List<GetNurseAccessDetailsResp> nurseList = Arrays.asList(nurse);

		java.util.List<GetAdditionalAccessDetailsResp> additionalList = Arrays.asList(additional);

		// Mock utility.replaceString()
		when(utility.replaceString(anyMap(), anyString())).thenAnswer(invocation -> {

			Map<String, String> replacer = invocation.getArgument(0);

			String value = invocation.getArgument(1);

			for (Map.Entry<String, String> entry : replacer.entrySet()) {

				value = value.replace(entry.getKey(), entry.getValue());
			}

			return value;
		});

		// Execute
		String result = connectivityFormServiceImpl.handleNurse(html, resp, nurseList, additionalList,
				changeOfTitleTemplate, additionalAccessTemplate);

		// Verify
		assertNotNull(result);

		assertTrue(result.contains("OldTitle"));
		assertTrue(result.contains("NewTitle"));
		assertTrue(result.contains("NURSE_ACCESS"));

		verify(utility, times(1)).replaceString(anyMap(), anyString());
	}

	@Test
	void testHandleAdditionalAccess_OTHR_branch_real() throws Exception {

		// Temporary template directory
		File tempDir = new File(System.getProperty("java.io.tmpdir"));

		// Create template files
		File newHire = new File(tempDir, "newhire.html");
		File cotd = new File(tempDir, "cotd.html");
		File adar = new File(tempDir, "adar.html");

		org.apache.commons.io.FileUtils.writeStringToFile(newHire, "NEW_HIRE_TEMPLATE", StandardCharsets.UTF_8);

		org.apache.commons.io.FileUtils.writeStringToFile(cotd,
				"{CHANGE_OF_TITLE_START}REMOVE{CHANGE_OF_TITLE_END}" + "{PREVIOUS_TITLE}", StandardCharsets.UTF_8);

		org.apache.commons.io.FileUtils.writeStringToFile(adar, "ADDITIONAL_TEMPLATE", StandardCharsets.UTF_8);

		// Config
		Map<String, String> config = new HashMap<>();
		config.put("TEMPL_PATH", tempDir.getAbsolutePath());
		config.put("CF_NWHR_PDF_TMPL", "newhire.html");
		config.put("CF_COTD_PDF_TMPL", "cotd.html");
		config.put("CF_ADAR_PDF_TMPL", "adar.html");

		// Response
		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();

		resp.setTitleType("OTHR");
		resp.setEmployeeName("John");
		resp.setEmployeeEmail("john@test.com");
		resp.setEmployeeId(100L);
		resp.setTitleTypeName("Other");

		resp.setPreviousTitleTypeName("OLD");
		resp.setNewTitleTypeName("NEW");

		// Mock utility replacement
		when(utility.replaceString(anyMap(), anyString())).thenAnswer(invocation -> {

			Map<String, String> map = invocation.getArgument(0);

			String html = invocation.getArgument(1);

			for (Map.Entry<String, String> entry : map.entrySet()) {

				html = html.replace(entry.getKey(), entry.getValue());
			}

			return html;
		});

		// Execute
		String result = connectivityFormServiceImpl.handleAdditionalAccess("HTML {NEW_HIRE}", resp,
				Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), config);

		// Verify
		assertNotNull(result);

		verify(utility, atLeastOnce()).replaceString(anyMap(), anyString());
	}

	@Test
	void testPrintPageConectivity_FullCoverage() throws Exception {

		// Create temp directory
		File tempDir = new File(System.getProperty("java.io.tmpdir"));

		// Create template file
		File templateFile = new File(tempDir, "print.html");

		String template = "<table>" + "{ROW_START}" + "<tr>" + "<td>{CF_NO}</td>" + "<td>{ROUTING_NO}</td>"
				+ "<td>{FORM_TYPE}</td>" + "<td>{CF_TITLE}</td>" + "<td>{CF_INITIATOR}</td>" + "<td>{CF_STATUS}</td>"
				+ "</tr>" + "{ROW_END}" + "</table>";

		org.apache.commons.io.FileUtils.writeStringToFile(templateFile, template, StandardCharsets.UTF_8);

		// Request
		ConnectivityFormRequestParams req = new ConnectivityFormRequestParams();

		// Mock response data
		ConnectivityFormDetailsResp resp = new ConnectivityFormDetailsResp();

		resp.setFormNo(1L);
		resp.setRouteNo(101L);
		resp.setFormType("ACCESS");
		resp.setTitle("Connectivity Form");
		resp.setInitiatedByName("John");
		resp.setStatus("Submitted");

		resp.setSubmittedDatetime("2026-01-01");
		resp.setFinalizeDatetime("2026-01-02");

		when(connectivityFormRepo.getConnectivityFormDetailsRepo(req)).thenReturn(Arrays.asList(resp));

		// Config mock
		Map<String, String> config = new HashMap<>();

		config.put("FILETMPL", tempDir.getAbsolutePath());
		config.put("TEMPL_PATH", tempDir.getAbsolutePath());
		config.put("CF_PRINT_PAGE", "print.html");

		when(utility.getConfigList(anyString())).thenReturn(config);

		// Mock utility.replaceString()
		when(utility.replaceString(anyMap(), anyString())).thenAnswer(invocation -> {

			Map<String, String> replacers = invocation.getArgument(0);

			String value = invocation.getArgument(1);

			for (Map.Entry<String, String> entry : replacers.entrySet()) {

				value = value.replace(entry.getKey(), entry.getValue());
			}

			return value;
		});

		// Outputs
		StringBuilder pdf = new StringBuilder();
		StringBuilder modified = new StringBuilder();
		StringBuilder html = new StringBuilder();

		// Execute
		boolean result = connectivityFormServiceImpl.printPageConectivity(req, pdf, modified, html, "sub/");

		// Verify
		assertTrue(result);

		assertTrue(html.toString().contains("CF1"));
		assertTrue(html.toString().contains("ACCESS"));
		assertTrue(html.toString().contains("Connectivity Form"));

		verify(utility, times(1)).getConfigList(anyString());

		verify(utility, atLeastOnce()).replaceString(anyMap(), anyString());
	}

	@Test
	void testDownloadConnectivityFormPdf_FullCoverage_ADAR() throws Exception {

		// Temp directory
		File tempDir = new File(System.getProperty("java.io.tmpdir"));

		// -----------------------------
		// Create required template files
		// -----------------------------
//
//		org.apache.commons.io.FileUtils.writeStringToFile(new File(tempDir, "main.html"), """
//				FORM:{FORM_NO}
//				TYPE:{TYPE_CNVT_REQ}
//				TITLE:{FORM_TITLE}
//				APPROVAL:{APPROVAL_STATUS}
//				{NEW_HIRE}
//				""", StandardCharsets.UTF_8);

		org.apache.commons.io.FileUtils.writeStringToFile(new File(tempDir, "approval.html"), "{APPROVAL_STATUS_VALUE}",
				StandardCharsets.UTF_8);

		org.apache.commons.io.FileUtils.writeStringToFile(new File(tempDir, "newhire.html"), "NEW_HIRE_TEMPLATE",
				StandardCharsets.UTF_8);

		org.apache.commons.io.FileUtils.writeStringToFile(new File(tempDir, "cotd.html"),
				"{CHANGE_OF_TITLE_START}REMOVE{CHANGE_OF_TITLE_END}", StandardCharsets.UTF_8);

		org.apache.commons.io.FileUtils.writeStringToFile(new File(tempDir, "adar.html"), "ADDITIONAL_ACCESS_TEMPLATE",
				StandardCharsets.UTF_8);

		// -----------------------------
		// Request
		// -----------------------------

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1L);

		// -----------------------------
		// Main response
		// -----------------------------

		GetConnectivityFormInfoResp resp = new GetConnectivityFormInfoResp();

		resp.setFormNo(1L);
		resp.setFormType("CF");
		resp.setRequestType("ADAR");

		resp.setRequestTypeName("Additional Access");
		resp.setFormTitle("Connectivity Form");
		resp.setRouteName("Route1");

		resp.setInitiatedByName("John");

		resp.setInitiatedOn("01.16.2026 10:00");

		resp.setEmployeeName("John");
		resp.setEmployeeEmail("john@test.com");
		resp.setEmployeeId(100L);

		resp.setTitleType("OTHR");
		resp.setTitleTypeName("Other");

		// -----------------------------
		// Repo mocks
		// -----------------------------

		when(connectivityFormRepo.getConnectivityFormInfo(1L)).thenReturn(Arrays.asList(resp));

		when(connectivityFormRepo.getEmpLocDetails(1L)).thenReturn(Collections.emptyList());

		when(connectivityFormRepo.getNurseAccessDetails(1L)).thenReturn(Collections.emptyList());

		when(connectivityFormRepo.getAdditionalAccessDetails(1L)).thenReturn(Collections.emptyList());

		when(connectivityFormRepo.getClerkAccessDetails(1L)).thenReturn(Collections.emptyList());

		when(connectivityFormRepo.getConnectivityFormRouting(1L)).thenReturn(Collections.emptyList());

		// -----------------------------
		// Config
		// -----------------------------

		Map<String, String> config = new HashMap<>();

		config.put("FILETMPL", tempDir.getAbsolutePath());
		config.put("TEMPL_PATH", tempDir.getAbsolutePath());

		config.put("CF_MAIN_PDF_TMPL", "main.html");
		config.put("CF_APRV_PDF_TMPL", "approval.html");

		config.put("CF_NWHR_PDF_TMPL", "newhire.html");
		config.put("CF_COTD_PDF_TMPL", "cotd.html");
		config.put("CF_ADAR_PDF_TMPL", "adar.html");

		when(utility.getConfigList(anyString())).thenReturn(config);

		// -----------------------------
		// Mock replaceString
		// -----------------------------

		when(utility.replaceString(anyMap(), anyString())).thenAnswer(invocation -> {

			Map<String, String> replacers = invocation.getArgument(0);

			String html = invocation.getArgument(1);

			for (Map.Entry<String, String> entry : replacers.entrySet()) {

				html = html.replace(entry.getKey(), entry.getValue());
			}

			return html;
		});

		when(utility.changeDateFormatPattern(anyString(), anyString(), anyString())).thenReturn("01/16/2026 10:00:00");

		// -----------------------------
		// Outputs
		// -----------------------------

		StringBuilder pdf = new StringBuilder();
		StringBuilder modified = new StringBuilder();
		StringBuilder html = new StringBuilder();

		// -----------------------------
		// Execute
		// -----------------------------

		boolean result = connectivityFormServiceImpl.downloadConnectivityFormPdf(req, pdf, modified, html, "sub/");

		// -----------------------------
		// Verify
		// -----------------------------

		assertTrue(result);

		assertTrue(html.toString().contains("CF1"));

		verify(utility, atLeastOnce()).replaceString(anyMap(), anyString());

		verify(utility, times(1)).changeDateFormatPattern(anyString(), anyString(), anyString());
	}

	@Test
	void testHandleElseAddiAcss() throws Exception {

		String html = "{NEW_HIRE}{LOCATION_TRANSFER}{CHANGE_OF_TITLE}{ADDITIONAL_ACCESS}";

		String newHireTemplate = "NH_TEMPLATE";

		Map<String, String> replacer = new HashMap<>();

		when(utility.replaceString(anyMap(), anyString())).thenReturn("FINAL_HTML");

		String result = connectivityFormServiceImpl.handleElseAddiAcss(html, newHireTemplate, replacer);

		assertEquals("FINAL_HTML", result);

		verify(utility).replaceString(eq(replacer), eq("NH_TEMPLATE"));
	}

	@Test
	void testHandleElseAddiAcss_Exception() throws Exception {

		String html = "{NEW_HIRE}";
		String newHireTemplate = "TEMP";

		Map<String, String> replacer = new HashMap<>();

		when(utility.replaceString(anyMap(), anyString())).thenThrow(new RuntimeException("Replace error"));

		assertThrows(RuntimeException.class,
				() -> connectivityFormServiceImpl.handleElseAddiAcss(html, newHireTemplate, replacer));
	}

	@Test
	void testDownloadConnectivityFormPdf_EmptyList() throws Exception {

		DownloadPdfReq req = new DownloadPdfReq();
		req.setFormNo(1L);

		when(connectivityFormRepo.getConnectivityFormInfo(anyLong())).thenReturn(Collections.emptyList());

		boolean result = connectivityFormServiceImpl.downloadConnectivityFormPdf(req, new StringBuilder(),
				new StringBuilder(), new StringBuilder(), "test");

		assertFalse(result);
	}

	@Test
	void testCopyConnectivityForm_FullSuccessPath() throws Exception {

		CopyConnectivityFormReq req = new CopyConnectivityFormReq();
		req.setFormNo(1L);

		FormCopyResponse dto = new FormCopyResponse();
		dto.setFormNo(10L);
		dto.setFormType("ACCESS");

		when(connectivityFormRepo.copyConnectivityFormDetail(req)).thenReturn(Arrays.asList(dto));

		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");

		when(utility.printJson(any())).thenReturn("json");

		CopyConnectivityForm result = connectivityFormServiceImpl.copyConnectivityForm(req);

		assertTrue(result.isSuccess());
		assertNotNull(result.getMessage());
		assertTrue(result.getMessage().contains("ACCESS"));
		assertTrue(result.getMessage().contains("10"));
	}
	
	@Test
	void testPrintPageConnectivity_exception() throws Exception {

	    when(connectivityFormRepo.getConnectivityFormDetailsRepo(any()))
	            .thenThrow(new RuntimeException("DB failure"));

	    assertThrows(FormApprovalException.class, () ->
	    connectivityFormServiceImpl.printPageConectivity(
	                    new ConnectivityFormRequestParams(),
	                    new StringBuilder(),
	                    new StringBuilder(),
	                    new StringBuilder(),
	                    "sub"
	            )
	    );
	}

}