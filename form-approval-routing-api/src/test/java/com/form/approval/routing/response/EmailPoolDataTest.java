package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EmailPoolDataTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		EmailPoolData data = new EmailPoolData();

		data.setId(1L);
		data.setFormNo(100L);
		data.setFormId(200L);
		data.setFormRoutingId(300L);
		data.setTransportRequestQuote(400L);
		data.setMailType("INFO");
		data.setMailedTo("test@example.com");
		data.setCopiedTo("copy@example.com");
		data.setMailedOn("2026-02-23");
		data.setLastTriedOn("2026-02-24");
		data.setNumberOfTimesTried(2);
		data.setStatus("SENT");

		assertEquals(1L, data.getId());
		assertEquals(100L, data.getFormNo());
		assertEquals(200L, data.getFormId());
		assertEquals(300L, data.getFormRoutingId());
		assertEquals(400L, data.getTransportRequestQuote());
		assertEquals("INFO", data.getMailType());
		assertEquals("test@example.com", data.getMailedTo());
		assertEquals("copy@example.com", data.getCopiedTo());
		assertEquals("2026-02-23", data.getMailedOn());
		assertEquals("2026-02-24", data.getLastTriedOn());
		assertEquals(2, data.getNumberOfTimesTried());
		assertEquals("SENT", data.getStatus());
	}

	@Test
	public void testParameterizedConstructor() {
		EmailPoolData data = new EmailPoolData(1L, 100L, 200L, 300L, 400L, "INFO", "test@example.com",
				"copy@example.com", "2026-02-23", "2026-02-24", 2, "SENT");

		assertEquals(1L, data.getId());
		assertEquals(100L, data.getFormNo());
		assertEquals(200L, data.getFormId());
		assertEquals(300L, data.getFormRoutingId());
		assertEquals(400L, data.getTransportRequestQuote());
		assertEquals("INFO", data.getMailType());
		assertEquals("test@example.com", data.getMailedTo());
		assertEquals("copy@example.com", data.getCopiedTo());
		assertEquals("2026-02-23", data.getMailedOn());
		assertEquals("2026-02-24", data.getLastTriedOn());
		assertEquals(2, data.getNumberOfTimesTried());
		assertEquals("SENT", data.getStatus());
	}

	@Test
	void testToString() {
		EmailPoolData resp = new EmailPoolData();
		String expectedString = "CommonResponseDTO [success=true, message=Sample Message, data=null]";
		assertEquals(expectedString, resp.toString());
	}

}
