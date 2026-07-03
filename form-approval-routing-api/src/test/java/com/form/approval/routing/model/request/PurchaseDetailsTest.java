package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PurchaseDetailsTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		PurchaseDetails purchaseDetails = new PurchaseDetails();

		purchaseDetails.setPurchaseId(101L);
		purchaseDetails.setAwardItem("Laptop");
		purchaseDetails.setAwardBid("BID123");
		purchaseDetails.setAwardDate("2024-03-01");
		purchaseDetails.setAmount(1500.75);
		purchaseDetails.setAccountNo("ACC789");
		purchaseDetails.setLocService("IT Services");
		purchaseDetails.setIndicator("Y");

		assertEquals(101L, purchaseDetails.getPurchaseId());
		assertEquals("Laptop", purchaseDetails.getAwardItem());
		assertEquals("BID123", purchaseDetails.getAwardBid());
		assertEquals("2024-03-01", purchaseDetails.getAwardDate());
		assertEquals(1500.75, purchaseDetails.getAmount(), 0.0);
		assertEquals("ACC789", purchaseDetails.getAccountNo());
		assertEquals("IT Services", purchaseDetails.getLocService());
		assertEquals("Y", purchaseDetails.getIndicator());
	}

	@Test
	public void testParameterizedConstructor() {
		PurchaseDetails purchaseDetails = new PurchaseDetails(202L, "Mobile Phone", "BID456", "2024-04-10", 999.99,
				"ACC456", "Telecom", "N");

		assertEquals(202L, purchaseDetails.getPurchaseId());
		assertEquals("Mobile Phone", purchaseDetails.getAwardItem());
		assertEquals("BID456", purchaseDetails.getAwardBid());
		assertEquals("2024-04-10", purchaseDetails.getAwardDate());
		assertEquals(999.99, purchaseDetails.getAmount(), 0.0);
		assertEquals("ACC456", purchaseDetails.getAccountNo());
		assertEquals("Telecom", purchaseDetails.getLocService());
		assertEquals("N", purchaseDetails.getIndicator());
	}

	@Test
	void testToString() {
		PurchaseDetails purchaseDetails = new PurchaseDetails();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, purchaseDetails.toString());
	}

}
