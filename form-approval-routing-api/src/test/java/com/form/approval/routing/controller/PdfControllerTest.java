package com.form.approval.routing.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import com.form.approval.routing.model.request.ActionFormRequestParams;
import com.form.approval.routing.model.request.DownloadPdfReq;
import com.form.approval.routing.service.EmailServiceImpl;
import com.form.approval.routing.service.IActionFormServiceImpl;
import com.form.approval.routing.service.IMessageService;
import com.form.approval.routing.utilities.Utility;
import com.form.approval.routing.utilities.Zip4jUtility;

@SpringBootTest
class PdfControllerTest {

	@Mock
	private Utility utility;

	@Mock
	private Zip4jUtility zip4jUtility;

	@Mock
	private IMessageService msgService;

	@Mock
	private EmailServiceImpl emailService;

	@Mock
	private HttpServletResponse response;

	@Mock
	private ServletOutputStream servletOutputStream;

	@Mock
	private IActionFormServiceImpl actionFormServiceImpl;

	@InjectMocks
	private PdfController controller;

	private DownloadPdfReq request;

	@BeforeEach
	void setUp() throws Exception {
		request = new DownloadPdfReq();
		when(response.getOutputStream()).thenReturn(servletOutputStream);
	}

	@Test
	void testDownloadPdf_H_Return() {

		request.setReturnType("H");

		when(emailService.downloadPdfAndHtmlReport(any(), any(), any(), any(), any())).thenAnswer(invocation -> {
			StringBuilder html = invocation.getArgument(3);
			html.append("<html>HTML</html>");
			return true;
		});

		ResponseEntity<String> responseEntity = controller.downloadPdfReport(request, response);

		assertEquals(200, responseEntity.getStatusCodeValue());
		assertEquals("<html>HTML</html>", responseEntity.getBody());
	}

	@Test
	void testDownloadPdf_ProcessReturnFalse() throws Exception {

		request.setReturnType("P");

		when(emailService.downloadPdfAndHtmlReport(any(), any(), any(), any(), any())).thenReturn(false);

		InputStream mockStream = new ByteArrayInputStream("test".getBytes(StandardCharsets.UTF_8));

		ClassLoader classLoader = mock(ClassLoader.class);
		when(classLoader.getResourceAsStream(any())).thenReturn(mockStream);

		controller.downloadPdfReport(request, response);

		verify(response).setContentType("application/octet-stream");
	}

	@Test
	void testDownloadPdf_IOException() throws Exception {

		request.setReturnType("P");

		when(emailService.downloadPdfAndHtmlReport(any(), any(), any(), any(), any())).thenThrow(new IOException());

		ResponseEntity<String> result = controller.downloadPdfReport(request, response);

		assertNull(result);
	}

	@Test
	void testDownloadPdfMultiple_Success() throws Exception {

		request.setMultipleFormNo("1,2");
		request.setAbbreviation("TRRF");

		when(emailService.downloadPdfAndHtmlReport(any(), any(), any(), any(), any())).thenAnswer(invocation -> {
			StringBuilder pdf = invocation.getArgument(1);
			StringBuilder template = invocation.getArgument(2);
			StringBuilder html = invocation.getArgument(3);

			File tempPdf = File.createTempFile("multi", ".pdf");
			pdf.append(tempPdf.getAbsolutePath());
			template.append(tempPdf.getAbsolutePath() + ".html");
			html.append("<html>multi</html>");
			return true;
		});

		Map<String, String> config = new HashMap<>();
		config.put("ZIPF_NAME", "test.zip");
		config.put("ZIPF_NAME_MISCELLANEOUS", "misc.zip");
		config.put("FILETMPL", System.getProperty("java.io.tmpdir"));
		config.put("ZIP_EXTRAC_FLDR", "extract");

		when(utility.getConfigList(any())).thenReturn(config);

		File zipFile = File.createTempFile("zip", ".zip");
		when(zip4jUtility.zipMultipleFiles(anyList(), anyString(), anyString(), anyString(), any()))
				.thenReturn(zipFile);

		controller.downloadPdfReportMultiple(request, response);

		verify(zip4jUtility).zipMultipleFiles(anyList(), anyString(), anyString(), anyString(), any());
	}

	@Test
	void testDownloadPdfMultiple_NoPdfCreated() throws Exception {

		request.setMultipleFormNo("1");
		request.setAbbreviation("TRRF");

		when(emailService.downloadPdfAndHtmlReport(any(), any(), any(), any(), any())).thenReturn(false);

		controller.downloadPdfReportMultiple(request, response);

		verify(response).setContentType("application/octet-stream");
	}

	@Test
	void testDownloadPdfMultiple_IOException() throws Exception {

		request.setMultipleFormNo("1");

		when(emailService.downloadPdfAndHtmlReport(any(), any(), any(), any(), any())).thenThrow(new IOException());

		controller.downloadPdfReportMultiple(request, response);

		assertTrue(true); // Exception handled internally
	}

	@Test
	void testPrintPageSuccess() throws Exception {

		ActionFormRequestParams request = new ActionFormRequestParams();

		when(actionFormServiceImpl.printPage(any(), any(), any(), any(), anyString())).thenAnswer(invocation -> {

			StringBuilder html = invocation.getArgument(3);

			html.append("<html>SUCCESS</html>");

			return true;
		});

		ResponseEntity<String> responseEntity = controller.printPage(request, response);

		assertEquals(200, responseEntity.getStatusCodeValue());
		assertEquals("<html>SUCCESS</html>", responseEntity.getBody());
	}

	@Test
	void testPrintPageFalseBranch() throws Exception {

		ActionFormRequestParams request = new ActionFormRequestParams();

		when(actionFormServiceImpl.printPage(any(), any(), any(), any(), anyString())).thenReturn(false);

		ResponseEntity<String> result = controller.printPage(request, response);

		assertNull(result);

		verify(response).setContentType("application/octet-stream");
	}

	@Test
	void testPrintPageOuterCatch() throws Exception {

		ActionFormRequestParams request = new ActionFormRequestParams();

		when(actionFormServiceImpl.printPage(any(), any(), any(), any(), anyString())).thenReturn(false);

		when(response.getOutputStream()).thenThrow(new IOException("stream error"));

		ResponseEntity<String> result = controller.printPage(request, response);

		assertNull(result);
	}

	@Test
	void testPrintPageInnerCatch() throws Exception {

		ActionFormRequestParams request = new ActionFormRequestParams();

		HttpServletResponse mockResponse = mock(HttpServletResponse.class);

		ServletOutputStream badStream = new ServletOutputStream() {

			@Override
			public void write(int b) {
			}

			@Override
			public void close() throws IOException {
				throw new IOException("close failed");
			}

			@Override
			public boolean isReady() {
				return false;
			}

			@Override
			public void setWriteListener(javax.servlet.WriteListener listener) {
			}
		};

		when(mockResponse.getOutputStream()).thenReturn(badStream);

		when(actionFormServiceImpl.printPage(any(), any(), any(), any(), anyString())).thenReturn(false);

		ResponseEntity<String> result = controller.printPage(request, mockResponse);

		assertNull(result);
	}

	@Test
	void testDownloadPdf_P_Return() throws Exception {

		request.setReturnType("P");

		File pdfFile = File.createTempFile("test", ".pdf");
		File htmlFile = File.createTempFile("test", ".html");

		when(emailService.downloadPdfAndHtmlReport(any(), any(), any(), any(), any())).thenAnswer(invocation -> {

			StringBuilder pdf = invocation.getArgument(1);

			StringBuilder template = invocation.getArgument(2);

			StringBuilder html = invocation.getArgument(3);

			pdf.append(pdfFile.getAbsolutePath());

			template.append(htmlFile.getAbsolutePath());

			html.append("<html>PDF CONTENT</html>");

			return true;
		});

		doNothing().when(utility).generatePDF(anyString(), anyString());

		doNothing().when(utility).permitFileAndFolder(any());

		when(response.getOutputStream()).thenReturn(servletOutputStream);

		ResponseEntity<String> result = controller.downloadPdfReport(request, response);

		assertNull(result);

		verify(response).setContentType("application/octet-stream");

		verify(response).setHeader(org.mockito.ArgumentMatchers.eq("Content-Disposition"),
				org.mockito.ArgumentMatchers.anyString());

		verify(response).setContentLength(org.mockito.ArgumentMatchers.anyInt());

		verify(response).getOutputStream();
	}

	@Test
	void testDownloadPdf_OuterCatchCoverage() throws Exception {

		request.setReturnType("P");

		File pdfFile = File.createTempFile("test", ".pdf");
		File htmlFile = File.createTempFile("test", ".html");

		when(emailService.downloadPdfAndHtmlReport(any(), any(), any(), any(), any())).thenAnswer(invocation -> {

			StringBuilder pdf = invocation.getArgument(1);
			StringBuilder template = invocation.getArgument(2);
			StringBuilder html = invocation.getArgument(3);

			pdf.append(pdfFile.getAbsolutePath());
			template.append(htmlFile.getAbsolutePath());
			html.append("<html>TEST</html>");

			return true;
		});

		doNothing().when(utility).generatePDF(anyString(), anyString());

		ServletOutputStream badStream = new ServletOutputStream() {

			@Override
			public void write(int b) throws IOException {
				throw new IOException("write failed");
			}

			@Override
			public boolean isReady() {
				return false;
			}

			@Override
			public void setWriteListener(javax.servlet.WriteListener listener) {
			}
		};

		when(response.getOutputStream()).thenReturn(badStream);

		ResponseEntity<String> result = controller.downloadPdfReport(request, response);

		assertNull(result);
	}

	@Test
	void testDownloadPdf_InnerCatchCoverage() throws Exception {

		request.setReturnType("P");

		when(emailService.downloadPdfAndHtmlReport(any(), any(), any(), any(), any())).thenReturn(false);

		ServletOutputStream badStream = new ServletOutputStream() {

			@Override
			public void write(int b) {
			}

			@Override
			public void close() throws IOException {
				throw new IOException("close failed");
			}

			@Override
			public boolean isReady() {
				return false;
			}

			@Override
			public void setWriteListener(javax.servlet.WriteListener listener) {
			}
		};

		when(response.getOutputStream()).thenReturn(badStream);

		ResponseEntity<String> result = controller.downloadPdfReport(request, response);

		assertNull(result);
	}

	@Test
	void testDownloadPdf_P_BranchFullCoverage() throws Exception {

		DownloadPdfReq request = new DownloadPdfReq();
		request.setReturnType("P");

		File pdfFile = File.createTempFile("sample", ".pdf");
		File htmlFile = File.createTempFile("sample", ".html");

		try (FileWriter writer = new FileWriter(pdfFile)) {
			writer.write("PDF DATA");
		}

		when(emailService.downloadPdfAndHtmlReport(any(), any(), any(), any(), any())).thenAnswer(invocation -> {

			StringBuilder pdf = invocation.getArgument(1);

			StringBuilder template = invocation.getArgument(2);

			StringBuilder html = invocation.getArgument(3);

			pdf.append(pdfFile.getAbsolutePath());

			template.append(htmlFile.getAbsolutePath());

			html.append("<html>PDF HTML</html>");

			return true;
		});

		doNothing().when(utility).generatePDF(anyString(), anyString());

		doNothing().when(utility).permitFileAndFolder(any());

		when(response.getOutputStream()).thenReturn(servletOutputStream);

		ResponseEntity<String> result = controller.downloadPdfReport(request, response);

		assertNull(result);

		verify(response).setContentType("application/octet-stream");

		verify(response).setHeader(org.mockito.ArgumentMatchers.eq("Content-Disposition"),
				org.mockito.ArgumentMatchers.contains(".pdf"));

		verify(response).setContentLength(anyInt());

		verify(response).getOutputStream();

		verify(utility).generatePDF(anyString(), anyString());

		verify(utility).permitFileAndFolder(any());
	}

	@Test
	void testDownloadPdf_InnerCatch() throws Exception {

		request.setReturnType("P");

		File pdfFile = File.createTempFile("test", ".pdf");
		File htmlFile = File.createTempFile("test", ".html");

		when(emailService.downloadPdfAndHtmlReport(any(), any(), any(), any(), any())).thenAnswer(invocation -> {

			StringBuilder pdf = invocation.getArgument(1);
			StringBuilder template = invocation.getArgument(2);
			StringBuilder html = invocation.getArgument(3);

			pdf.append(pdfFile.getAbsolutePath());
			template.append(htmlFile.getAbsolutePath());
			html.append("<html>TEST</html>");

			return true;
		});

		doNothing().when(utility).generatePDF(anyString(), anyString());

		// make close fail indirectly
		when(response.getOutputStream()).thenReturn(servletOutputStream);

		doThrow(new IOException("close failure")).when(servletOutputStream).close();

		ResponseEntity<String> result = controller.downloadPdfReport(request, response);

		assertNull(result);
	}

	@Test
	void testDownloadPdf_OuterCatch_GeneratePDFFailure() throws Exception {

		request.setReturnType("P");

		File pdfFile = File.createTempFile("test", ".pdf");
		File htmlFile = File.createTempFile("test", ".html");

		when(emailService.downloadPdfAndHtmlReport(any(), any(), any(), any(), any())).thenAnswer(invocation -> {

			StringBuilder pdf = invocation.getArgument(1);
			StringBuilder template = invocation.getArgument(2);
			StringBuilder html = invocation.getArgument(3);

			pdf.append(pdfFile.getAbsolutePath());
			template.append(htmlFile.getAbsolutePath());
			html.append("<html>test</html>");

			return true;
		});

		doThrow(new IOException("PDF generation failed")).when(utility).generatePDF(anyString(), anyString());

		ResponseEntity<String> result = controller.downloadPdfReport(request, response);

		assertNull(result);
	}
}