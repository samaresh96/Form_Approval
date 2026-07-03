package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PaymentDetailsResponseTest {

	@Test
	public void testDefaultConstructor() {
		PaymentDetailsResponse resp = new PaymentDetailsResponse();
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		PaymentDetailsResponse resp = new PaymentDetailsResponse(2, "Luxury Bus", null, 8.5, 120.75, 1026.38);

		assertEquals(2, resp.getBusQty());
		assertEquals("Luxury Bus", resp.getBusType());
		assertEquals(8.5, resp.getNoOfHour(), 0.001);
		assertEquals(120.75, resp.getCostRate(), 0.001);
		assertEquals(1026.38, resp.getTotalAmt(), 0.001);
	}

	@Test
	public void testGettersAndSetters() {
		PaymentDetailsResponse resp = new PaymentDetailsResponse();

		resp.setBusQty(1);
		resp.setBusType("Mini Bus");
		resp.setNoOfHour(5.0);
		resp.setCostRate(90.0);
		resp.setTotalAmt(450.0);

		assertEquals(1, resp.getBusQty());
		assertEquals("Mini Bus", resp.getBusType());
		assertEquals(5.0, resp.getNoOfHour(), 0.001);
		assertEquals(90.0, resp.getCostRate(), 0.001);
		assertEquals(450.0, resp.getTotalAmt(), 0.001);
	}

	@Test
	void testToString() {
		PaymentDetailsResponse resp = new PaymentDetailsResponse();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
