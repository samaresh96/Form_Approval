package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PaymentDetailXmlStringTest {

	@Test
	public void testNoArgsConstructor() {
		PaymentDetailXmlString payment = new PaymentDetailXmlString();
		assertNotNull(payment);
	}

	@Test
	public void testAllArgsConstructor() {
		BigDecimal amount = new BigDecimal("1250.75");

		PaymentDetailXmlString payment = new PaymentDetailXmlString(10L, 2024, "ACC123", amount, "John Doe",
				"Payment for services", "Y");

		assertEquals(10L, payment.getPaymentDetailsId());
		assertEquals(2024, payment.getFiscalYear());
		assertEquals("ACC123", payment.getAccountNo());
		assertEquals(amount, payment.getAmount());
		assertEquals("John Doe", payment.getReceipient());
		assertEquals("Payment for services", payment.getNote());
		assertEquals("Y", payment.getIndicator());
	}

	@Test
	public void testGettersAndSetters() {
		PaymentDetailXmlString payment = new PaymentDetailXmlString();
		BigDecimal amount = new BigDecimal("5000.00");

		payment.setPaymentDetailsId(20L);
		payment.setFiscalYear(2023);
		payment.setAccountNo("ACC999");
		payment.setAmount(amount);
		payment.setReceipient("Jane Smith");
		payment.setNote("One-time payment");
		payment.setIndicator("N");

		assertEquals(20L, payment.getPaymentDetailsId());
		assertEquals(2023, payment.getFiscalYear());
		assertEquals("ACC999", payment.getAccountNo());
		assertEquals(amount, payment.getAmount());
		assertEquals("Jane Smith", payment.getReceipient());
		assertEquals("One-time payment", payment.getNote());
		assertEquals("N", payment.getIndicator());
	}

	@Test
	void testToString() {
		PaymentDetailXmlString payment = new PaymentDetailXmlString();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, payment.toString());
	}

}
