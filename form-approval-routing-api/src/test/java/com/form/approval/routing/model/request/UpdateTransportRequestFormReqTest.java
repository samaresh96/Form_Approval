package com.form.approval.routing.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class UpdateTransportRequestFormReqTest {

	@Test
	public void testDefaultConstructorAndSettersGetters() {
		UpdateTransportRequestFormReq req = new UpdateTransportRequestFormReq();

		req.setIndicator("ACTIVE");
		req.setFormNumber(1001L);
		req.setFormId(2002L);
		req.setTripType("Field Trip");
		req.setFormTitle("School Transport");
		req.setOrganisation(10);
		req.setRequestorFirstName("John");
		req.setRequestorLastName("Doe");
		req.setWorkNo("1234567890");
		req.setWorkEmail("john.doe@example.com");
		req.setAccountNo("ACC123");
		req.setStudentCount(50);
		req.setNoOfBus(2);
		req.setPickupDate("2026-02-20");
		req.setPickupTime("08:00");
		req.setPickupLocation(1);
		req.setPickupAddress("123 Main St");
		req.setPickupCity("CityA");
		req.setPickupState("StateA");
		req.setPickupZip("12345");
		req.setDestinationLocation("School");
		req.setDestinationAddress("456 School Rd");
		req.setDestinationCity("CityB");
		req.setDestinationState("StateB");
		req.setReturnDate("2026-02-20");
		req.setReturnTime("15:00");
		req.setSpecialInfo("None");
		req.setRouteId(5001L);
		req.setInitiatedBy(6001L);
		req.setFormStatus("APPROVED");
		req.setUserId(7001L);

		assertEquals("ACTIVE", req.getIndicator());
		assertEquals(1001L, req.getFormNumber());
		assertEquals(2002L, req.getFormId());
		assertEquals("Field Trip", req.getTripType());
		assertEquals("School Transport", req.getFormTitle());
		assertEquals(10, req.getOrganisation());
		assertEquals("John", req.getRequestorFirstName());
		assertEquals("Doe", req.getRequestorLastName());
		assertEquals("1234567890", req.getWorkNo());
		assertEquals("john.doe@example.com", req.getWorkEmail());
		assertEquals("ACC123", req.getAccountNo());
		assertEquals(50, req.getStudentCount());
		assertEquals(2, req.getNoOfBus());
		assertEquals("2026-02-20", req.getPickupDate());
		assertEquals("08:00", req.getPickupTime());
		assertEquals(1, req.getPickupLocation());
		assertEquals("123 Main St", req.getPickupAddress());
		assertEquals("CityA", req.getPickupCity());
		assertEquals("StateA", req.getPickupState());
		assertEquals("12345", req.getPickupZip());
		assertEquals("School", req.getDestinationLocation());
		assertEquals("456 School Rd", req.getDestinationAddress());
		assertEquals("CityB", req.getDestinationCity());
		assertEquals("StateB", req.getDestinationState());
		assertEquals("2026-02-20", req.getReturnDate());
		assertEquals("15:00", req.getReturnTime());
		assertEquals("None", req.getSpecialInfo());
		assertEquals(5001L, req.getRouteId());
		assertEquals(6001L, req.getInitiatedBy());
		assertEquals("APPROVED", req.getFormStatus());
		assertEquals(7001L, req.getUserId());
	}

	@Test
	public void testParameterizedConstructor() {
		UpdateTransportRequestFormReq req = new UpdateTransportRequestFormReq("ACTIVE", 1002L, 2003L, "Excursion",
				"City Trip", 20, "Jane", "Smith", "0987654321", "jane.smith@example.com", "ACC456", 40, 1, "2026-03-01",
				"09:00", 2, "789 Main St", "CityX", "StateX", "54321", "Museum", "101 Museum Rd", "CityY", "StateY",
				"2026-03-01", "16:00", "Bring ID", 5002L, 6002L, "PENDING", 7002L);

		assertEquals("ACTIVE", req.getIndicator());
		assertEquals(1002L, req.getFormNumber());
		assertEquals(2003L, req.getFormId());
		assertEquals("Excursion", req.getTripType());
		assertEquals("City Trip", req.getFormTitle());
		assertEquals(20, req.getOrganisation());
		assertEquals("Jane", req.getRequestorFirstName());
		assertEquals("Smith", req.getRequestorLastName());
		assertEquals("0987654321", req.getWorkNo());
		assertEquals("jane.smith@example.com", req.getWorkEmail());
		assertEquals("ACC456", req.getAccountNo());
		assertEquals(40, req.getStudentCount());
		assertEquals(1, req.getNoOfBus());
		assertEquals("2026-03-01", req.getPickupDate());
		assertEquals("09:00", req.getPickupTime());
		assertEquals(2, req.getPickupLocation());
		assertEquals("789 Main St", req.getPickupAddress());
		assertEquals("CityX", req.getPickupCity());
		assertEquals("StateX", req.getPickupState());
		assertEquals("54321", req.getPickupZip());
		assertEquals("Museum", req.getDestinationLocation());
		assertEquals("101 Museum Rd", req.getDestinationAddress());
		assertEquals("CityY", req.getDestinationCity());
		assertEquals("StateY", req.getDestinationState());
		assertEquals("2026-03-01", req.getReturnDate());
		assertEquals("16:00", req.getReturnTime());
		assertEquals("Bring ID", req.getSpecialInfo());
		assertEquals(5002L, req.getRouteId());
		assertEquals(6002L, req.getInitiatedBy());
		assertEquals("PENDING", req.getFormStatus());
		assertEquals(7002L, req.getUserId());
	}

	@Test
	void testToString() {
		UpdateTransportRequestFormReq req = new UpdateTransportRequestFormReq();
		String expectedString = "AssignInfoForm [Id= Id, userId= userId , userName= userName, formType= formType";
		assertEquals(expectedString, req.toString());
	}

}
