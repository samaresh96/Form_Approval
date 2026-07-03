package com.form.approval.routing.controller;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.form.approval.routing.response.ContactAdminReqResp;
import com.form.approval.routing.service.IContactServiceImpl;
import com.form.approval.routing.service.MessageServiceImpl;

@SpringBootTest
class ContactControllerTest {
	@InjectMocks
	private ContactController contactController;
	@MockBean
	private IContactServiceImpl contactServiceImpl;
	@MockBean
	private MessageServiceImpl msgService;

	@BeforeEach
	void setUp() {
		contactController = new ContactController(contactServiceImpl, msgService);
	}

	@Test
	void testGetContactAdmin() {
		when(contactServiceImpl.getContactAdmin(null)).thenReturn(new ContactAdminReqResp());
		contactController.getContactAdminInfo(null);
	}

}
