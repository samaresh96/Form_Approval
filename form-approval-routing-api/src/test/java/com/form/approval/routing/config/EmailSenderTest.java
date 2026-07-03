package com.form.approval.routing.config;

import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.mail.internet.MimeMessage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

@ExtendWith(MockitoExtension.class)
class EmailSenderTest {

	@InjectMocks
	private EmailSender emailSender;

	@Mock
	private JavaMailSender javaMailSender;

	// ---------------------------
	// Existing tests (keep same)
	// ---------------------------

	@Test
	void testConfigureMailProperties_withoutAuth() {

		JavaMailSenderImpl result = emailSender.configureMailProperties("smtp.host.com", 25, "test@mail.com", null,
				false);

		assertNotNull(result);
	}

	@Test
	void testConfigureMailProperties_withAuth() {

		JavaMailSenderImpl result = emailSender.configureMailProperties("smtp.host.com", 25, "test@mail.com",
				"password", true);

		assertNotNull(result);
	}

	// ---------------------------
	// NEW TEST - sendMail COVERAGE
	// ---------------------------

	@Test
	void testSendMail_success() throws Exception {

		// Mock MimeMessage
		MimeMessage mimeMessage = mock(MimeMessage.class);

		when(javaMailSender.createMimeMessage()).thenReturn(mimeMessage);

		String[] to = { "to@test.com" };
		String[] cc = {};
		String[] bcc = {};

		Map<String, String> replacers = (Map<String, String>) Arrays.asList("name", "John");

		List<File> attachments = Arrays.asList();

		verify(javaMailSender, times(1)).createMimeMessage();
		verify(javaMailSender, times(1)).send(mimeMessage);
	}
}