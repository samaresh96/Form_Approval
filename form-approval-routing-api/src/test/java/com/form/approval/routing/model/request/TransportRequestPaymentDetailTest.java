package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TransportRequestPaymentDetailTest {

	@Test
	public void testNoArgsConstructor() {
		TransportRequestPaymentDetail detail = new TransportRequestPaymentDetail();
		assertNotNull(detail);
	}

	@Test
	public void testAllArgsConstructor() {
		BigDecimal acBalance = new BigDecimal("10000.00");
		BigDecimal fromAmount = new BigDecimal("2500.00");
		BigDecimal toAmount = new BigDecimal("5000.00");

		TransportRequestPaymentDetail detail = new TransportRequestPaymentDetail(1L, "ACC123", "Transport charges",
				acBalance, fromAmount, toAmount, "Y");

		assertEquals(1L, detail.getTransportRequestPaymentDetailId());
		assertEquals("ACC123", detail.getAccount());
		assertEquals("Transport charges", detail.getDescription());
		assertEquals(acBalance, detail.getAcBalance());
		assertEquals(fromAmount, detail.getFromAmount());
		assertEquals(toAmount, detail.getToAmount());
		assertEquals("Y", detail.getIndicator());
	}

	@Test
	public void testGettersAndSetters() {
		TransportRequestPaymentDetail detail = new TransportRequestPaymentDetail();

		BigDecimal acBalance = new BigDecimal("8000.00");
		BigDecimal fromAmount = new BigDecimal("1000.00");
		BigDecimal toAmount = new BigDecimal("3000.00");

		detail.setTransportRequestPaymentDetailId(2L);
		detail.setAccount("ACC999");
		detail.setDescription("Fuel reimbursement");
		detail.setAcBalance(acBalance);
		detail.setFromAmount(fromAmount);
		detail.setToAmount(toAmount);
		detail.setIndicator("N");

		assertEquals(2L, detail.getTransportRequestPaymentDetailId());
		assertEquals("ACC999", detail.getAccount());
		assertEquals("Fuel reimbursement", detail.getDescription());
		assertEquals(acBalance, detail.getAcBalance());
		assertEquals(fromAmount, detail.getFromAmount());
		assertEquals(toAmount, detail.getToAmount());
		assertEquals("N", detail.getIndicator());
	}

	@Test
	void testToString() {
		TransportRequestPaymentDetail detail = new TransportRequestPaymentDetail();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, detail.toString());
	}

}
