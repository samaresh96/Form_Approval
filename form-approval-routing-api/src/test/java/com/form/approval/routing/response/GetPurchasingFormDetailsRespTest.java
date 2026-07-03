package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetPurchasingFormDetailsRespTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		GetPurchasingFormDetailsResp resp = new GetPurchasingFormDetailsResp();

		// Use setters
		resp.setId(100L);
		resp.setFormNo(200L);
		resp.setAwardItem("Laptop");
		resp.setAwardBid("BID123");
		resp.setAwardDt("2026-01-27");
		resp.setAmount(1500.0);
		resp.setAccountNo("ACC001");
		resp.setLocService("IT Department");

		// Assertions
		assertEquals(100L, resp.getId());
		assertEquals(200L, resp.getFormNo());
		assertEquals("Laptop", resp.getAwardItem());
		assertEquals("BID123", resp.getAwardBid());
		assertEquals("2026-01-27", resp.getAwardDt());
		assertEquals(1500.0, resp.getAmount(), 0.001);
		assertEquals("ACC001", resp.getAccountNo());
		assertEquals("IT Department", resp.getLocService());
	}

	@Test
	public void testAllArgsConstructor() {
		GetPurchasingFormDetailsResp resp = new GetPurchasingFormDetailsResp(101L, 201L, "Printer", "BID456",
				"2026-01-26", 2500.0, "ACC002", "Admin Department");

		// Assertions
		assertEquals(101L, resp.getId());
		assertEquals(201L, resp.getFormNo());
		assertEquals("Printer", resp.getAwardItem());
		assertEquals("BID456", resp.getAwardBid());
		assertEquals("2026-01-26", resp.getAwardDt());
		assertEquals(2500.0, resp.getAmount(), 0.001);
		assertEquals("ACC002", resp.getAccountNo());
		assertEquals("Admin Department", resp.getLocService());
	}

	@Test
	void testToString() {
		GetPurchasingFormDetailsResp resp = new GetPurchasingFormDetailsResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
