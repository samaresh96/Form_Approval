package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdatePaymentFormDetailsReqTest {

	private UpdatePaymentFormDetailsReq req;
	private List<PaymentDetailXmlString> paymentDetailList;

	@Before
	public void setUp() {
		paymentDetailList = new ArrayList<>();
		paymentDetailList.add(new PaymentDetailXmlString());

		req = new UpdatePaymentFormDetailsReq();
	}

	@Test
	public void testSettersAndGetters() {
		UpdatePaymentFormDetailsReq req = new UpdatePaymentFormDetailsReq();
		req.setIndicator("TEST");
		req.setFormNo(1001L);
		req.setFormId(2002L);
		req.setFormTitle("Payment Form");
		req.setRationale("Vendor payment");
		req.setRecommendation("Approve");
		req.setRouteId(3003L);
		req.setOrganisedBy(4004L);
		req.setLocationId(10);
		req.setResolutionType("FINAL");
		req.setInitiatedBy(5005L);
		req.setFormStatus("ACTIVE");
		req.setPaymentDetailList(paymentDetailList);

		assertEquals("TEST", req.getIndicator());
		assertEquals(1001L, req.getFormNo());
		assertEquals(2002L, req.getFormId());
		assertEquals("Payment Form", req.getFormTitle());
		assertEquals("Vendor payment", req.getRationale());
		assertEquals("Approve", req.getRecommendation());
		assertEquals(3003L, req.getRouteId());
		assertEquals(4004L, req.getOrganisedBy());
		assertEquals(10, req.getLocationId());
		assertEquals("FINAL", req.getResolutionType());
		assertEquals(5005L, req.getInitiatedBy());
		assertEquals("ACTIVE", req.getFormStatus());
		assertEquals(paymentDetailList, req.getPaymentDetailList());
	}

	@Test
	public void testParameterizedConstructor() {
		UpdatePaymentFormDetailsReq req = new UpdatePaymentFormDetailsReq("IND", 111L, 222L, "Form Title", "Rationale",
				"Recommendation", 333L, 444L, 5, "TEMP", 555L, "SUBMITTED", paymentDetailList);

		assertEquals("IND", req.getIndicator());
		assertEquals(111L, req.getFormNo());
		assertEquals(222L, req.getFormId());
		assertEquals("Form Title", req.getFormTitle());
		assertEquals("Rationale", req.getRationale());
		assertEquals("Recommendation", req.getRecommendation());
		assertEquals(333L, req.getRouteId());
		assertEquals(444L, req.getOrganisedBy());
		assertEquals(5, req.getLocationId());
		assertEquals("TEMP", req.getResolutionType());
		assertEquals(555L, req.getInitiatedBy());
		assertEquals("SUBMITTED", req.getFormStatus());
		assertEquals(paymentDetailList, req.getPaymentDetailList());
	}

	@Test
	void testToString() {
		UpdatePaymentFormDetailsReq req = new UpdatePaymentFormDetailsReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}
}
