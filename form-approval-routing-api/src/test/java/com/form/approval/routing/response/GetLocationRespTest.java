package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetLocationRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		GetLocationResp location = new GetLocationResp();

		location.setLocationId(1);
		location.setLocationCode("LOC001");
		location.setDisplayValue("Head Office");
		location.setShortName("HO");

		assertEquals(1, location.getLocationId());
		assertEquals("LOC001", location.getLocationCode());
		assertEquals("Head Office", location.getDisplayValue());
		assertEquals("HO", location.getShortName());
	}

	@Test
	public void testAllArgsConstructor() {
		GetLocationResp location = new GetLocationResp(2, "LOC002", "Branch Office", "BO");

		assertEquals(2, location.getLocationId());
		assertEquals("LOC002", location.getLocationCode());
		assertEquals("Branch Office", location.getDisplayValue());
		assertEquals("BO", location.getShortName());
	}

	@Test
	void testToString() {
		GetLocationResp location = new GetLocationResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, location.toString());
	}

}
