package com.form.approval.routing.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.repo.MessageRepo;
import com.form.approval.routing.response.Message;
import com.form.approval.routing.utilities.Constant;

@SpringBootTest
class MessageServiceImplTest {

	@Mock
	private MessageRepo messageRepo;

	@InjectMocks
	private MessageServiceImpl messageService;

	@Before
	public void setUp() {

		Constant.setMessageMap(new LinkedHashMap<>());
	}

	@Test
	public void testGetMessage_Success() throws SQLException {

		Message msg1 = new Message();
		msg1.setMessageRef("MSG_1");
		msg1.setMessageText("Message One");

		Message msg2 = new Message();
		msg2.setMessageRef("MSG_2");
		msg2.setMessageText("Message Two");

		List<Message> messageList = Arrays.asList(msg1, msg2);

		when(messageRepo.getMessages("API_REF")).thenReturn(messageList);

		messageService.getMessage("API_REF");

		Map<String, String> messageMap = Constant.getMessageMap();
		assertNotNull(messageMap);
		assertEquals(2, messageMap.size());
		assertEquals("Message One", messageMap.get("MSG_1"));
		assertEquals("Message Two", messageMap.get("MSG_2"));
	}

	@Test
	    public void testGetMessage_SQLException() throws SQLException {
	       
	        when(messageRepo.getMessages(anyString()))
	                .thenThrow(new SQLException("DB Error"));

	      
	        messageService.getMessage("API_REF");

	       
	    }

	@Test
	void test_noArgsConstructor() {
		MessageServiceImpl service = new MessageServiceImpl();
		assertNotNull(service);
	}
}
