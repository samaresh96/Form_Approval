package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ExtraCompInfoRespTest {

	@Test
	public void testNoArgsConstructor() {
		ExtraCompInfoResp resp = new ExtraCompInfoResp();
		assertNotNull(resp);
	}

	@Test
	public void testAllArgsConstructorAndGetters() {
		ExtraCompInfoResp resp = new ExtraCompInfoResp(1L, 2L, "Extra Comp Form", "Rationale", "Recommendation", 3L, 4L,
				100, "RESOLUTION", 5L, "Initiator Name", "2024-01-01", 6L, "APPROVED", "FUNDED", "NO", "2024-01-02");

		assertEquals(1L, resp.getFormNo());
		assertEquals(2L, resp.getFormId());
		assertEquals("Extra Comp Form", resp.getFormTitle());
		assertEquals("Rationale", resp.getRationale());
		assertEquals("Recommendation", resp.getRecommendation());
		assertEquals(3L, resp.getRouteId());
		assertEquals(4L, resp.getOrganisedBy());
		assertEquals(100, resp.getLocationId());
		assertEquals("RESOLUTION", resp.getResolutionType());
		assertEquals(5L, resp.getInitiatedBy());
		assertEquals("Initiator Name", resp.getInitiatedByName());
		assertEquals("2024-01-01", resp.getInitiatedOn());
		assertEquals(6L, resp.getCurrentHolder());
		assertEquals("APPROVED", resp.getFormStatus());
		assertEquals("FUNDED", resp.getFundStatus());
		assertEquals("NO", resp.getResubmittedStatus());
		assertEquals("2024-01-02", resp.getUpdatedOn());
	}

	@Test
	public void testSettersAndGetters() {
		ExtraCompInfoResp resp = new ExtraCompInfoResp();

		resp.setFormNo(10L);
		resp.setFormId(20L);
		resp.setFormTitle("Title");
		resp.setRationale("Reason");
		resp.setRecommendation("Recommend");
		resp.setRouteId(30L);
		resp.setOrganisedBy(40L);
		resp.setLocationId(200);
		resp.setResolutionType("TYPE");
		resp.setInitiatedBy(50L);
		resp.setInitiatedByName("User");
		resp.setInitiatedOn("2024-02-01");
		resp.setCurrentHolder(60L);
		resp.setFormStatus("PENDING");
		resp.setFundStatus("UNFUNDED");
		resp.setResubmittedStatus("YES");
		resp.setUpdatedOn("2024-02-02");

		assertEquals(10L, resp.getFormNo());
		assertEquals(20L, resp.getFormId());
		assertEquals("Title", resp.getFormTitle());
		assertEquals("Reason", resp.getRationale());
		assertEquals("Recommend", resp.getRecommendation());
		assertEquals(30L, resp.getRouteId());
		assertEquals(40L, resp.getOrganisedBy());
		assertEquals(200, resp.getLocationId());
		assertEquals("TYPE", resp.getResolutionType());
		assertEquals(50L, resp.getInitiatedBy());
		assertEquals("User", resp.getInitiatedByName());
		assertEquals("2024-02-01", resp.getInitiatedOn());
		assertEquals(60L, resp.getCurrentHolder());
		assertEquals("PENDING", resp.getFormStatus());
		assertEquals("UNFUNDED", resp.getFundStatus());
		assertEquals("YES", resp.getResubmittedStatus());
		assertEquals("2024-02-02", resp.getUpdatedOn());
	}

	@Test
	void testToString() {
		ExtraCompInfoResp resp = new ExtraCompInfoResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
