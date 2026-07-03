package com.form.approval.routing.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetContractDetailsRespTest {

	@Test
	public void testDefaultConstructor() {
		GetContractDetailsResp resp = new GetContractDetailsResp();
		assertNotNull(resp);
	}

	@Test
	public void testParameterizedConstructor() {
		GetContractDetailsResp resp = new GetContractDetailsResp(1L, "CN1001", "QR123", "Job-A", "CONF001", "New York",
				"Los Angeles", "John Doe", "10:00 AM", "2026-02-01", "06:00 PM");

		assertEquals(1L, resp.getId());
		assertEquals("CN1001", resp.getContractNo());
		assertEquals("QR123", resp.getQuoteReference());
		assertEquals("Job-A", resp.getJob());
		assertEquals("CONF001", resp.getConfirmNo());
		assertEquals("New York", resp.getPickupLocation());
		assertEquals("Los Angeles", resp.getDestinationLocation());
		assertEquals("John Doe", resp.getDriverDetails());
		assertEquals("10:00 AM", resp.getDepartureTime());
		assertEquals("2026-02-01", resp.getReturnDate());
		assertEquals("06:00 PM", resp.getReturnTime());
	}

	@Test
	public void testGettersAndSetters() {
		GetContractDetailsResp resp = new GetContractDetailsResp();

		resp.setId(2L);
		resp.setContractNo("CN2002");
		resp.setQuoteReference("QR456");
		resp.setJob("Job-B");
		resp.setConfirmNo("CONF002");
		resp.setPickupLocation("Chicago");
		resp.setDestinationLocation("Houston");
		resp.setDriverDetails("Jane Smith");
		resp.setDepartureTime("09:30 AM");
		resp.setReturnDate("2026-03-10");
		resp.setReturnTime("05:30 PM");

		assertEquals(2L, resp.getId());
		assertEquals("CN2002", resp.getContractNo());
		assertEquals("QR456", resp.getQuoteReference());
		assertEquals("Job-B", resp.getJob());
		assertEquals("CONF002", resp.getConfirmNo());
		assertEquals("Chicago", resp.getPickupLocation());
		assertEquals("Houston", resp.getDestinationLocation());
		assertEquals("Jane Smith", resp.getDriverDetails());
		assertEquals("09:30 AM", resp.getDepartureTime());
		assertEquals("2026-03-10", resp.getReturnDate());
		assertEquals("05:30 PM", resp.getReturnTime());
	}

	@Test
	void testToString() {
		GetContractDetailsResp resp = new GetContractDetailsResp();
		String expectedString = "CommonResponseDTO [success=true, message=Sample Message, data=null]";
		assertEquals(expectedString, resp.toString());
	}
}
