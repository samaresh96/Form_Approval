package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GrantDetailXmlStringTest {

	@Test
	public void testNoArgsConstructor() {
		GrantDetailXmlString grant = new GrantDetailXmlString();
		assertNotNull(grant);
	}

	@Test
	public void testAllArgsConstructor() {
		BigDecimal amount = new BigDecimal("10000.50");

		GrantDetailXmlString grant = new GrantDetailXmlString(1L, 2024, "Research Grant", "2024-2025", amount,
				"Finance", "ACC123", "Y");

		assertEquals(1L, grant.getGrantDetailsId());
		assertEquals(2024, grant.getFiscalYear());
		assertEquals("Research Grant", grant.getGrantDescription());
		assertEquals("2024-2025", grant.getContactPeriod());
		assertEquals(amount, grant.getGrantAmount());
		assertEquals("Finance", grant.getReceivingDept());
		assertEquals("ACC123", grant.getAccountNo());
		assertEquals("Y", grant.getIndicator());
	}

	@Test
	public void testGettersAndSetters() {
		GrantDetailXmlString grant = new GrantDetailXmlString();
		BigDecimal amount = new BigDecimal("5000.00");

		grant.setGrantDetailsId(2L);
		grant.setFiscalYear(2023);
		grant.setGrantDescription("Education Grant");
		grant.setContactPeriod("2023-2024");
		grant.setGrantAmount(amount);
		grant.setReceivingDept("Education");
		grant.setAccountNo("ACC999");
		grant.setIndicator("N");

		assertEquals(2L, grant.getGrantDetailsId());
		assertEquals(2023, grant.getFiscalYear());
		assertEquals("Education Grant", grant.getGrantDescription());
		assertEquals("2023-2024", grant.getContactPeriod());
		assertEquals(amount, grant.getGrantAmount());
		assertEquals("Education", grant.getReceivingDept());
		assertEquals("ACC999", grant.getAccountNo());
		assertEquals("N", grant.getIndicator());
	}

	@Test
	void testToString() {
		GrantDetailXmlString req = new GrantDetailXmlString();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
