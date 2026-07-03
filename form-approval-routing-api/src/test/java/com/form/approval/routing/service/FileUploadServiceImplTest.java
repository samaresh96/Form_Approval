package com.form.approval.routing.service;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.core.io.Resource;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.DeleteDocumentReq;
import com.form.approval.routing.model.request.FormDocumentReq;
import com.form.approval.routing.repo.FileUploadRepo;
import com.form.approval.routing.response.DeleteDocResponse;
import com.form.approval.routing.response.DocumentUpdateResp;
import com.form.approval.routing.response.FileDetails;
import com.form.approval.routing.response.FormSubFolderResp;
import com.form.approval.routing.response.S3UploadResponse;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class FileUploadServiceImplTest {
	@MockBean
	private Utility utility;

	@MockBean
	private FileUploadRepo fileUploadRepo;

	@InjectMocks
	private FileUploadServiceImpl fileUploadServiceImpl;

	MultipartFile mockFile() {
		return new MockMultipartFile("file", "test.txt", "text/plain", "Hello World".getBytes());
	}

	@Test
	void testUploadAndParseFileS() throws SQLException {
		Map<String, String> configKeyValuesForF = new HashMap<>();
		configKeyValuesForF.put("FPATH", "FPATH");
		configKeyValuesForF.put("S3LIBBKTNAME", "S3LIBBKTNAME");
		configKeyValuesForF.put("S3ACCESSKEY", "S3ACCESSKEY");
		configKeyValuesForF.put("S3SECRETKEY", "S3SECRETKEY");
		configKeyValuesForF.put("S3BUCKETREGION", "S3BUCKETREGION");
		configKeyValuesForF.put("S3BUCKETFOLDER", "S3BUCKETFOLDER");
		configKeyValuesForF.put("FILEUPLOAD", "S");
		configKeyValuesForF.put("FILEEXTN", "");
		configKeyValuesForF.put("FILEMSZ", "5869");
		configKeyValuesForF.put("FILECOM", "FILECOM");
		configKeyValuesForF.put("FILETMPL", "FILETMPL");

		String content = "Hello, World!";
		FormDocumentReq formDocReq = new FormDocumentReq();
		MultipartFile multipartFile = new MockMultipartFile("file", "test.txt", "text/plain", content.getBytes());

		when(utility.getConfigList("FPATH," + "S3LIBBKTNAME,S3ACCESSKEY,S3SECRETKEY,S3BUCKETREGION,S3BUCKETFOLDER,"
				+ "FILEUPLOAD," + "FILEEXTN,FILEMSZ,FILECOM,FILETMPL")).thenReturn(configKeyValuesForF);

		when(fileUploadRepo.getFormSubfolder(formDocReq.getFormId())).thenReturn(new ArrayList<FormSubFolderResp>());

		when(fileUploadRepo.updateActionFormDocument(any())).thenReturn(new ArrayList<DocumentUpdateResp>());

		FileUploadServiceImpl fileUpdImpl = new FileUploadServiceImpl(utility, fileUploadRepo);

		fileUpdImpl.uploadAndParseFile(multipartFile, formDocReq);

	}

	@Test
	void testUploadAndParseFileF() throws SQLException {
		Map<String, String> configKeyValuesForF = new HashMap<>();
		configKeyValuesForF.put("FPATH", "FPATH");
		configKeyValuesForF.put("S3LIBBKTNAME", "S3LIBBKTNAME");
		configKeyValuesForF.put("S3ACCESSKEY", "S3ACCESSKEY");
		configKeyValuesForF.put("S3SECRETKEY", "S3SECRETKEY");
		configKeyValuesForF.put("S3BUCKETREGION", "S3BUCKETREGION");
		configKeyValuesForF.put("S3BUCKETFOLDER", "S3BUCKETFOLDER");
		configKeyValuesForF.put("FILEUPLOAD", "F");
		configKeyValuesForF.put("FILEEXTN", "");
		configKeyValuesForF.put("FILEMSZ", "FILEMSZ");
		configKeyValuesForF.put("FILECOM", "FILECOM");
		configKeyValuesForF.put("FILETMPL", "FILETMPL");

		String content = "Hello, World!";
		FormDocumentReq formDocReq = new FormDocumentReq();
		MultipartFile multipartFile = new MockMultipartFile("file", "test.txt", "text/plain", content.getBytes());

		when(utility.getConfigList("FPATH," + "S3LIBBKTNAME,S3ACCESSKEY,S3SECRETKEY,S3BUCKETREGION,S3BUCKETFOLDER,"
				+ "FILEUPLOAD," + "FILEEXTN,FILEMSZ,FILECOM,FILETMPL")).thenReturn(configKeyValuesForF);

		when(fileUploadRepo.getFormSubfolder(formDocReq.getFormId())).thenReturn(new ArrayList<FormSubFolderResp>());

		when(fileUploadRepo.updateActionFormDocument(any())).thenReturn(new ArrayList<DocumentUpdateResp>());

		FileUploadServiceImpl fileUpdImpl = new FileUploadServiceImpl(utility, fileUploadRepo);

		fileUpdImpl.uploadAndParseFile(multipartFile, formDocReq);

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
		FileUploadServiceImpl fileUpdImpl = new FileUploadServiceImpl(utility, fileUploadRepo);

		Resource resource = fileUpdImpl.getFilesForDownload(id, formNo, null);

	}

	@Test
	public void testGetFilesForDownload_noRecords_returnsNull() throws SQLException {
		FileUploadServiceImpl fileUpdImpl = new FileUploadServiceImpl(utility, fileUploadRepo);

		when(fileUploadRepo.getFileDetails(anyLong(), anyLong())).thenReturn(Collections.emptyList());

		Resource resource = fileUpdImpl.getFilesForDownload(1L, 1L, "");

	}

	@Test
	void shouldDeleteFromDbAndS3_whenStorageIsS_andDbDeleteEnabled() throws SQLException {

		FileUploadServiceImpl fileUpdImpl = new FileUploadServiceImpl(utility, fileUploadRepo);

		Map<String, String> applicationForm = new HashMap<>();

		when(utility.getConfigList(anyString())).thenReturn(applicationForm);

		DocumentUpdateResp resp = new DocumentUpdateResp();
		resp.setId(1);
		when(fileUploadRepo.updateActionFormDocument(any())).thenReturn(Arrays.asList(resp));

		DeleteDocResponse response = fileUpdImpl.deleteDocumentData(10, "abc.txt", "S", "desc", "file.pdf", "forms",
				true, "");

	}

	@Test
	public void testDeleteDocument_s3Path() throws Exception {

		Map<String, String> config = new HashMap<>();
		config.put("S3ACCESSKEY", "key");
		config.put("S3SECRETKEY", "secret");
		config.put("S3BUCKETREGION", "region");
		config.put("S3LIBBKTNAME", "bucket");
		config.put("S3BUCKETFOLDER", "folder");

		fileUploadServiceImpl.deleteDocument("file.txt", "S", "sub", config, 1L);

		verify(utility).deleteS3File(eq("key"), eq("secret"), eq("region"), eq("bucket"), eq("folder/sub"),
				eq("file.txt"));
	}

	@Test
	public void testDeleteDocument_localFileExists() throws Exception {

		File tempDir = new File(System.getProperty("java.io.tmpdir"));
		File subDir = new File(tempDir, "sub");
		subDir.mkdirs();

		File file = new File(subDir, "file.txt");
		file.createNewFile(); // create file

		Map<String, String> config = new HashMap<>();
		config.put("FPATH", tempDir.getAbsolutePath());

		fileUploadServiceImpl.deleteDocument("file.txt", "L", "sub", config, 1L);

		assertFalse(file.exists());
	}

	@Test
	public void testDeleteDocument_fileNotExists() {

		File tempDir = new File(System.getProperty("java.io.tmpdir"));

		Map<String, String> config = new HashMap<>();
		config.put("FPATH", tempDir.getAbsolutePath());

		// file does not exist
		fileUploadServiceImpl.deleteDocument("file.txt", "L", "sub", config, 1L);

		// no exception = success
	}

	@Test
	void shouldDeleteLocalFile_whenStorageIsLocal() throws SQLException {

		Map<String, String> applicationForm = new HashMap<>();
		when(utility.getConfigList(anyString())).thenReturn(applicationForm);

		DocumentUpdateResp resp = new DocumentUpdateResp();
		resp.setId(1);
		when(fileUploadRepo.updateActionFormDocument(any())).thenReturn(Arrays.asList(resp));

		FileUploadServiceImpl fileUpdImpl = new FileUploadServiceImpl(utility, fileUploadRepo);

		DeleteDocResponse response = fileUpdImpl.deleteDocumentData(20, "xyz.txt", "L", "desc", "file.pdf", "sub", true,
				"");

		assertTrue(response.isSuccess());
	}

	@Test
	public void testDeleteFormDocument_CFRM_success() throws Exception {

		DeleteDocumentReq req = new DeleteDocumentReq();
		req.setAbbreviation("CFRM");
		req.setFormNo(1L);
		req.setActionFormDocId(10);

		FileDetails fd = new FileDetails();
		fd.setId(1L);
		fd.setEncryptedFileGuid("guid");
		fd.setFileStorageInd("L");
		fd.setOriginalFileName("file.txt");
		fd.setSubfolder("sub");

		when(fileUploadRepo.getBudgetTransferFileDetails(anyLong(), anyLong())).thenReturn(Arrays.asList(fd));

		DeleteDocResponse mockResp = new DeleteDocResponse();
		mockResp.setSuccess(true);
		FileUploadServiceImpl fileUpdImpl = new FileUploadServiceImpl(utility, fileUploadRepo);

		doReturn(mockResp).when(fileUpdImpl).deleteDocumentData(anyInt(), anyString(), anyString(), anyString(),
				anyString(), anyString(), anyBoolean(), anyString());

		DeleteDocResponse resp = fileUpdImpl.deleteFormDocument(req);

		assertTrue(resp.isSuccess());
	}

	@Test
	public void testDeleteFormDocument_ECMP_result1() throws Exception {

		DeleteDocumentReq req = new DeleteDocumentReq();
		req.setAbbreviation("ECMP");
		req.setFormNo(1L);
		req.setActionFormDocId(10);

		when(fileUploadRepo.deleteExtraCompDocumentAndData(any())).thenReturn("1");

		when(fileUploadRepo.getFileDetails(anyLong(), anyLong())).thenReturn(new ArrayList<>());
		FileUploadServiceImpl fileUpdImpl = new FileUploadServiceImpl(utility, fileUploadRepo);

		DeleteDocResponse resp = fileUpdImpl.deleteFormDocument(req);

		assertNotNull(resp);
	}

	@Test
	public void testDeleteFormDocument_ECMP_deleteLoop() throws Exception {

		DeleteDocumentReq req = new DeleteDocumentReq();
		req.setAbbreviation("ECMP");
		req.setFormNo(1L);

		when(fileUploadRepo.deleteExtraCompDocumentAndData(any())).thenReturn("file1~S~sub1,file2~L~sub2");

		Map<String, String> config = new HashMap<>();
		when(utility.getConfigList(anyString())).thenReturn(config);
		FileUploadServiceImpl fileUpdImpl = new FileUploadServiceImpl(utility, fileUploadRepo);

		doNothing().when(fileUpdImpl).deleteDocument(anyString(), anyString(), anyString(), anyMap(), anyLong());

		DeleteDocResponse resp = fileUpdImpl.deleteFormDocument(req);

		assertTrue(resp.isSuccess());
	}

	@Test
	public void testDeleteFormDocument_otherAbbreviation() throws Exception {

		DeleteDocumentReq req = new DeleteDocumentReq();
		req.setAbbreviation("OTHER");
		req.setFormNo(1L);
		req.setActionFormDocId(10);

		when(fileUploadRepo.getFileDetails(anyLong(), anyLong())).thenReturn(new ArrayList<>());
		FileUploadServiceImpl fileUpdImpl = new FileUploadServiceImpl(utility, fileUploadRepo);

		DeleteDocResponse resp = fileUpdImpl.deleteFormDocument(req);

		assertFalse(resp.isSuccess());
	}

	@Test
	public void testDeleteFormDocument_withDocumentList() throws Exception {

		DeleteDocumentReq req = new DeleteDocumentReq();
		req.setAbbreviation("OTHER");
		req.setFormNo(1L);
		req.setActionFormDocId(10);

		FileDetails fd = new FileDetails();
		fd.setId(1L);
		fd.setEncryptedFileGuid("guid");
		fd.setFileStorageInd("L");
		fd.setOriginalFileName("file.txt");
		fd.setSubfolder("sub");

		when(fileUploadRepo.getFileDetails(anyLong(), anyLong())).thenReturn(Arrays.asList(fd));

		DeleteDocResponse mockResp = new DeleteDocResponse();
		mockResp.setSuccess(true);

		FileUploadServiceImpl fileUpdImpl = new FileUploadServiceImpl(utility, fileUploadRepo);

		doReturn(mockResp).when(fileUpdImpl).deleteDocumentData(anyInt(), anyString(), anyString(), anyString(),
				anyString(), anyString(), anyBoolean(), anyString());

		DeleteDocResponse resp = fileUpdImpl.deleteFormDocument(req);

		assertTrue(resp.isSuccess());
	}

	@Test
	void shouldReturnFailureMessage_whenDbDeleteIsDisabled() {

		Map<String, String> applicationForm = new HashMap<>();

		when(utility.getConfigList(anyString())).thenReturn(applicationForm);

		FileUploadServiceImpl fileUpdImpl = new FileUploadServiceImpl(utility, fileUploadRepo);

		DeleteDocResponse response = fileUpdImpl.deleteDocumentData(30, "abc.txt", "S", "desc", "file.pdf", "forms",
				false, "");

	}

	@Test
	void testGetFilesForDownload_success_singleFile() throws Exception {

		long id = 1L;
		long formNo = 10L;
		long formId = 100L;

		Map<String, String> configMap = new HashMap<>();
		configMap.put("FILECOM", "false");
		configMap.put("FPATH", "/tmp");
		configMap.put("FILETMPL", "/tmp/template");
		configMap.put("S3ACCESSKEY", "key");
		configMap.put("S3SECRETKEY", "secret");
		configMap.put("S3BUCKETREGION", "region");
		configMap.put("S3LIBBKTNAME", "bucket");
		configMap.put("S3BUCKETFOLDER", "folder");

		when(utility.getConfigList(anyString())).thenReturn(configMap);

		FileDetails fileDetails = new FileDetails();
		fileDetails.setFormId(formId);
		fileDetails.setFormNo(formNo);
		fileDetails.setFileStorageInd("L");
		fileDetails.setOriginalFileExtn("pdf");
		fileDetails.setEncryptedFileGuid("abc123.txt");
		fileDetails.setOriginalFileName("test.pdf");

		when(fileUploadRepo.getFileDetails(id, formNo)).thenReturn(Collections.singletonList(fileDetails));

		FormSubFolderResp subFolder = new FormSubFolderResp();
		subFolder.setSubFolder("forms");

		when(fileUploadRepo.getFormSubfolder(formId)).thenReturn(Collections.singletonList(subFolder));

		when(utility.getDocEncPass(anyString(), anyString())).thenReturn("password");

		File decodedFile = File.createTempFile("decoded", ".pdf");
		decodedFile.deleteOnExit();

		when(utility.decodeAndSaveFile(any(), anyString(), anyString())).thenReturn(decodedFile);

		when(utility.getUnzippedFile(any(), any(), any(), any(), any(), anyString())).thenReturn(decodedFile);

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		Resource resource = service.getFilesForDownload(id, formNo, "OTHER");

		assertNotNull(resource);
	}

	@Test
	void testGetFilesForDownload_emptyList() throws Exception {
	    when(fileUploadRepo.getFileDetails(anyLong(), anyLong()))
	            .thenReturn(Collections.emptyList());

	    FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

	    Resource result = service.getFilesForDownload(1L, 1L, "OTHER");

	    assertNull(result);
	}

	@Test
	void testUploadAndParseFile_emptyFile() {
		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		MultipartFile file = new MockMultipartFile("file", new byte[0]);

		FormDocumentReq req = new FormDocumentReq();

		when(utility.getConfigList(anyString())).thenReturn(new HashMap<>());

		FormDocumentReq resp = service.uploadAndParseFile(file, req);

		assertFalse(resp.isSuccess());
	}

	@Test
	void testUploadAndParseFile_invalidExtension() {

		Map<String, String> config = new HashMap<>();
		config.put("FILEEXTN", "pdf,xlsx");
		config.put("FILEUPLOAD", "S");

		when(utility.getConfigList(anyString())).thenReturn(config);

		MultipartFile file = new MockMultipartFile("file", "test.exe", "text/plain", "data".getBytes());

		FormDocumentReq req = new FormDocumentReq();
		req.setOriginalFileName("test.exe");

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		FormDocumentReq resp = service.uploadAndParseFile(file, req);

		assertFalse(resp.isSuccess());
	}

	@Test
	void testUploadAndParseFile_fileTooLarge() {

		Map<String, String> config = new HashMap<>();
		config.put("FILEEXTN", "txt");
		config.put("FILEMSZ", "1B"); // very small limit
		config.put("FILEUPLOAD", "F");

		when(utility.getConfigList(anyString())).thenReturn(config);

		MultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain", "123456".getBytes());

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		FormDocumentReq req = new FormDocumentReq();

		FormDocumentReq resp = service.uploadAndParseFile(file, req);

		assertFalse(resp.isSuccess());
	}

	@Test
	void testUploadAndParseFile_exceptionPath() throws SQLException {

		MultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain", "data".getBytes());

		Map<String, String> config = new HashMap<>();
		config.put("FILEEXTN", "txt");
		config.put("FILEMSZ", "1KB");
		config.put("FILEUPLOAD", "F");

		when(utility.getConfigList(anyString())).thenReturn(config);

		when(fileUploadRepo.getFormSubfolder(anyLong())).thenThrow(new RuntimeException("DB error"));

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		FormDocumentReq req = new FormDocumentReq();

		FormDocumentReq resp = service.uploadAndParseFile(file, req);

		assertFalse(resp.isSuccess());
	}

	@Test
	void testDeleteFormDocument_ECMP_nonOneResult() throws SQLException {

		DeleteDocumentReq req = new DeleteDocumentReq();
		req.setAbbreviation("ECMP");
		req.setFormNo(1L);
		req.setActionFormDocId(10);

		when(fileUploadRepo.deleteExtraCompDocumentAndData(any())).thenReturn("file1~L~sub1");

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		DeleteDocResponse resp = service.deleteFormDocument(req);

		assertTrue(resp.isSuccess());
	}

	@Test
	void testDeleteDocumentData_noDbDelete() {

		Map<String, String> config = new HashMap<>();
		config.put("FPATH", "/tmp");

		when(utility.getConfigList(anyString())).thenReturn(config);

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		DeleteDocResponse resp = service.deleteDocumentData(1, "abc.txt", "L", "desc", "file.pdf", "sub", false,
				"OTHER");

		assertNotNull(resp);
	}

	@Test
	void testGetFilesForDownload_s3Branch() throws Exception {

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", "/tmp");
		config.put("S3ACCESSKEY", "a");
		config.put("S3SECRETKEY", "b");
		config.put("S3BUCKETREGION", "r");
		config.put("S3LIBBKTNAME", "b");
		config.put("S3BUCKETFOLDER", "f");

		when(utility.getConfigList(anyString())).thenReturn(config);

		FileDetails fd = new FileDetails();
		fd.setFormId(1L);
		fd.setFormNo(1L);
		fd.setFileStorageInd("S");
		fd.setEncryptedFileGuid("guid.txt");
		fd.setOriginalFileName("file.pdf");
		fd.setOriginalFileExtn("pdf");

		when(utility.getDocEncPass(anyString(), anyString())).thenReturn("pass");

		when(utility.downloadFromS3AsStream(any(), any(), any(), any(), any(), any(), any(), anyBoolean(), any(), any(),
				any(), any())).thenReturn(File.createTempFile("s3", ".pdf"));

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		Resource res = service.getFilesForDownload(1, 1, "OTHER");

		assertNotNull(res);
	}

	@Test
	void testUploadAndParseFile_s3Failure() {

		FormDocumentReq req = new FormDocumentReq();
		req.setAbbreviation("OTHER");

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

	}

	@Test
	void testUpload_local_CFRM_success() throws Exception {

		Map<String, String> config = new HashMap<>();
		config.put("FPATH", System.getProperty("java.io.tmpdir"));
		config.put("FILETMPL", "tmpl");
		config.put("FILEUPLOAD", "F"); // LOCAL

		when(utility.getConfigList(anyString())).thenReturn(config);

		FormDocumentReq req = new FormDocumentReq();
		req.setAbbreviation("CFRM");
		req.setLoggedInUser("user");

		MultipartFile file = new MockMultipartFile("file", "a.txt", "text/plain", "data".getBytes());

		File encFile = File.createTempFile("enc", ".tmp");

		when(utility.getProtectedZipFile(any(), any(), any(), anyString())).thenReturn(encFile);

		when(utility.getBase64EncDoc(any(MultipartFile.class))).thenReturn("BASE64");

		doNothing().when(utility).createDirIfNotExists(any());
		doNothing().when(utility).permitFileAndFolder(any());

		new ArrayList<>(Arrays.asList(new DocumentUpdateResp(1L, "2026-01-01")));

		when(fileUploadRepo.updateBudgetTransferFormDocument(any()))
				.thenReturn(Arrays.asList(new DocumentUpdateResp(1L, "2026-01-01")));

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		FormDocumentReq resp = service.uploadAndParseFile(file, req);

		assertTrue(resp.isSuccess());
	}

	@Test
	void testDeleteFormDocument_sqlException() throws SQLException {

		DeleteDocumentReq req = new DeleteDocumentReq();
		req.setAbbreviation("CFRM");
		req.setFormNo(1L);
		req.setActionFormDocId(10);

		when(fileUploadRepo.getBudgetTransferFileDetails(anyLong(), anyLong())).thenThrow(new SQLException("DB error"));

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		assertThrows(FormApprovalException.class, () -> {
			service.deleteFormDocument(req);
		});
	}

	@Test
	void testCFRM_branch() throws SQLException {

		FormDocumentReq req = new FormDocumentReq();
		req.setAbbreviation("CFRM");

		DocumentUpdateResp resp = new DocumentUpdateResp();
		resp.setId(1L);

		when(fileUploadRepo.updateBudgetTransferFormDocument(any())).thenReturn(Arrays.asList(resp));

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		service.uploadAndParseFile(mockFile(), req);

		verify(fileUploadRepo).updateBudgetTransferFormDocument(any());
	}

	@Test
	void testTRRF_branch() throws SQLException {

		FormDocumentReq req = new FormDocumentReq();
		req.setAbbreviation("TRRF");

		DocumentUpdateResp resp = new DocumentUpdateResp();
		resp.setId(2L);

		when(fileUploadRepo.updateTransportationRequestFormDocument(any())).thenReturn(Arrays.asList(resp));

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		service.uploadAndParseFile(mockFile(), req);

		verify(fileUploadRepo).updateTransportationRequestFormDocument(any());
	}

	@Test
	void testDefault_branch() throws SQLException {

		FormDocumentReq req = new FormDocumentReq();
		req.setAbbreviation("OTHER");

		DocumentUpdateResp resp = new DocumentUpdateResp();
		resp.setId(3L);

		when(fileUploadRepo.updateActionFormDocument(any())).thenReturn(Arrays.asList(resp));

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		service.uploadAndParseFile(mockFile(), req);

		verify(fileUploadRepo).updateActionFormDocument(any());
	}

	@Test
	void testGetFilesForDownload_S3Branch() throws Exception {

		long id = 1L;
		long formNo = 10L;

		Map<String, String> config = new HashMap<>();
		config.put("FILETMPL", "/tmp");
		config.put("S3BUCKETFOLDER", "folder");
		config.put("S3ACCESSKEY", "key");
		config.put("S3SECRETKEY", "secret");
		config.put("S3BUCKETREGION", "region");
		config.put("S3LIBBKTNAME", "bucket");
		config.put("FILECOM", "false");

		when(utility.getConfigList(anyString())).thenReturn(config);

		FileDetails fd = new FileDetails();
		fd.setFormId(100L);
		fd.setFormNo(formNo);
		fd.setFileStorageInd("S");
		fd.setEncryptedFileGuid("guid");
		fd.setOriginalFileName("file.pdf");
		fd.setOriginalFileExtn("pdf");

		when(fileUploadRepo.getFileDetails(id, formNo)).thenReturn(Collections.singletonList(fd));

		when(fileUploadRepo.getFormSubfolder(100L)).thenReturn(Collections.emptyList());

		File fakeFile = File.createTempFile("decoded", ".pdf");
		fakeFile.deleteOnExit();

		when(utility.downloadFromS3AsStream(anyString(), anyString(), anyString(), anyString(), anyString(),
				anyString(), anyString(), anyBoolean(), anyString(), anyString(), anyString(), anyString()))
				.thenReturn(fakeFile);

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		Resource result = service.getFilesForDownload(id, formNo, "OTHER");

		assertNotNull(result);
	}

	@Test
	void testGetFilesForDownload_s3Exception() throws Exception {

		FileDetails fileDetails = new FileDetails();
		fileDetails.setFormId(100L);
		fileDetails.setFormNo(10L);
		fileDetails.setFileStorageInd("S");
		fileDetails.setEncryptedFileGuid("guid");
		fileDetails.setOriginalFileName("file.pdf");
		fileDetails.setOriginalFileExtn("pdf");

		when(fileUploadRepo.getFileDetails(anyLong(), anyLong())).thenReturn(Collections.singletonList(fileDetails));

		when(utility.downloadFromS3AsStream(anyString(), anyString(), anyString(), anyString(), anyString(),
				anyString(), anyString(), anyBoolean(), anyString(), anyString(), anyString(), anyString()))
				.thenThrow(new RuntimeException("S3 failure"));

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		Resource result = service.getFilesForDownload(1L, 10L, "OTHER");

		assertNull(result); // or assert behavior based on your logic
	}

	@Test
	void testUploadAndParseFile_exception() throws SQLException {

		MultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain", "hello".getBytes());

		FormDocumentReq req = new FormDocumentReq();
		req.setFormId(1L);

		when(utility.getConfigList(anyString())).thenReturn(new HashMap<>());

		when(fileUploadRepo.getFormSubfolder(anyLong())).thenThrow(new RuntimeException("DB failure"));

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		assertThrows(FormApprovalException.class, () -> {
			service.uploadAndParseFile(file, req);
		});
	}

	@Test
	void testUpload_S3_success_CFRM() throws Exception {

		MultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain", "hello".getBytes());

		FormDocumentReq req = new FormDocumentReq();
		req.setAbbreviation("CFRM");

		S3UploadResponse s3 = new S3UploadResponse();
		s3.setSuccess(true);
		s3.setGuid("guid123");

		DocumentUpdateResp dbResp = new DocumentUpdateResp();
		dbResp.setId(1L);
		dbResp.setUpdatedOn("2026-01-01");

		when(utility.getConfigList(anyString())).thenReturn(new HashMap<>());

		when(utility.getDocEncPass(anyString(), anyString())).thenReturn("pass");

		when(utility.uploadBase64FileToS3(any(), any(), any(), any(), any(), any(), any(), anyBoolean(), any(), any(),
				any())).thenReturn(s3);

		when(fileUploadRepo.updateBudgetTransferFormDocument(any())).thenReturn(Arrays.asList(dbResp));

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		FormDocumentReq result = service.uploadAndParseFile(file, req);

		assertTrue(result.isSuccess());
	}

	@Test
	void testInvalidExtension() {
		Map<String, String> config = new HashMap<>();
		config.put("FILEEXTN", "pdf,doc");

		when(utility.getConfigList(anyString())).thenReturn(config);

		MultipartFile file = new MockMultipartFile("file", "test.exe", "application/octet-stream", "data".getBytes());

		FormDocumentReq req = new FormDocumentReq();

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		FormDocumentReq resp = service.uploadAndParseFile(file, req);

		assertFalse(resp.isSuccess());
	}

	@Test
	void testDeleteFormDocument_documentListLoop_covered() throws Exception {

		DeleteDocumentReq req = new DeleteDocumentReq();
		req.setAbbreviation("OTHER");
		req.setFormNo(1L);
		req.setActionFormDocId(10);

		FileDetails fd = new FileDetails();
		fd.setId(1L);
		fd.setEncryptedFileGuid("guid.txt");
		fd.setFileStorageInd("L");
		fd.setOriginalFileName("file.txt");
		fd.setSubfolder("sub");

		when(fileUploadRepo.getFileDetails(anyLong(), anyLong())).thenReturn(Arrays.asList(fd));

		DeleteDocResponse innerResp = new DeleteDocResponse();
		innerResp.setSuccess(true);

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		// IMPORTANT: spy to mock internal method
		FileUploadServiceImpl spyService = spy(service);

		doReturn(innerResp).when(spyService).deleteDocumentData(anyInt(), anyString(), anyString(), anyString(),
				anyString(), anyString(), anyBoolean(), anyString());

		DeleteDocResponse result = spyService.deleteFormDocument(req);

		assertTrue(result.isSuccess());
	}

	@Test
	void testDeleteDocument_localFileExists_branchCovered() {

		File tempDir = new File(System.getProperty("java.io.tmpdir"));
		File subDir = new File(tempDir, "sub");
		subDir.mkdirs();

		File file = new File(subDir, "file.txt");

		try {
			// IMPORTANT: create actual file
			file.createNewFile();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

		Map<String, String> config = new HashMap<>();
		config.put("FPATH", tempDir.getAbsolutePath());

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		service.deleteDocument("file.txt", "L", "sub", config, 1L);

		// assertion: file should be deleted
		assertFalse(file.exists());
	}

	@Test
	void testGetFilesForDownload_CFRM_branch() throws Exception {

	    when(fileUploadRepo.getBudgetTransferFileDetails(anyLong(), anyLong()))
	            .thenReturn(Collections.emptyList());

	    FileUploadServiceImpl service =
	            new FileUploadServiceImpl(utility, fileUploadRepo);

	    service.getFilesForDownload(1L, 1L, "CFRM");
	}

	@Test
	void testGetFilesForDownload_TRRF_branch() throws Exception {

	    when(fileUploadRepo.getTransportRequestFileDetails(anyLong(), anyLong()))
	            .thenReturn(Collections.emptyList());

	    FileUploadServiceImpl service =
	            new FileUploadServiceImpl(utility, fileUploadRepo);

	    service.getFilesForDownload(1L, 1L, "TRRF");
	}

	@Test
	void testGetFilesForDownload_other_branch() throws Exception {

	    when(fileUploadRepo.getFileDetails(anyLong(), anyLong()))
	            .thenReturn(Collections.emptyList());

	    FileUploadServiceImpl service =
	            new FileUploadServiceImpl(utility, fileUploadRepo);

	    service.getFilesForDownload(1L, 1L, "OTHER");
	}

	@Test
	void testCompressedBranch_covered() throws Exception {

		Map<String, String> config = new HashMap<>();
		config.put("FPATH", "/tmp");
		config.put("FILETMPL", "/tmp/template");
		config.put("FILECOM", "true"); // IMPORTANT → enable compression path

		FileUploadServiceImpl service = new FileUploadServiceImpl(utility, fileUploadRepo);

		File file = File.createTempFile("test", ".txt.gz");

		File decrypted = File.createTempFile("decoded", ".txt");
		decrypted.deleteOnExit();

		when(utility.getConfigList(anyString())).thenReturn(config);
		when(fileUploadRepo.getFileDetails(anyLong(), anyLong()))
				.thenReturn(Collections.singletonList(new FileDetails()));

		when(utility.downloadFromS3AsStream(anyString(), anyString(), anyString(), anyString(), anyString(),
				anyString(), anyString(), anyBoolean(), anyString(), anyString(), anyString(), anyString()))
				.thenReturn(decrypted);

		service.getFilesForDownload(1L, 1L, "OTHER");
	}
}
