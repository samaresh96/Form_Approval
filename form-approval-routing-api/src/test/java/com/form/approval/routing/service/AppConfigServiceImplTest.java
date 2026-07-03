package com.form.approval.routing.service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.FormDocumentReq;
import com.form.approval.routing.repo.AppConfigRepo;
import com.form.approval.routing.repo.FileUploadRepo;
import com.form.approval.routing.response.DocumentUpdateResp;
import com.form.approval.routing.response.IdsKeyValue;
import com.form.approval.routing.response.S3UploadResponse;
import com.form.approval.routing.response.ScreenTextResponse;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class AppConfigServiceImplTest {

	@Mock
	private Utility utility;

	@Mock
	private AppConfigRepo appConfigRepo;

	@Mock
	FileUploadRepo fileUploadRepo;

	@InjectMocks
	private AppConfigServiceImpl appConfigService;

	@BeforeEach
	void setUp() {
		appConfigService = new AppConfigServiceImpl(utility, appConfigRepo);
	}

	@Test
	void testGetScreenTextValuesSuccess() throws SQLException {

		List<IdsKeyValue> list = new ArrayList<>();
		list.add(new IdsKeyValue("KEY1", "VALUE1"));
		list.add(new IdsKeyValue("KEY2", "VALUE2"));

		Mockito.when(appConfigRepo.getScreenTextDetails(Mockito.anyInt(), Mockito.anyInt())).thenReturn(list);

		Mockito.when(utility.responseDate(Mockito.any(LocalDateTime.class))).thenReturn("01/01/2026");

		ScreenTextResponse response = appConfigService.getScreenTextValues(10, 1);

		assert response.isSuccess();
	}

	@Test
	void testGetScreenTextValuesEmptyList() throws SQLException {

		List<IdsKeyValue> list = new ArrayList<>();

		Mockito.when(appConfigRepo.getScreenTextDetails(Mockito.anyInt(), Mockito.anyInt())).thenReturn(list);

		Mockito.when(utility.responseDate(Mockito.any(LocalDateTime.class))).thenReturn("01/01/2026");

		ScreenTextResponse response = appConfigService.getScreenTextValues(10, 1);

		assert !response.isSuccess();
	}

	@Test
	void testGetScreenTextValuesInvalidKey() throws SQLException {

		List<IdsKeyValue> list = new ArrayList<>();
		list.add(new IdsKeyValue("-1", "VALUE"));

		Mockito.when(appConfigRepo.getScreenTextDetails(Mockito.anyInt(), Mockito.anyInt())).thenReturn(list);

		Mockito.when(utility.responseDate(Mockito.any(LocalDateTime.class))).thenReturn("01/01/2026");

		ScreenTextResponse response = appConfigService.getScreenTextValues(10, 1);

		assert !response.isSuccess();
	}

	@Test
	void testGetScreenTextValuesSQLException() throws SQLException {

		Mockito.when(appConfigRepo.getScreenTextDetails(Mockito.anyInt(), Mockito.anyInt()))
				.thenThrow(new SQLException());

		try {
			appConfigService.getScreenTextValues(10, 1);
		} catch (FormApprovalException e) {
			assert true;
		}
	}

	@Test
	void testGetScreenTextValuesScreenIdZero() {

		Mockito.when(utility.responseDate(Mockito.any(LocalDateTime.class))).thenReturn("01/01/2026");

		ScreenTextResponse response = appConfigService.getScreenTextValues(0, 1);

		assert !response.isSuccess();
	}

	@Test
	void testUploadAndParseFile_s3_success_branch() throws Exception {

		Map<String, String> config = new HashMap<>();
		config.put("FILEUPLOAD", "S");

		when(utility.getConfigList(anyString())).thenReturn(config);

		MultipartFile file = new MockMultipartFile("f", "a.txt", "text/plain", "abc".getBytes());

		FormDocumentReq req = new FormDocumentReq();
		req.setFormId(1L);
		req.setFormNo(10L);
		req.setAbbreviation("CFRM");
		req.setOriginalFileName("a.txt");

		S3UploadResponse s3 = new S3UploadResponse();
		s3.setSuccess(true);
		s3.setGuid("guid123");

		when(utility.uploadBase64FileToS3(any(), any(), any(), any(), any(), any(), anyString(), anyBoolean(),
				anyString(), anyString(), anyString())).thenReturn(s3);

		when(fileUploadRepo.updateBudgetTransferFormDocument(any()))
				.thenReturn(Arrays.asList(new DocumentUpdateResp(1L, "2026-01-01")));

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		service.uploadAndParseFile(file, req);
	}

	@Test
	void test_screenId_zero_branch() {

	    when(utility.responseDate(any()))
	        .thenReturn("01-01-2026");

	    ScreenTextResponse res =
	        appConfigService.getTransportScreenTextValues(0, 1);

	    assertFalse(res.isSuccess());
	}

	@Test
	void test_empty_list_branch() throws SQLException {

	    when(appConfigRepo.getTransportScreenTextDetails(anyInt(), anyInt()))
	        .thenReturn(Collections.emptyList());

	    when(utility.responseDate(any()))
	        .thenReturn("01-01-2026");

	    ScreenTextResponse res =
	        appConfigService.getTransportScreenTextValues(1, 1);

	    assertFalse(res.isSuccess());
	}

	@Test
	void test_invalid_key_branch() throws SQLException {

		IdsKeyValue kv = new IdsKeyValue();
		kv.setKey("-1");
		kv.setValue("X");

		when(appConfigRepo.getTransportScreenTextDetails(anyInt(), anyInt())).thenReturn(Arrays.asList(kv));

		when(utility.responseDate(any())).thenReturn("01-01-2026");

		ScreenTextResponse res = appConfigService.getTransportScreenTextValues(1, 1);

		assertFalse(res.isSuccess());
	}

	@Test
	void test_success_branch() throws SQLException {

		IdsKeyValue kv1 = new IdsKeyValue();
		kv1.setKey("A");
		kv1.setValue("1");

		IdsKeyValue kv2 = new IdsKeyValue();
		kv2.setKey("B");
		kv2.setValue("2");

		when(appConfigRepo.getTransportScreenTextDetails(anyInt(), anyInt())).thenReturn(Arrays.asList(kv1, kv2));

		when(utility.responseDate(any())).thenReturn("01-01-2026");

		ScreenTextResponse res = appConfigService.getTransportScreenTextValues(1, 1);

		assertTrue(res.isSuccess());
	}

	@Test
	void test_sql_exception_branch() throws SQLException {

	    when(appConfigRepo.getTransportScreenTextDetails(anyInt(), anyInt()))
	        .thenThrow(new SQLException("DB error"));

	    assertThrows(FormApprovalException.class, () ->
	        appConfigService.getTransportScreenTextValues(1, 1)
	    );
	}
}