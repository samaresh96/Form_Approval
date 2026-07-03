package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FileDetailsTest {

	private FileDetails fileDetails;

	@Before
	public void setUp() {
		fileDetails = new FileDetails();
	}

	@Test
	public void testSettersAndGetters() {
		FileDetails fileDetails = new FileDetails();
		fileDetails.setId(1L);
		fileDetails.setFormNo(1001L);
		fileDetails.setFormId(2001L);
		fileDetails.setOriginalFileName("document.pdf");
		fileDetails.setOriginalFileExtn(".pdf");
		fileDetails.setOriginalFileSize(1024.5);
		fileDetails.setEncryptedFileGuid("GUID12345");
		fileDetails.setFileStorageInd("Y");
		fileDetails.setUploadedOn("2026-01-21");
		fileDetails.setUploadedBy(5001L);
		fileDetails.setUploadedByName("John Doe");

		assertEquals(1L, fileDetails.getId());
		assertEquals(1001L, fileDetails.getFormNo());
		assertEquals(2001L, fileDetails.getFormId());
		assertEquals("document.pdf", fileDetails.getOriginalFileName());
		assertEquals(".pdf", fileDetails.getOriginalFileExtn());
		assertEquals(1024.5, fileDetails.getOriginalFileSize(), 0.01);
		assertEquals("GUID12345", fileDetails.getEncryptedFileGuid());
		assertEquals("Y", fileDetails.getFileStorageInd());
		assertEquals("2026-01-21", fileDetails.getUploadedOn());
		assertEquals(5001L, fileDetails.getUploadedBy());
		assertEquals("John Doe", fileDetails.getUploadedByName());
	}

	@Test
	public void testAllArgsConstructor() {
		FileDetails fileDetails = new FileDetails(1L, 1001L, 2001L,0, "document.pdf", ".pdf", 1024.5, "GUID12345", "Y",
				"2026-01-21", 5001L, "John Doe","");

		assertEquals(1L, fileDetails.getId());
		assertEquals("document.pdf", fileDetails.getOriginalFileName());
		assertEquals(1024.5, fileDetails.getOriginalFileSize(), 0.01);
		assertEquals("John Doe", fileDetails.getUploadedByName());
	}

	@Test
	void testToString() {
		FileDetails fileDetails = new FileDetails();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, fileDetails.toString());
	}
}
