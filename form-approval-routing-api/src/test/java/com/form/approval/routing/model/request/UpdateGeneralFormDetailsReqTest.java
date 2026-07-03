package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateGeneralFormDetailsReqTest {

	private UpdateGeneralFormDetailsReq req;

	@Before
	public void setUp() {
		req = new UpdateGeneralFormDetailsReq();
	}

	@Test
	public void testSettersAndGetters() {
		UpdateGeneralFormDetailsReq req = new UpdateGeneralFormDetailsReq();
		req.setIndicator("TEST");
		req.setFormNo(1001L);
		req.setFormId(2002L);
		req.setFormTitle("General Form");
		req.setRationale("General request");
		req.setRecommendation("Approve");
		req.setRouteId(3003L);
		req.setOrganisedBy(4004L);
		req.setLocationId(10);
		req.setResolutionType("FINAL");
		req.setAccountNo("ACC123");
		req.setInitiatedBy(5005L);
		req.setFormStatus("ACTIVE");

		assertEquals("TEST", req.getIndicator());
		assertEquals(1001L, req.getFormNo());
		assertEquals(2002L, req.getFormId());
		assertEquals("General Form", req.getFormTitle());
		assertEquals("General request", req.getRationale());
		assertEquals("Approve", req.getRecommendation());
		assertEquals(3003L, req.getRouteId());
		assertEquals(4004L, req.getOrganisedBy());
		assertEquals(10, req.getLocationId());
		assertEquals("FINAL", req.getResolutionType());
		assertEquals("ACC123", req.getAccountNo());
		assertEquals(5005L, req.getInitiatedBy());
		assertEquals("ACTIVE", req.getFormStatus());
	}

	@Test
	public void testParameterizedConstructor() {
		UpdateGeneralFormDetailsReq req = new UpdateGeneralFormDetailsReq("IND", 111L, 222L, "Form Title", "Rationale",
				"Recommendation", 333L, 444L, 5, "TEMP", "ACC999", 555L, "SUBMITTED");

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
		assertEquals("ACC999", req.getAccountNo());
		assertEquals(555L, req.getInitiatedBy());
		assertEquals("SUBMITTED", req.getFormStatus());
	}

	@Test
	void testToString() {
		UpdateGeneralFormDetailsReq req = new UpdateGeneralFormDetailsReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
