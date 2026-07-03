package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GetQuoteDetailsRequestTest {

	@Test
	public void testNoArgsConstructor() {
		GetQuoteDetailsRequest request = new GetQuoteDetailsRequest();
		assertNotNull(request);
	}

	@Test
	public void testAllArgsConstructor() {
		GetQuoteDetailsRequest request = new GetQuoteDetailsRequest(1001L, 10, 2, "CONFIG_KEY", "Display Value",
				"ADMIN", "2024-01-01", "2024-12-31", "WEB", 500L, "New York", 900L);

		assertEquals(1001L, request.getOrganizationId());
		assertEquals(10, request.getPageSize());
		assertEquals(2, request.getPageNumber());
		assertEquals("CONFIG_KEY", request.getConfigKeys());
		assertEquals("Display Value", request.getDisplayValue());
		assertEquals("ADMIN", request.getUserType());
		assertEquals("2024-01-01", request.getStartDate());
		assertEquals("2024-12-31", request.getEndDate());
		assertEquals("WEB", request.getCallFrom());
		assertEquals(500L, request.getPickupLocationId());
		assertEquals("New York", request.getDestination());
		assertEquals(900L, request.getEnteredbyId());
	}

	@Test
	public void testGettersAndSetters() {
		GetQuoteDetailsRequest request = new GetQuoteDetailsRequest();

		request.setOrganizationId(2002L);
		request.setPageSize(20);
		request.setPageNumber(3);
		request.setConfigKeys("KEY_1");
		request.setDisplayValue("Test Value");
		request.setUserType("USER");
		request.setStartDate("2025-01-01");
		request.setEndDate("2025-12-31");
		request.setCallFrom("MOBILE");
		request.setPickupLocationId(600L);
		request.setDestination("Los Angeles");
		request.setEnteredbyId(1000L);

		assertEquals(2002L, request.getOrganizationId());
		assertEquals(20, request.getPageSize());
		assertEquals(3, request.getPageNumber());
		assertEquals("KEY_1", request.getConfigKeys());
		assertEquals("Test Value", request.getDisplayValue());
		assertEquals("USER", request.getUserType());
		assertEquals("2025-01-01", request.getStartDate());
		assertEquals("2025-12-31", request.getEndDate());
		assertEquals("MOBILE", request.getCallFrom());
		assertEquals(600L, request.getPickupLocationId());
		assertEquals("Los Angeles", request.getDestination());
		assertEquals(1000L, request.getEnteredbyId());
	}

	@Test
	void testToString() {
		GetQuoteDetailsRequest request = new GetQuoteDetailsRequest();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, request.toString());
	}

}
