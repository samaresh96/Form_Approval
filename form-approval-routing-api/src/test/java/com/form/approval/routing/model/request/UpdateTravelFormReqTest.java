package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateTravelFormReqTest {

	private UpdateTravelFormReq req;
	private List<UpdateTravelDetailsReq> travelDetails;

	@Before
	public void setUp() {
		travelDetails = new ArrayList<>();
		travelDetails.add(new UpdateTravelDetailsReq());

		req = new UpdateTravelFormReq();
	}

	@Test
	public void testSettersAndGetters() {
		UpdateTravelFormReq req = new UpdateTravelFormReq();
		req.setIndicator("TEST");
		req.setFormNo(1001L);
		req.setFormId(2002L);
		req.setFormTitle("Travel Form");
		req.setRationale("Business travel");
		req.setRecommendation("Approve");
		req.setRouteId(3003L);
		req.setOrganisedBy("HR");
		req.setLocationId(10);
		req.setResolutionType("FINAL");
		req.setInitiatedBy("Admin");
		req.setFormStatus("ACTIVE");
		req.setTravelFormDetails(travelDetails);

		assertEquals("TEST", req.getIndicator());
		assertEquals(1001L, req.getFormNo());
		assertEquals(2002L, req.getFormId());
		assertEquals("Travel Form", req.getFormTitle());
		assertEquals("Business travel", req.getRationale());
		assertEquals("Approve", req.getRecommendation());
		assertEquals(3003L, req.getRouteId());
		assertEquals("HR", req.getOrganisedBy());
		assertEquals(10, req.getLocationId());
		assertEquals("FINAL", req.getResolutionType());
		assertEquals("Admin", req.getInitiatedBy());
		assertEquals("ACTIVE", req.getFormStatus());
		assertEquals(travelDetails, req.getTravelFormDetails());
	}

	@Test
	public void testParameterizedConstructor() {
		UpdateTravelFormReq req = new UpdateTravelFormReq("IND", 111L, 222L, "Form Title", "Rationale",
				"Recommendation", 333L, "Finance", 5, "TEMP", "User1", "SUBMITTED", travelDetails);

		assertEquals("IND", req.getIndicator());
		assertEquals(111L, req.getFormNo());
		assertEquals(222L, req.getFormId());
		assertEquals("Form Title", req.getFormTitle());
		assertEquals("Rationale", req.getRationale());
		assertEquals("Recommendation", req.getRecommendation());
		assertEquals(333L, req.getRouteId());
		assertEquals("Finance", req.getOrganisedBy());
		assertEquals(5, req.getLocationId());
		assertEquals("TEMP", req.getResolutionType());
		assertEquals("User1", req.getInitiatedBy());
		assertEquals("SUBMITTED", req.getFormStatus());
		assertEquals(travelDetails, req.getTravelFormDetails());
	}

	@Test
	void testToString() {
		UpdateTravelFormReq req = new UpdateTravelFormReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
