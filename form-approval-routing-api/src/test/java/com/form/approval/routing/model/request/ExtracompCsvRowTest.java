package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ExtracompCsvRowTest {

	@Test
	public void testDefaultConstructor() {
		ExtracompCsvRow row = new ExtracompCsvRow();

		assertNull(row.getCompType());
		assertNull(row.getLastName());
		assertNull(row.getFirstName());
		assertNull(row.getEmpId());
		assertNull(row.getPosition());
		assertNull(row.getLocationId());
		assertNull(row.getEffStartDt());
		assertNull(row.getEffEndDt());
		assertNull(row.getHour());
		assertNull(row.getHourlyComp());
		assertNull(row.getTotalComp());
		assertNull(row.getFundingSource());
		assertNull(row.getProgramName());
	}

	@Test
	public void testAllArgsConstructor() {
		ExtracompCsvRow row = new ExtracompCsvRow("BONUS", "Doe", "John", "E123", "Manager", "LOC01", "2024-01-01",
				"2024-12-31", "40", "50", "2000", "General Fund", "Program A");

		assertEquals("BONUS", row.getCompType());
		assertEquals("Doe", row.getLastName());
		assertEquals("John", row.getFirstName());
		assertEquals("E123", row.getEmpId());
		assertEquals("Manager", row.getPosition());
		assertEquals("LOC01", row.getLocationId());
		assertEquals("2024-01-01", row.getEffStartDt());
		assertEquals("2024-12-31", row.getEffEndDt());
		assertEquals("40", row.getHour());
		assertEquals("50", row.getHourlyComp());
		assertEquals("2000", row.getTotalComp());
		assertEquals("General Fund", row.getFundingSource());
		assertEquals("Program A", row.getProgramName());
	}

	@Test
	public void testSettersAndGetters() {
		ExtracompCsvRow row = new ExtracompCsvRow();

		row.setCompType("OVERTIME");
		row.setLastName("Smith");
		row.setFirstName("Jane");
		row.setEmpId("E456");
		row.setPosition("Analyst");
		row.setLocationId("LOC02");
		row.setEffStartDt("2025-01-01");
		row.setEffEndDt("2025-06-30");
		row.setHour("20");
		row.setHourlyComp("60");
		row.setTotalComp("1200");
		row.setFundingSource("Grant");
		row.setProgramName("Program B");

		assertEquals("OVERTIME", row.getCompType());
		assertEquals("Smith", row.getLastName());
		assertEquals("Jane", row.getFirstName());
		assertEquals("E456", row.getEmpId());
		assertEquals("Analyst", row.getPosition());
		assertEquals("LOC02", row.getLocationId());
		assertEquals("2025-01-01", row.getEffStartDt());
		assertEquals("2025-06-30", row.getEffEndDt());
		assertEquals("20", row.getHour());
		assertEquals("60", row.getHourlyComp());
		assertEquals("1200", row.getTotalComp());
		assertEquals("Grant", row.getFundingSource());
		assertEquals("Program B", row.getProgramName());
	}

	@Test
	void testToString() {
		ExtracompCsvRow req = new ExtracompCsvRow();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
