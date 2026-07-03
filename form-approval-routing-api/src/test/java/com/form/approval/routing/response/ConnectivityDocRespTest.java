package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ConnectivityDocRespTest {

    @Test
    void testConstructorAndGetters() {

        ConnectivityDocResp resp = new ConnectivityDocResp(
                1L,
                1001L,
                "sample.pdf",
                ".pdf",
                25.5,
                "encrypted-guid",
                "LOCAL",
                "2026-05-20",
                101L,
                "Admin User"
        );

        assertEquals(1L, resp.getId());
        assertEquals(1001L, resp.getFormNo());
        assertEquals("sample.pdf", resp.getOriginalFileName());
        assertEquals(".pdf", resp.getOriginalFileExtn());
        assertEquals(25.5, resp.getOriginalFileSize());
        assertEquals("encrypted-guid", resp.getEncryptedFileGuid());
        assertEquals("LOCAL", resp.getFileStorageInd());
        assertEquals("2026-05-20", resp.getUploadedOn());
        assertEquals(101L, resp.getUploadedBy());
        assertEquals("Admin User", resp.getUploadedByName());
    }

    @Test
    void testSettersAndGetters() {

        ConnectivityDocResp resp = new ConnectivityDocResp(
                0L,
                0L,
                null,
                null,
                0.0,
                null,
                null,
                null,
                0L,
                null
        );

        resp.setId(2L);
        resp.setFormNo(2002L);
        resp.setOriginalFileName("document.docx");
        resp.setOriginalFileExtn(".docx");
        resp.setOriginalFileSize(55.75);
        resp.setEncryptedFileGuid("guid-123");
        resp.setFileStorageInd("SERVER");
        resp.setUploadedOn("2026-05-21");
        resp.setUploadedBy(202L);
        resp.setUploadedByName("Test User");

        assertEquals(2L, resp.getId());
        assertEquals(2002L, resp.getFormNo());
        assertEquals("document.docx", resp.getOriginalFileName());
        assertEquals(".docx", resp.getOriginalFileExtn());
        assertEquals(55.75, resp.getOriginalFileSize());
        assertEquals("guid-123", resp.getEncryptedFileGuid());
        assertEquals("SERVER", resp.getFileStorageInd());
        assertEquals("2026-05-21", resp.getUploadedOn());
        assertEquals(202L, resp.getUploadedBy());
        assertEquals("Test User", resp.getUploadedByName());
    }

    @Test
    void testToString() {

        ConnectivityDocResp resp = new ConnectivityDocResp(
                3L,
                3003L,
                "file.txt",
                ".txt",
                10.0,
                "enc-789",
                "DB",
                "2026-05-22",
                303L,
                "Uploader"
        );

        String result = resp.toString();

        assertNotNull(result);
        assertTrue(result.contains("file.txt"));
        assertTrue(result.contains(".txt"));
        assertTrue(result.contains("Uploader"));
        assertTrue(result.contains("enc-789"));
    }
}