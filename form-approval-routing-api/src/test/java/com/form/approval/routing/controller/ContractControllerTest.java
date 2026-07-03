package com.form.approval.routing.controller;

import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.form.approval.routing.response.CancelContractResp;
import com.form.approval.routing.response.ContractDetailResp;
import com.form.approval.routing.service.IContractServiceImpl;
import com.form.approval.routing.service.MessageServiceImpl;

@SpringBootTest
class ContractControllerTest {
	@InjectMocks
	private ContractController contractController;
	@MockBean
	private IContractServiceImpl iContractServiceImpl;
	@MockBean
	private MessageServiceImpl msgService;

	@BeforeEach
	void setUp() {
		contractController = new ContractController(iContractServiceImpl, msgService);
	}

	@Test
	void testGetContactAdmin() {
		when(iContractServiceImpl.getGetContractDetails(null)).thenReturn(new ContractDetailResp());
		contractController.getContractDetails(null);
	}
	
	@Test
	void testGetCancelContractDetails() {
		when(iContractServiceImpl.getCancelContractDetails(null)).thenReturn(new CancelContractResp());
		contractController.getCancelContractDetails(null);
	}

}
