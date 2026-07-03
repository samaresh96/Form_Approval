package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MailSendDataTest {

	private MailSendData mailSendData;

	@Before
	public void setUp() {
		mailSendData = new MailSendData();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(mailSendData);
	}

	@Test
	public void testParameterizedConstructor() {
		String[] to = { "to@example.com" };
		String[] bcc = { "bcc@example.com" };
		String[] cc = { "cc@example.com" };

		List<Map<String, String>> replacers = new ArrayList<>();
		Map<String, String> map = new HashMap<>();
		map.put("key1", "value1");
		replacers.add(map);

		File[] attachments = { new File("test1.txt"), new File("test2.txt") };

		MailSendData data = new MailSendData("smtp.example.com", "587", "sender@example.com", "password", to, bcc, cc,
				"Subject", replacers, "/path/to/template", "true", true, new ArrayList<>());

		assertEquals("smtp.example.com", data.getEmailHost());
		assertEquals("587", data.getEmailPort());
		assertEquals("sender@example.com", data.getSenderEmail());
		assertArrayEquals(to, data.getToMail());
		assertArrayEquals(bcc, data.getBccMail());
		assertArrayEquals(cc, data.getCcMail());
		assertEquals("Subject", data.getMailSubject());
		assertEquals(1, data.getReplacers().size());
		assertTrue(data.isMailWithAttachments());
		assertEquals(2, data.getAllattachments().size());
	}

	@Test
	public void testGettersAndSetters() {
		String[] to = { "to2@example.com" };
		String[] bcc = { "bcc2@example.com" };
		String[] cc = { "cc2@example.com" };

		List<Map<String, String>> replacers = new ArrayList<>();
		Map<String, String> map = new HashMap<>();
		map.put("key2", "value2");
		replacers.add(map);

		MailSendData mailSendData = new MailSendData();

		mailSendData.setEmailHost("smtp.test.com");
		mailSendData.setEmailPort("465");
		mailSendData.setSenderEmail("sender2@test.com");
		mailSendData.setSenderMailPassword("pass2");
		mailSendData.setToMail(to);
		mailSendData.setBccMail(bcc);
		mailSendData.setCcMail(cc);
		mailSendData.setMailSubject("Test Subject");
		mailSendData.setReplacers(replacers);
		mailSendData.setEmailTemplatePath("/template/path");
		mailSendData.setAuthenticationRequired("false");
		mailSendData.setMailWithAttachments(false);
		mailSendData.setAllattachments(new ArrayList<>());

		assertEquals("smtp.test.com", mailSendData.getEmailHost());
		assertEquals("465", mailSendData.getEmailPort());
		assertEquals("sender2@test.com", mailSendData.getSenderEmail());
		assertEquals("pass2", mailSendData.getSenderMailPassword());
		assertArrayEquals(to, mailSendData.getToMail());
		assertArrayEquals(bcc, mailSendData.getBccMail());
		assertArrayEquals(cc, mailSendData.getCcMail());
		assertEquals("Test Subject", mailSendData.getMailSubject());
		assertEquals(1, mailSendData.getReplacers().size());
		assertFalse(mailSendData.isMailWithAttachments());
		assertEquals(1, mailSendData.getAllattachments().size());
	}

	@Test
	void testToString() {
		MailSendData mailSendData = new MailSendData();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, mailSendData.toString());
	}
}
