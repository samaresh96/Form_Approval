package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AttachFileRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		AttachFileResp resp = new AttachFileResp();

		File file = new File("test.txt");

		resp.setId(1L);
		resp.setFormId(10L);
		resp.setFormNo(100L);
		resp.setFileName("file1");
		resp.setFileIndicator("IND");
		resp.setFileExtn(".txt");
		resp.setFileGuid("GUID123");
		resp.setRenameFile("renamed.txt");
		resp.setDownloadedFile(file);

		assertEquals(1L, resp.getId());
		assertEquals(10L, resp.getFormId());
		assertEquals(100L, resp.getFormNo());
		assertEquals("file1", resp.getFileName());
		assertEquals("IND", resp.getFileIndicator());
		assertEquals(".txt", resp.getFileExtn());
		assertEquals("GUID123", resp.getFileGuid());
		assertEquals("renamed.txt", resp.getRenameFile());
		assertEquals(file, resp.getDownloadedFile());
	}

	@Test
	public void testConstructorWithRenameFileAndDownloadedFile() {
		File file = new File("download.txt");

		AttachFileResp resp = new AttachFileResp("renamedDownload.txt", file);

		assertEquals("renamedDownload.txt", resp.getRenameFile());
		assertEquals(file, resp.getDownloadedFile());
	}

	@Test
	public void testFullArgsConstructor() {
		AttachFileResp resp = new AttachFileResp(2L, 20L, 200L, "file2", "FLAG", ".pdf", "GUID456", "renamed.pdf", 0);

		assertEquals(2L, resp.getId());
		assertEquals(20L, resp.getFormId());
		assertEquals(200L, resp.getFormNo());
		assertEquals("file2", resp.getFileName());
		assertEquals("FLAG", resp.getFileIndicator());
		assertEquals(".pdf", resp.getFileExtn());
		assertEquals("GUID456", resp.getFileGuid());
		assertEquals("renamed.pdf", resp.getRenameFile());
	}

	@Test
	void testToString() {
		AttachFileResp resp = new AttachFileResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
