package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetContractDetailsRequestTest {

	@Test
	public void testDefaultConstructor() {
		GetContractDetailsRequest request = new GetContractDetailsRequest();
		assertNotNull(request);
	}

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		GetContractDetailsRequest req = new GetContractDetailsRequest();

		req.setContractNo("C123");
		req.setPageSize(50);
		req.setPageNumber(1);
		req.setConfigKeys("KEY1,KEY2");
		req.setQuoteReference("Q123");
		req.setJob("Job1");
		req.setConfirmNo("CN456");
		req.setPickupLocationId(1001L);
		req.setDestination("Destination1");
		req.setDriverId(2002L);
		req.setReturnStartDate("2026-02-19");
		req.setReturnEndDate("2026-02-20");
		req.setDisplayValue("Display1");

		assertEquals("C123", req.getContractNo());
		assertEquals(50, req.getPageSize());
		assertEquals(1, req.getPageNumber());
		assertEquals("KEY1,KEY2", req.getConfigKeys());
		assertEquals("Q123", req.getQuoteReference());
		assertEquals("Job1", req.getJob());
		assertEquals("CN456", req.getConfirmNo());
		assertEquals(1001L, req.getPickupLocationId());
		assertEquals("Destination1", req.getDestination());
		assertEquals(2002L, req.getDriverId());
		assertEquals("2026-02-19", req.getReturnStartDate());
		assertEquals("2026-02-20", req.getReturnEndDate());
		assertEquals("Display1", req.getDisplayValue());
	}

	@Test
	public void testParameterizedConstructor() {
		GetContractDetailsRequest req = new GetContractDetailsRequest("C456", 25, 2, "KEY3,KEY4", "Q456", "Job2",
				"CN789", 3001L, "Destination2", 4002L, "2026-03-01", "2026-03-05", "Display2");

		assertEquals("C456", req.getContractNo());
		assertEquals(25, req.getPageSize());
		assertEquals(2, req.getPageNumber());
		assertEquals("KEY3,KEY4", req.getConfigKeys());
		assertEquals("Q456", req.getQuoteReference());
		assertEquals("Job2", req.getJob());
		assertEquals("CN789", req.getConfirmNo());
		assertEquals(3001L, req.getPickupLocationId());
		assertEquals("Destination2", req.getDestination());
		assertEquals(4002L, req.getDriverId());
		assertEquals("2026-03-01", req.getReturnStartDate());
		assertEquals("2026-03-05", req.getReturnEndDate());
		assertEquals("Display2", req.getDisplayValue());
	}

	@Test
	void testToString() {
		GetContractDetailsRequest req = new GetContractDetailsRequest();
		String expectedString = "CommonResponseDTO [success=true, message=Sample Message, data=null]";
		assertEquals(expectedString, req.toString());
	}

}
