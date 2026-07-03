package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FileUploadResponseTest {

	private FileUploadResponse fileUploadResponse;

	@Before
	public void setUp() {
		fileUploadResponse = new FileUploadResponse();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(fileUploadResponse);
	}

	@Test
	public void testParameterizedConstructorSimple() {
		FileUploadResponse response = new FileUploadResponse(true, "Upload successful");

		assertTrue(response.isSuccess());
		assertEquals("Upload successful", response.getMessage());
	}

	@Test
	public void testParameterizedConstructorFull() {
		FileUploadResponse response = new FileUploadResponse(true, "Upload completed", 1L, 101L, 202L, "file.txt",
				"txt", 12.5, "guid123", "LOCAL", "2026-01-16T10:00:00", 5001L);

		assertTrue(response.isSuccess());
		assertEquals("Upload completed", response.getMessage());
		assertEquals(1L, response.getId());
		assertEquals(101L, response.getFormNo());
		assertEquals(202L, response.getFormId());
		assertEquals("file.txt", response.getOriginalFileName());
		assertEquals("txt", response.getOriginalFileExtn());
		assertEquals(Double.valueOf(12.5), response.getOriginalFileSize());
		assertEquals("guid123", response.getEncryptedFileGuid());
		assertEquals("LOCAL", response.getFileStorageInd());
		assertEquals("2026-01-16T10:00:00", response.getUploadedOn());
		assertEquals(5001L, response.getUploadedBy());
	}

	@Test
	public void testGettersAndSetters() {
		FileUploadResponse fileUploadResponse = new FileUploadResponse(true, "Upload completed", 1L, 101L, 202L,
				"file.txt", "txt", 12.5, "guid123", "LOCAL", "2026-01-16T10:00:00", 5001L);
		fileUploadResponse.setSuccess(false);
		fileUploadResponse.setMessage("Failed");
		fileUploadResponse.setId(2L);
		fileUploadResponse.setFormNo(202L);
		fileUploadResponse.setFormId(303L);
		fileUploadResponse.setOriginalFileName("report.pdf");
		fileUploadResponse.setOriginalFileExtn("pdf");
		fileUploadResponse.setOriginalFileSize(20.0);
		fileUploadResponse.setEncryptedFileGuid("guid456");
		fileUploadResponse.setFileStorageInd("CLOUD");
		fileUploadResponse.setUploadedOn("2026-01-16T11:30:00");
		fileUploadResponse.setUploadedBy(6002L);

		assertFalse(fileUploadResponse.isSuccess());
		assertEquals("Failed", fileUploadResponse.getMessage());
		assertEquals(2L, fileUploadResponse.getId());
		assertEquals(202L, fileUploadResponse.getFormNo());
		assertEquals(303L, fileUploadResponse.getFormId());
		assertEquals("report.pdf", fileUploadResponse.getOriginalFileName());
		assertEquals("pdf", fileUploadResponse.getOriginalFileExtn());
		assertEquals(Double.valueOf(20.0), fileUploadResponse.getOriginalFileSize());
		assertEquals("guid456", fileUploadResponse.getEncryptedFileGuid());
		assertEquals("CLOUD", fileUploadResponse.getFileStorageInd());
		assertEquals("2026-01-16T11:30:00", fileUploadResponse.getUploadedOn());
		assertEquals(6002L, fileUploadResponse.getUploadedBy());
	}

	@Test
	void testToString() {
		FileUploadResponse response = new FileUploadResponse(true, "Upload successful");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, response.toString());
	}
}
