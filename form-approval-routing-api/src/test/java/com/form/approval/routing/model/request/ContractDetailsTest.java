package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ContractDetailsTest {

	@Test
	public void testDefaultConstructor() {
		ContractDetails details = new ContractDetails();
		assertNotNull(details);
	}

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		ContractDetails details = new ContractDetails();

		details.setContractDetailsID(1L);
		details.setCompanyName("ABC Corp");
		details.setIndividual("John Doe");
		details.setContractPeriod(12);
		details.setBidNo(101);
		details.setAccountNo("ACC123");
		details.setRate(5.5);
		details.setAmount(1000.0);
		details.setIndicator("ACTIVE");

		assertEquals(1L, details.getContractDetailsID());
		assertEquals("ABC Corp", details.getCompanyName());
		assertEquals("John Doe", details.getIndividual());
		assertEquals(12, details.getContractPeriod());
		assertEquals(101, details.getBidNo());
		assertEquals("ACC123", details.getAccountNo());
		assertEquals(5.5, details.getRate(), 0.001);
		assertEquals(1000.0, details.getAmount(), 0.001);
		assertEquals("ACTIVE", details.getIndicator());
	}

	@Test
	public void testParameterizedConstructor() {
		ContractDetails details = new ContractDetails(2L, "XYZ Ltd", "Jane Smith", 24, 202, "ACC456", 7.25, 2000.0,
				"INACTIVE");

		assertEquals(2L, details.getContractDetailsID());
		assertEquals("XYZ Ltd", details.getCompanyName());
		assertEquals("Jane Smith", details.getIndividual());
		assertEquals(24, details.getContractPeriod());
		assertEquals(202, details.getBidNo());
		assertEquals("ACC456", details.getAccountNo());
		assertEquals(7.25, details.getRate(), 0.001);
		assertEquals(2000.0, details.getAmount(), 0.001);
		assertEquals("INACTIVE", details.getIndicator());
	}

	@Test
	void testToString() {
		ContractDetails details = new ContractDetails();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, details.toString());
	}

}
