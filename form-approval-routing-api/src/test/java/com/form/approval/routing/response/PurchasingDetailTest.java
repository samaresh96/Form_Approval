package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PurchasingDetailTest {

	@Test
	public void testNoArgsConstructor() {
		PurchasingDetail detail = new PurchasingDetail();
		assertNotNull(detail);
	}

	@Test
	public void testParameterizedConstructor() {
		PurchasingDetail detail = new PurchasingDetail();

		assertEquals(1L, detail.getId());
		assertEquals(1001L, detail.getFormNo());
		assertEquals("Laptop", detail.getAwardItem());
		assertEquals("BID-2024", detail.getAwardBid());
		assertEquals("2024-01-15", detail.getAwardDt());
		assertEquals("2500.00", detail.getAmount(), "0.001");
		assertEquals("ACC123", detail.getAccountNo());
		assertEquals("IT Services", detail.getLocService());
	}

	@Test
	public void testGettersAndSetters() {
		PurchasingDetail detail = new PurchasingDetail();

		detail.setId(2L);
		detail.setFormNo(2002L);
		detail.setAwardItem("Printer");
		detail.setAwardBid("BID-2023");
		detail.setAwardDt("2023-06-01");
		detail.setAmount("1500.50");
		detail.setAccountNo("ACC999");
		detail.setLocService("Office Supplies");
		detail.setIndicator("Y");

		assertEquals(2L, detail.getId());
		assertEquals(2002L, detail.getFormNo());
		assertEquals("Printer", detail.getAwardItem());
		assertEquals("BID-2023", detail.getAwardBid());
		assertEquals("2023-06-01", detail.getAwardDt());
		assertEquals("1500.50", detail.getAmount(), "0.001");
		assertEquals("ACC999", detail.getAccountNo());
		assertEquals("Office Supplies", detail.getLocService());
		assertEquals("Y", detail.getIndicator());
	}

	@Test
	void testToString() {
		PurchasingDetail detail = new PurchasingDetail();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, detail.toString());
	}

}
