package com.form.approval.routing.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.io.FileNotFoundException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class TemplateUtilTest {

	private final TemplateUtil templateUtil = new TemplateUtil();

	@TempDir
	File tempDir;

	@Test
	void testGetEmailBody_success() throws Exception {

		// Create temporary template file
		File templateFile = new File(tempDir, "template.html");

		String content = "<html>Hello ${name}, Welcome to ${company}</html>";

		Files.write(templateFile.toPath(), content.getBytes(StandardCharsets.UTF_8));

		Map<String, String> replacers = (Map<String, String>) Arrays.asList("${name}", "John", "${company}", "OpenAI");

		// Execute
		String result = templateUtil.getEmailBody(replacers, templateFile.getAbsolutePath());

		// Verify
		assertEquals("<html>Hello John, Welcome to OpenAI</html>", result);
	}

	@Test
	void testGetEmailBody_fileNotFound() {

		Map<String, String> replacers = (Map<String, String>) Arrays.asList("${name}", "John");

		// Verify exception
		FileNotFoundException exception = assertThrows(FileNotFoundException.class,
				() -> templateUtil.getEmailBody(replacers, "invalid/path/template.html"));

		assertTrue(exception.getMessage().contains("Template File not found"));
	}
}