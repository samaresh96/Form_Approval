package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BudgetTransferDocRespTest {

	@Test
	public void testDefaultConstructor() {
		BudgetTransferDocResp resp = new BudgetTransferDocResp();
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		BudgetTransferDocResp resp = new BudgetTransferDocResp(1L, 1001L, "budget_file", ".pdf", 245.75, "ENC123456",
				"DB", "2026-01-29", 5001L, "John Doe");

		assertEquals(1L, resp.getId());
		assertEquals(1001L, resp.getFormNo());
		assertEquals("budget_file", resp.getOriginalFileName());
		assertEquals(".pdf", resp.getOriginalFileExtn());
		assertEquals(245.75, resp.getOriginalFileSize(), 0.001);
		assertEquals("ENC123456", resp.getEncryptedFileGuid());
		assertEquals("DB", resp.getFileStorageInd());
		assertEquals("2026-01-29", resp.getUploadedOn());
		assertEquals(5001L, resp.getUploadedBy());
		assertEquals("John Doe", resp.getUploadedByName());
	}

	@Test
	public void testGettersAndSetters() {
		BudgetTransferDocResp resp = new BudgetTransferDocResp();

		resp.setId(2L);
		resp.setFormNo(2002L);
		resp.setOriginalFileName("transfer_doc");
		resp.setOriginalFileExtn(".xlsx");
		resp.setOriginalFileSize(512.50);
		resp.setEncryptedFileGuid("ENC999999");
		resp.setFileStorageInd("S3");
		resp.setUploadedOn("2026-02-01");
		resp.setUploadedBy(6001L);
		resp.setUploadedByName("Jane Smith");

		assertEquals(2L, resp.getId());
		assertEquals(2002L, resp.getFormNo());
		assertEquals("transfer_doc", resp.getOriginalFileName());
		assertEquals(".xlsx", resp.getOriginalFileExtn());
		assertEquals(512.50, resp.getOriginalFileSize(), 0.001);
		assertEquals("ENC999999", resp.getEncryptedFileGuid());
		assertEquals("S3", resp.getFileStorageInd());
		assertEquals("2026-02-01", resp.getUploadedOn());
		assertEquals(6001L, resp.getUploadedBy());
		assertEquals("Jane Smith", resp.getUploadedByName());
	}

	@Test
	void testToString() {
		BudgetTransferDocResp resp = new BudgetTransferDocResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
