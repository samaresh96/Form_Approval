package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.model.request.BudgetTransferReportReq;

@SpringBootTest
class ExtracompSummaryReportTest {

	@Test
	public void testDefaultConstructor() {
		ExtracompSummaryReport report = new ExtracompSummaryReport();

		assertNull(report.getName());
		assertNull(report.getEmployeeId());
		assertNull(report.getPosition());
		assertNull(report.getLocation());
		assertNull(report.getEffectiveDate());
		assertNull(report.getSalary());
		assertNull(report.getFundingSource());
		assertNull(report.getSubmittedBy());
	}

	@Test
	public void testAllArgsConstructor() {
		ExtracompSummaryReport report = new ExtracompSummaryReport("John Doe", "E123", "Manager", "LOC01", "2025-01-01",
				"80000", "General Fund", "AdminUser", null);

		assertEquals("John Doe", report.getName());
		assertEquals("E123", report.getEmployeeId());
		assertEquals("Manager", report.getPosition());
		assertEquals("LOC01", report.getLocation());
		assertEquals("2025-01-01", report.getEffectiveDate());
		assertEquals("80000", report.getSalary());
		assertEquals("General Fund", report.getFundingSource());
		assertEquals("AdminUser", report.getSubmittedBy());
	}

	@Test
	public void testSettersAndGetters() {
		ExtracompSummaryReport report = new ExtracompSummaryReport();

		report.setName("Jane Smith");
		report.setEmployeeId("E456");
		report.setPosition("Analyst");
		report.setLocation("LOC02");
		report.setEffectiveDate("2026-02-01");
		report.setSalary("65000");
		report.setFundingSource("Grant");
		report.setSubmittedBy("HRUser");

		assertEquals("Jane Smith", report.getName());
		assertEquals("E456", report.getEmployeeId());
		assertEquals("Analyst", report.getPosition());
		assertEquals("LOC02", report.getLocation());
		assertEquals("2026-02-01", report.getEffectiveDate());
		assertEquals("65000", report.getSalary());
		assertEquals("Grant", report.getFundingSource());
		assertEquals("HRUser", report.getSubmittedBy());
	}

	@Test
	void testToString() {
		ExtracompSummaryReport report = new ExtracompSummaryReport();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, report.toString());
	}

}
