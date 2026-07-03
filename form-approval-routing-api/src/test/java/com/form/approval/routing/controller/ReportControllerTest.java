package com.form.approval.routing.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.contains;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.sql.SQLException;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.output.ByteArrayOutputStream;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.io.Resource;

import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.ActionFormReportReq;
import com.form.approval.routing.model.request.AllAttchFileReq;
import com.form.approval.routing.model.request.BudgetTransferReportReq;
import com.form.approval.routing.model.request.ExtraCompReportReq;
import com.form.approval.routing.model.request.PersonnelReportReq;
import com.form.approval.routing.model.request.ReportInfoReq;
import com.form.approval.routing.response.ReportInfoResp;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.service.ReportServiceImpl;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class ReportControllerTest {
	@InjectMocks
	private ReportController reportController;
	@Mock
	private ReportServiceImpl reportServiceImpl;
	@Mock
	private IMessageService msgService;
	@Mock
	private Utility utility;
	@Mock
	private HttpServletResponse response;
	@Mock
	private ServletOutputStream outputStream;

	@Test
	void testGetReportInfo() {
		ReportInfoReq reportInfoReq = new ReportInfoReq();
		when(reportServiceImpl.getReportInfo(reportInfoReq)).thenReturn(new ReportInfoResp());
		reportController.getReportInfo(reportInfoReq);
	}

	@Test
	public void testDownloadPersonnelReport() throws Exception {
		PersonnelReportReq req = new PersonnelReportReq();
		HttpServletResponse response = mock(HttpServletResponse.class);
		Resource resource = mock(Resource.class);

		when(reportServiceImpl.downloadPersonnelReport(req)).thenReturn(resource);
		when(resource.getFile()).thenReturn(mock(java.io.File.class));
		when(resource.getFile().length()).thenReturn(10L);
		when(resource.getFilename()).thenReturn("test.pdf");
		InputStream inputStream = new ByteArrayInputStream("dummy content".getBytes());
		when(resource.getInputStream()).thenReturn(inputStream);

		reportController.downloadPersonnelReport(req, response);

		verify(reportServiceImpl, times(1)).downloadPersonnelReport(req);
		verify(response, atLeastOnce()).setContentType("application/octet-stream");
		verify(response, atLeastOnce()).setHeader(eq("Content-Disposition"), anyString());
	}

	@Test
	public void testDownloadActionFormReport() throws Exception {
		ActionFormReportReq req = new ActionFormReportReq();
		HttpServletResponse response = mock(HttpServletResponse.class);
		Resource resource = mock(Resource.class);

		when(reportServiceImpl.downloadActionFormReport(req)).thenReturn(resource);
		when(resource.getFile()).thenReturn(mock(java.io.File.class));
		when(resource.getFile().length()).thenReturn(10L);
		when(resource.getFilename()).thenReturn("action.csv");
		InputStream inputStream = new ByteArrayInputStream("dummy csv".getBytes());
		when(resource.getInputStream()).thenReturn(inputStream);

		reportController.downloadActionFormReport(req, response);

		verify(reportServiceImpl, times(1)).downloadActionFormReport(req);
		verify(msgService, times(1)).getMessage(anyString());
		verify(response, atLeastOnce()).setContentType("application/octet-stream");
	}

	@Test
	public void testDownloadBudgetTransferReport() throws Exception {
		BudgetTransferReportReq req = new BudgetTransferReportReq();
		HttpServletResponse response = mock(HttpServletResponse.class);
		Resource resource = mock(Resource.class);

		when(reportServiceImpl.downloadBudgetTransferReport(req)).thenReturn(resource);
		when(resource.getFile()).thenReturn(mock(java.io.File.class));
		when(resource.getFile().length()).thenReturn(10L);
		when(resource.getFilename()).thenReturn("budget.csv");
		InputStream inputStream = new ByteArrayInputStream("budget csv".getBytes());
		when(resource.getInputStream()).thenReturn(inputStream);

		reportController.downloadBudgetTransferReport(req, response);

		verify(reportServiceImpl, times(1)).downloadBudgetTransferReport(req);
		verify(msgService, times(1)).getMessage(anyString());
		verify(response, atLeastOnce()).setContentType("application/octet-stream");
	}

	@Test
	public void testDownloadExtraCompReport() throws Exception {
		ExtraCompReportReq req = new ExtraCompReportReq();
		HttpServletResponse response = mock(HttpServletResponse.class);
		Resource resource = mock(Resource.class);

		when(reportServiceImpl.downloadExtraCompReport(req)).thenReturn(resource);
		when(resource.getFile()).thenReturn(mock(java.io.File.class));
		when(resource.getFile().length()).thenReturn(10L);
		when(resource.getFilename()).thenReturn("extra.csv");
		InputStream inputStream = new ByteArrayInputStream("extra csv".getBytes());
		when(resource.getInputStream()).thenReturn(inputStream);

		reportController.downloadExtraCompReport(req, response);

		verify(reportServiceImpl, times(1)).downloadExtraCompReport(req);
		verify(msgService, times(1)).getMessage(anyString());
		verify(response, atLeastOnce()).setContentType("application/octet-stream");
	}

	@Test
	public void testDownloadPersonnelReport_resourceNull() throws Exception {
		PersonnelReportReq req = new PersonnelReportReq();
		HttpServletResponse response = mock(HttpServletResponse.class);

		// simulate no resource returned
		when(reportServiceImpl.downloadPersonnelReport(req)).thenReturn(null);

		reportController.downloadPersonnelReport(req, response);

		verify(reportServiceImpl, times(1)).downloadPersonnelReport(req);
		verify(response, atLeastOnce()).setContentType("application/octet-stream");
		verify(response, atLeastOnce()).setHeader(eq("Content-Disposition"), contains("Document_Not_Found.pdf"));
	}

	@Test
	public void testDownloadExtraCompReport_resourceNull() throws Exception {
		ExtraCompReportReq req = new ExtraCompReportReq();
		HttpServletResponse response = mock(HttpServletResponse.class);

		when(reportServiceImpl.downloadExtraCompReport(req)).thenReturn(null);

		reportController.downloadExtraCompReport(req, response);

		verify(reportServiceImpl, times(1)).downloadExtraCompReport(req);
		verify(response, atLeastOnce()).setContentType("application/octet-stream");
		verify(response, atLeastOnce()).setHeader(eq("Content-Disposition"), contains("Document_Not_Found.csv"));
	}

	@Test
	public void testDownloadPersonnelReport_inputStreamThrows() throws Exception {
		PersonnelReportReq req = new PersonnelReportReq();
		HttpServletResponse response = mock(HttpServletResponse.class);
		Resource resource = mock(Resource.class);

		when(reportServiceImpl.downloadPersonnelReport(req)).thenReturn(resource);
		when(resource.getFile()).thenThrow(new IOException("file error"));

		// just call to hit the catch block
		reportController.downloadPersonnelReport(req, response);

		verify(reportServiceImpl, times(1)).downloadPersonnelReport(req);
	}

	@Test
	public void testDownloadBudgetTransferReport_inputStreamThrows() throws Exception {
		BudgetTransferReportReq req = new BudgetTransferReportReq();
		HttpServletResponse response = mock(HttpServletResponse.class);
		Resource resource = mock(Resource.class);

		when(reportServiceImpl.downloadBudgetTransferReport(req)).thenReturn(resource);
		when(resource.getFile()).thenThrow(new IOException("file error"));

		// just call to hit the catch block
		reportController.downloadBudgetTransferReport(req, response);

		verify(reportServiceImpl, times(1)).downloadBudgetTransferReport(req);
	}

	@Test
	public void testDownloadActionFormReport_inputStreamThrows() throws Exception {
		ActionFormReportReq req = new ActionFormReportReq();
		HttpServletResponse response = mock(HttpServletResponse.class);
		Resource resource = mock(Resource.class);

		when(reportServiceImpl.downloadActionFormReport(req)).thenReturn(resource);
		when(resource.getFile()).thenThrow(new IOException("file error"));

		// just call to hit the catch block
		reportController.downloadActionFormReport(req, response);

		verify(reportServiceImpl, times(1)).downloadActionFormReport(req);
	}

	@Test
	public void testDownloadPersonnelReport_closeStreamThrows() throws Exception {
		PersonnelReportReq req = new PersonnelReportReq("New", "New", "New", "New", false);
		HttpServletResponse response = mock(HttpServletResponse.class);

		// Mock resource
		Resource resource = mock(Resource.class);
		java.io.File mockFile = mock(java.io.File.class);
		when(resource.getFile()).thenReturn(mockFile);
		when(resource.getFile().length()).thenReturn(10L);
		when(resource.getFilename()).thenReturn("test.pdf");

		// Use ByteArrayInputStream but spy to throw exception on close
		InputStream inputStream = spy(new java.io.ByteArrayInputStream("data".getBytes()));
		doThrow(new IOException("Stream close error")).when(inputStream).close();

		when(resource.getInputStream()).thenReturn(inputStream);

		// Mock response output stream to throw exception on close
		ByteArrayOutputStream outputStream = spy(new ByteArrayOutputStream());
		when(response.getOutputStream()).thenReturn(null, null);
		doThrow(new IOException("OutputStream close error")).when(outputStream).close();

		// Call controller
		reportController.downloadPersonnelReport(req, response);

		// Verify methods called
		verify(resource, times(1)).getInputStream();
		verify(utility, times(1)).permitFileAndFolder(mockFile);
		verify(resource, times(1)).getFile();
	}

	@Test
	void testdownloadFile() throws IOException, SQLException {
		Long id = 1L;
		Long formNo = 1L;

		File tempFile = File.createTempFile("test", ".txt");
		Files.write(tempFile.toPath(), "hello".getBytes());

		Resource resource = mock(Resource.class);
		InputStream inputStream = new FileInputStream(tempFile);
		AllAttchFileReq allAttchFileReq = new AllAttchFileReq();
		when(reportServiceImpl.getAllFileAttachment(allAttchFileReq)).thenReturn(resource);
		when(resource.getFilename()).thenReturn("test.txt");
		when(resource.getFile()).thenReturn(tempFile);
		when(resource.getInputStream()).thenReturn(inputStream);
		when(response.getOutputStream()).thenReturn(outputStream);

		reportController.getAllAttachmentFormDocument(allAttchFileReq, response);
	}

	@Test
	void testDownloadPersonnelReport_closeExceptionCoverage() throws Exception {

		PersonnelReportReq req = new PersonnelReportReq();

		HttpServletResponse response = mock(HttpServletResponse.class);

		Resource resource = mock(Resource.class);

		File tempFile = File.createTempFile("test", ".pdf");

		when(reportServiceImpl.downloadPersonnelReport(req)).thenReturn(resource);

		when(resource.getFile()).thenReturn(tempFile);

		when(resource.getFilename()).thenReturn("test.pdf");

		when(resource.getInputStream()).thenReturn(new ByteArrayInputStream("dummy".getBytes()));

		ServletOutputStream servletOutputStream = mock(ServletOutputStream.class);

		when(response.getOutputStream()).thenReturn(servletOutputStream);

		doThrow(new IOException("permit exception")).when(utility).permitFileAndFolder(tempFile);

		reportController.downloadPersonnelReport(req, response);

		verify(resource, atLeastOnce()).getInputStream();

		verify(utility, times(1)).permitFileAndFolder(tempFile);

		verify(response, atLeastOnce()).getOutputStream();
	}

	@Test
	void testDownloadPersonnelReport_resourceNull_closeException() throws Exception {

		PersonnelReportReq req = new PersonnelReportReq();

		HttpServletResponse response = mock(HttpServletResponse.class);

		when(reportServiceImpl.downloadPersonnelReport(req)).thenReturn(null);

		ServletOutputStream servletOutputStream = mock(ServletOutputStream.class);

		when(response.getOutputStream()).thenThrow(new IOException("Output stream error"));

		reportController.downloadPersonnelReport(req, response);

		verify(reportServiceImpl, times(1)).downloadPersonnelReport(req);

	}

	@Test
	void testDownloadActionFormReport_resourceExists_closeException() throws Exception {

		ActionFormReportReq req = new ActionFormReportReq();

		HttpServletResponse response = mock(HttpServletResponse.class);

		Resource resource = mock(Resource.class);

		File tempFile = File.createTempFile("test", ".csv");

		when(reportServiceImpl.downloadActionFormReport(req)).thenReturn(resource);

		when(resource.getFile()).thenReturn(tempFile);

		when(resource.getFilename()).thenReturn("action.csv");

		InputStream inputStream = spy(new ByteArrayInputStream("dummy".getBytes()));

		when(resource.getInputStream()).thenReturn(inputStream);

		ServletOutputStream servletOutputStream = mock(ServletOutputStream.class);

		when(response.getOutputStream()).thenReturn(servletOutputStream);

		doThrow(new RuntimeException("permit exception")).when(utility).permitFileAndFolder(tempFile);

		reportController.downloadActionFormReport(req, response);

		verify(resource, atLeastOnce()).getInputStream();

		verify(utility, times(1)).permitFileAndFolder(tempFile);

		verify(response, atLeastOnce()).getOutputStream();
	}

	@Test
	void testDownloadActionFormReport_resourceNull_closeException() throws Exception {

		ActionFormReportReq req = new ActionFormReportReq();

		HttpServletResponse response = mock(HttpServletResponse.class);

		when(reportServiceImpl.downloadActionFormReport(req)).thenReturn(null);

		when(response.getOutputStream()).thenThrow(new IOException("output stream error"));

		reportController.downloadActionFormReport(req, response);

		verify(reportServiceImpl, times(1)).downloadActionFormReport(req);

		verify(response, atLeastOnce()).setContentType("application/octet-stream");

		verify(response, atLeastOnce()).setHeader(eq("Content-Disposition"), contains("Document_Not_Found.csv"));
	}

	@Test
	void testDownloadBudgetTransferReport_resourceExists_closeException() throws Exception {

		BudgetTransferReportReq req = new BudgetTransferReportReq();

		HttpServletResponse response = mock(HttpServletResponse.class);

		Resource resource = mock(Resource.class);

		File tempFile = File.createTempFile("budget", ".csv");

		when(reportServiceImpl.downloadBudgetTransferReport(req)).thenReturn(resource);

		when(resource.getFile()).thenReturn(tempFile);

		when(resource.getFilename()).thenReturn("budget.csv");

		InputStream inputStream = new ByteArrayInputStream("dummy".getBytes());

		when(resource.getInputStream()).thenReturn(inputStream);

		ServletOutputStream servletOutputStream = mock(ServletOutputStream.class);

		when(response.getOutputStream()).thenReturn(servletOutputStream);

		doThrow(new RuntimeException("permit exception")).when(utility).permitFileAndFolder(tempFile);

		reportController.downloadBudgetTransferReport(req, response);

		verify(resource, atLeastOnce()).getInputStream();

		verify(utility, times(1)).permitFileAndFolder(tempFile);

		verify(response, atLeastOnce()).getOutputStream();
	}

	@Test
	void testDownloadBudgetTransferReport_resourceNull_closeException() throws Exception {

		BudgetTransferReportReq req = new BudgetTransferReportReq();

		HttpServletResponse response = mock(HttpServletResponse.class);

		when(reportServiceImpl.downloadBudgetTransferReport(req)).thenReturn(null);

		when(response.getOutputStream()).thenThrow(new IOException("output stream error"));

		reportController.downloadBudgetTransferReport(req, response);

		verify(reportServiceImpl, times(1)).downloadBudgetTransferReport(req);

		verify(response, atLeastOnce()).setContentType("application/octet-stream");

		verify(response, atLeastOnce()).setHeader(eq("Content-Disposition"), contains("Document_Not_Found.csv"));
	}

	@Test
	void testDownloadExtraCompReport_resourceExists_closeException() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();

		HttpServletResponse response = mock(HttpServletResponse.class);

		Resource resource = mock(Resource.class);

		File tempFile = File.createTempFile("extra", ".csv");

		when(reportServiceImpl.downloadExtraCompReport(req)).thenReturn(resource);

		when(resource.getFile()).thenReturn(tempFile);

		when(resource.getFilename()).thenReturn("extra.csv");

		InputStream inputStream = new ByteArrayInputStream("dummy".getBytes());

		when(resource.getInputStream()).thenReturn(inputStream);

		ServletOutputStream servletOutputStream = mock(ServletOutputStream.class);

		when(response.getOutputStream()).thenReturn(servletOutputStream);

		doThrow(new RuntimeException("permit exception")).when(utility).permitFileAndFolder(tempFile);

		reportController.downloadExtraCompReport(req, response);

		verify(resource, atLeastOnce()).getInputStream();

		verify(utility, times(1)).permitFileAndFolder(tempFile);

		verify(response, atLeastOnce()).getOutputStream();

		verify(resource, atLeastOnce()).getFile();
	}

	@Test
	void testDownloadExtraCompReport_malformedURLException() throws Exception {

		ExtraCompReportReq req = new ExtraCompReportReq();

		HttpServletResponse response = mock(HttpServletResponse.class);

		Resource resource = mock(Resource.class);

		when(reportServiceImpl.downloadExtraCompReport(req)).thenReturn(resource);

		when(resource.getFile()).thenThrow(new MalformedURLException("Malformed URL"));

		reportController.downloadExtraCompReport(req, response);

		verify(reportServiceImpl, times(1)).downloadExtraCompReport(req);

		verify(resource, atLeastOnce()).getFile();
	}

	@Test
	public void testDownloadActionFormReport_closeException() throws Exception {

		ActionFormReportReq req = new ActionFormReportReq();
		HttpServletResponse response = mock(HttpServletResponse.class);

		Resource resource = mock(Resource.class);
		File file = mock(File.class);

		when(reportServiceImpl.downloadActionFormReport(req)).thenReturn(resource);

		when(resource.getFile()).thenReturn(file);
		when(file.length()).thenReturn(10L);

		when(resource.getFilename()).thenReturn("action.csv");

		InputStream inputStream = spy(new ByteArrayInputStream("dummy data".getBytes()));

		// force exception while closing stream
		doThrow(new IOException("close exception")).when(inputStream).close();

		when(resource.getInputStream()).thenReturn(inputStream);

		ServletOutputStream servletOutputStream = mock(ServletOutputStream.class);
		when(response.getOutputStream()).thenReturn(servletOutputStream);

		reportController.downloadActionFormReport(req, response);

		verify(resource, times(1)).getInputStream();
		verify(utility, times(1)).permitFileAndFolder(file);
		verify(response, atLeastOnce()).setContentType("application/octet-stream");
	}

	@Test
	public void testDownloadPersonnelReport_documentNotFound_closeException() throws Exception {

		PersonnelReportReq req = new PersonnelReportReq();

		HttpServletResponse response = mock(HttpServletResponse.class);

		ServletOutputStream servletOutputStream = mock(ServletOutputStream.class);

		// force resource null
		when(reportServiceImpl.downloadPersonnelReport(req)).thenReturn(null);

		// throw exception while closing output stream
		when(response.getOutputStream()).thenThrow(new IOException("close error"));

		reportController.downloadPersonnelReport(req, response);

		verify(reportServiceImpl, times(1)).downloadPersonnelReport(req);

		verify(response, atLeastOnce()).setContentType("application/octet-stream");

		verify(response, atLeastOnce()).setHeader(eq("Content-Disposition"), contains("Document_Not_Found.pdf"));
	}

	@Test
	void testGetAllAttachmentFormDocument_exception() throws Exception {

		AllAttchFileReq req = new AllAttchFileReq();

		// force exception
		when(reportServiceImpl.getAllFileAttachment(req)).thenThrow(new RuntimeException("Test Exception"));

		FormApprovalException exception = assertThrows(FormApprovalException.class, () -> {
			reportController.getAllAttachmentFormDocument(req, response);
		});

		assertEquals("Test Exception", exception.getMessage());

		verify(reportServiceImpl, times(1)).getAllFileAttachment(req);
	}

	@Test
	void testDownloadPersonnelReport_closeBlockCatch() throws Exception {

		PersonnelReportReq req = new PersonnelReportReq();
		HttpServletResponse response = mock(HttpServletResponse.class);

		Resource resource = mock(Resource.class);
		File file = mock(File.class);

		when(reportServiceImpl.downloadPersonnelReport(req)).thenReturn(resource);

		when(resource.getFile()).thenReturn(file);
		when(resource.getFilename()).thenReturn("test.pdf");
		when(resource.getInputStream()).thenReturn(new ByteArrayInputStream("data".getBytes()));

		ServletOutputStream out = mock(ServletOutputStream.class);
		when(response.getOutputStream()).thenReturn(out);

		doThrow(new IOException("permit failed")).when(utility).permitFileAndFolder(file);

		reportController.downloadPersonnelReport(req, response);

		verify(utility).permitFileAndFolder(file);
	}

	@Test
	void testDownloadPersonnelReport_successPath() throws Exception {

		PersonnelReportReq req = new PersonnelReportReq();

		HttpServletResponse response = mock(HttpServletResponse.class);
		ServletOutputStream outputStream = mock(ServletOutputStream.class);

		Resource resource = mock(Resource.class);
		File file = mock(File.class);
		InputStream inputStream = new ByteArrayInputStream("test-data".getBytes());

		when(reportServiceImpl.downloadPersonnelReport(req)).thenReturn(resource);

		when(resource.getFile()).thenReturn(file);
		when(resource.getFilename()).thenReturn("test.pdf");
		when(resource.getInputStream()).thenReturn(inputStream);

		when(file.length()).thenReturn(10L);

		when(response.getOutputStream()).thenReturn(outputStream);

		reportController.downloadPersonnelReport(req, response);

		verify(resource).getInputStream();
	}

	@Test
	void testCatchBlockCoverage() throws Exception {

		PersonnelReportReq req = new PersonnelReportReq();

		HttpServletResponse response = mock(HttpServletResponse.class);
		ServletOutputStream out = mock(ServletOutputStream.class);

		Resource resource = mock(Resource.class);
		File file = mock(File.class);

		when(reportServiceImpl.downloadPersonnelReport(req)).thenReturn(resource);

		when(resource.getFile()).thenReturn(file);
		when(resource.getFilename()).thenReturn("test.pdf");
		when(file.length()).thenReturn(10L);

		when(resource.getInputStream()).thenReturn(new ByteArrayInputStream("data".getBytes()));

		when(response.getOutputStream()).thenReturn(out);

		doThrow(new RuntimeException("permit failure")).when(utility).permitFileAndFolder(file);

		reportController.downloadPersonnelReport(req, response);
	}

	@Test
	void testDocumentNotFoundCopyPath() throws Exception {

		PersonnelReportReq req = new PersonnelReportReq();

		HttpServletResponse response = mock(HttpServletResponse.class);
		ServletOutputStream outputStream = mock(ServletOutputStream.class);

		when(reportServiceImpl.downloadPersonnelReport(req)).thenReturn(null);

		when(response.getOutputStream()).thenReturn(outputStream);

		InputStream is = new ByteArrayInputStream("dummy-pdf".getBytes());

		ReportController controllerSpy = spy(reportController);
		doReturn(is).when(controllerSpy).getClass().getClassLoader().getResourceAsStream("Document_Not_Found.pdf");

		controllerSpy.downloadPersonnelReport(req, response);
	}

	@Test
	void testDownloadPersonnelReport_permitThrowsException() throws Exception {
		PersonnelReportReq req = new PersonnelReportReq();
		HttpServletResponse response = mock(HttpServletResponse.class);

		Resource resource = mock(Resource.class);
		File file = mock(File.class);

		when(reportServiceImpl.downloadPersonnelReport(req)).thenReturn(resource);
		when(resource.getFile()).thenReturn(file);
		when(file.length()).thenReturn(10L);
		when(resource.getFilename()).thenReturn("test.pdf");

		InputStream is = new ByteArrayInputStream("data".getBytes());
		when(resource.getInputStream()).thenReturn(is);

		ServletOutputStream os = mock(ServletOutputStream.class);
		when(response.getOutputStream()).thenReturn(os);

		// 🔥 force exception here
		doThrow(new RuntimeException("permit failed")).when(utility).permitFileAndFolder(file);

		reportController.downloadPersonnelReport(req, response);

		verify(utility).permitFileAndFolder(file);
	}

}
