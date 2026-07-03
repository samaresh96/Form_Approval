package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MessageTest {

	private Message message;

	@Before
	public void setUp() {
		message = new Message();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(message);
	}

	@Test
	public void testParameterizedConstructor() {
		Message msg = new Message(101, "API123", "MSG001", "This is a test message", "INFO");

		assertEquals(101, msg.getMessageId());
		assertEquals("API123", msg.getApiRef());
		assertEquals("MSG001", msg.getMessageRef());
		assertEquals("This is a test message", msg.getMessageText());
		assertEquals("INFO", msg.getMessageType());
	}

	@Test
	public void testGettersAndSetters() {
		Message message = new Message(101, "API123", "MSG001", "This is a test message", "INFO");
		message.setMessageId(202);
		message.setApiRef("API456");
		message.setMessageRef("MSG002");
		message.setMessageText("Another test message");
		message.setMessageType("ERROR");

		assertEquals(202, message.getMessageId());
		assertEquals("API456", message.getApiRef());
		assertEquals("MSG002", message.getMessageRef());
		assertEquals("Another test message", message.getMessageText());
		assertEquals("ERROR", message.getMessageType());
	}

	@Test
	void testToString() {
		Message message = new Message(101, "API123", "MSG001", "This is a test message", "INFO");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, message.toString());
	}

}
