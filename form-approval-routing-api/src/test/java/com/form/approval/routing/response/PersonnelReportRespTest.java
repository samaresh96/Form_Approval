package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PersonnelReportRespTest {

	@Test
	public void testNoArgsConstructor() {
		PersonnelReportResp resp = new PersonnelReportResp();
		assertNotNull(resp);
	}

	@Test
	public void testAllArgsConstructor() {
		PersonnelReportResp resp = new PersonnelReportResp("John Doe", "Manager", "New York", "2025-01-01", "75000.50",
				"Internal Budget", "Promotion");

		assertEquals("John Doe", resp.getName());
		assertEquals("Manager", resp.getEmpPosition());
		assertEquals("New York", resp.getLocation());
		assertEquals("2025-01-01", resp.getEffectiveDate());
		assertEquals("75000.50", resp.getSalary(), "0.001");
		assertEquals("Internal Budget", resp.getFundingSource());
		assertEquals("Promotion", resp.getActionItem());
	}

	@Test
	public void testGettersAndSetters() {
		PersonnelReportResp resp = new PersonnelReportResp();

		resp.setName("Jane Smith");
		resp.setEmpPosition("Developer");
		resp.setLocation("California");
		resp.setEffectiveDate("2026-02-01");
		resp.setSalary("85000.75");
		resp.setFundingSource("External Grant");
		resp.setActionItem("New Hire");

		assertEquals("Jane Smith", resp.getName());
		assertEquals("Developer", resp.getEmpPosition());
		assertEquals("California", resp.getLocation());
		assertEquals("2026-02-01", resp.getEffectiveDate());
		assertEquals("85000.75", resp.getSalary(), "0.001");
		assertEquals("External Grant", resp.getFundingSource());
		assertEquals("New Hire", resp.getActionItem());
	}

	@Test
	void testToString() {
		PersonnelReportResp resp = new PersonnelReportResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
