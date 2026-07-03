package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ExtraCompReportRespTest {

	@Test
	public void testConstructorAndGetters() {
		ExtraCompReportResp resp = new ExtraCompReportResp("F001", "Overtime", "Doe", "John", "E123", "Developer",
				"New York", "2024-01-01", "2024-01-31", "40", "50", "2000", "Grant", "IT Program", "APPROVED",
				"2024-02-01T10:00", "admin");

		assertEquals("F001", resp.getFormNo());
		assertEquals("Overtime", resp.getTypeOfCompensation());
		assertEquals("Doe", resp.getLastName());
		assertEquals("John", resp.getFirstName());
		assertEquals("E123", resp.getEmployeeId());
		assertEquals("Developer", resp.getPosition());
		assertEquals("New York", resp.getLocation());
		assertEquals("2024-01-01", resp.getEffectiveDateStart());
		assertEquals("2024-01-31", resp.getEffectiveDateEnd());
		assertEquals("40", resp.getHours());
		assertEquals("50", resp.getHourlyCompensation());
		assertEquals("2000", resp.getTotalCompensation());
		assertEquals("Grant", resp.getFundingsource());
		assertEquals("IT Program", resp.getProgramName());
		assertEquals("APPROVED", resp.getStatus());
		assertEquals("2024-02-01T10:00", resp.getFinalizedDatetime());
		assertEquals("admin", resp.getSubmittedby());
	}

	@Test
	public void testSettersAndGetters() {
		ExtraCompReportResp resp = new ExtraCompReportResp();

		resp.setFormNo("F002");
		resp.setTypeOfCompensation("Bonus");
		resp.setLastName("Smith");
		resp.setFirstName("Jane");
		resp.setEmployeeId("E456");
		resp.setPosition("Manager");
		resp.setLocation("Chicago");
		resp.setEffectiveDateStart("2024-03-01");
		resp.setEffectiveDateEnd("2024-03-31");
		resp.setHours("20");
		resp.setHourlyCompensation("75");
		resp.setTotalCompensation("1500");
		resp.setFundingsource("Internal");
		resp.setProgramName("HR Program");
		resp.setStatus("PENDING");
		resp.setFinalizedDatetime("2024-04-01T09:30");
		resp.setSubmittedby("user1");

		assertEquals("F002", resp.getFormNo());
		assertEquals("Bonus", resp.getTypeOfCompensation());
		assertEquals("Smith", resp.getLastName());
		assertEquals("Jane", resp.getFirstName());
		assertEquals("E456", resp.getEmployeeId());
		assertEquals("Manager", resp.getPosition());
		assertEquals("Chicago", resp.getLocation());
		assertEquals("2024-03-01", resp.getEffectiveDateStart());
		assertEquals("2024-03-31", resp.getEffectiveDateEnd());
		assertEquals("20", resp.getHours());
		assertEquals("75", resp.getHourlyCompensation());
		assertEquals("1500", resp.getTotalCompensation());
		assertEquals("Internal", resp.getFundingsource());
		assertEquals("HR Program", resp.getProgramName());
		assertEquals("PENDING", resp.getStatus());
		assertEquals("2024-04-01T09:30", resp.getFinalizedDatetime());
		assertEquals("user1", resp.getSubmittedby());
	}

	@Test
	void testToString() {
		ExtraCompReportResp resp = new ExtraCompReportResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
