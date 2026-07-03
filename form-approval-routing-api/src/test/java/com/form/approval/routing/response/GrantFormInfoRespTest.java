package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;

class GrantFormInfoRespTest {

	private GrantFormInfoResp resp;

	@Before
	public void setUp() {
		resp = new GrantFormInfoResp();
	}

	@Test
	public void testSettersAndGetters() {
		GrantFormInfoResp resp = new GrantFormInfoResp();
		resp.setFormNo(1001L);
		resp.setFormId(2001L);
		resp.setFormTitle("Grant Form");
		resp.setRationale("Rationale Text");
		resp.setRecommendation("Recommendation Text");
		resp.setRouteId(3001L);
		resp.setOrganisedBy(4001L);
		resp.setLocationId(10);
		resp.setResolutionType("Resolution");
		resp.setInitiatedBy(5001L);
		resp.setInitiatedByName("Initiator");
		resp.setInitiatedOn("2026-01-21");
		resp.setCurrentHolder(6001L);
		resp.setFormStatus("OPEN");
		resp.setFundStatus("APPROVED");
		resp.setResubmittedStatus("NO");
		resp.setUpdatedOn("2026-01-22");

		assertEquals(1001L, resp.getFormNo());
		assertEquals(2001L, resp.getFormId());
		assertEquals("Grant Form", resp.getFormTitle());
		assertEquals("Rationale Text", resp.getRationale());
		assertEquals("Recommendation Text", resp.getRecommendation());
		assertEquals(3001L, resp.getRouteId());
		assertEquals(4001L, resp.getOrganisedBy());
		assertEquals(10, resp.getLocationId());
		assertEquals("Resolution", resp.getResolutionType());
		assertEquals(5001L, resp.getInitiatedBy());
		assertEquals("Initiator", resp.getInitiatedByName());
		assertEquals("2026-01-21", resp.getInitiatedOn());
		assertEquals(6001L, resp.getCurrentHolder());
		assertEquals("OPEN", resp.getFormStatus());
		assertEquals("APPROVED", resp.getFundStatus());
		assertEquals("NO", resp.getResubmittedStatus());
		assertEquals("2026-01-22", resp.getUpdatedOn());
	}

	@Test
	public void testAllArgsConstructor() {

		GrantFormInfoResp resp = new GrantFormInfoResp(1001L, 2001L, "Grant Form", "Rationale Text",
				"Recommendation Text", 3001L, 4001L, 10, "Resolution", 5001L, "Initiator", "2026-01-21", 6001L, "OPEN",
				"APPROVED", "NO", "2026-01-22");

		assertEquals(1001L, resp.getFormNo());
		assertEquals("Grant Form", resp.getFormTitle());
		assertEquals("Initiator", resp.getInitiatedByName());
		assertEquals("OPEN", resp.getFormStatus());
	}

	@Test
	void testToString() {
		GrantFormInfoResp resp = new GrantFormInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
