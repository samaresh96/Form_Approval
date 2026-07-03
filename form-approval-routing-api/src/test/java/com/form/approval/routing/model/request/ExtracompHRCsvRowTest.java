package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ExtracompHRCsvRowTest {

	@Test
	public void testDefaultConstructor() {
		ExtracompHRCsvRow row = new ExtracompHRCsvRow();

		assertNull(row.getName());
		assertNull(row.getPosition());
		assertNull(row.getLocation());
		assertNull(row.getEffDate());
		assertNull(row.getSalary());
		assertNull(row.getFundingSource());
	}

	@Test
	public void testAllArgsConstructor() {
		ExtracompHRCsvRow row = new ExtracompHRCsvRow("John Doe", "Manager", "LOC01", "2025-01-01", "75000",
				"General Fund");

		assertEquals("John Doe", row.getName());
		assertEquals("Manager", row.getPosition());
		assertEquals("LOC01", row.getLocation());
		assertEquals("2025-01-01", row.getEffDate());
		assertEquals("75000", row.getSalary());
		assertEquals("General Fund", row.getFundingSource());
	}

	@Test
	public void testSettersAndGetters() {
		ExtracompHRCsvRow row = new ExtracompHRCsvRow();

		row.setName("Jane Smith");
		row.setPosition("Analyst");
		row.setLocation("LOC02");
		row.setEffDate("2026-02-01");
		row.setSalary("65000");
		row.setFundingSource("Grant");

		assertEquals("Jane Smith", row.getName());
		assertEquals("Analyst", row.getPosition());
		assertEquals("LOC02", row.getLocation());
		assertEquals("2026-02-01", row.getEffDate());
		assertEquals("65000", row.getSalary());
		assertEquals("Grant", row.getFundingSource());
	}

	@Test
	void testToString() {
		ExtracompHRCsvRow req = new ExtracompHRCsvRow();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
