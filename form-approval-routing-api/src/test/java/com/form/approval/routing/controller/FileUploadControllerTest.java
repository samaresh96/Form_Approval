package com.form.approval.routing.controller;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.sql.SQLException;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.Resource;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.FormDocumentReq;
import com.form.approval.routing.service.IFileUploadService;
import com.form.approval.routing.service.MessageServiceImpl;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class FileUploadControllerTest {

	@InjectMocks
	private FileUploadController controller;

	@Mock
	private IFileUploadService uploadService;

	@Mock
	private MessageServiceImpl messageService;

	@Mock
	private Utility utility;

	@Mock
	private HttpServletResponse response;

	@Mock
	private ServletOutputStream outputStream;

	/*
	 * ===================================================== fileUpload() - success
	 * =====================================================
	 */
	@Test
	void testFileUpload_success() {

		MultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain", "data".getBytes());

		FormDocumentReq returned = new FormDocumentReq();

		when(uploadService.uploadAndParseFile(any(), any())).thenReturn(returned);

		controller.fileUpload(file, 1L, 2L, 3, "test.txt", "user", "100", "TRRF");

		verify(messageService, times(1)).getMessage(anyString());
		verify(uploadService, times(1)).uploadAndParseFile(any(), any());
	}

	/*
	 * ===================================================== downloadFile() -
	 * SUCCESS (normal close) =====================================================
	 */
	@Test
	void testDownloadFile_success() throws Exception {

		Resource resource = mock(Resource.class);
		File tempFile = File.createTempFile("test", ".pdf");

		InputStream inputStream = new ByteArrayInputStream("dummy".getBytes());

		when(uploadService.getFilesForDownload(anyLong(), anyLong(), anyString())).thenReturn(resource);

		when(resource.getFilename()).thenReturn("test.pdf");
		when(resource.getFile()).thenReturn(tempFile);
		when(resource.getInputStream()).thenReturn(inputStream);
		when(response.getOutputStream()).thenReturn(outputStream);

		controller.downloadFile(1L, 1L, "TRRF", response);

		verify(response).setContentType("application/octet-stream");
		verify(response).setHeader(eq("Content-Disposition"), contains("test.pdf"));
		verify(utility).permitFileAndFolder(tempFile);
	}

	/*
	 * ===================================================== downloadFile() -
	 * SUCCESS but close throws exception
	 * =====================================================
	 */
	@Test
	void testDownloadFile_closeThrows() throws Exception {

		Resource resource = mock(Resource.class);
		File tempFile = File.createTempFile("test2", ".pdf");

		InputStream inputStream = Mockito.spy(new ByteArrayInputStream("data".getBytes()));
		doThrow(new RuntimeException("close error")).when(inputStream).close();

		when(uploadService.getFilesForDownload(anyLong(), anyLong(), anyString())).thenReturn(resource);

		when(resource.getFilename()).thenReturn("file.pdf");
		when(resource.getFile()).thenReturn(tempFile);
		when(resource.getInputStream()).thenReturn(inputStream);
		when(response.getOutputStream()).thenReturn(outputStream);

		controller.downloadFile(1L, 1L, "TRRF", response);

		verify(resource).getInputStream();
		verify(utility).permitFileAndFolder(tempFile);
	}

	/*
	 * ===================================================== downloadFile() -
	 * resource NULL branch =====================================================
	 */
	@Test
    void testDownloadFile_resourceNull() throws Exception {

        when(uploadService.getFilesForDownload(anyLong(), anyLong(), anyString()))
                .thenReturn(null);

        when(response.getOutputStream()).thenReturn(outputStream);

        controller.downloadFile(1L, 1L, "TRRF", response);

        verify(response).setContentType("application/octet-stream");
        verify(response).setHeader(eq("Content-Disposition"),
                contains("Document_Not_Found.pdf"));
    }

	/*
	 * ===================================================== downloadFile() - outer
	 * catch (throws FormApprovalException)
	 * =====================================================
	 */
	@Test
    void testDownloadFile_outerException() throws SQLException {

        when(uploadService.getFilesForDownload(anyLong(), anyLong(), anyString()))
                .thenThrow(new RuntimeException("DB error"));

        assertThrows(FormApprovalException.class, () ->
                controller.downloadFile(1L, 1L, "TRRF", response));

        verify(uploadService, times(1))
                .getFilesForDownload(anyLong(), anyLong(), anyString());
    }
}