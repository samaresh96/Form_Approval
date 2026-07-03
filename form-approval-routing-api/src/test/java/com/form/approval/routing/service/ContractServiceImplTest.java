package com.form.approval.routing.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.form.approval.routing.exception.FormApprovalException;
import com.form.approval.routing.model.request.GetCancelContractReq;
import com.form.approval.routing.model.request.GetContractDetailsRequest;
import com.form.approval.routing.repo.ContractRepo;
import com.form.approval.routing.repo.QuoteRepo;
import com.form.approval.routing.repo.TransportFormRepo;
import com.form.approval.routing.repo.UserDetailsRepo;
import com.form.approval.routing.response.CancelContractResp;
import com.form.approval.routing.response.ContractDetailResp;
import com.form.approval.routing.response.DriverList;
import com.form.approval.routing.response.GetContractDetailsResp;
import com.form.approval.routing.response.Locations;
import com.form.approval.routing.utilities.Utility;

@SpringBootTest
class ContractServiceImplTest {

	@Mock
	private Utility utility;

	@Mock
	private ContractRepo contractRepo;

	@Mock
	private QuoteRepo quoteRepo;

	@Mock
	private UserDetailsRepo userDetailsRepo;

	@Mock
	private TransportFormRepo transportFormRepo;;

	@InjectMocks
	private ContractServiceImpl contractServiceImpl;

	@Before
    public void setUp() {
        when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2026-01-16");
        when(utility.printJson(any())).thenReturn("json");
    }

	@Test
	public void testGetGetContractDetails() throws SQLException {
		GetContractDetailsRequest req = new GetContractDetailsRequest();
		req.setConfigKeys("TEST_KEY");
		req.setDisplayValue("DISPLAY_VALUE");
		when(utility.getConfigList("TEST_KEY")).thenReturn(Collections.singletonMap("K", "V"));

		when(contractRepo.getContractDetails(req)).thenReturn(Arrays.asList(new GetContractDetailsResp()));

		when(quoteRepo.getDriverList(0)).thenReturn(Arrays.asList(new DriverList()));

		when(userDetailsRepo.getLocationList("LOOKUP_TYPE")).thenReturn(Arrays.asList(new Locations()));

		when(contractRepo.getContractCount(req)).thenReturn(Arrays.asList(57L));

		ContractDetailResp response = contractServiceImpl.getGetContractDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(57L, response.getTotalCount());
		assertFalse(response.getContractDetails().isEmpty());
	}

	@Test
	public void testgGetContractDetails_SQLException() throws SQLException, JsonProcessingException {
		GetContractDetailsRequest req = new GetContractDetailsRequest();
		when(contractRepo.getContractDetails(req)).thenThrow(new SQLException());

		contractServiceImpl.getGetContractDetails(req);
	}

	@Test
	public void testGetCancelContractDetails() throws SQLException {
		GetCancelContractReq req = new GetCancelContractReq();
		when(contractRepo.getCancelContractData(req)).thenReturn(Arrays.asList(57L));
		CancelContractResp response = contractServiceImpl.getCancelContractDetails(req);

	}

	@Test
	public void testgetCancelContractDetails_SQLException() throws SQLException, JsonProcessingException {
		GetCancelContractReq req = new GetCancelContractReq();
		when(contractRepo.getCancelContractData(req)).thenThrow(new SQLException());

		contractServiceImpl.getCancelContractDetails(req);
	}

	@Test
	public void testGetGetContractDetails_NoData() throws SQLException {

		GetContractDetailsRequest req = new GetContractDetailsRequest();
		req.setConfigKeys("TEST_KEY");
		req.setDisplayValue("DISPLAY_VALUE");
		req.setContractNo("C-1001");

		when(utility.getTrnsConfigList("TEST_KEY")).thenReturn(Collections.singletonMap("K", "V"));

		when(contractRepo.getContractDetails(req)).thenReturn(Collections.emptyList()); // 🔥 triggers ELSE

		when(quoteRepo.getDriverList(0L)).thenReturn(Collections.emptyList());

		when(userDetailsRepo.getLocationList(any())).thenReturn(Collections.emptyList());

		when(contractRepo.getContractCount(req)).thenReturn(Collections.singletonList(0L));

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		ContractDetailResp response = contractServiceImpl.getGetContractDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(0L, response.getTotalCount());
		assertTrue(response.getContractDetails().isEmpty());
	}

	@Test
	public void testGetGetContractDetails_BlankConfigKeys() throws SQLException {

		GetContractDetailsRequest req = new GetContractDetailsRequest();
		req.setConfigKeys(""); // 🔥 skips config call

		when(contractRepo.getContractDetails(req)).thenReturn(Collections.emptyList());

		when(quoteRepo.getDriverList(0L)).thenReturn(Collections.emptyList());

		when(userDetailsRepo.getLocationList(any())).thenReturn(Collections.emptyList());

		when(contractRepo.getContractCount(req)).thenReturn(Collections.singletonList(0L));

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		ContractDetailResp response = contractServiceImpl.getGetContractDetails(req);

		assertNotNull(response);

		// ensures configList = emptyMap()
	}

	@Test
	public void testGetGetContractDetails_SQLException() throws SQLException {

		GetContractDetailsRequest req = new GetContractDetailsRequest();

		when(contractRepo.getContractDetails(req)).thenThrow(new SQLException("DB error"));

		assertThrows(FormApprovalException.class, () -> contractServiceImpl.getGetContractDetails(req));
	}

	@Test
	void testGetCancelContractDetails_success() throws SQLException {

		GetCancelContractReq req = new GetCancelContractReq();
		req.setFormNo(101L);
		req.setFormId(1L);
		req.setLoggedInUserId("USER1");

		when(contractRepo.getCancelContractData(req)).thenReturn(Arrays.asList(1L)); // 🔥 triggers IF

		when(utility.responseDate(any())).thenReturn("2026-01-16");

		CancelContractResp response = contractServiceImpl.getCancelContractDetails(req);

		assertNotNull(response);
		assertTrue(response.isSuccess());
		assertEquals(1L, response.getId());

		verify(contractRepo).getCancelContractData(req);
		verify(transportFormRepo).getEmailPoolFormRoutingData(any());
	}

}
