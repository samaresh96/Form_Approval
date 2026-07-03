package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GrantDetailTest {

	@Test
	public void testNoArgsConstructor() {
		GrantDetail detail = new GrantDetail();
		assertNotNull(detail);
	}

	@Test
	public void testAllArgsConstructorAndGetters() {

		GrantDetail detail = new GrantDetail(1L, 10L, "2024", "Research Grant", "2024-2025", "25000.75",
				"Science Department", "ACC123");

		assertEquals(1L, detail.getId());
		assertEquals(10L, detail.getFormNo());
		assertEquals("2024", detail.getFiscalYear());
		assertEquals("Research Grant", detail.getGrantDescription());
		assertEquals("2024-2025", detail.getContactPeriod());
		assertEquals("25000.75", detail.getGrantAmount());
		assertEquals("Science Department", detail.getReceivingDept());
		assertEquals("ACC123", detail.getAccountNo());
	}

	@Test
	public void testSettersAndGetters() {

		GrantDetail detail = new GrantDetail();

		detail.setId(2L);
		detail.setFormNo(20L);
		detail.setFiscalYear("2025");
		detail.setGrantDescription("Education Grant");
		detail.setContactPeriod("2025-2026");
		detail.setGrantAmount("50000.50");
		detail.setReceivingDept("Education Department");
		detail.setAccountNo("ACC456");
		detail.setIndicator("Y");

		assertEquals(2L, detail.getId());
		assertEquals(20L, detail.getFormNo());
		assertEquals("2025", detail.getFiscalYear());
		assertEquals("Education Grant", detail.getGrantDescription());
		assertEquals("2025-2026", detail.getContactPeriod());
		assertEquals("50000.50", detail.getGrantAmount());
		assertEquals("Education Department", detail.getReceivingDept());
		assertEquals("ACC456", detail.getAccountNo());
		assertEquals("Y", detail.getIndicator());
	}

	@Test
	void testToString() {

		GrantDetail detail = new GrantDetail(1L, 10L, "2024", "Research Grant", "2024-2025", "25000.75",
				"Science Department", "ACC123");

		String expected = "GrantDetail [id=1, formNo=10, fiscalYear=2024, grantDescription=Research Grant, contactPeriod=2024-2025, grantAmount=25000.75, receivingDept=Science Department, accountNo=ACC123, indicator=null]";

		assertEquals(expected, detail.toString());
	}
}