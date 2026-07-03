package com.form.approval.routing.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.form.approval.routing.model.request.GenerateCodeRequest;
import com.form.approval.routing.model.request.TransportStatusReq;
import com.form.approval.routing.response.CommonResponseDTO;
import com.form.approval.routing.utilities.Utility;

class OpraRegistrationServiceImplTest {

	@Mock
	private Utility utility;

	@Mock
	private EmailServiceImpl emailServiceImpl;

	@InjectMocks
	private OpraRegistrationServiceImpl opraRegistrationServiceImpl;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.initMocks(this);
	}

	@Test
	void testSendFormEmail_Success() {

		GenerateCodeRequest generateCodeRequest = new GenerateCodeRequest();
		TransportStatusReq transportStatusReq = new TransportStatusReq();

		when(utility.printJson(any())).thenReturn("json response");

		doNothing().when(emailServiceImpl).mailBuildProcessStart(any(TransportStatusReq.class));

		CommonResponseDTO response = opraRegistrationServiceImpl.sendFormEmail(generateCodeRequest, transportStatusReq);

		assertNotNull(response);

		verify(utility).printJson(generateCodeRequest);

		verify(emailServiceImpl).mailBuildProcessStart(transportStatusReq);
	}

	@Test
	void testSendFormEmail_WhenPrintJsonReturnsNull() {

		GenerateCodeRequest generateCodeRequest = new GenerateCodeRequest();
		TransportStatusReq transportStatusReq = new TransportStatusReq();

		when(utility.printJson(any())).thenReturn(null);

		doNothing().when(emailServiceImpl).mailBuildProcessStart(any(TransportStatusReq.class));

		CommonResponseDTO response = opraRegistrationServiceImpl.sendFormEmail(generateCodeRequest, transportStatusReq);

		assertNotNull(response);

		verify(utility).printJson(generateCodeRequest);

		verify(emailServiceImpl).mailBuildProcessStart(transportStatusReq);
	}

	@Test
    void testSendFormEmail_WithNullRequestObject() {

        when(utility.printJson(any())).thenReturn(null);

        doNothing().when(emailServiceImpl)
                .mailBuildProcessStart(any(TransportStatusReq.class));

        CommonResponseDTO response =
                opraRegistrationServiceImpl.sendFormEmail(
                        null,
                        null);

        assertNotNull(response);

        verify(emailServiceImpl)
                .mailBuildProcessStart(null);
    }
}