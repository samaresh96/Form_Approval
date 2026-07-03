package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetQuoteDetailsRespTest {

	@Test
	public void testDefaultConstructor() {
		GetQuoteDetailsResp resp = new GetQuoteDetailsResp();
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		GetQuoteDetailsResp resp = new GetQuoteDetailsResp(1L, "My Organization", "2026-02-01", "09:00", "2026-02-01",
				"18:00", "Pickup Location", "Destination Location", "AdminUser");

		assertEquals(1L, resp.getId());
		assertEquals("My Organization", resp.getOrganization());
		assertEquals("2026-02-01", resp.getPickupDate());
		assertEquals("09:00", resp.getPickupTime());
		assertEquals("2026-02-01", resp.getReturnDate());
		assertEquals("18:00", resp.getReturnTime());
		assertEquals("Pickup Location", resp.getPickupLocation());
		assertEquals("Destination Location", resp.getDestinationLocation());
		assertEquals("AdminUser", resp.getEnteredBy());
	}

	@Test
	public void testGettersAndSetters() {
		GetQuoteDetailsResp resp = new GetQuoteDetailsResp();

		resp.setId(10L);
		resp.setOrganization("Org X");
		resp.setPickupDate("2026-02-10");
		resp.setPickupTime("08:30");
		resp.setReturnDate("2026-02-10");
		resp.setReturnTime("17:30");
		resp.setPickupLocation("Loc A");
		resp.setDestinationLocation("Loc B");
		resp.setEnteredBy("User123");

		assertEquals(10L, resp.getId());
		assertEquals("Org X", resp.getOrganization());
		assertEquals("2026-02-10", resp.getPickupDate());
		assertEquals("08:30", resp.getPickupTime());
		assertEquals("2026-02-10", resp.getReturnDate());
		assertEquals("17:30", resp.getReturnTime());
		assertEquals("Loc A", resp.getPickupLocation());
		assertEquals("Loc B", resp.getDestinationLocation());
		assertEquals("User123", resp.getEnteredBy());
	}

	@Test
	void testToString() {
		GetQuoteDetailsResp resp = new GetQuoteDetailsResp();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, resp.toString());
	}

}
