package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FormDocumentReqTest {

	private FormDocumentReq formDocumentReq;

	@Before
	public void setUp() {
		formDocumentReq = new FormDocumentReq();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(formDocumentReq);
	}

	@Test
	public void testSuccessMessageConstructor() {
		FormDocumentReq req = new FormDocumentReq(true, "Success");

		assertTrue(req.isSuccess());
		assertEquals("Success", req.getMessage());
	}

	@Test
	public void testPartialConstructor() {
		FormDocumentReq req = new FormDocumentReq(1001L, 2001L,0, "file.pdf", "2MB", null);

		assertEquals(1001L, req.getFormNo());
		assertEquals(2001L, req.getFormId());
		assertEquals("file.pdf", req.getOriginalFileName());
		assertEquals("2MB", req.getOriginalFileSize());
	}

	@Test
	public void testFullConstructor() {
		FormDocumentReq req = new FormDocumentReq(1L, 1001L, 2001L, "file.pdf", "pdf", "2MB", "GUID123", "DB",
				"2025-01-01", "", true, "Uploaded");

		assertEquals(1L, req.getId());
		assertEquals(1001L, req.getFormNo());
		assertEquals(2001L, req.getFormId());
		assertEquals("file.pdf", req.getOriginalFileName());
		assertEquals("pdf", req.getOriginalFileExtn());
		assertEquals("2MB", req.getOriginalFileSize());
		assertEquals("GUID123", req.getEncryptedFileGuid());
		assertEquals("DB", req.getFileStorageInd());
		assertEquals("2025-01-01", req.getUploadedOn());
		assertEquals(5001L, req.getLoggedInUser());
		assertTrue(req.isSuccess());
		assertEquals("Uploaded", req.getMessage());
	}

	@Test
	public void testGettersAndSetters() {
		FormDocumentReq formDocumentReq = new FormDocumentReq(1001L, 2001L,0, "file.pdf", "2MB", null);
		formDocumentReq.setId(10L);
		formDocumentReq.setFormNo(20L);
		formDocumentReq.setFormId(30L);
		formDocumentReq.setOriginalFileName("doc.txt");
		formDocumentReq.setOriginalFileExtn("txt");
		formDocumentReq.setOriginalFileSize("5KB");
		formDocumentReq.setEncryptedFileGuid("ENC123");
		formDocumentReq.setFileStorageInd("FS");
		formDocumentReq.setUploadedOn("2026-01-16");
		formDocumentReq.setLoggedInUser("");
		formDocumentReq.setSuccess(true);
		formDocumentReq.setMessage("OK");

		assertEquals(10L, formDocumentReq.getId());
		assertEquals(20L, formDocumentReq.getFormNo());
		assertEquals(30L, formDocumentReq.getFormId());
		assertEquals("doc.txt", formDocumentReq.getOriginalFileName());
		assertEquals("txt", formDocumentReq.getOriginalFileExtn());
		assertEquals("5KB", formDocumentReq.getOriginalFileSize());
		assertEquals("ENC123", formDocumentReq.getEncryptedFileGuid());
		assertEquals("FS", formDocumentReq.getFileStorageInd());
		assertEquals("2026-01-16", formDocumentReq.getUploadedOn());
		assertEquals(99L, formDocumentReq.getLoggedInUser());
		assertTrue(formDocumentReq.isSuccess());
		assertEquals("OK", formDocumentReq.getMessage());
	}

	@Test
	void testToString() {
		FormDocumentReq formDocumentReq = new FormDocumentReq(1001L, 2001L,0, "file.pdf", "2MB", null);
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, formDocumentReq.toString());
	}

}
