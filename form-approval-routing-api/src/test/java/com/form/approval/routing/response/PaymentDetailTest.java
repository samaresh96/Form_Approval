package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PaymentDetailTest {

	@Test
	public void testNoArgsConstructor() {
		PaymentDetail payment = new PaymentDetail();
		assertNotNull(payment);
	}

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		PaymentDetail detail = new PaymentDetail();

		detail.setId(1L);
		detail.setFormNo(1001L);
		detail.setFiscalYear("2025-26");
		detail.setAccountNo("ACC123");
		detail.setAmount("500.00");
		detail.setReceipient("John Doe");
		detail.setNote("Payment for services");
		detail.setIndicator("ACTIVE");

		assertEquals(1L, detail.getId());
		assertEquals(1001L, detail.getFormNo());
		assertEquals("2025-26", detail.getFiscalYear());
		assertEquals("ACC123", detail.getAccountNo());
		assertEquals("500.00", detail.getAmount());
		assertEquals("John Doe", detail.getReceipient());
		assertEquals("Payment for services", detail.getNote());
		assertEquals("ACTIVE", detail.getIndicator());
	}

	@Test
	public void testParameterizedConstructor() {
		PaymentDetail detail = new PaymentDetail(2L, 2002L, "2026-27", "ACC456", "1000.00", "Jane Smith",
				"Payment approved");

		assertEquals(2L, detail.getId());
		assertEquals(2002L, detail.getFormNo());
		assertEquals("2026-27", detail.getFiscalYear());
		assertEquals("ACC456", detail.getAccountNo());
		assertEquals("1000.00", detail.getAmount());
		assertEquals("Jane Smith", detail.getReceipient());
		assertEquals("Payment approved", detail.getNote());
	}

	@Test
	void testToString() {
		PaymentDetail payment = new PaymentDetail();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, payment.toString());
	}

}
