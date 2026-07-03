package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ExtracompReportFormNoTest {

	@Test
	public void testDefaultConstructor() {
		ExtracompReportFormNo obj = new ExtracompReportFormNo();

		assertEquals(0L, obj.getFormNo());
		assertNull(obj.getLocationId());
	}

	@Test
	public void testParameterizedConstructor() {
		long formNo = 5001L;
		String locationId = "LOC100";

		ExtracompReportFormNo obj = new ExtracompReportFormNo(formNo, locationId);

		assertEquals(formNo, obj.getFormNo());
		assertEquals(locationId, obj.getLocationId());
	}

	@Test
	public void testSettersAndGetters() {
		ExtracompReportFormNo obj = new ExtracompReportFormNo();

		obj.setFormNo(7001L);
		obj.setLocationId("LOC200");

		assertEquals(7001L, obj.getFormNo());
		assertEquals("LOC200", obj.getLocationId());
	}

	@Test
	void testToString() {
		ExtracompReportFormNo req = new ExtracompReportFormNo();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
