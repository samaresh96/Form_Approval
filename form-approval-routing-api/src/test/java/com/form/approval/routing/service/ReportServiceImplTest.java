package com.form.approval.routing.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;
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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.io.Resource;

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
import com.form.approval.routing.response.BudgetTransferRespReportResp;
import com.form.approval.routing.response.ExtraCompReportResp;
import com.form.approval.routing.response.ExtracompReportFormNo;
import com.form.approval.routing.response.ExtracompSummaryReport;
import com.form.approval.routing.response.FormSubFolderResp;
import com.form.approval.routing.response.LookupDetails;
import com.form.approval.routing.response.PersonnelReportResp;
import com.form.approval.routing.response.ReportInfoResp;
import com.form.approval.routing.response.UserFormInfoResp;
import com.form.approval.routing.utilities.Utility;
import com.form.approval.routing.utilities.Zip4jUtility;
import com.itextpdf.io.IOException;

@ExtendWith(MockitoExtension.class)
class ReportServiceImplTest {

	@InjectMocks
	private ReportServiceImpl service;

	@Mock
	private Utility utility;
	@Mock
	private ReportRepo reportRepo;
	@Mock
	private RouteInfoRepo routeInfoRepo;
	@Mock
	private Zip4jUtility zip4jUtility;
	@Mock
	private UserFormRepo userFormRepo;
	@Mock
	private FileUploadRepo fileUploadRepo;
	@Mock
	private TransportFormRepo transportFormRepo;
	@Mock
	private BudgetTransferFormRepo budgetTransferFormRepo;
	@Mock
	private ActionFormRepo actionFormRepo;

	private Map<String, String> defaultConfig;

	@BeforeEach
	void setup() {
		defaultConfig = new HashMap<>();
		defaultConfig.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		defaultConfig.put("AF_RPT_NAME", "AF.csv");
		defaultConfig.put("OF_RPT_NAME", "BT.csv");
		defaultConfig.put("ECMP_DTL_RPT_NAME", "EC_<END_DATE>.csv");
		defaultConfig.put("EXC_SUM_RPT_NAME", "SUM.zip");
		defaultConfig.put("EXC_RPT_SUB_FOLDER", "sub");
		defaultConfig.put("EXCOMP_SUM_NM", "ALL/NOT_{FORM_NO}_{LOC_ID}.csv");

		when(utility.getConfigList(anyString())).thenReturn(defaultConfig);
		when(utility.responseDate(any(LocalDateTime.class))).thenReturn("now");
	}

	/*
	 * ===================================================== getReportInfo - with
	 * data =====================================================
	 */
	@Test
	void testGetReportInfo_withData() throws Exception {

		ReportInfoReq req = new ReportInfoReq();
		req.setConfigKeys("KEY");
		req.setLookupType("TYPE");
		req.setFormInfoType("FORM");

		when(routeInfoRepo.getLookupValues(anyString())).thenReturn(Arrays.asList(new LookupDetails()));
		when(userFormRepo.getFormInfoList(anyString())).thenReturn(Arrays.asList(new UserFormInfoResp()));

		ReportInfoResp resp = service.getReportInfo(req);

		assertNotNull(resp);
	}

	/*
	 * ===================================================== getReportInfo -
	 * SQLException =====================================================
	 */
	@Test
	void testGetReportInfo_exception() throws Exception {

		when(routeInfoRepo.getLookupValues(anyString())).thenThrow(new SQLException());

		assertThrows(FormApprovalException.class, () -> service.getReportInfo(new ReportInfoReq()));
	}

	/*
	 * =====================================================
	 * downloadActionFormReport - data
	 * =====================================================
	 */
	@Test
	void testDownloadActionFormReport_success() throws Exception {

		ActionFormReportReq req = new ActionFormReportReq();
		req.setFormType("TR");

		ActionFormReportResp item = new ActionFormReportResp();
		item.setAfType("T");

		when(reportRepo.getActionFormReport(any())).thenReturn(Arrays.asList(item));

		Resource r = service.downloadActionFormReport(req);

		assertNotNull(r);
	}

	/*
	 * =====================================================
	 * downloadActionFormReport - empty
	 * =====================================================
	 */
	@Test
	void testDownloadActionFormReport_empty() throws Exception {

		ActionFormReportReq req = new ActionFormReportReq();
		req.setDescription("TEST");

		when(reportRepo.getActionFormReport(any())).thenReturn(Collections.emptyList());

		Resource r = service.downloadActionFormReport(req);

		assertNotNull(r);
		assertTrue(r.exists());
	}

	/*
	 * =====================================================
	 * downloadActionFormReport - SQLException
	 * =====================================================
	 */
	@Test
	void testDownloadActionFormReport_exception() throws Exception {

		when(reportRepo.getActionFormReport(any())).thenThrow(new SQLException());

		assertThrows(FormApprovalException.class, () -> service.downloadActionFormReport(new ActionFormReportReq()));
	}

	/*
	 * =====================================================
	 * downloadBudgetTransferReport - success
	 * =====================================================
	 */
	@Test
	void testDownloadBudgetTransferReport_success() throws Exception {

		when(reportRepo.getBudgetTransferReport(any())).thenReturn(Arrays.asList(new BudgetTransferRespReportResp()));

		Resource r = service.downloadBudgetTransferReport(new BudgetTransferReportReq());

		assertNotNull(r);
	}

	/*
	 * ===================================================== downloadExtraCompReport
	 * - detail =====================================================
	 */
	@Test
	void testDownloadExtraCompReport_detail() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();
		req.setReportType("DETAIL");
		req.setEndDate("2024-01-01");

		when(utility.convertDateFormat(anyString())).thenReturn("2024");
		when(reportRepo.getExtraCompReport(any())).thenReturn(Arrays.asList(new ExtraCompReportResp()));

		Resource r = service.downloadExtraCompReport(req);

		assertNotNull(r);
	}

	/*
	 * ===================================================== downloadExtraCompReport
	 * - summary branch =====================================================
	 */
	@Test
	void testDownloadExtraCompReport_summary() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();
		req.setReportType("SHHRT");

		when(zip4jUtility.zipMultipleFiles(anyList(), anyString(), anyString(), anyString(), any()))
				.thenReturn(File.createTempFile("sum", ".zip"));

		Resource r = service.downloadExtraCompReport(req);

		// summary may return null if no data
		assertNull(r);
	}

	/*
	 * ===================================================== fetchAllFileResp -
	 * success =====================================================
	 */
	@Test
	void testFetchAllFileResp_success() throws Exception {

		AllAttchFileReq req = new AllAttchFileReq();

		when(transportFormRepo.getTransAttachReport(any())).thenReturn(new ArrayList<>());
		when(budgetTransferFormRepo.getBudetAttachReport(any())).thenReturn(new ArrayList<>());
		when(actionFormRepo.getAttachReport(any())).thenReturn(new ArrayList<>());

		List<AttachFileResp> result = service.fetchAllFileResp(req, new ArrayList<>());

		assertNotNull(result);
	}

	/*
	 * ===================================================== fetchAllFileResp -
	 * exception =====================================================
	 */
	@Test
	void testFetchAllFileResp_exception() throws Exception {

		when(transportFormRepo.getTransAttachReport(any())).thenThrow(new SQLException());

		List<AttachFileResp> result = service.fetchAllFileResp(new AllAttchFileReq(), new ArrayList<>());

		assertNotNull(result);
	}

	/*
	 * ===================================================== getAllFileAttachment -
	 * no files =====================================================
	 */
	@Test
	void testGetAllFileAttachment_noFiles() throws Exception {

		when(transportFormRepo.getTransAttachReport(any())).thenReturn(Collections.emptyList());
		when(budgetTransferFormRepo.getBudetAttachReport(any())).thenReturn(Collections.emptyList());
		when(actionFormRepo.getAttachReport(any())).thenReturn(Collections.emptyList());

		Resource r = service.getAllFileAttachment(new AllAttchFileReq());

		assertNull(r);
	}

	@Test
	public void testDownloadPersonnelReport_INST_success() throws Exception {

		PersonnelReportReq req = new PersonnelReportReq();
		req.setReportType("INST");

		PersonnelReportResp resp = new PersonnelReportResp();
		resp.setActionItem("Action1");

		List<PersonnelReportResp> list = Arrays.asList(resp);

		when(reportRepo.getPersonnelReport(any())).thenReturn(list);

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("TEMPL_PATH", System.getProperty("java.io.tmpdir"));
		config.put("AFPERSRPT_INS_TEMPT", "template.html");
		config.put("PSNL_INST_RPT_NAME", "inst.pdf");
		config.put("PSNL_NINST_RPT_NAME", "ninst.pdf");

		when(utility.getConfigList(anyString())).thenReturn(config);

		File template = new File(System.getProperty("java.io.tmpdir"), "template.html");
		FileUtils.writeStringToFile(template, "{START_BODY}{ROW_START}data{ROW_END}{END_BODY}", StandardCharsets.UTF_8);

		when(utility.templateReplacersAction(ArgumentMatchers.<String, String>anyMap(), anyString(), anyInt()))
				.thenReturn(new HashMap<>());

		when(utility.templateReplacers(ArgumentMatchers.<String, String>anyMap(), any(PersonnelReportResp.class)))
				.thenReturn(new HashMap<>());

		when(utility.replaceString(ArgumentMatchers.<String, String>anyMap(), anyString()))
				.thenAnswer(invocation -> invocation.getArgument(1));

		when(utility.generatePDF(anyString(), anyString())).thenReturn("dummy/path.pdf");

		ReportServiceImpl spy = Mockito.spy(service);

		doReturn("finalHtml").when(spy).replaceCommon(anyString(), any(), any());

		Resource res = spy.downloadPersonnelReport(req);

		assertNotNull(res);
	}

	@Test
	public void testDownloadPersonnelReport_nonINST_success() throws Exception {

		PersonnelReportReq req = new PersonnelReportReq();
		req.setReportType("OTHER");

		when(reportRepo.getPersonnelReport(any())).thenReturn(new ArrayList<>());

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("TEMPL_PATH", System.getProperty("java.io.tmpdir"));
		config.put("AFPERSRPT_INS_TEMPT", "template.html");
		config.put("PSNL_INST_RPT_NAME", "inst.pdf");
		config.put("PSNL_NINST_RPT_NAME", "ninst.pdf");

		when(utility.getConfigList(anyString())).thenReturn(config);

		File template = new File(System.getProperty("java.io.tmpdir"), "template.html");
		FileUtils.writeStringToFile(template, "{START_BODY}<div>No Data</div>{END_BODY}", StandardCharsets.UTF_8);

		when(utility.replaceString(ArgumentMatchers.<String, String>anyMap(), anyString()))
				.thenAnswer(invocation -> invocation.getArgument(1));

		when(utility.generatePDF(anyString(), anyString())).thenAnswer(invocation -> invocation.getArgument(1));

		ReportServiceImpl spy = Mockito.spy(service);
		doReturn("finalHtml").when(spy).replaceCommon(anyString(), any(), any());

		Resource res = spy.downloadPersonnelReport(req);

		assertNotNull(res);
	}

	@Test
	public void testReplaceCommon_INST() {

		PersonnelReportReq req = new PersonnelReportReq();
		req.setReportType("INST");

		String input = "{STR_HEADER}{INS_START}INST_HEADER{INS_END}{END_HEADER}" + "{START_BODY}BODY{END_BODY}"
				+ "{ROW_START}ROW{ROW_END}";

		StringBuilder builder = new StringBuilder("REPLACED_BODY");

		when(utility.printJson(any())).thenReturn("json");

		String result = service.replaceCommon(input, builder, req);

		assertNotNull(result);
		assertTrue(result.contains("INST_HEADER"));
		assertTrue(result.contains("REPLACED_BODY"));
		assertFalse(result.contains("{START_BODY}"));
	}

	@Test
	public void testReplaceCommon_nonINST() {

		PersonnelReportReq req = new PersonnelReportReq();
		req.setReportType("OTHER");

		String input = "{STR_HEADER}{NON_INS_START}NON_INST_HEADER{NON_INS_END}{END_HEADER}"
				+ "{START_BODY}BODY{END_BODY}";

		StringBuilder builder = new StringBuilder("NEW_BODY");

		when(utility.printJson(any())).thenReturn("json");

		String result = service.replaceCommon(input, builder, req);

		assertNotNull(result);
		assertTrue(result.contains("NON_INST_HEADER"));
		assertTrue(result.contains("NEW_BODY"));
	}

	@Test
	public void testReplaceCommon_removesAllTags() {

		PersonnelReportReq req = new PersonnelReportReq();
		req.setReportType("INST");

		String input = "{STR_HEADER}{INS_START}H{INS_END}{END_HEADER}" + "{START_BODY}B{END_BODY}"
				+ "{ROW_START}R{ROW_END}";

		StringBuilder builder = new StringBuilder("X");

		when(utility.printJson(any())).thenReturn("json");

		String result = service.replaceCommon(input, builder, req);

		assertFalse(result.contains("{STR_HEADER}"));
		assertFalse(result.contains("{END_HEADER}"));
		assertFalse(result.contains("{START_BODY}"));
		assertFalse(result.contains("{END_BODY}"));
		assertFalse(result.contains("{ROW_START}"));
		assertFalse(result.contains("{ROW_END}"));
	}

	@Test
	public void testReplaceCommon_missingTags() {

		PersonnelReportReq req = new PersonnelReportReq();
		req.setReportType("INST");

		String input = "NO_TAGS_PRESENT";

		StringBuilder builder = new StringBuilder("DATA");

		when(utility.printJson(any())).thenReturn("json");

		String result = service.replaceCommon(input, builder, req);

		assertNotNull(result);
		assertEquals("NO_TAGS_PRESENT", result); // unchanged
	}

	@Test
	public void testProcessCsvSummeryReport_success() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();

		String tempDir = System.getProperty("java.io.tmpdir");

		Map<String, String> config = new HashMap<>();
		config.put("EXC_SUM_RPT_NAME", "test.zip");
		config.put("EXC_RPT_SUB_FOLDER", "sub");

		AttachFileResp fileResp = new AttachFileResp("file.csv", new File(tempDir, "file.csv"));

		ReportServiceImpl spy = Mockito.spy(service);

		doReturn(Arrays.asList(fileResp)).when(spy).generationOfSummeryReport(any(), anyString(), anyMap());

		File zipFile = new File(tempDir, "test.zip");

		when(zip4jUtility.zipMultipleFiles(anyList(), anyString(), anyString(), anyString(), anyMap()))
				.thenReturn(zipFile);

		File result = spy.processCsvSummeryReport(req, tempDir, config);

		assertNotNull(result);
	}

	@Test
	public void testProcessCsvSummeryReport_emptyList() {

		ExtraCompReportReq req = new ExtraCompReportReq();
		String tempDir = System.getProperty("java.io.tmpdir");

		Map<String, String> config = new HashMap<>();

		ReportServiceImpl spy = Mockito.spy(service);

		doReturn(new ArrayList<>()).when(spy).generationOfSummeryReport(any(), anyString(), anyMap());

		File result = spy.processCsvSummeryReport(req, tempDir, config);

		assertNull(result);
	}

	@Test
	public void testProcessCsvSummeryReport_exception() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();
		String tempDir = System.getProperty("java.io.tmpdir");

		Map<String, String> config = new HashMap<>();
		config.put("EXC_SUM_RPT_NAME", "test.zip");
		config.put("EXC_RPT_SUB_FOLDER", "sub");

		AttachFileResp fileResp = new AttachFileResp("file.csv", new File("file.csv"));

		ReportServiceImpl spy = Mockito.spy(service);

		doReturn(Arrays.asList(fileResp)).when(spy).generationOfSummeryReport(any(), anyString(), anyMap());

		when(zip4jUtility.zipMultipleFiles(anyList(), anyString(), anyString(), anyString(), anyMap()))
				.thenThrow(new IOException("zip error"));

		File result = spy.processCsvSummeryReport(req, tempDir, config);

		assertNull(result);
	}

	@Test
	public void testGenerationOfSummeryReport_success() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();
		String tempDir = System.getProperty("java.io.tmpdir");

		Map<String, String> config = new HashMap<>();
		config.put("EXCOMP_SUM_NM", "ALL/NOT_{FORM_NO}_{LOC_ID}.csv");

		ExtracompReportFormNo formNo = new ExtracompReportFormNo();
		formNo.setFormNo(1L);

		when(reportRepo.getExtraCompFormNoSummaryReport(any())).thenReturn(Arrays.asList(formNo));

		ExtracompSummaryReport summary = new ExtracompSummaryReport();
		summary.setLocationCode("100");

		when(reportRepo.getExtraCompSummaryReport(any())).thenReturn(Arrays.asList(summary));

		when(utility.getTheComma(anyString(), anyInt())).thenReturn(",");

		ReportServiceImpl spy = Mockito.spy(service);

		doNothing().when(spy).writeToCsvECSummery(anyString(), anyList());

		List<AttachFileResp> result = spy.generationOfSummeryReport(req, tempDir, config);

		assertNotNull(result);
		assertFalse(result.isEmpty());
	}

	@Test
	public void testGenerationOfSummeryReport_empty() throws SQLException {

		ExtraCompReportReq req = new ExtraCompReportReq();
		String tempDir = System.getProperty("java.io.tmpdir");

		Map<String, String> config = new HashMap<>();

		when(reportRepo.getExtraCompFormNoSummaryReport(any())).thenReturn(new ArrayList<>());

		List<AttachFileResp> result = service.generationOfSummeryReport(req, tempDir, config);

		assertTrue(result.isEmpty());
	}

	@Test
	public void testGenerationOfSummeryReport_exception() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();

		when(reportRepo.getExtraCompFormNoSummaryReport(any())).thenThrow(new SQLException("DB error"));

		assertThrows(FormApprovalException.class,
				() -> service.generationOfSummeryReport(req, System.getProperty("java.io.tmpdir"), new HashMap<>()));
	}

	@Test
	public void testAllCsvFileName() {

		String csvName = "ALL/NOT_{FORM_NO}_{LOC_ID}_{START_HR}X{END_HR}.csv";

		String result = service.allCsvFileName(csvName, "ALL");

		assertNotNull(result);
		assertFalse(result.contains("{FORM_NO}"));
		assertFalse(result.contains("{LOC_ID}"));
		assertFalse(result.contains("{START_HR}"));
	}

	@Test
	void testWriteToCsvAF_success() {

		String path = System.getProperty("java.io.tmpdir") + File.separator + "af_test.csv";

		ActionFormReportResp item = new ActionFormReportResp();
		item.setAfType("TYPE");
		item.setAfNo(100L);

		List<ActionFormReportResp> list = Arrays.asList(item);

		when(utility.printJson(any())).thenReturn("json");

		service.writeToCsvAF(path, list);

		File file = new File(path);

		assertTrue(file.exists());
		assertTrue(file.length() > 0);

		file.delete();
	}

	@Test
	void testWriteToCsvAF_emptyList() {

		String path = System.getProperty("java.io.tmpdir") + File.separator + "af_empty.csv";

		when(utility.printJson(any())).thenReturn("json");

		service.writeToCsvAF(path, new ArrayList<>());

		File file = new File(path);

		assertTrue(file.exists());

		file.delete();
	}

	@Test
	void testGetTheSpaceHeader() {

		String[] headers = { "AF Type", "AF No#", "RoutingNo" };

		String result = service.getTheSpaceHeader("   ", headers);

		assertNotNull(result);

		assertTrue(result.contains("\"AF Type\""));
		assertTrue(result.contains("\"AF No#\""));
		assertTrue(result.contains("RoutingNo"));
	}

	@Test
	void testDownloadBudgetTransferReport_exception() throws Exception {

	    when(reportRepo.getBudgetTransferReport(any()))
	            .thenThrow(new SQLException());

	    assertThrows(FormApprovalException.class,
	            () -> service.downloadBudgetTransferReport(
	                    new BudgetTransferReportReq()));
	}

	@Test
	void testDownloadExtraCompReport_noData() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();
		req.setReportType("DETAIL");

		when(reportRepo.getExtraCompReport(any())).thenReturn(new ArrayList<>());

		Resource r = service.downloadExtraCompReport(req);

		assertNull(r);
	}

	@Test
	void testDownloadExtraCompReport_SHHRT_withFile() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();
		req.setReportType("SHHRT");

		File tempFile = File.createTempFile("summary", ".zip");

		ReportServiceImpl spy = Mockito.spy(service);

		doReturn(tempFile).when(spy).processCsvSummeryReport(any(), anyString(), anyMap());

		Resource resource = spy.downloadExtraCompReport(req);

		assertNotNull(resource);
		assertTrue(resource.exists());
	}

	@Test
	void testDownloadExtraCompReport_detail_success() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();
		req.setReportType("DETAIL");
		req.setEndDate("2024-01-01");

		ExtraCompReportResp resp = new ExtraCompReportResp();
		resp.setFormNo("100");

		when(utility.convertDateFormat(anyString())).thenReturn("2024");

		when(reportRepo.getExtraCompReport(any())).thenReturn(Arrays.asList(resp));

		Resource resource = service.downloadExtraCompReport(req);

		assertNotNull(resource);
		assertTrue(resource.exists());
	}

	@Test
	void testDownloadExtraCompReport_exception() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();
		req.setReportType("DETAIL");

		when(reportRepo.getExtraCompReport(any())).thenThrow(new SQLException("DB Error"));

		assertThrows(FormApprovalException.class, () -> service.downloadExtraCompReport(req));
	}

	@Test
	void testProcessCsvSummeryReport_IOException() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();

		String tempDir = System.getProperty("java.io.tmpdir");

		Map<String, String> config = new HashMap<>();
		config.put("EXC_SUM_RPT_NAME", "test.zip");
		config.put("EXC_RPT_SUB_FOLDER", "sub");

		AttachFileResp attachFile = new AttachFileResp("file.csv", new File("file.csv"));

		ReportServiceImpl spy = Mockito.spy(service);

		doReturn(Arrays.asList(attachFile)).when(spy).generationOfSummeryReport(any(), anyString(), anyMap());

		when(zip4jUtility.zipMultipleFiles(anyList(), anyString(), anyString(), anyString(), anyMap()))
				.thenThrow(new java.io.IOException("ZIP ERROR"));

		File result = spy.processCsvSummeryReport(req, tempDir, config);

		assertNull(result);
	}

	@Test
	void testGenerationOfSummeryReport_fileProcessing() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();

		String tempDir = System.getProperty("java.io.tmpdir");

		Map<String, String> config = new HashMap<>();
		config.put("EXCOMP_SUM_NM", "ALL/NOT_{FORM_NO}_{LOC_ID}.csv");

		ExtracompReportFormNo formNo = new ExtracompReportFormNo();
		formNo.setFormNo(101L);

		when(reportRepo.getExtraCompFormNoSummaryReport(any())).thenReturn(Arrays.asList(formNo));

		ExtracompSummaryReport summary = new ExtracompSummaryReport();
		summary.setLocationCode("LOC1");

		when(reportRepo.getExtraCompSummaryReport(any())).thenReturn(Arrays.asList(summary));

		when(utility.getTheComma(anyString(), anyInt())).thenReturn(",");

		ReportServiceImpl spy = Mockito.spy(service);

		doAnswer(invocation -> {

			String csvPath = invocation.getArgument(0);

			File file = new File(csvPath);

			FileUtils.writeStringToFile(file, "HEADER\nDATA\n\n", StandardCharsets.UTF_8);

			return null;

		}).when(spy).writeToCsvECSummery(anyString(), anyList());

		List<AttachFileResp> result = spy.generationOfSummeryReport(req, tempDir, config);

		assertNotNull(result);
		assertFalse(result.isEmpty());
	}

	@Test
	void testProcessCsvSummeryReport_ioException() throws Exception {
		ExtraCompReportReq req = new ExtraCompReportReq();

		String tempDir = System.getProperty("java.io.tmpdir");

		Map<String, String> config = new HashMap<>();
		config.put("EXC_SUM_RPT_NAME", "test.zip");
		config.put("EXC_RPT_SUB_FOLDER", "sub");

		AttachFileResp fileResp = new AttachFileResp("file.csv", new File("file.csv"));

		ReportServiceImpl spy = Mockito.spy(service);

		doReturn(Arrays.asList(fileResp)).when(spy).generationOfSummeryReport(any(), anyString(), anyMap());

		when(zip4jUtility.zipMultipleFiles(anyList(), anyString(), anyString(), anyString(), anyMap()))
				.thenThrow(new IOException("zip error"));

		File result = spy.processCsvSummeryReport(req, tempDir, config);

		assertNull(result);

	}

	@Test
	void testWriteToCsvAF_createsParentDirectory() {

		String baseDir = System.getProperty("java.io.tmpdir") + File.separator + "newFolder" + System.nanoTime();

		String csvPath = baseDir + File.separator + "report.csv";

		ActionFormReportResp resp = new ActionFormReportResp();
		resp.setAfType("TYPE");

		List<ActionFormReportResp> list = Arrays.asList(resp);

		when(utility.printJson(any())).thenReturn("json");

		service.writeToCsvAF(csvPath, list);

		File parentDir = new File(baseDir);

		assertTrue(parentDir.exists());
		assertTrue(parentDir.isDirectory());

		File csvFile = new File(csvPath);

		assertTrue(csvFile.exists());

		csvFile.delete();
		parentDir.delete();
	}

	@Test
	void testWriteToCsvEC_emptyFundingSource() {

		String path = System.getProperty("java.io.tmpdir") + File.separator + "ec_empty.csv";

		ExtraCompReportResp item = new ExtraCompReportResp();

		item.setFundingsource("");
		item.setFormNo("100");

		List<ExtraCompReportResp> list = Arrays.asList(item);

		when(utility.printJson(any())).thenReturn("json");

		service.writeToCsvEC(path, list);

		File file = new File(path);

		assertTrue(file.exists());

		file.delete();
	}

	@Test
	void testWriteToCsvEC_withFundingSource() {

		String path = System.getProperty("java.io.tmpdir") + File.separator + "ec_funding.csv";

		ExtraCompReportResp item = new ExtraCompReportResp();

		item.setFundingsource("123456");
		item.setFormNo("100");

		when(utility.formatAccountNumberWithDot(anyString())).thenReturn("123.456");

		when(utility.printJson(any())).thenReturn("json");

		service.writeToCsvEC(path, Arrays.asList(item));

		File file = new File(path);

		assertTrue(file.exists());

		file.delete();
	}

	@Test
	void testWriteToCsvEC_ioException() {

		String invalidPath = "\0invalid.csv";

		ExtraCompReportResp item = new ExtraCompReportResp();

		item.setFundingsource("");

		when(utility.printJson(any())).thenReturn("json");

		service.writeToCsvEC(invalidPath, Arrays.asList(item));

		// no exception expected because method catches IOException
	}

	@Test
	void testWriteToCsvECSummery_emptyFundingSource() {

		String dir = System.getProperty("java.io.tmpdir") + File.separator + "ecs" + System.nanoTime();

		String path = dir + File.separator + "summary.csv";

		ExtracompSummaryReport item = new ExtracompSummaryReport();

		item.setFundingSource("");
		item.setName("NAME");

		when(utility.printJson(any())).thenReturn("json");

		service.writeToCsvECSummery(path, Arrays.asList(item));

		File file = new File(path);

		assertTrue(file.exists());

		file.delete();
		new File(dir).delete();
	}

	@Test
	void testWriteToCsvECSummery_withFundingSource() {

		String path = System.getProperty("java.io.tmpdir") + File.separator + "ecs_funding.csv";

		ExtracompSummaryReport item = new ExtracompSummaryReport();

		item.setFundingSource("123456");

		when(utility.formatAccountNumberWithDot(anyString())).thenReturn("123.456");

		when(utility.printJson(any())).thenReturn("json");

		service.writeToCsvECSummery(path, Arrays.asList(item));

		File file = new File(path);

		assertTrue(file.exists());

		file.delete();
	}

	@Test
	void testWriteToCsvECSummery_ioException() {

		String invalidPath = "\0summary.csv";

		ExtracompSummaryReport item = new ExtracompSummaryReport();

		item.setFundingSource("");

		when(utility.printJson(any())).thenReturn("json");

		service.writeToCsvECSummery(invalidPath, Arrays.asList(item));

	}

	@Test
	void testGetAllFileAttachment_initializationCoverage() throws Exception {

		AllAttchFileReq req = new AllAttchFileReq();

		req.setZipFileName("custom.zip");
		req.setZipsubFolderName("customFolder");

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("ALL_ATCH_RPT_NAME", "default.zip");
		config.put("ALL_ATCH_SUB_FOLDER", "defaultFolder");

		when(utility.getConfigList(anyString())).thenReturn(config);

		when(transportFormRepo.getTransAttachReport(any())).thenReturn(Collections.emptyList());

		when(budgetTransferFormRepo.getBudetAttachReport(any())).thenReturn(Collections.emptyList());

		when(actionFormRepo.getAttachReport(any())).thenReturn(Collections.emptyList());

		Resource result = service.getAllFileAttachment(req);

		assertNull(result);
	}

	@Test
	void testGetAllFileAttachment_defaultZipValuesCoverage() throws Exception {

		AllAttchFileReq req = new AllAttchFileReq();

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("ALL_ATCH_RPT_NAME", "default.zip");
		config.put("ALL_ATCH_SUB_FOLDER", "defaultFolder");

		when(utility.getConfigList(anyString())).thenReturn(config);

		when(transportFormRepo.getTransAttachReport(any())).thenReturn(Collections.emptyList());

		when(budgetTransferFormRepo.getBudetAttachReport(any())).thenReturn(Collections.emptyList());

		when(actionFormRepo.getAttachReport(any())).thenReturn(Collections.emptyList());

		Resource result = service.getAllFileAttachment(req);

		assertNull(result);
	}

	@Test
	void testGetAllFileAttachment_storageS_success() throws Exception {

		AllAttchFileReq req = new AllAttchFileReq();

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("ALL_ATCH_RPT_NAME", "test.zip");
		config.put("ALL_ATCH_SUB_FOLDER", "sub");
		config.put("S3BUCKETFOLDER", "bucketFolder");
		config.put("S3ACCESSKEY", "key");
		config.put("S3SECRETKEY", "secret");
		config.put("S3LIBBKTNAME", "bucket");
		config.put("S3BUCKETREGION", "region");

		when(utility.getConfigList(anyString())).thenReturn(config);

		AttachFileResp file = new AttachFileResp();
		file.setFormId(1L);
		file.setFormNo(100L);
		file.setFileIndicator("S");
		file.setFileExtn("pdf");
		file.setFileGuid("guid.txt");
		file.setFileName("doc.pdf");
		file.setRenameFile("renamed.pdf");

		when(transportFormRepo.getTransAttachReport(any())).thenReturn(Arrays.asList(file));

		when(budgetTransferFormRepo.getBudetAttachReport(any())).thenReturn(Collections.emptyList());

		when(actionFormRepo.getAttachReport(any())).thenReturn(Collections.emptyList());

		when(utility.getDocEncPass(anyString(), anyString())).thenReturn("pass");

		FormSubFolderResp subFolder = new FormSubFolderResp();
		subFolder.setSubFolder("FORM");

		when(fileUploadRepo.getFormSubfolder(anyLong())).thenReturn(Arrays.asList(subFolder));

		File tempFile = File.createTempFile("decoded", ".pdf");

		when(utility.downloadFromS3AsStream(anyString(), anyString(), anyString(), anyString(), anyString(),
				anyString(), anyString(), anyBoolean(), anyString(), anyString(), anyString(), anyString()))
				.thenReturn(tempFile);

		File zipFile = File.createTempFile("test", ".zip");

		when(zip4jUtility.zipMultipleFiles(anyList(), anyString(), anyString(), anyString(), anyMap()))
				.thenReturn(zipFile);

		Resource result = service.getAllFileAttachment(req);

		assertNotNull(result);
		assertTrue(result.exists());
	}

	@Test
	void testGetAllFileAttachment_localFile_success() throws Exception {

		AllAttchFileReq req = new AllAttchFileReq();

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("ALL_ATCH_RPT_NAME", "test.zip");
		config.put("ALL_ATCH_SUB_FOLDER", "sub");
		config.put("FPATH", System.getProperty("java.io.tmpdir"));

		when(utility.getConfigList(anyString())).thenReturn(config);

		AttachFileResp file = new AttachFileResp();
		file.setFormId(1L);
		file.setFormNo(100L);
		file.setFileIndicator("L");
		file.setFileExtn("pdf");
		file.setFileGuid("guid");
		file.setFileName("doc.pdf");
		file.setRenameFile("renamed.pdf");

		when(transportFormRepo.getTransAttachReport(any())).thenReturn(Arrays.asList(file));

		when(budgetTransferFormRepo.getBudetAttachReport(any())).thenReturn(Collections.emptyList());

		when(actionFormRepo.getAttachReport(any())).thenReturn(Collections.emptyList());

		when(utility.getDocEncPass(anyString(), anyString())).thenReturn("pass");

		FormSubFolderResp subFolder = new FormSubFolderResp();
		subFolder.setSubFolder("FORM");

		when(fileUploadRepo.getFormSubfolder(anyLong())).thenReturn(Arrays.asList(subFolder));

		File decodedFile = File.createTempFile("decoded", ".pdf");
		File unzippedFile = File.createTempFile("unzipped", ".pdf");

		when(utility.decodeAndSaveFile(any(), anyString(), anyString())).thenReturn(decodedFile);

		when(utility.getUnzippedFile(any(), anyString(), anyString(), anyString(), anyString(), anyString()))
				.thenReturn(unzippedFile);

		File zipFile = File.createTempFile("test", ".zip");

		when(zip4jUtility.zipMultipleFiles(anyList(), anyString(), anyString(), anyString(), anyMap()))
				.thenReturn(zipFile);

		Resource result = service.getAllFileAttachment(req);

		assertNotNull(result);
	}

	@Test
	void testGetAllFileAttachment_decodedFileNull() throws Exception {

		AllAttchFileReq req = new AllAttchFileReq();

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("FPATH", System.getProperty("java.io.tmpdir"));

		when(utility.getConfigList(anyString())).thenReturn(config);

		AttachFileResp file = new AttachFileResp();
		file.setFormId(1L);
		file.setFormNo(100L);
		file.setFileIndicator("L");
		file.setFileExtn("pdf");
		file.setFileGuid("guid");
		file.setFileName("doc.pdf");

		when(transportFormRepo.getTransAttachReport(any())).thenReturn(Arrays.asList(file));

		when(budgetTransferFormRepo.getBudetAttachReport(any())).thenReturn(Collections.emptyList());

		when(actionFormRepo.getAttachReport(any())).thenReturn(Collections.emptyList());

		when(fileUploadRepo.getFormSubfolder(anyLong())).thenReturn(Collections.emptyList());

		when(utility.decodeAndSaveFile(any(), anyString(), anyString())).thenReturn(null);

		Resource result = service.getAllFileAttachment(req);

		assertNull(result);
	}

	@Test
	void testGetAllFileAttachment_exceptionInsideLoop() throws Exception {

		AllAttchFileReq req = new AllAttchFileReq();

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));

		when(utility.getConfigList(anyString())).thenReturn(config);

		AttachFileResp file = new AttachFileResp();
		file.setFormId(1L);
		file.setFormNo(100L);
		file.setFileIndicator("S");
		file.setFileExtn("pdf");
		file.setFileGuid("guid");
		file.setFileName("doc.pdf");

		when(transportFormRepo.getTransAttachReport(any())).thenReturn(Arrays.asList(file));

		when(budgetTransferFormRepo.getBudetAttachReport(any())).thenReturn(Collections.emptyList());

		when(actionFormRepo.getAttachReport(any())).thenReturn(Collections.emptyList());

		when(utility.getDocEncPass(anyString(), anyString())).thenThrow(new RuntimeException("mock exception"));

		Resource result = service.getAllFileAttachment(req);

		assertNull(result);
	}

	@Test
	void testGetAllFileAttachment_zipSuccess() throws Exception {

		AllAttchFileReq req = new AllAttchFileReq();

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("ALL_ATCH_RPT_NAME", "test.zip");
		config.put("ALL_ATCH_SUB_FOLDER", "sub");
		config.put("S3BUCKETFOLDER", "folder");
		config.put("S3ACCESSKEY", "key");
		config.put("S3SECRETKEY", "secret");
		config.put("S3LIBBKTNAME", "bucket");
		config.put("S3BUCKETREGION", "region");

		when(utility.getConfigList(anyString())).thenReturn(config);

		AttachFileResp file = new AttachFileResp();
		file.setFormId(1L);
		file.setFormNo(10L);
		file.setFileIndicator("S");
		file.setFileExtn("pdf");
		file.setFileGuid("guid");
		file.setFileName("doc.pdf");
		file.setRenameFile("rename.pdf");

		when(transportFormRepo.getTransAttachReport(any())).thenReturn(Arrays.asList(file));

		when(budgetTransferFormRepo.getBudetAttachReport(any())).thenReturn(Collections.emptyList());

		when(actionFormRepo.getAttachReport(any())).thenReturn(Collections.emptyList());

		when(utility.getDocEncPass(anyString(), anyString())).thenReturn("pass");

		FormSubFolderResp sub = new FormSubFolderResp();
		sub.setSubFolder("FORM");

		when(fileUploadRepo.getFormSubfolder(anyLong())).thenReturn(Arrays.asList(sub));

		File decodedFile = File.createTempFile("decoded", ".pdf");

		when(utility.downloadFromS3AsStream(anyString(), anyString(), anyString(), anyString(), anyString(),
				anyString(), anyString(), anyBoolean(), anyString(), anyString(), anyString(), anyString()))
				.thenReturn(decodedFile);

		File zipFile = File.createTempFile("final", ".zip");

		when(zip4jUtility.zipMultipleFiles(anyList(), anyString(), anyString(), anyString(), anyMap()))
				.thenReturn(zipFile);

		Resource result = service.getAllFileAttachment(req);

		assertNotNull(result);
		assertTrue(result.exists());
	}

	@Test
	void testGetAllFileAttachment_downloadableFilesEmpty() throws Exception {

		AllAttchFileReq req = new AllAttchFileReq();

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));

		when(utility.getConfigList(anyString())).thenReturn(config);

		when(transportFormRepo.getTransAttachReport(any())).thenReturn(Collections.emptyList());

		when(budgetTransferFormRepo.getBudetAttachReport(any())).thenReturn(Collections.emptyList());

		when(actionFormRepo.getAttachReport(any())).thenReturn(Collections.emptyList());

		Resource result = service.getAllFileAttachment(req);

		assertNull(result);
	}

	@Test
	void testGetAllFileAttachment_success() throws Exception {

		AllAttchFileReq req = new AllAttchFileReq();

		AttachFileResp file = new AttachFileResp();
		file.setFormNo(1L);
		file.setFormId(1L);
		file.setFileIndicator("S");
		file.setFileExtn("pdf");
		file.setFileGuid("123.txt");
		file.setFileName("test.pdf");
		file.setRenameFile("renamed.pdf");

		List<AttachFileResp> input = Arrays.asList(file);

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("S3BUCKETFOLDER", "bucket");
		config.put("S3ACCESSKEY", "a");
		config.put("S3SECRETKEY", "b");
		config.put("S3LIBBKTNAME", "c");
		config.put("S3BUCKETREGION", "ap-south-1");
		config.put("ALL_ATCH_RPT_NAME", "zipfile.zip");
		config.put("ALL_ATCH_SUB_FOLDER", "sub");

		when(utility.getConfigList(anyString())).thenReturn(config);

		when(fileUploadRepo.getFormSubfolder(anyLong())).thenReturn(Collections.emptyList());

		when(utility.getDocEncPass(anyString(), anyString())).thenReturn("pass");

		// 🔥 IMPORTANT: mock S3 download
		File tempFile = File.createTempFile("test", ".pdf");

		when(utility.downloadFromS3AsStream(any(), any(), any(), any(), any(), any(), any(), anyBoolean(), any(), any(),
				any(), anyString())).thenReturn(tempFile);

		when(zip4jUtility.zipMultipleFiles(anyList(), anyString(), anyString(), anyString(), any()))
				.thenReturn(new File(System.getProperty("java.io.tmpdir"), "out.zip"));

		Resource result = service.getAllFileAttachment(req);

		assertNotNull(result);
	}

}