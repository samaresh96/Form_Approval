package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.form.approval.routing.model.request.GrantDetailXmlString;

@SpringBootTest
class GetExtraCompFormDetailsRespTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		GetExtraCompFormDetailsResp resp = new GetExtraCompFormDetailsResp();

		resp.setId(101L);
		resp.setCompType("Overtime");
		resp.setEmpId("EMP001");
		resp.setLastName("Doe");
		resp.setFirstName("John");
		resp.setExtracompPosition("Manager");
		resp.setLocationId(10);
		resp.setEffStartDt("2024-01-01");
		resp.setEffEndDt("2024-01-31");
		resp.setExHour(new BigDecimal("20.5"));
		resp.setHourlyComp(new BigDecimal("50.00"));
		resp.setTotalComp(new BigDecimal("1025.00"));
		resp.setFundingSource("Grant");
		resp.setProgramName("Program A");

		assertEquals(101L, resp.getId());
		assertEquals("Overtime", resp.getCompType());
		assertEquals("EMP001", resp.getEmpId());
		assertEquals("Doe", resp.getLastName());
		assertEquals("John", resp.getFirstName());
		assertEquals("Manager", resp.getExtracompPosition());
		assertEquals(10, resp.getLocationId());
		assertEquals("2024-01-01", resp.getEffStartDt());
		assertEquals("2024-01-31", resp.getEffEndDt());
		assertEquals(new BigDecimal("20.5"), resp.getExHour());
		assertEquals(new BigDecimal("50.00"), resp.getHourlyComp());
		assertEquals(new BigDecimal("1025.00"), resp.getTotalComp());
		assertEquals("Grant", resp.getFundingSource());
		assertEquals("Program A", resp.getProgramName());
	}

	@Test
	public void testParameterizedConstructor() {
		GetExtraCompFormDetailsResp resp = new GetExtraCompFormDetailsResp(202L, "Bonus", "EMP002", "Smith", "Jane",
				"Assistant", 20, "2024-02-01", "2024-02-28", new BigDecimal("15.0"), new BigDecimal("60.00"),
				new BigDecimal("900.00"), "Department Fund", "Program B");

		assertEquals(202L, resp.getId());
		assertEquals("Bonus", resp.getCompType());
		assertEquals("EMP002", resp.getEmpId());
		assertEquals("Smith", resp.getLastName());
		assertEquals("Jane", resp.getFirstName());
		assertEquals("Assistant", resp.getExtracompPosition());
		assertEquals(20, resp.getLocationId());
		assertEquals("2024-02-01", resp.getEffStartDt());
		assertEquals("2024-02-28", resp.getEffEndDt());
		assertEquals(new BigDecimal("15.0"), resp.getExHour());
		assertEquals(new BigDecimal("60.00"), resp.getHourlyComp());
		assertEquals(new BigDecimal("900.00"), resp.getTotalComp());
		assertEquals("Department Fund", resp.getFundingSource());
		assertEquals("Program B", resp.getProgramName());
	}

	@Test
	void testToString() {
		GetExtraCompFormDetailsResp resp = new GetExtraCompFormDetailsResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
