package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class UpdateExtraCompFormDetailsReqTest {

	@Test
	void testNoArgsConstructorAndSettersGetters() {
		UpdateExtraCompFormDetailsReq obj = new UpdateExtraCompFormDetailsReq();

		List<ExtraCompDetailXmlString> list = new ArrayList<>();
		list.add(new ExtraCompDetailXmlString());

		obj.setIndicator("IND");
		obj.setFormNo(1L);
		obj.setFormId(2L);
		obj.setFormTitle("Title");
		obj.setRationale("Rationale");
		obj.setRecommendation("Recommendation");
		obj.setRouteId(10L);
		obj.setOrganisedBy(20L);
		obj.setLocationId(5);
		obj.setResolutionType("TYPE");
		obj.setInitiatedBy(100L);
		obj.setFormStatus("ACTIVE");
		obj.setExtracompDetailList(list);

		assertEquals("IND", obj.getIndicator());
		assertEquals(1L, obj.getFormNo());
		assertEquals(2L, obj.getFormId());
		assertEquals("Title", obj.getFormTitle());
		assertEquals("Rationale", obj.getRationale());
		assertEquals("Recommendation", obj.getRecommendation());
		assertEquals(10L, obj.getRouteId());
		assertEquals(20L, obj.getOrganisedBy());
		assertEquals(5, obj.getLocationId());
		assertEquals("TYPE", obj.getResolutionType());
		assertEquals(100L, obj.getInitiatedBy());
		assertEquals("ACTIVE", obj.getFormStatus());
		assertEquals(list, obj.getExtracompDetailList());
	}

	@Test
	void testAllArgsConstructor() {
		List<ExtraCompDetailXmlString> list = new ArrayList<>();
		list.add(new ExtraCompDetailXmlString());

		UpdateExtraCompFormDetailsReq obj = new UpdateExtraCompFormDetailsReq("IND", 1L, 2L, "Title", "Rationale",
				"Recommendation", 10L, 20L, 5, "TYPE", 100L, "ACTIVE", list);

		assertEquals("IND", obj.getIndicator());
		assertEquals(1L, obj.getFormNo());
		assertEquals(2L, obj.getFormId());
		assertEquals("Title", obj.getFormTitle());
		assertEquals("Rationale", obj.getRationale());
		assertEquals("Recommendation", obj.getRecommendation());
		assertEquals(10L, obj.getRouteId());
		assertEquals(20L, obj.getOrganisedBy());
		assertEquals(5, obj.getLocationId());
		assertEquals("TYPE", obj.getResolutionType());
		assertEquals(100L, obj.getInitiatedBy());
		assertEquals("ACTIVE", obj.getFormStatus());
		assertEquals(list, obj.getExtracompDetailList());
	}

	@Test
	void testToString() {
		UpdateExtraCompFormDetailsReq obj = new UpdateExtraCompFormDetailsReq("IND", 1L, 2L, "Title", "Rationale",
				"Recommendation", 10L, 20L, 5, "TYPE", 100L, "ACTIVE", new ArrayList<>());

		String result = obj.toString();

		assertTrue(result.contains("UpdateExtraCompFormDetailsReq"));
		assertTrue(result.contains("IND"));
		assertTrue(result.contains("Title"));
	}
}