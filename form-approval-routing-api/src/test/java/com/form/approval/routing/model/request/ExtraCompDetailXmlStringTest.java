package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ExtraCompDetailXmlStringTest {

	@Test
	public void testDefaultConstructor() {
		ExtraCompDetailXmlString obj = new ExtraCompDetailXmlString();
		assertNotNull(obj);
	}

	@Test
	public void testParameterizedConstructor() {
		ExtraCompDetailXmlString obj = new ExtraCompDetailXmlString(1001L, "TYPE1", "EMP123", "Doe", "John",
				"Instructor", 10, "01.01.2024", "31.12.2024", new BigDecimal("4.50"), new BigDecimal("25.75"),
				new BigDecimal("5000.00"), "GENERAL FUND", "Training Program", "I");

		assertEquals(1001L, obj.getExtracompDetailsId());
		assertEquals("TYPE1", obj.getCompType());
		assertEquals("EMP123", obj.getEmpId());
		assertEquals("Doe", obj.getLastName());
		assertEquals("John", obj.getFirstName());
		assertEquals("Instructor", obj.getExtracompPosition());
		assertEquals(Integer.valueOf(10), obj.getLocationId());
		assertEquals("01.01.2024", obj.getEffStartDt());
		assertEquals("31.12.2024", obj.getEffEndDt());
		assertEquals(new BigDecimal("4.50"), obj.getExFour());
		assertEquals(new BigDecimal("25.75"), obj.getHourlyComp());
		assertEquals(new BigDecimal("5000.00"), obj.getTotalComp());
		assertEquals("GENERAL FUND", obj.getFundingSource());
		assertEquals("Training Program", obj.getProgramName());
		assertEquals("I", obj.getIndicator());
	}

	@Test
	public void testGettersAndSetters() {
		ExtraCompDetailXmlString obj = new ExtraCompDetailXmlString();

		obj.setExtracompDetailsId(2002L);
		obj.setCompType("TYPE2");
		obj.setEmpId("EMP456");
		obj.setLastName("Smith");
		obj.setFirstName("Jane");
		obj.setExtracompPosition("Coordinator");
		obj.setLocationId(20);
		obj.setEffStartDt("01.02.2024");
		obj.setEffEndDt("30.06.2024");
		obj.setExFour(new BigDecimal("3.25"));
		obj.setHourlyComp(new BigDecimal("30.00"));
		obj.setTotalComp(new BigDecimal("6000.00"));
		obj.setFundingSource("SPECIAL FUND");
		obj.setProgramName("Outreach Program");
		obj.setIndicator("D");

		assertEquals(2002L, obj.getExtracompDetailsId());
		assertEquals("TYPE2", obj.getCompType());
		assertEquals("EMP456", obj.getEmpId());
		assertEquals("Smith", obj.getLastName());
		assertEquals("Jane", obj.getFirstName());
		assertEquals("Coordinator", obj.getExtracompPosition());
		assertEquals(Integer.valueOf(20), obj.getLocationId());
		assertEquals("01.02.2024", obj.getEffStartDt());
		assertEquals("30.06.2024", obj.getEffEndDt());
		assertEquals(new BigDecimal("3.25"), obj.getExFour());
		assertEquals(new BigDecimal("30.00"), obj.getHourlyComp());
		assertEquals(new BigDecimal("6000.00"), obj.getTotalComp());
		assertEquals("SPECIAL FUND", obj.getFundingSource());
		assertEquals("Outreach Program", obj.getProgramName());
		assertEquals("D", obj.getIndicator());
	}

	@Test
	void testToString() {
		ExtraCompDetailXmlString obj = new ExtraCompDetailXmlString();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, obj.toString());
	}

}
