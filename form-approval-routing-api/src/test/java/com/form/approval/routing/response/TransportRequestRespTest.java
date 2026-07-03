package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TransportRequestRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		TransportRequestResp resp = new TransportRequestResp();

		resp.setSuccess(true);
		resp.setMessage("Operation successful");
		resp.setAccessedOn("2026-02-19T10:00:00");

		Map<String, String> config = new HashMap<>();
		config.put("key1", "value1");
		resp.setConfigList(config);

		resp.setRouteList(new ArrayList<>());
		resp.setLocationList(new ArrayList<>());
		resp.setTransportRequestForm(new ArrayList<>());
		resp.setPaymentDetailsResponse(new ArrayList<>());
		resp.setDocumentList(new ArrayList<>());
		resp.setApprovalStatusList(new ArrayList<>());
		resp.setLookupList(new ArrayList<>());

		assertTrue(resp.isSuccess());
		assertEquals("Operation successful", resp.getMessage());
		assertEquals("2026-02-19T10:00:00", resp.getAccessedOn());
		assertEquals("value1", resp.getConfigList().get("key1"));
		assertNotNull(resp.getRouteList());
		assertNotNull(resp.getLocationList());
		assertNotNull(resp.getTransportRequestForm());
		assertNotNull(resp.getPaymentDetailsResponse());
		assertNotNull(resp.getDocumentList());
		assertNotNull(resp.getApprovalStatusList());
		assertNotNull(resp.getLookupList());
	}

	@Test
	public void testParameterizedConstructor() {
		Map<String, String> config = new HashMap<>();
		config.put("key2", "value2");

		List<UserRouteResponse> routes = new ArrayList<>();
		List<Locations> locations = new ArrayList<>();
		List<GetTransportInfoFormResp> transportForms = new ArrayList<>();
		List<PaymentDetailsResponse> payments = new ArrayList<>();
		List<FileDetails> documents = new ArrayList<>();
		List<GetApprovalStatusResp> approvals = new ArrayList<>();
		List<LookupDetails> lookups = new ArrayList<>();

		TransportRequestResp resp = new TransportRequestResp(true, "Message test", "2026-02-19T12:00:00", config,
				routes, locations, transportForms, payments, documents, approvals, lookups);

		assertTrue(resp.isSuccess());
		assertEquals("Message test", resp.getMessage());
		assertEquals("2026-02-19T12:00:00", resp.getAccessedOn());
		assertEquals("value2", resp.getConfigList().get("key2"));
		assertEquals(routes, resp.getRouteList());
		assertEquals(locations, resp.getLocationList());
		assertEquals(transportForms, resp.getTransportRequestForm());
		assertEquals(payments, resp.getPaymentDetailsResponse());
		assertEquals(documents, resp.getDocumentList());
		assertEquals(approvals, resp.getApprovalStatusList());
		assertEquals(lookups, resp.getLookupList());
	}

	@Test
	void testToString() {
		TransportRequestResp resp = new TransportRequestResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
