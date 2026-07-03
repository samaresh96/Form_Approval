package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ExtracompDetailTest {

	@Test
	public void testNoArgsConstructor() {
		ExtracompDetail detail = new ExtracompDetail();
		assertNotNull(detail);
	}

	@Test
	public void testAllArgsConstructorAndGetters() {
		ExtracompDetail detail = new ExtracompDetail();

		assertEquals(1L, detail.getId());
		assertEquals(10L, detail.getFormNo());
		assertEquals("OVERTIME", detail.getCompType());
		assertEquals("E123", detail.getEmpId());
		assertEquals("Doe", detail.getLastName());
		assertEquals("John", detail.getFirstName());
		assertEquals("Engineer", detail.getPosition());
		assertEquals(100, detail.getLocationId());
		assertEquals("2024-01-01", detail.getEffStartDt());
		assertEquals("2024-01-31", detail.getEffEndDt());
		assertEquals(20.5, detail.getExHour(), 0.001);
		assertEquals(50.75, detail.getHourlyComp(), 0.001);
		assertEquals(1040.38, detail.getTotalComp(), 0.001);
		assertEquals("GENERAL FUND", detail.getFundingSource());
		assertEquals("IT PROGRAM", detail.getProgramName());
	}

	@Test
	public void testSettersAndGetters() {
		ExtracompDetail detail = new ExtracompDetail();

		detail.setId(2L);
		detail.setFormNo(20L);
		detail.setCompType("BONUS");
		detail.setEmpId("E456");
		detail.setLastName("Smith");
		detail.setFirstName("Jane");
		detail.setPosition("Manager");
		detail.setLocationId(200);
		detail.setEffStartDt("2024-02-01");
		detail.setEffEndDt("2024-02-28");
		detail.setExHour(15.0);
		detail.setHourlyComp(75.0);
		detail.setTotalComp(1125.0);
		detail.setFundingSource("PROJECT FUND");
		detail.setProgramName("HR PROGRAM");
		detail.setIndicator("Y");

		assertEquals(2L, detail.getId());
		assertEquals(20L, detail.getFormNo());
		assertEquals("BONUS", detail.getCompType());
		assertEquals("E456", detail.getEmpId());
		assertEquals("Smith", detail.getLastName());
		assertEquals("Jane", detail.getFirstName());
		assertEquals("Manager", detail.getPosition());
		assertEquals(200, detail.getLocationId());
		assertEquals("2024-02-01", detail.getEffStartDt());
		assertEquals("2024-02-28", detail.getEffEndDt());
		assertEquals(15.0, detail.getExHour(), 0.001);
		assertEquals(75.0, detail.getHourlyComp(), 0.001);
		assertEquals(1125.0, detail.getTotalComp(), 0.001);
		assertEquals("PROJECT FUND", detail.getFundingSource());
		assertEquals("HR PROGRAM", detail.getProgramName());
		assertEquals("Y", detail.getIndicator());
	}

	@Test
	void testToString() {
		ExtracompDetail detail = new ExtracompDetail();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, detail.toString());
	}

}
