package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PaymentFormInfoListRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		PaymentFormInfoListResp resp = new PaymentFormInfoListResp();

		// Mock data
		Map<String, String> config = new HashMap<>();
		config.put("key1", "value1");

		List<LookupDetails> lookupList = new ArrayList<>();
		lookupList.add(new LookupDetails("type1", 0, "val1", null, false));

		List<PaymentFormInfoResp> paymentList = new ArrayList<>();
		paymentList.add(new PaymentFormInfoResp());

		List<UserResponse> userList = new ArrayList<>();
		userList.add(new UserResponse());

		List<UserRouteResponse> routeList = new ArrayList<>();
		routeList.add(new UserRouteResponse());

		List<Locations> locations = new ArrayList<>();
		locations.add(new Locations());

		List<GetPaymentFormDetailsResp> formDetails = new ArrayList<>();
		formDetails.add(new GetPaymentFormDetailsResp());

		// Setters
		resp.setSuccess(true);
		resp.setMessage("Fetched successfully");
		resp.setAccessedOn("2026-01-27");
		resp.setConfigList(config);
		resp.setLookupList(lookupList);
		resp.setPaymentInfoFormList(paymentList);
		resp.setUserList(userList);
		resp.setExistingRouteList(routeList);
		resp.setLocationList(locations);
		resp.setGrantFormDetailsList(formDetails);

		// Assertions
		assertTrue(resp.isSuccess());
		assertEquals("Fetched successfully", resp.getMessage());
		assertEquals("2026-01-27", resp.getAccessedOn());
		assertEquals(1, resp.getConfigList().size());
		assertEquals(1, resp.getLookupList().size());
		assertEquals(1, resp.getPaymentInfoFormList().size());
		assertEquals(1, resp.getUserList().size());
		assertEquals(1, resp.getExistingRouteList().size());
		assertEquals(1, resp.getLocationList().size());
		assertEquals(1, resp.getPaymentFormDetailsList().size());
	}

	@Test
	public void testAllArgsConstructor() {
		Map<String, String> config = new HashMap<>();
		config.put("key2", "value2");

		List<LookupDetails> lookupList = Collections.singletonList(new LookupDetails("type2", 0, "val2", null, false));
		List<PaymentFormInfoResp> paymentList = Collections.singletonList(new PaymentFormInfoResp());
		List<UserResponse> userList = Collections.singletonList(new UserResponse());
		List<UserRouteResponse> routeList = Collections.singletonList(new UserRouteResponse());
		List<Locations> locations = Collections.singletonList(new Locations());
		List<GetPaymentFormDetailsResp> formDetails = Collections.singletonList(new GetPaymentFormDetailsResp());

		PaymentFormInfoListResp resp = new PaymentFormInfoListResp(false, "Failed", "2026-01-26", config, lookupList,
				paymentList, userList, routeList, locations, formDetails);

		assertFalse(resp.isSuccess());
		assertEquals("Failed", resp.getMessage());
		assertEquals("2026-01-26", resp.getAccessedOn());
		assertEquals(1, resp.getConfigList().size());
		assertEquals(1, resp.getLookupList().size());
		assertEquals(1, resp.getPaymentInfoFormList().size());
		assertEquals(1, resp.getUserList().size());
		assertEquals(1, resp.getExistingRouteList().size());
		assertEquals(1, resp.getLocationList().size());
		assertEquals(1, resp.getPaymentFormDetailsList().size());
	}

	@Test
	void testToString() {
		PaymentFormInfoListResp resp = new PaymentFormInfoListResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
