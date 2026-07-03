package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LocationsTest {

	private Locations locations;

	@Before
	public void setUp() {
		locations = new Locations();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(locations);
	}

	@Test
	public void testParameterizedConstructor() {
		Locations loc = new Locations(101L, "LOC001", "Head Office");

		assertEquals(101L, loc.getLocationId());
		assertEquals("LOC001", loc.getLocationCode());
		assertEquals("Head Office", loc.getLocation());
	}

	@Test
	public void testGettersAndSetters() {
		Locations locations = new Locations(101L, "LOC001", "Head Office");
		locations.setLocationId(202L);
		locations.setLocationCode("LOC002");
		locations.setLocation("Branch Office");

		assertEquals(202L, locations.getLocationId());
		assertEquals("LOC002", locations.getLocationCode());
		assertEquals("Branch Office", locations.getLocation());
	}

	@Test
	void testToString() {
		Locations loc = new Locations(101L, "LOC001", "Head Office");
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, loc.toString());
	}

}
