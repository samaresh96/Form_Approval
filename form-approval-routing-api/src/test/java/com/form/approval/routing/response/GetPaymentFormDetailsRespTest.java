package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetPaymentFormDetailsRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		GetPaymentFormDetailsResp obj = new GetPaymentFormDetailsResp();

		obj.setId(100L);
		obj.setFiscalYear(2026);
		obj.setAccountNo("ACC123");
		obj.setAmount(new BigDecimal("1500.50"));
		obj.setReceipient("John Doe");
		obj.setNote("Payment for services");

		assertEquals(100L, obj.getId());
		assertEquals(2026, obj.getFiscalYear());
		assertEquals("ACC123", obj.getAccountNo());
		assertEquals(new BigDecimal("1500.50"), obj.getAmount());
		assertEquals("John Doe", obj.getReceipient());
		assertEquals("Payment for services", obj.getNote());
	}

	@Test
	public void testAllArgsConstructor() {
		BigDecimal amount = new BigDecimal("2500.75");
		GetPaymentFormDetailsResp obj = new GetPaymentFormDetailsResp(200L, 2025, "ACC456", amount, "Jane Smith",
				"Invoice payment");

		assertEquals(200L, obj.getId());
		assertEquals(2025, obj.getFiscalYear());
		assertEquals("ACC456", obj.getAccountNo());
		assertEquals(amount, obj.getAmount());
		assertEquals("Jane Smith", obj.getReceipient());
		assertEquals("Invoice payment", obj.getNote());
	}

	@Test
	void testToString() {
		GetPaymentFormDetailsResp obj = new GetPaymentFormDetailsResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, obj.toString());
	}

}
