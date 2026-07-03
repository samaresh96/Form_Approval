package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GeneralInfoFormTest {

	private GeneralInfoForm generalForm;

	@Before
	public void setUp() {
		generalForm = new GeneralInfoForm();
	}

	@Test
	public void testSettersAndGetters() {
		GeneralInfoForm generalForm = new GeneralInfoForm();
		generalForm.setFormNo(1001L);
		generalForm.setFormId(2001L);
		generalForm.setFormTitle("General Form");
		generalForm.setRationale("Rationale Text");
		generalForm.setRecommendation("Recommendation Text");
		generalForm.setRouteId(3001L);
		generalForm.setOrganisedBy(4001L);
		generalForm.setLocationId(10);
		generalForm.setResolutionType("Type1");
		generalForm.setAccountNo("ACC123");
		generalForm.setInitiatedBy(5001L);
		generalForm.setInitiatedByName("Initiator Name");
		generalForm.setInitiatedOn("2026-01-21");
		generalForm.setCurrentHolder(6001L);
		generalForm.setFormStatus("OPEN");
		generalForm.setFundStatus("APPROVED");
		generalForm.setResubmittedStatus("NO");
		generalForm.setUpdatedOn("2026-01-22");

		assertEquals(1001L, generalForm.getFormNo());
		assertEquals(2001L, generalForm.getFormId());
		assertEquals("General Form", generalForm.getFormTitle());
		assertEquals("Rationale Text", generalForm.getRationale());
		assertEquals("Recommendation Text", generalForm.getRecommendation());
		assertEquals(3001L, generalForm.getRouteId());
		assertEquals(4001L, generalForm.getOrganisedBy());
		assertEquals(10, generalForm.getLocationId());
		assertEquals("Type1", generalForm.getResolutionType());
		assertEquals("ACC123", generalForm.getAccountNo());
		assertEquals(5001L, generalForm.getInitiatedBy());
		assertEquals("Initiator Name", generalForm.getInitiatedByName());
		assertEquals("2026-01-21", generalForm.getInitiatedOn());
		assertEquals(6001L, generalForm.getCurrentHolder());
		assertEquals("OPEN", generalForm.getFormStatus());
		assertEquals("APPROVED", generalForm.getFundStatus());
		assertEquals("NO", generalForm.getResubmittedStatus());
		assertEquals("2026-01-22", generalForm.getUpdatedOn());
	}

	@Test
	public void testAllArgsConstructor() {
		GeneralInfoForm generalForm = new GeneralInfoForm(1001L, 2001L, "General Form", "Rationale Text",
				"Recommendation Text", 3001L, 4001L, 10, "Type1", "ACC123", 5001L, "Initiator Name", "2026-01-21",
				6001L, "OPEN", "APPROVED", "NO", "2026-01-22");

		assertEquals(1001L, generalForm.getFormNo());
		assertEquals("General Form", generalForm.getFormTitle());
		assertEquals("ACC123", generalForm.getAccountNo());
		assertEquals("OPEN", generalForm.getFormStatus());
	}

	@Test
	void testToString() {
		GeneralInfoForm req = new GeneralInfoForm();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
