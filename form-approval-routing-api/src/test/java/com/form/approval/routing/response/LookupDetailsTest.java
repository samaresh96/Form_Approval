package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LookupDetailsTest {

	private LookupDetails lookupDetails;

	@Before
	public void setUp() {
		lookupDetails = new LookupDetails();
	}

	@Test
	public void testDefaultConstructor() {
		assertNotNull(lookupDetails);
	}

	@Test
	public void testParameterizedConstructor() {
		LookupDetails details = new LookupDetails("TYPE1", 101, "Value1", "VAL1", true);

		assertEquals("TYPE1", details.getLookuptype());
		assertEquals(101, details.getLookupvalueid());
		assertEquals("Value1", details.getLookupvalue());
		assertEquals("VAL1", details.getLookupabbreviation());
		assertTrue(details.isActive());
	}

	@Test
	public void testGettersAndSetters() {
		LookupDetails lookupDetails = new LookupDetails("TYPE1", 101, "Value1", "VAL1", true);
		lookupDetails.setLookuptype("TYPE2");
		lookupDetails.setLookupvalueid(202);
		lookupDetails.setLookupvalue("Value2");
		lookupDetails.setLookupabbreviation("VAL2");
		lookupDetails.setActive(false);

		assertEquals("TYPE2", lookupDetails.getLookuptype());
		assertEquals(202, lookupDetails.getLookupvalueid());
		assertEquals("Value2", lookupDetails.getLookupvalue());
		assertEquals("VAL2", lookupDetails.getLookupabbreviation());
		assertFalse(lookupDetails.isActive());
	}

	@Test
	void testToString() {
		LookupDetails lookupDetails = new LookupDetails("TYPE1", 101, "Value1", "VAL1", true);
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, lookupDetails.toString());
	}

}
