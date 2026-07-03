package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MailSendProcessResponseTest {

	private MailSendProcessResponse response;

	private MailSendData createSampleMailData() {
		String[] to = { "to@example.com" };
		String[] bcc = { "bcc@example.com" };
		String[] cc = { "cc@example.com" };

		List<Map<String, String>> replacers = new ArrayList<>();
		Map<String, String> map = new HashMap<>();
		map.put("key1", "value1");
		replacers.add(map);

		return new MailSendData("smtp.example.com", "587", "sender@example.com", "password", to, bcc, cc, "Subject",
				replacers, "/path/to/template", "true", true, new ArrayList<>());
	}

	@Before
	public void setUp() {
		response = new MailSendProcessResponse();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(response);
	}

	@Test
	public void testParameterizedConstructor() {
		MailSendData mailData = createSampleMailData();
		MailSendProcessResponse resp = new MailSendProcessResponse(true, "Mail sent successfully", mailData);

		assertTrue(resp.isSuccess());
		assertEquals("Mail sent successfully", resp.getMessage());
		assertNotNull(resp.getMailData());
		assertEquals("smtp.example.com", resp.getMailData().getEmailHost());
	}

	@Test
	public void testGettersAndSetters() {
		MailSendData mailData = createSampleMailData();

		MailSendProcessResponse response = new MailSendProcessResponse();

		response.setSuccess(false);
		response.setMessage("Failed to send mail");
		response.setMailData(mailData);

		assertFalse(response.isSuccess());
		assertEquals("Failed to send mail", response.getMessage());
		assertNotNull(response.getMailData());
		assertEquals("smtp.example.com", response.getMailData().getEmailHost());
	}

	@Test
	void testToString() {
		MailSendProcessResponse resp = new MailSendProcessResponse();

		String expected = "MailSendProcessResponse [success=True, message=Sent, mailData=Test]";

		assertEquals(expected, resp.toString());
	}

}
