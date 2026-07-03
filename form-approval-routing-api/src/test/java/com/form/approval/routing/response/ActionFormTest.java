package com.form.approval.routing.response;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ActionFormTest {

	@Test
	public void testNoArgsConstructor() {
		ActionForm actionForm = new ActionForm();
		assertNotNull(actionForm);
	}

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		ActionForm form = new ActionForm();

		form.setFormNo(1001L);
		form.setFormId(2001L);
		form.setRouteNo(3001L);
		form.setFormTitle("Form Title");
		form.setPdfHeader("Header");
		form.setFormAbbrev("FT");
		form.setFormType("TYPE1");
		form.setRationale("Rationale");
		form.setRecommendation("Recommendation");
		form.setRouteId(4001L);
		form.setRouteName("Route A");
		form.setOrganisedBy(5001L);
		form.setOrganisedByName("Organizer Name");
		form.setLocationId(10);
		form.setLocationName("Location Name");
		form.setResolutionType("RES");
		form.setResolutionTypeName("Resolution Name");
		form.setAccountNo("ACC123");
		form.setInitiatedBy(6001L);
		form.setInitiatedByName("Initiator");
		form.setInitiatedOn("2026-02-19");
		form.setCurrentHolder(7001L);
		form.setFormStatus("APP");
		form.setFormStatusName("Approved");
		form.setFundStatus("FS");
		form.setFundStatusName("Funded");
		form.setResubmittedStatus("No");
		form.setUpdatedOn("2026-02-19");
		form.setIndicator("ACTIVE");
		form.setSuccess(true);
		form.setMessage("Success");
		form.setAccessedOn("2026-02-19");
		form.setLoggedInUserId("user123");
		form.setRouteNo(1L);
		form.setFormAbbrev("test");
		form.setRouteName("Test");
		form.setLocationName("Loc1");
		form.setCurrentHolder(1L);
		form.setFundStatusName("Status");
		form.setFormStatus("sts");
		form.setResubmittedStatus("re");
		form.setApprovedComment("test");

		form.setContarctDetailList(new ArrayList<>());
		form.setExtraCompDetailList(new ArrayList<>());
		form.setGrantDetailList(new ArrayList<>());
		form.setPaymentDetailList(new ArrayList<>());
		form.setPurchasingDetailList(new ArrayList<>());
		form.setTravelDetailList(new ArrayList<>());
		form.setDocumentList(new ArrayList<>());
		form.setApprovalStatusList(new ArrayList<>());
		form.setLookupList(new ArrayList<>());
		form.setUserList(new ArrayList<>());
		form.setRouteList(new ArrayList<>());
		form.setFormList(new ArrayList<>());
		form.setLocationList(new ArrayList<>());

		form.setUpdateFormInfo(true);
		form.setGetFormInfoAfterUpdate(false);
		form.setGetDetailAfterUpdate(true);

		assertEquals(1001L, form.getFormNo());
		assertEquals("Form Title", form.getFormTitle());
		assertEquals(true, form.isSuccess());
		assertEquals("user123", form.getLoggedInUserId());
		assertNotNull(form.getContarctDetailList());
		assertTrue(form.isUpdateFormInfo());
		assertFalse(form.isGetFormInfoAfterUpdate());
		assertTrue(form.isGetDetailAfterUpdate());
		assertEquals("test", form.getFormAbbrev());
		assertEquals("Test", form.getRouteName());
		assertEquals("Loc1", form.getLocationName());
		assertEquals("Status", form.getFundStatusName());
		assertEquals("sts", form.getFormStatus());
		assertEquals("2026-02-19", form.getUpdatedOn());
		assertEquals("test", form.getApprovedComment());
		assertNotNull(form.getLookupList());
		assertNotNull(form.getUserList());
		assertNotNull(form.getRouteList());
		assertNotNull(form.getFormList());
		assertNotNull(form.getLocationList());
	}

	@Test
	public void testParameterizedConstructorBasicFields() {
		List<FileDetails> documents = new ArrayList<>();
		List<GetActionFormApprovalStatusResp> approvals = new ArrayList<>();

		ActionForm form = new ActionForm(1002L, 2002L, 3002L, "Form Title 2", "Header 2", "FT2", "TYPE2", "Rationale 2",
				"Recommendation 2", 4002L, "Route B", 5002L, "Org Name", 20, "Loc Name", "RES2", "Resolution 2",
				"ACC456", 6002L, "Initiator 2", "2026-02-20", 7002L, "PENDING", "Pending", "FS2", "Funded 2", "Yes",
				"2026-02-20", documents, approvals, null);

		assertEquals(1002L, form.getFormNo());
		assertEquals("Form Title 2", form.getFormTitle());
		assertEquals(documents, form.getDocumentList());
		assertEquals(approvals, form.getApprovalStatusList());
	}

	@Test
	public void testParameterizedConstructorFullFields() {
		ActionForm form = new ActionForm(1003L, 2003L, 3003L, "Form Title 3", "Header 3", "Rationale 3",
				"Recommendation 3", 4003L, 5003L, "Org Name 3", 30, "RES3", "ACC789", 6003L, "Initiator 3",
				"2026-02-21", 7003L, "APPROVED", "FS3", "Funded 3", "No", "2026-02-21", new ArrayList<>(),
				new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(), true,
				"Message", "2026-02-21", new HashMap<>(), new ArrayList<>(), new ArrayList<>(), new ArrayList<>(),
				new ArrayList<>(), new ArrayList<>());

		assertEquals(1003L, form.getFormNo());
		assertEquals("Form Title 3", form.getFormTitle());
		assertTrue(form.isSuccess());
		assertEquals("Message", form.getMessage());
		assertNotNull(form.getConfigList());
	}

	@Test
	void testToString() {
		ActionForm actionForm = new ActionForm();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, actionForm.toString());
	}

	@Test
	public void testMissingListFieldsCoverage() {

		ActionForm form = new ActionForm();

		List<LookupDetails> lookupList = new ArrayList<>();
		List<UserResponse> userList = new ArrayList<>();
		List<UserRouteResponse> routeList = new ArrayList<>();
		List<UserFormInfoResp> formList = new ArrayList<>();
		List<Locations> locationList = new ArrayList<>();
		List<FileDetails> documentList = new ArrayList<>();
		List<GetActionFormApprovalStatusResp> approvalList = new ArrayList<>();

		form.setLookupList(lookupList);
		form.setUserList(userList);
		form.setRouteList(routeList);
		form.setFormList(formList);
		form.setLocationList(locationList);
		form.setDocumentList(documentList);
		form.setApprovalStatusList(approvalList);

		assertEquals(lookupList, form.getLookupList());
		assertEquals(userList, form.getUserList());
		assertEquals(routeList, form.getRouteList());
		assertEquals(formList, form.getFormList());
		assertEquals(locationList, form.getLocationList());
		assertEquals(documentList, form.getDocumentList());
		assertEquals(approvalList, form.getApprovalStatusList());
	}

}
